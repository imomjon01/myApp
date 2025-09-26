async function loadProducts() {
    const urlParams = new URLSearchParams(window.location.search);
    const categoryId = urlParams.get("id");

    try {
        const response = await fetch(`/api/v1/admin/product/${categoryId}`);
        const products = await response.json();

        const container = document.getElementById("products");
        container.innerHTML = "";

        products.forEach(prod => {
            const card = document.createElement("div");
            card.className = "product-card";

            const img = document.createElement("img");
            img.src = `/api/v1/attachment/${prod.imageId}`;
            img.alt = prod.name;

            const title = document.createElement("h3");
            title.textContent = prod.name;

            const price = document.createElement("p");
            price.textContent = prod.price + " so'm";

            card.appendChild(img);
            card.appendChild(title);
            card.appendChild(price);
            container.appendChild(card);
        });
    } catch (e) {
        console.error("Mahsulot yuklanmadi:", e);
    }
}

loadProducts();
