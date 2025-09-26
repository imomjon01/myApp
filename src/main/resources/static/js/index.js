async function loadCategories() {
    try {
        const response = await fetch("/api/v1/menu");
        const categories = await response.json();

        const container = document.getElementById("categories");
        container.innerHTML = "";

        categories.forEach(cat => {
            const card = document.createElement("div");
            card.className = "category-card";

            card.onclick = () => {
                window.location.href = `userProduct.html?id=${cat.id}`;
            };

            const img = document.createElement("img");
            img.src = `/api/v1/attachment/${cat.imageId}`;
            img.alt = cat.name;

            const title = document.createElement("h3");
            title.textContent = cat.name;

            card.appendChild(img);
            card.appendChild(title);
            container.appendChild(card);
        });
    } catch (e) {
        console.error("Kategoriya yuklanmadi:", e);
    }
}

loadCategories();
