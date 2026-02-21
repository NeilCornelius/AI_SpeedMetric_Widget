
document.getElementById('runBtn').addEventListener('click', async () => {
    //Grab values from your updated HTML
    const promptValue = document.getElementById('prompt').value;
    const selectedModel = document.getElementById('modelSelect').value;
    const resultsDiv = document.getElementById('results');
    const answerArea = document.getElementById('answerArea');
    const statsLine = document.getElementById('statsLine');
    const statusDiv = document.getElementById('status');
    const userApiKey = document.getElementById('userApiKey')?.value;

    // Basic validation
    if (!promptValue) {
        statusDiv.innerHTML = "Please enter a prompt.";
        return;
    }

    statusDiv.innerHTML = `⏱️ Benchmarking ${selectedModel}...`;
    statsLine.style.display = 'none';
    answerArea.innerText = '';

    try {


        const url = `http://localhost:8080/v1/api/speedometer/run?model=${selectedModel}&prompt=${encodeURIComponent(promptValue)}`;

        const response = await fetch(url, {
            method: 'GET',
            headers: {
                'X-API-KEY': userApiKey || "" // Keep it here!
            }
        });
        console.log("Response received. Status:", response.status);

        if (!response.ok) {
            const errorText = await response.text();
            console.error(`Backend Error (${response.status}):`, errorText);
            statusDiv.innerHTML = `❌ Server Error: ${response.status}`;
            return;
        }

        const data = await response.json();
        statusDiv.innerHTML = ''; // Clear loading text
        statsLine.style.display = "block";
        statsLine.innerHTML = `${data.model.toUpperCase()} | ${data.tokensPerSecond.toFixed(2)} TPS | ${data.duration}ms`;
        answerArea.innerText = data.responsePreview;

    } catch (err) {
        console.error("Fetch error:", err);
        statusDiv.innerHTML = "❌ Error connecting to backend or in API Key";
    }
});