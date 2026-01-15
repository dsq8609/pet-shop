<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="include/header.jsp" %>

<div class="page-hero">
    <div class="page-title">${item.name}</div>
    <div class="page-desc">${item.description}</div>
    <div class="page-actions">
        <a class="btn secondary" href="${pageContext.request.contextPath}/product?id=${item.productId}">返回商品</a>
    </div>
</div>

<div class="card">
    <div class="kv-row">
        <div class="kv">编号：<span class="badge">${item.itemId}</span></div>
        <div class="kv">价格：<strong>${item.listPrice}</strong></div>
        <div class="kv">库存：${item.quantity}</div>
    </div>

    <c:if test="${not empty sessionScope.user}">
        <form class="buy-row" action="${pageContext.request.contextPath}/cart" method="post">
            <input type="hidden" name="action" value="add" />
            <input type="hidden" name="itemId" value="${item.itemId}" />
            <input class="input qty" name="qty" value="1" />
            <button class="btn" type="submit">加入购物车</button>
        </form>
    </c:if>
    <c:if test="${empty sessionScope.user}">
        <div class="muted">请先 <a href="${pageContext.request.contextPath}/auth?tab=login">登录</a> 后再加入购物车。</div>
    </c:if>
</div>

<%@ include file="include/footer.jsp" %>
