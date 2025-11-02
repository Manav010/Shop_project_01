const API_BASE = "http://localhost:8080/api/inventory";
const tableBody = document.querySelector("#itemsTable tbody");
const statusEl = document.getElementById("status");

function setStatus(msg, err = false) {
  statusEl.textContent = msg;
  statusEl.style.color = err ? "crimson" : "green";
  if (!err) setTimeout(() => (statusEl.textContent = ""), 4000);
}

async function fetchItems() {
  try {
    const res = await fetch(API_BASE);
    if (!res.ok) throw new Error(`Fetch failed: ${res.status}`);
    const items = await res.json();
    renderItems(items);
    setStatus(`Loaded ${items.length} item(s)`);
  } catch (e) {
    setStatus(e.message, true);
  }
}

function renderItems(items) {
  tableBody.innerHTML = "";
  items.forEach((item) => {
    const tr = document.createElement("tr");
    tr.innerHTML = `
      <td>${item.id ?? ""}</td>
      <td>${item.sku ?? ""}</td>
      <td>${escapeHtml(item.name ?? "")}</td>
      <td>${escapeHtml(item.brand ?? "")}</td>
      <td>${item.quantity ?? 0}</td>
      <td>${formatMoney(item.costPrice)}</td>
      <td>${formatMoney(item.retailPrice)}</td>
      <td>
        <button data-id="${item.id}" class="inc">+1</button>
        <button data-id="${item.id}" class="dec">-1</button>
        <button data-id="${item.id}" class="del">Delete</button>
      </td>
    `;
    tableBody.appendChild(tr);
  });
}

function escapeHtml(s) {
  return String(s).replace(
    /[&<>"']/g,
    (c) =>
      ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;" }[
        c
      ])
  );
}

function formatMoney(v) {
  if (v == null) return "";
  return Number(v).toFixed(2);
}

document.getElementById("refreshBtn").addEventListener("click", fetchItems);

document.getElementById("addForm").addEventListener("submit", async (e) => {
  e.preventDefault();
  const form = e.target;
  const payload = {
    name: form.name.value.trim(),
    sku: form.sku.value.trim(),
    brand: form.brand.value.trim(),
    quantity: Number(form.quantity.value) || 0,
    costPrice: Number(form.costPrice.value) || 0,
    retailPrice: Number(form.retailPrice.value) || 0,
  };
  try {
    const res = await fetch(API_BASE, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload),
    });
    if (res.status === 409) {
      const txt = await res.text();
      throw new Error("Conflict: " + txt);
    }
    if (!res.ok) throw new Error(`Create failed: ${res.status}`);
    const created = await res.json();
    setStatus(`Created #${created.id}`);
    form.reset();
    fetchItems();
  } catch (err) {
    setStatus(err.message, true);
  }
});

tableBody.addEventListener("click", async (e) => {
  const btn = e.target;
  const id = btn.dataset?.id;
  if (!id) return;
  try {
    if (btn.classList.contains("inc") || btn.classList.contains("dec")) {
      const delta = btn.classList.contains("inc") ? 1 : -1;
      const res = await fetch(
        `${API_BASE}/${id}/adjust-quantity?delta=${delta}`,
        { method: "PATCH" }
      );
      if (!res.ok) throw new Error(`Adjust failed: ${res.status}`);
      await res.json();
      fetchItems();
    } else if (btn.classList.contains("del")) {
      if (!confirm("Delete item?")) return;
      const res = await fetch(`${API_BASE}/${id}`, { method: "DELETE" });
      if (!res.ok) throw new Error(`Delete failed: ${res.status}`);
      setStatus(`Deleted ${id}`);
      fetchItems();
    }
  } catch (err) {
    setStatus(err.message, true);
  }
});

// initial load
fetchItems();
