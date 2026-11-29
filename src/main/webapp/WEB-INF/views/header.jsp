<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Campus Market</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    <style>
        body { background: #f4f6fb; }
        .navbar { background: #0b3d91 !important; }
        h3 { color: #0b3d91; margin-bottom: 16px; }
        .card { border: none; box-shadow: 0 2px 8px rgba(0,0,0,.08); }
        .card:hover { box-shadow: 0 4px 14px rgba(0,0,0,.15); }
        table.table { box-shadow: 0 2px 8px rgba(0,0,0,.06); }
        table.table th { background: #e8eefb; }
    </style>
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-primary mb-4">
    <div class="container">
        <a class="navbar-brand" href="products">Campus Market</a>
        <div class="navbar-nav">
            <a class="nav-link" href="products">Browse</a>
            <c:if test="${sessionScope.user != null}">
                <a class="nav-link" href="myListings">My Listings</a>
                <a class="nav-link" href="requests">Requests</a>
                <c:if test="${sessionScope.user.role == 'ADMIN'}">
                    <a class="nav-link" href="admin">Admin</a>
                </c:if>
                <a class="nav-link" href="logout">Logout (${sessionScope.user.username})</a>
            </c:if>
            <c:if test="${sessionScope.user == null}">
                <a class="nav-link" href="login">Login</a>
                <a class="nav-link" href="register">Register</a>
            </c:if>
        </div>
    </div>
</nav>
<div class="container">
