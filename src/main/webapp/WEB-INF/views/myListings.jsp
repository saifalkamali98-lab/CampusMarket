<%@ include file="header.jsp" %>
<h3>My Listings</h3>

<!-- Add / edit form (FR-04) -->
<div class="card mb-4">
    <div class="card-body">
        <h5>${editProduct == null ? 'Add a new listing' : 'Edit listing'}</h5>
        <form method="post" action="myListings" class="row g-2">
            <input type="hidden" name="action" value="${editProduct == null ? 'add' : 'update'}">
            <input type="hidden" name="id" value="${editProduct.id}">
            <div class="col-md-6"><input class="form-control" name="title" placeholder="Title" required
                                         value="<c:out value='${editProduct.title}'/>"></div>
            <div class="col-md-3"><input class="form-control" name="price" type="number" step="0.01" min="1"
                                         placeholder="Price (AED)" required value="${editProduct.price}"></div>
            <div class="col-md-3">
                <select class="form-select" name="itemCondition">
                    <c:forEach var="cond" items="NEW,LIKE_NEW,GOOD,FAIR">
                        <option ${editProduct.itemCondition == cond ? 'selected' : ''}>${cond}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="col-md-4">
                <select class="form-select" name="categoryId">
                    <c:forEach var="cat" items="${categories}">
                        <option value="${cat.key}" ${editProduct.categoryId == cat.key ? 'selected' : ''}>${cat.value}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="col-md-8"><input class="form-control" name="description" placeholder="Description" required
                                         value="<c:out value='${editProduct.description}'/>"></div>
            <div class="col-12"><button class="btn btn-primary">Save</button></div>
        </form>
    </div>
</div>

<table class="table table-bordered bg-white">
    <tr><th>Title</th><th>Price</th><th>Status</th><th>Actions</th></tr>
    <c:forEach var="p" items="${listings}">
        <tr>
            <td><c:out value="${p.title}"/></td>
            <td>${p.price}</td>
            <td>${p.status}</td>
            <td>
                <a class="btn btn-sm btn-secondary" href="myListings?edit=${p.id}">Edit</a>
                <form method="post" action="myListings" class="d-inline">
                    <input type="hidden" name="id" value="${p.id}">
                    <input type="hidden" name="action" value="delete">
                    <button class="btn btn-sm btn-danger" onclick="return confirm('Delete this listing?')">Delete</button>
                </form>
                <c:if test="${p.status == 'AVAILABLE' or p.status == 'SOLD'}">
                    <form method="post" action="myListings" class="d-inline">
                        <input type="hidden" name="id" value="${p.id}">
                        <input type="hidden" name="action" value="status">
                        <input type="hidden" name="status" value="${p.status == 'AVAILABLE' ? 'SOLD' : 'AVAILABLE'}">
                        <button class="btn btn-sm btn-warning">Mark ${p.status == 'AVAILABLE' ? 'SOLD' : 'AVAILABLE'}</button>
                    </form>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>
<p class="small text-muted">New listings are PENDING until the admin approves them.</p>
<%@ include file="footer.jsp" %>
