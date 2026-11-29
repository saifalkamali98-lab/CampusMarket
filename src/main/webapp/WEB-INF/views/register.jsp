<%@ include file="header.jsp" %>
<div class="row justify-content-center">
    <div class="col-md-5">
        <h3>Register</h3>
        <c:if test="${error != null}"><div class="alert alert-danger">${error}</div></c:if>
        <form method="post" action="register">
            <input class="form-control mb-2" name="fullName" placeholder="Full name" required>
            <input class="form-control mb-2" name="username" placeholder="Username" required>
            <input class="form-control mb-2" name="email" type="email" placeholder="Email" required>
            <input class="form-control mb-2" name="password" type="password" placeholder="Password (min 6)" minlength="6" required>
            <button class="btn btn-primary w-100">Create account</button>
        </form>
    </div>
</div>
<%@ include file="footer.jsp" %>
