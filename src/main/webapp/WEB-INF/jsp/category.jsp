<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="include/header.jsp" %>

<div class="page-hero">
    <div class="page-title">分类：${categoryId}</div>
    <div class="page-desc">甄选优质商品，匹配您家宠物的口味</div>
    <div class="page-actions">
        <a class="btn secondary" href="${pageContext.request.contextPath}/index">返回首页</a>
        <a class="btn" href="${pageContext.request.contextPath}/cart">去结算</a>
    </div>
</div>

<c:if test="${empty products}">
    <div class="card">
        <div class="muted">该分类暂无商品。</div>
    </div>
</c:if>

<div class="grid">
    <c:forEach items="${products}" var="p">
        <a class="tile" href="${pageContext.request.contextPath}/product?id=${p.productId}">
            <div class="tile-title">${p.name}</div>
            <div class="tile-meta">编号：${p.productId}</div>
            <div class="tile-desc">${p.description}</div>
            <div class="tile-kv">
                <span class="kv">爆款</span>
                <span class="kv">包邮</span>
            </div>
        </a>
    </c:forEach>
</div>

<%@ include file="include/footer.jsp" %>
