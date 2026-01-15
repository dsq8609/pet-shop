(function() {
    const usernameTimers = new WeakMap();

    function showHint(hintId, message, status) {
        if (!hintId) {
            return;
        }
        const hint = document.getElementById(hintId);
        if (!hint) {
            return;
        }
        hint.textContent = message;
        hint.classList.remove('hint-error', 'hint-success');
        if (status === 'error') {
            hint.classList.add('hint-error');
        } else if (status === 'success') {
            hint.classList.add('hint-success');
        }
    }

    async function requestUsernameCheck(username, hintId, exclude) {
        if (!username) {
            showHint(hintId, '', '');
            return;
        }
        try {
            const payload = new URLSearchParams({username});
            if (exclude) {
                payload.append('exclude', exclude);
            }
            const resp = await fetch(`${window.appContextPath || ''}/api/account/username-exists?${payload}`);
            const data = await resp.json();
            if (data.exists) {
                showHint(hintId, '用户名已存在', 'error');
            } else {
                showHint(hintId, '用户名可用', 'success');
            }
        } catch (error) {
            showHint(hintId, '校验失败，请稍后重试', 'error');
        }
    }

    window.scheduleUsernameCheck = function(input, hintId, exclude) {
        if (!input) {
            return;
        }
        const trimmed = input.value.trim();
        const timer = usernameTimers.get(input);
        if (timer) {
            clearTimeout(timer);
        }
        usernameTimers.set(input, setTimeout(() => {
            requestUsernameCheck(trimmed, hintId, exclude);
        }, 400));
    };

    function initSearchAutocomplete() {
        const form = document.querySelector('.nav-search');
        if (!form) {
            return;
        }
        const input = form.querySelector('input[name="q"]');
        if (!input) {
            return;
        }
        const suggestions = document.createElement('div');
        suggestions.className = 'autocomplete-suggestions';
        form.appendChild(suggestions);
        let timer = null;

        function hideSuggestions() {
            suggestions.innerHTML = '';
            suggestions.style.display = 'none';
        }

        function renderSuggestions(items) {
            if (!items || !items.length) {
                hideSuggestions();
                return;
            }
            suggestions.innerHTML = '';
            items.forEach(item => {
                const line = document.createElement('div');
                line.className = 'autocomplete-suggestion';
                line.textContent = item;
                line.addEventListener('mousedown', () => {
                    input.value = item;
                    form.requestSubmit();
                });
                suggestions.appendChild(line);
            });
            suggestions.style.display = 'block';
        }

        input.addEventListener('input', () => {
            clearTimeout(timer);
            const query = input.value.trim();
            if (!query) {
                hideSuggestions();
                return;
            }
            timer = setTimeout(async () => {
                try {
                    const resp = await fetch(`${window.appContextPath || ''}/api/products/autocomplete?q=${encodeURIComponent(query)}`);
                    if (!resp.ok) {
                        renderSuggestions([]);
                        return;
                    }
                    const data = await resp.json();
                    renderSuggestions(data);
                } catch (error) {
                    renderSuggestions([]);
                }
            }, 250);
        });

        document.addEventListener('click', (event) => {
            if (!form.contains(event.target)) {
                hideSuggestions();
            }
        });
    }

    document.addEventListener('DOMContentLoaded', initSearchAutocomplete);
})();
