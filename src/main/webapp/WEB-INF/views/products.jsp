<%@ include file="header.jsp" %>
<h3>Browse Listings</h3>
<form class="row g-2 mb-3" method="get" action="products">
    <div class="col-md-6"><input class="form-control" name="q" value="<c:out value='${param.q}'/>" placeholder="Search by title"></div>
    <div class="col-md-4">
        <select class="form-select" name="category">
            <option value="">All categories</option>
            <c:forEach var="cat" items="${categories}">
                <option value="${cat.key}" ${param.category == cat.key ? 'selected' : ''}>${cat.value}</option>
            </c:forEach>
        </select>
    </div>
    <div class="col-md-2"><button class="btn btn-primary w-100">Search</button></div>
</form>

<div class="row">
    <c:forEach var="p" items="${products}">
        <div class="col-md-4 mb-3">
            <div class="card h-100">
                <div class="card-body">
                    <h5><c:out value="${p.title}"/></h5>
                    <p class="text-muted mb-1">${p.categoryName} &middot; ${p.itemCondition}</p>
                    <p class="fw-bold">${p.price} AED</p>
                    <a class="btn btn-sm btn-outline-primary" href="products?id=${p.id}">View details</a>
                </div>
            </div>
        </div>
    </c:forEach>
    <c:if test="${empty products}"><p>No listings found.</p></c:if>
</div>
<%@ include file="footer.jsp" %>
