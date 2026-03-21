let cart = [];
let total = 0;

function addToCart(name, price) {
    cart.push({ name, price });
    total += price;

    updateCart();

    alert(name + " added to cart!");
}

function updateCart() {
    let cartList = document.getElementById("cart-items");
    let totalDisplay = document.getElementById("total");

    cartList.innerHTML = "";

    cart.forEach(item => {
        let li = document.createElement("li");
        li.textContent = item.name + " - ₱" + item.price;
        cartList.appendChild(li);
    });

    totalDisplay.textContent = total;
}

function clearCart() {
    cart = [];
    total = 0;
    updateCart();
}