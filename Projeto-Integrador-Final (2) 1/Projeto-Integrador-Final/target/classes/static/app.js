const API_URL = "http://localhost:8080/api/servidores";

async function listarServidores() {
    const response = await fetch(API_URL);
    const servidores = await response.json();

    const lista = document.getElementById("lista-servidores");
    lista.innerHTML = "";

    servidores.forEach(s => {
        const li = document.createElement("li");
        li.textContent = `${s.nome} (${s.ip}) — ${s.sistemaOperacional}`;
        lista.appendChild(li);
    });
}

document.getElementById("form-servidor").addEventListener("submit", async (e) => {
    e.preventDefault();

    const servidor = {
        nome: document.getElementById("nome").value,
        ip: document.getElementById("ip").value,
        sistemaOperacional: document.getElementById("sistema").value,
        localizacao: document.getElementById("localizacao").value
    };

    await fetch(API_URL, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(servidor)
    });

    e.target.reset();
    await listarServidores();
});

listarServidores();
