const CATEGORY_URL = '/api/v1/admin/category';
const form = document.getElementById('categoryForm');
const formStatus = document.getElementById('formStatus');
const pageTitle = document.getElementById('pageTitle');
const submitBtn = document.getElementById('submitBtn');

// Token olish
function getToken() {
    return localStorage.getItem('token');
}

// Orqaga qaytish
function goBack() {
    window.location.href = 'menu.html';
}

// Yopish tugmasi
function goToMenu() {
    window.location.href = 'menu.html';
}

// Auth tekshirish
function checkAuth() {
    const token = getToken();
    if (!token) {
        window.location.href = 'login.html';
        return false;
    }
    return true;
}

// URL parametrlarini o'qish
function getUrlParams() {
    const params = new URLSearchParams(window.location.search);
    return {
        categoryId: params.get('categoryId')
    };
}

// Tahrirlash rejimi
function checkEditMode() {
    const params = getUrlParams();
    if (params.categoryId) {
        window.location.href = 'menu.html';
    }
}

form.addEventListener('submit', async (e) => {
    e.preventDefault();
    if (!checkAuth()) return;

    const categoryName = document.getElementById('catName').value.trim();
    const categoryImage = document.getElementById('catImage').files[0];

    if (!categoryName) {
        formStatus.innerHTML = '<div style="color:red;">Iltimos, kategoriya nomini kiriting.</div>';
        return;
    }

    if (!categoryImage) {
        formStatus.innerHTML = '<div style="color:red;">Iltimos, rasm yuklang.</div>';
        return;
    }

    formStatus.innerHTML = '<div style="color:blue;">Yuborilmoqda...</div>';

    const formData = new FormData();
    formData.append('name', categoryName);
    formData.append('image', categoryImage);

    try {
        const token = getToken();
        const resp = await fetch(CATEGORY_URL, {
            method: 'POST',
            headers: {
                'Authorization': `${token}`
            },
            body: formData
        });

        if (resp.status === 403) {
            formStatus.innerHTML = '<div style="color:red;">Ruxsat yo\'q. Qaytadan kiring.</div>';
            setTimeout(() => window.location.href = 'login.html', 1500);
            return;
        }

        if (!resp.ok) {
            const errorText = await resp.text();
            formStatus.innerHTML = '<div style="color:red;">Xatolik: ' + resp.status + ' - ' + errorText + '</div>';
            return;
        }

        await resp.json();
        formStatus.innerHTML = '<div style="color:green;">Kategoriya muvaffaqiyatli qo\'shildi!</div>';
        form.reset();

        setTimeout(() => {
            window.location.href = 'menu.html';
        }, 2000);

    } catch (err) {
        formStatus.innerHTML = '<div style="color:red;">Xatolik: ' + err.message + '</div>';
    }
});

// Sahifa yuklanganda
window.addEventListener('DOMContentLoaded', () => {
    if (!checkAuth()) return;
    checkEditMode();
});
