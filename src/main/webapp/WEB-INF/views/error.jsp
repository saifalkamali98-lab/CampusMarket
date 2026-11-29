<%@ page isErrorPage="true" %>
<%@ include file="header.jsp" %>
<div class="text-center py-5">
    <h2 class="text-danger">Something went wrong</h2>
    <p>${requestScope['jakarta.servlet.error.status_code'] == 403 ? 'You are not allowed to open this page.' :
         requestScope['jakarta.servlet.error.status_code'] == 404 ? 'Page or item not found.' :
         'Please check your input and try again.'}</p>
    <c:if test="${requestScope['jakarta.servlet.error.status_code'] == 400}">
        <p class="text-muted"><c:out value="${requestScope['jakarta.servlet.error.message']}"/></p>
    </c:if>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/products">Back to listings</a>
</div>
<%@ include file="footer.jsp" %>
