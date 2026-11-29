<%@ include file="header.jsp" %>

<!-- FR-05 + FR-07: requests I sent as a buyer -->
<h3>Requests I Sent</h3>
<table class="table table-bordered bg-white">
    <tr><th>Item</th><th>Seller</th><th>Price</th><th>My offer</th><th>Status</th><th>Meeting</th></tr>
    <c:forEach var="r" items="${sent}">
        <tr>
            <td>${r.productTitle}</td>
            <td>${r.sellerName}</td>
            <td>${r.productPrice}</td>
            <td>${r.offeredPrice == null ? '-' : r.offeredPrice}</td>
            <td>${r.status}</td>
            <td>
                <c:if test="${r.meetingStatus != null}">
                    ${r.meetingLocation}, ${r.meetingTime} <b>(${r.meetingStatus})</b><br>
                </c:if>
                <c:if test="${r.status == 'ACCEPTED'}">
                    <form method="post" action="requests" class="d-flex gap-1 mt-1">
                        <input type="hidden" name="action" value="propose">
                        <input type="hidden" name="requestId" value="${r.id}">
                        <select class="form-select form-select-sm" name="location">
                            <option>Main Library</option>
                            <option>College of IT Lobby</option>
                            <option>Student Center</option>
                        </select>
                        <input class="form-control form-control-sm" type="datetime-local" name="time" required>
                        <button class="btn btn-sm btn-primary">Propose</button>
                    </form>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>

<!-- FR-06 + FR-07: requests I received as a seller -->
<h3>Requests I Received</h3>
<table class="table table-bordered bg-white">
    <tr><th>Item</th><th>Buyer</th><th>Offer</th><th>Status</th><th>Actions</th><th>Meeting</th></tr>
    <c:forEach var="r" items="${received}">
        <tr>
            <td>${r.productTitle}</td>
            <td>${r.buyerName}</td>
            <td>${r.offeredPrice == null ? r.productPrice : r.offeredPrice}</td>
            <td>${r.status}</td>
            <td>
                <c:if test="${r.status == 'PENDING'}">
                    <form method="post" action="requests" class="d-inline">
                        <input type="hidden" name="requestId" value="${r.id}">
                        <button class="btn btn-sm btn-success" name="action" value="accept">Accept</button>
                        <button class="btn btn-sm btn-danger" name="action" value="reject">Reject</button>
                    </form>
                </c:if>
            </td>
            <td>
                <c:if test="${r.meetingStatus != null}">
                    ${r.meetingLocation}, ${r.meetingTime} <b>(${r.meetingStatus})</b>
                    <c:if test="${r.meetingStatus == 'PROPOSED'}">
                        <form method="post" action="requests" class="mt-1">
                            <input type="hidden" name="requestId" value="${r.id}">
                            <button class="btn btn-sm btn-success" name="action" value="confirmMeeting">Confirm</button>
                            <button class="btn btn-sm btn-danger" name="action" value="rejectMeeting">Reject</button>
                        </form>
                    </c:if>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>
<%@ include file="footer.jsp" %>
