const ctx = document.getElementById('expenseChart');

new Chart(ctx, {
    type: 'doughnut',
    data: {
        labels: ['Food', 'Travel', 'Rent', 'Shopping'],
        datasets: [{
            data: [30, 20, 40, 10],
        }]
    }
});