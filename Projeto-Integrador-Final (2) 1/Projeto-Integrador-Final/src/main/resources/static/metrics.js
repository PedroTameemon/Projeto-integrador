const socket = new SockJS("/ws");
const client = Stomp.over(socket);

const charts = {};
const maxPoints = 10;

function createChart(ctx, color) {
    return new Chart(ctx, {
        type: "line",
        data: {
            labels: [],
            datasets: [
                {
                    label: ctx.id,
                    data: [],
                    borderColor: color,
                    borderWidth: 2,
                    tension: 0.4,
                    fill: true,
                    backgroundColor: color + "22",
                },
            ],
        },
        options: {
            scales: {
                y: { beginAtZero: true },
            },
            plugins: { legend: { display: false } },
        },
    });
}

function updateChart(chart, value) {
    const now = new Date().toLocaleTimeString();
    chart.data.labels.push(now);
    chart.data.datasets[0].data.push(value);
    if (chart.data.labels.length > maxPoints) {
        chart.data.labels.shift();
        chart.data.datasets[0].data.shift();
    }
    chart.update();
}

function updateValue(el, value) {
    el.textContent = value;
    el.classList.add("updated");
    setTimeout(() => el.classList.remove("updated"), 300);
}

function initCharts() {
    charts.cpu = createChart(document.getElementById("cpuChart"), "#6366f1");
    charts.memory = createChart(document.getElementById("memoryChart"), "#10b981");
    charts.temp = createChart(document.getElementById("tempChart"), "#f59e0b");
}

client.connect({}, () => {
    console.log("✅ Conectado ao WebSocket");
    client.subscribe("/topic/metrics/local", (message) => {
        const data = JSON.parse(message.body);

        const cpu = data.cpuUsage?.toFixed(2) + "%" || "--%";
        const mem = data.memoryUsed?.toFixed(1) + " MB" || "-- MB";
        const temp = data.temperature?.toFixed(1) + " °C" || "-- °C";

        updateValue(document.getElementById("cpuValue"), cpu);
        updateValue(document.getElementById("memoryValue"), mem);
        updateValue(document.getElementById("tempValue"), temp);

        updateChart(charts.cpu, parseFloat(data.cpuUsage));
        updateChart(charts.memory, parseFloat(data.memoryUsed));
        updateChart(charts.temp, parseFloat(data.temperature));
    });
});

document.addEventListener("DOMContentLoaded", () => {
    initCharts();

    const themeToggle = document.getElementById("themeToggle");
    themeToggle.addEventListener("click", () => {
        const current = document.body.getAttribute("data-theme");
        const newTheme = current === "light" ? "dark" : "light";
        document.body.setAttribute("data-theme", newTheme);
        themeToggle.textContent = newTheme === "light" ? "🌞" : "🌙";
    });
});
