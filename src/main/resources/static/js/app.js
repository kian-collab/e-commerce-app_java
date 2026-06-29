/**
 * ShopEase — Frontend JavaScript
 * Handles API calls, search, and UI interactions.
 */

// =============================================
//   REST API HELPERS
// =============================================

const API = {
    baseUrl: '/api',

    async get(path) {
        const response = await fetch(`${this.baseUrl}${path}`);
        if (!response.ok) throw new Error(`HTTP ${response.status}`);
        return response.json();
    },

    async post(path, body) {
        const response = await fetch(`${this.baseUrl}${path}`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(body)
        });
        const data = await response.json();
        if (!response.ok) throw new Error(data.error || 'Request failed');
        return data;
    },

    async patch(path) {
        const response = await fetch(`${this.baseUrl}${path}`, { method: 'PATCH' });
        return response.json();
    }
};

// =============================================
//   PRODUCT SEARCH (Live API call)
// =============================================

let searchTimeout;

function liveSearch(query) {
    clearTimeout(searchTimeout);
    if (query.length < 2) return;

    searchTimeout = setTimeout(async () => {
        try {
            const products = await API.get(`/products?search=${encodeURIComponent(query)}`);
            console.log(`Search for "${query}" returned ${products.length} results`);
        } catch (e) {
            console.error('Search failed:', e);
        }
    }, 300);
}

// =============================================
//   NOTIFICATION TOAST
// =============================================

function showToast(message, type = 'info') {
    const existing = document.querySelector('.toast');
    if (existing) existing.remove();

    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    toast.textContent = message;
    toast.style.cssText = `
        position: fixed; bottom: 24px; right: 24px; z-index: 9999;
        padding: 12px 20px; border-radius: 8px; font-size: 0.875rem;
        font-weight: 500; animation: slideIn 0.2s ease;
        background: ${type === 'success' ? '#10B981' : type === 'error' ? '#EF4444' : '#3B82F6'};
        color: white; box-shadow: 0 4px 20px rgba(0,0,0,0.3);
    `;
    document.body.appendChild(toast);
    setTimeout(() => toast.remove(), 3500);
}

// =============================================
//   HEALTH CHECK
// =============================================

async function checkHealth() {
    try {
        const res = await fetch('/health');
        const data = await res.json();
        console.log('✅ App health:', data);
    } catch (e) {
        console.warn('Health check failed:', e);
    }
}

// =============================================
//   ON PAGE LOAD
// =============================================

document.addEventListener('DOMContentLoaded', () => {
    console.log('🛒 ShopEase loaded');
    checkHealth();

    // Attach live search if input exists
    const searchInput = document.querySelector('.search-input');
    if (searchInput) {
        searchInput.addEventListener('input', e => liveSearch(e.target.value));
    }
});
