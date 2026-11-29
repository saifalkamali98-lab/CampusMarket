<%@ include file="header.jsp" %>
<div class="row justify-content-center">
    <div class="col-md-5">
        <h3>Login</h3>
        <c:if test="${error != null}"><div class="alert alert-danger">${error}</div></c:if>
        <c:if test="${message != null}"><div class="alert alert-success">${message}</div></c:if>
        <form method="post" action="login">
            <input class="form-control mb-2" name="username" placeholder="Username" required>
            <input class="form-control mb-2" name="password" type="password" placeholder="Password" required>
            <button class="btn btn-primary w-100">Login</button>
        </form>
        <p class="mt-3">No account? <a href="register">Register</a></p>
        <p class="small text-muted">Demo: admin / Admin@123 &nbsp;|&nbsp; saif / Student@123</p>
    </div>
</div>
<%@ include file="footer.jsp" %>
