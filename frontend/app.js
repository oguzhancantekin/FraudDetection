document.addEventListener('DOMContentLoaded', () => {
    const transactionList = document.getElementById('transaction-list');
    const refreshBtn = document.getElementById('refresh-btn');
    
    const totalScannedEl = document.getElementById('total-scanned');
    const fraudDetectedEl = document.getElementById('fraud-detected');
    const avgRiskEl = document.getElementById('avg-risk');

    let transactions = [];

    async function fetchTransactions() {
        // In a real app, we would fetch from the Backend API
        // For now, let's keep it empty until we run the backend
        /*
        try {
            const response = await fetch('/api/transactions/all');
            transactions = await response.json();
            updateUI();
        } catch (error) {
            console.error('Error fetching transactions:', error);
        }
        */
        
        // Mock data for initial look
        if (transactions.length === 0) {
            transactions = [
                { transactionId: 'TX-90210', amount: 120.50, riskScore: 0.02, time: 'Just now', status: 'APPROVED' },
                { transactionId: 'TX-90211', amount: 4500.00, riskScore: 0.98, time: '2m ago', status: 'DECLINED' }
            ];
            updateUI();
        }
    }

    function updateUI() {
        transactionList.innerHTML = '';
        let fraudCount = 0;
        let totalRisk = 0;

        transactions.forEach(tx => {
            const row = document.createElement('tr');
            const riskPercent = (tx.riskScore * 100).toFixed(1) + '%';
            
            if (tx.status === 'DECLINED') fraudCount++;
            totalRisk += tx.riskScore;

            row.innerHTML = `
                <td>${tx.transactionId}</td>
                <td>$${tx.amount.toFixed(2)}</td>
                <td style="color: ${tx.riskScore > 0.5 ? '#ef4444' : '#94a3b8'}">${riskPercent}</td>
                <td>${tx.time}</td>
                <td><span class="status-pill ${tx.status.toLowerCase()}">${tx.status}</span></td>
            `;
            transactionList.appendChild(row);
        });

        totalScannedEl.textContent = transactions.length;
        fraudDetectedEl.textContent = fraudCount;
        avgRiskEl.textContent = ((totalRisk / transactions.length) * 100).toFixed(1) + '%';
    }

    refreshBtn.addEventListener('click', () => {
        // Simulate refresh
        fetchTransactions();
    });

    // Initial fetch
    fetchTransactions();
});
