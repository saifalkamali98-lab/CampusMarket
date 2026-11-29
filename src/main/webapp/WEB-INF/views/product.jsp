<%@ include file="header.jsp" %>
<div class="card">
    <div class="card-body">
        <h3><c:out value="${product.title}"/></h3>
        <p><c:out value="${product.description}"/></p>
        <table class="table w-auto">
            <tr><th>Category</th><td>${product.categoryName}</td></tr>
            <tr><th>Condition</th><td>${product.itemCondition}</td></tr>
            <tr><th>Price</th><td>${product.price} AED</td></tr>
            <tr><th>Availability</th><td>${product.status}</td></tr>
            <tr><th>Seller</th><td>${product.sellerName}</td></tr>
        </table>

        <c:choose>
            <c:when test="${sessionScope.user == null}">
                <a href="login" class="btn btn-primary">Login to request this item</a>
            </c:when>
            <c:when test="${sessionScope.user.id != product.sellerId and product.status == 'AVAILABLE'}">
                <form method="post" action="requests" class="row g-2">
                    <input type="hidden" name="action" value="send">
                    <input type="hidden" name="productId" value="${product.id}">
                    <div class="col-auto">
                        <input class="form-control" name="offeredPrice" type="number" step="0.01" min="1"
                               placeholder="Your offer (optional)">
                    </div>
                    <div class="col-auto"><button class="btn btn-success">Send request</button></div>
                </form>
                <p class="small text-muted mt-1">Leave the offer empty to buy at the listed price.</p>
            </c:when>
        </c:choose>
    </div>
</div>
<%@ include file="footer.jsp" %>
