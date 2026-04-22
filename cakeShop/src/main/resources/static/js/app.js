const API_BASE = '/api';
let currentUser = JSON.parse(localStorage.getItem('user')) || null;
let isRegisterMode = false;

window.onload = () => {
    checkAuth();
    loadProducts();
    if (currentUser) {
        loadCart();
    }
}

function showToast(msg) {
    const t = document.getElementById('toast');
    t.innerText = msg;
    t.style.display = 'block';
    setTimeout(() => { t.style.display = 'none' }, 3000);
}

function checkAuth() {
    if (currentUser) {
        document.getElementById('loginNav').style.display = 'none';
        document.getElementById('profileNav').style.display = 'inline-block';
        document.getElementById('userNav').style.display = 'inline-block';
        document.getElementById('logoutNav').style.display = 'inline-block';
        document.getElementById('userNav').innerText = `${currentUser.username}的订单`;
    } else {
        document.getElementById('loginNav').style.display = 'inline-block';
        document.getElementById('profileNav').style.display = 'none';
        document.getElementById('userNav').style.display = 'none';
        document.getElementById('logoutNav').style.display = 'none';
        document.getElementById('cartCount').innerText = '(0)';
    }
}

function logout() {
    localStorage.removeItem('user');
    currentUser = null;
    checkAuth();
    showPage('home');
    showToast('已退出登录');
}

function showPage(pageId) {
    document.querySelectorAll('.page').forEach(p => p.classList.remove('active'));
    document.getElementById(pageId + 'Page').classList.add('active');
    
    if (pageId === 'cart' && currentUser) loadCart();
    if (pageId === 'orders' && currentUser) loadOrders();
    if (pageId === 'profile' && currentUser) loadProfile();
}

async function loadProducts(keyword = '', pageNum = 1) {
    const res = await fetch(`${API_BASE}/products?pageNum=${pageNum}&pageSize=8${keyword ? '&keyword=' + keyword : ''}`);
    const data = await res.json();
    const list = document.getElementById('productList');
    list.innerHTML = '';
    
    if (data.code === 200) {
        let pageResult = data.data;
        pageResult.list.forEach(p => {
            list.innerHTML += `
                <div class="product-card" onclick="showProductDetail(${p.id})" style="cursor:pointer">
                    <img src="${p.imageUrl}" alt="${p.name}">
                    <div class="product-info">
                        <h3>${p.name}</h3>
                        <p>${p.description && p.description.length > 20 ? p.description.substring(0, 20) + '...' : p.description}</p>
                        <div class="price">¥${p.price}</div>
                        <button class="add-btn" onclick="event.stopPropagation(); addToCart(${p.id})">加入购物车</button>
                    </div>
                </div>
            `;
        });
        renderPagination(pageResult.pageNum, pageResult.pages, keyword);
    }
}

function renderPagination(current, total, keyword) {
    const bar = document.getElementById('paginationBar');
    if (!bar) return;
    bar.innerHTML = '';
    if(total <= 1) return;

    let html = `<button ${current === 1 ? 'disabled' : ''} onclick="loadProducts('${keyword}', ${current - 1})">上一页</button>`;
    for (let i = 1; i <= total; i++) {
        html += `<button class="${i === current ? 'active' : ''}" onclick="loadProducts('${keyword}', ${i})">${i}</button>`;
    }
    html += `<button ${current === total ? 'disabled' : ''} onclick="loadProducts('${keyword}', ${current + 1})">下一页</button>`;
    bar.innerHTML = html;
}

async function showProductDetail(id) {
    const res = await fetch(`${API_BASE}/products/${id}`);
    const data = await res.json();
    if(data.code === 200) {
        const p = data.data;
        const container = document.getElementById('productDetail');
        container.innerHTML = `
            <div class="detail-image">
                <img src="${p.imageUrl}" alt="${p.name}">
            </div>
            <div class="detail-info">
                <h2>${p.name}</h2>
                <div class="price">¥${p.price}</div>
                <div class="stock" style="color: #666; font-size: 14px; margin-bottom: 20px;">库存：${p.stock} 件</div>
                <p style="font-size: 16px; line-height: 1.6; margin-bottom: 30px;">${p.description}</p>
                <button class="primary-btn" onclick="addToCart(${p.id})">加入购物车</button>
            </div>
        `;
        showPage('detail');
    }
}

function searchProducts() {
    const kw = document.getElementById('searchInput').value;
    loadProducts(kw);
}

// Auth
function toggleAuth() {
    isRegisterMode = !isRegisterMode;
    document.getElementById('authTitle').innerText = isRegisterMode ? '注册' : '登录';
    document.getElementById('registerFields').style.display = isRegisterMode ? 'block' : 'none';
    document.querySelector('.toggle-auth').innerText = isRegisterMode ? "已有账号？点击登录" : "没有账号？点击注册";
}

async function handleAuth() {
    const un = document.getElementById('username').value;
    const pw = document.getElementById('password').value;
    
    if (!un || !pw) return showToast('请填写完整信息');

    if (isRegisterMode) {
        const ph = document.getElementById('phone').value;
        const add = document.getElementById('address').value;
        const res = await fetch(`${API_BASE}/users/register`, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({username: un, password: pw, phone: ph, address: add})
        });
        const data = await res.json();
        showToast(data.msg);
        if(data.code === 200) toggleAuth();
    } else {
        const res = await fetch(`${API_BASE}/users/login`, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({username: un, password: pw})
        });
        const data = await res.json();
        if (data.code === 200) {
            currentUser = data.data;
            localStorage.setItem('user', JSON.stringify(currentUser));
            showToast('欢迎回来！');
            checkAuth();
            showPage('home');
        } else {
            showToast(data.msg);
        }
    }
}

// Cart
async function addToCart(pid) {
    if (!currentUser) return showPage('login');
    
    const res = await fetch(`${API_BASE}/cart`, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({userId: currentUser.id, productId: pid, quantity: 1})
    });
    const data = await res.json();
    showToast(data.msg);
    loadCart();
}

async function loadCart() {
    if (!currentUser) return;
    const res = await fetch(`${API_BASE}/cart/${currentUser.id}`);
    const data = await res.json();
    const list = document.getElementById('cartList');
    list.innerHTML = '';
    let total = 0;
    
    if (data.code === 200) {
        document.getElementById('cartCount').innerText = `(${data.data.length})`;
        data.data.forEach(c => {
            if(c.product) {
                total += c.product.price * c.quantity;
                list.innerHTML += `
                    <div class="cart-item">
                        <div>
                            <h4>${c.product.name}</h4>
                            <p>¥${c.product.price} x ${c.quantity}</p>
                        </div>
                        <div style="display:flex; align-items:center; gap:10px;">
                            <button class="qty-btn" onclick="updateCart(${c.id}, ${c.quantity-1})">-</button>
                            <span class="qty-display">${c.quantity}</span>
                            <button class="qty-btn" onclick="updateCart(${c.id}, ${c.quantity+1})">+</button>
                            <button onclick="removeCart(${c.id})" style="margin-left:15px;color:red;border:none;background:transparent;cursor:pointer;">删除</button>
                        </div>
                    </div>
                `;
            }
        });
        document.getElementById('cartTotal').innerText = total.toFixed(2);
    }
}

async function updateCart(cid, q) {
    if(q < 1) return removeCart(cid);
    await fetch(`${API_BASE}/cart/${cid}?quantity=${q}`, {method: 'PUT'});
    loadCart();
}

async function removeCart(cid) {
    await fetch(`${API_BASE}/cart/${cid}`, {method: 'DELETE'});
    loadCart();
}

async function checkout() {
    if (!currentUser) return;
    const res = await fetch(`${API_BASE}/orders/${currentUser.id}`, {method: 'POST'});
    const data = await res.json();
    if (data.code === 200) {
        showToast('下单成功！');
        showPage('orders');
    } else {
        showToast(data.msg);
    }
}

// Orders
async function loadOrders() {
    if (!currentUser) return;
    const res = await fetch(`${API_BASE}/orders/${currentUser.id}`);
    const data = await res.json();
    const list = document.getElementById('orderList');
    list.innerHTML = '';
    
    if (data.code === 200) {
        data.data.forEach(o => {
            let statusStr = o.status === 0 ? '未支付' : '已支付';
            list.innerHTML += `
                <div class="order-card" style="flex-direction:column; align-items:flex-start;">
                    <div style="display:flex; justify-content:space-between; width:100%; border-bottom:1px solid #eee; padding-bottom:10px; margin-bottom:10px;">
                        <span>订单号: ${o.orderNo}</span>
                        <span>总计: ¥${o.totalAmount} | 状态: ${statusStr}</span>
                    </div>
                    <div style="width:100%">
                        ${o.orderItems.map(item => `
                            <p>${item.product ? item.product.name : '未知商品'} - ¥${item.price} x ${item.quantity}</p>
                        `).join('')}
                    </div>
                    ${o.status === 0 ? `<button class="primary-btn" style="margin-top:10px;width:100px" onclick="payOrder(${o.id})">立即支付</button>` : ''}
                </div>
            `;
        });
    }
}

async function payOrder(oid) {
    try {
        const res = await fetch(`${API_BASE}/orders/${oid}/pay`, {method: 'PUT'});
        const data = await res.json();
        if(data.code === 200) {
            showToast('支付成功');
            loadOrders();
        } else {
            showToast(data.msg || '余额不足或支付失败');
        }
    } catch(e) {
        showToast('支付时抛出异常：余额不足');
    }
}

// Profile & Recharge
async function loadProfile() {
    if(!currentUser) return;
    const res = await fetch(`${API_BASE}/users/${currentUser.id}`);
    const data = await res.json();
    if(data.code === 200) {
        let u = data.data;
        document.getElementById('profileBalance').innerText = u.balance.toFixed(2);
        document.getElementById('profUsername').value = u.username;
        document.getElementById('profPhone').value = u.phone || '';
        document.getElementById('profAddress').value = u.address || '';
        document.getElementById('profPassword').value = '';
    }
}

async function updateProfile() {
    let pw = document.getElementById('profPassword').value;
    let ph = document.getElementById('profPhone').value;
    let addr = document.getElementById('profAddress').value;
    const res = await fetch(`${API_BASE}/users/update`, {
        method: 'PUT',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({id: currentUser.id, password: pw, phone: ph, address: addr})
    });
    const data = await res.json();
    showToast(data.msg);
    if(data.code===200) loadProfile();
}

async function promptRecharge() {
    let raw = prompt("请输入充值金额:", "100.00");
    if(!raw) return;
    let amt = parseFloat(raw);
    if(isNaN(amt) || amt <= 0) return showToast('请输入有效的充值金额');
    
    const res = await fetch(`${API_BASE}/users/recharge`, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({id: currentUser.id, amount: amt})
    });
    const data = await res.json();
    showToast(data.msg);
    if(data.code === 200) loadProfile();
}

