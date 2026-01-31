"use strict";

(function () {
  const BASE_URL = "http://localhost:8080";

  const dom = {
    form: document.getElementById("lead-form"),
    name: document.getElementById("lead-name"),
    email: document.getElementById("lead-email"),
    phone: document.getElementById("lead-phone"),
    prog: document.getElementById("lead-program"),
    body: document.getElementById("leads-body"),
    count: document.getElementById("total-count"),
    theme: document.getElementById("theme-toggle"),
    refresh: document.getElementById("refresh-btn"),
    aiPanel: document.getElementById("ai-panel"),
    aiText: document.getElementById("ai-content"),
    toast: document.getElementById("toast-container"),
  };

  async function apiFetch(endpoint, options = {}) {
    try {
      const res = await fetch(`${BASE_URL}${endpoint}`, options);
      if (!res.ok) throw new Error(res.statusText);
      return res.headers.get("content-type")?.includes("json")
        ? await res.json()
        : await res.text();
    } catch (e) {
      notify(e.message, true);
      return null;
    }
  }

  function notify(msg, err = false) {
    const t = document.createElement("div");
    t.className = "toast";
    if (err) t.style.borderLeftColor = "var(--danger)";
    t.textContent = msg;
    dom.toast.appendChild(t);
    setTimeout(() => t.remove(), 3000);
  }

  function escape(s) {
    const d = document.createElement("div");
    d.textContent = s;
    return d.innerHTML;
  }

  async function loadLeads() {
    const data = await apiFetch("/leads");
    if (!data) return;
    dom.body.innerHTML = "";
    dom.count.textContent = data.length;

    data.forEach((l) => {
      dom.body.innerHTML += `
              <tr>
                <td><strong>${escape(l.name)}</strong></td>
                <td>${escape(l.email)}</td>
                <td>${escape(l.program)}</td>
                <td>
                  <select onchange="updateStatus('${l.id}', this.value)">
                    <option ${l.status === "NEW" ? "selected" : ""}>NEW</option>
                    <option ${l.status === "CONTACTED" ? "selected" : ""}>CONTACTED</option>
                    <option ${l.status === "ENROLLED" ? "selected" : ""}>ENROLLED</option>
                  </select>
                </td>
                <td class="action-group">
                  <button class="btn-icon" onclick="getAI('${l.id}')">🤖</button>
                  <button class="btn-icon" onclick="deleteLead('${l.id}')">🗑️</button>
                </td>
              </tr>`;
    });
  }

  window.updateStatus = (id, status) =>
    apiFetch(`/leads/${id}/status/${status}`, { method: "PUT" }).then(
      loadLeads,
    );

  window.deleteLead = (id) =>
    confirm("Delete this lead?") &&
    apiFetch(`/leads/${id}`, { method: "DELETE" }).then(loadLeads);

  window.getAI = async (id) => {
    dom.aiPanel.classList.remove("hidden");
    dom.aiText.textContent = "Generating follow-up...";
    dom.aiText.textContent =
      (await apiFetch(`/leads/followup/${id}`)) || "Unable to fetch message.";
  };

  dom.form.onsubmit = async (e) => {
    e.preventDefault();
    const payload = {
      name: dom.name.value,
      email: dom.email.value,
      phone: dom.phone.value || null,
      program: dom.prog.value,
      status: "NEW",
    };
    const res = await apiFetch("/leads", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload),
    });
    if (res) {
      dom.form.reset();
      notify("Lead captured successfully");
      loadLeads();
    }
  };

  dom.theme.onclick = () => {
    const t =
      document.documentElement.getAttribute("data-theme") === "light"
        ? "dark"
        : "light";
    document.documentElement.setAttribute("data-theme", t);
    localStorage.setItem("iron-theme", t);
  };

  dom.refresh.onclick = loadLeads;

  const saved = localStorage.getItem("iron-theme");
  if (saved) document.documentElement.setAttribute("data-theme", saved);

  loadLeads();
})();
