<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>宠物商店</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/app.css" />
    <script>
        window.appContextPath = '${pageContext.request.contextPath}';
    </script>
    <script src="${pageContext.request.contextPath}/static/app.js" defer></script>
</head>
<body>
<div class="top-bar">
    <div class="container">
        <div class="top-text">官方认证商城 · 7x12小时客服 · 全场免运费（满100元）</div>
        <div class="top-links">
            <a href="#">客服热线：400-800-9999</a>
            <a href="#">下载APP</a>
        </div>
    </div>
</div>

<div class="nav">
    <div class="container nav-inner">
        <a class="logo" href="${pageContext.request.contextPath}/index">PetStore</a>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/index">首页</a>
            <c:if test="${not empty sessionScope.user}">
                <a href="${pageContext.request.contextPath}/cart">购物车</a>
                <a href="${pageContext.request.contextPath}/orders">我的订单</a>
            </c:if>
        </div>
        <div class="nav-actions">
            <c:choose>
                <c:when test="${not empty sessionScope.user}">
                    <span class="badge">${sessionScope.user.username}</span>
                    <a href="${pageContext.request.contextPath}/account">个人信息</a>
                    <a href="${pageContext.request.contextPath}/logout">退出</a>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/auth?tab=login">登录</a>
                    <a href="${pageContext.request.contextPath}/auth?tab=register">注册</a>
                </c:otherwise>
            </c:choose>
            <c:if test="${not fn:contains(pageContext.request.requestURI, '/auth')}">
                <form class="nav-search" action="${pageContext.request.contextPath}/search" method="get">
                    <input class="input" name="q" placeholder="搜索商品/分类" value="${param.q}" />
                    <button class="btn" type="submit">搜索</button>
                </form>
            </c:if>
        </div>
    </div>
</div>
<div class="container">
