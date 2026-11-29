<%@ include file="header.jsp" %>
<h3>Admin Dashboard</h3>

<h5 class="mt-4">Listings</h5>
<table class="table table-bordered bg-white">
    <tr><th>Title</th><th>Seller</th><th>Price</th><th>Status</th><th>Actions</th></tr>
    <c:forEach var="p" items="${products}">
        <tr>
            <td><c:out value="${p.title}"/></td>
            <td>${p.sellerName}</td>
            <td>${p.price}</td>
            <td>${p.status}</td>
            <td>
                <form method="post" action="admin" class="d-inline">
                    <input type="hidden" name="productId" value="${p.id}">
                    <c:if test="${p.status == 'PENDING'}">
                        <button class="btn btn-sm btn-success" name="action" value="approve">Approve</button>
                        <button class="btn btn-sm btn-warning" name="action" value="reject">Reject</button>
                    </c:if>
                    <button class="btn btn-sm btn-danger" name="action" value="remove"
                            onclick="return confirm('Remove this listing?')">Remove</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<h5 class="mt-4">Users</h5>
<table class="table table-bordered bg-white">
    <tr><th>ID</th><th>Name</th><th>Username</th><th>Email</th><th>Role</th></tr>
    <c:forEach var="u" items="${users}">
        <tr><td>${u.id}</td><td>${u.fullName}</td><td>${u.username}</td><td>${u.email}</td><td>${u.role}</td></tr>
    </c:forEach>
</table>
<%@ include file="footer.jsp" %>
