<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="include/header.jsp" %>

<div class="page-hero">
    <div class="page-title">填写收货信息</div>
    <div class="page-desc">确认收货地址，支持最快24h发货</div>
    <div class="page-actions">
        <a class="btn" href="${pageContext.request.contextPath}/cart">返回购物车</a>
        <a class="btn secondary" href="${pageContext.request.contextPath}/orders">我的订单</a>
    </div>
</div>

<c:if test="${not empty error}">
    <div class="card">
        <div class="error">${error}</div>
    </div>
</c:if>

<c:if test="${empty cart}">
    <div class="card">
        <div class="muted">购物车暂无商品。</div>
        <div class="actions-row">
            <a class="btn" href="${pageContext.request.contextPath}/index">继续逛逛</a>
        </div>
    </div>
</c:if>

<c:if test="${not empty cart}">
    <div class="card">
        <form action="${pageContext.request.contextPath}/checkout" method="post">
            <div class="field">
                <label>收货地址 1</label>
                <input class="input" name="shipAddress1" value="${account.address1}" />
            </div>
            <div class="field">
                <label>收货地址 2</label>
                <input class="input" name="shipAddress2" value="${account.address2}" />
            </div>
            <div class="actions-row">
                <button class="btn" type="submit">提交订单</button>
                <a class="btn secondary" href="${pageContext.request.contextPath}/cart">返回购物车</a>
            </div>
        </form>
    </div>
</c:if>

<%@ include file="include/footer.jsp" %>
