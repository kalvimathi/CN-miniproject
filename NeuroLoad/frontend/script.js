document.addEventListener('DOMContentLoaded', () => {
  const form = document.getElementById('neuroForm');
  const aiBox = document.getElementById('aiSuggestion');
  const logBox = document.getElementById('outputLog');

  // Simple AI-based suggestion logic
  const suggest = (url, users, requests) => {
    let tip = "✅ Your setup looks fine. Ready to test!";
    if (users > 100) {
      tip = "⚠️ High user count! Consider using a staging server to avoid overload.";
    } else if (requests > 200) {
      tip = "💡 Large request volume detected. Ensure your server can handle the stress.";
    } else if (!url.startsWith("http")) {
      tip = "❌ Invalid URL format. Must start with http:// or https://";
    }
    aiBox.innerText = tip;
  };

  form.addEventListener('input', () => {
    const url = form.url.value;
    const users = parseInt(form.users.value || "0");
    const requests = parseInt(form.requests.value || "0");
    suggest(url, users, requests);
  });

  form.addEventListener('submit', (e) => {
    e.preventDefault();

    const url = form.url.value;
    const users = form.users.value;
    const requests = form.requests.value;

    logBox.innerHTML = "🧠 Simulating... launching NeuroLoad!";
    // Simulation: display output in log (replace with real API calls or server communication)
    let count = 1;
    const interval = setInterval(() => {
      if (count > users) {
        logBox.innerHTML += "\n✅ Test completed.";
        clearInterval(interval);
        return;
      }
      logBox.innerHTML += `\n👤 User ${count} sent ${requests} requests to ${url}`;
      logBox.scrollTop = logBox.scrollHeight;
      count++;
    }, 300);
  });
});
