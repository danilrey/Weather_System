function showNotification(message, type = 'info', ttl = 5000) {
    const container = document.getElementById('top-notifications');
    if (!container) return;

    const toast = document.createElement('div');
    toast.className = 'toast-notif ' + (type || 'info');

    const msg = document.createElement('div');
    msg.className = 'msg';
    msg.textContent = message;

    const meta = document.createElement('div');
    meta.className = 'meta';
    meta.textContent = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });

    const close = document.createElement('button');
    close.className = 'toast-close';
    close.type = 'button';
    close.innerHTML = '&times;';
    close.title = 'Close';
    close.addEventListener('click', () => removeToast(toast));

    toast.appendChild(msg);
    toast.appendChild(meta);
    toast.appendChild(close);

    container.prepend(toast);

    const timer = setTimeout(() => removeToast(toast), Math.max(1000, ttl));

    function removeToast(el) {
        clearTimeout(timer);
        el.classList.add('toast-fade');
        setTimeout(() => { if (el.parentNode) el.parentNode.removeChild(el); }, 500);
    }
}

(function wireControls() {
    const subscribeBtn = document.getElementById('subscribe');

    if (subscribeBtn) {
        subscribeBtn.addEventListener('click', async () => {
            const original = subscribeBtn.innerHTML;
            subscribeBtn.disabled = true;
            subscribeBtn.innerHTML = '<span class="spinner-border spinner-border-sm" role="status" aria-hidden="true"></span> Sending';
            try {
                const res = await fetch('/sendNotification', { method: 'POST' });
                const text = await res.text();
                const msg = text || 'Notification sent';
                showNotification(msg, 'success', 5000);
            } catch (e) {
                const errMsg = 'Failed to send notification';
                showNotification(errMsg, 'error', 5000);
            } finally {
                subscribeBtn.disabled = false;
                subscribeBtn.innerHTML = original;
            }
        });
    }
})();

(function wireSwitches() {
    const ids = ['switchTemperature', 'switchIsDay', 'switchWindSpeed'];

    ids.forEach((id) => {
        const el = document.getElementById(id);
        if (!el) return;

        el.addEventListener('change', async () => {
            const payload = { id, value: el.checked };

            try {
                await fetch('/check', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(payload)
                });
            } catch (e) {
            }
        });
    });
})();

(function manageSubscribeButton() {
    const ids = ['switchTemperature', 'switchIsDay', 'switchWindSpeed'];
    const subscribeBtn = document.getElementById('subscribe');

    function anySwitchChecked() {
        return ids.some(id => {
            const el = document.getElementById(id);
            return el && el.checked;
        });
    }

    function updateSubscribeState() {
        if (!subscribeBtn) return;
        subscribeBtn.disabled = !anySwitchChecked();
    }

    updateSubscribeState();

    ids.forEach(id => {
        const el = document.getElementById(id);
        if (!el) return;
        el.addEventListener('change', () => updateSubscribeState());
    });
})();
