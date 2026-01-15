<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ include file="include/header.jsp" %>

<div class="page-hero">
    <div class="page-title">${product.name}</div>
    <div class="page-desc">${product.description}</div>
    <div class="page-actions">
        <a class="btn" href="${pageContext.request.contextPath}/cart">去结算</a>
        <a class="btn secondary" href="${pageContext.request.contextPath}/category?id=${product.categoryId}">返回分类</a>
    </div>
</div>

<h3 class="section-title">精选在售商品</h3>
<c:if test="${empty items}">
    <div class="card">
        <div class="muted">暂无在售商品。</div>
    </div>
</c:if>

<div class="grid">
    <c:forEach items="${items}" var="i">
        <a class="tile" href="${pageContext.request.contextPath}/item?id=${i.itemId}">
            <c:choose>
                <c:when test="${fn:startsWith(i.imageUrl, 'http')}">
                    <img class="tile-image" src="${i.imageUrl}" alt="${i.name}" />
                </c:when>
                <c:otherwise>
                    <img class="tile-image" src="${pageContext.request.contextPath}/${i.imageUrl}" alt="${i.name}" />
                </c:otherwise>
            </c:choose>
            <div class="tile-title">${i.name}</div>
            <div class="tile-meta">编号：${i.itemId}</div>
            <div class="tile-kv">
                <span class="kv">价格：<strong>${i.listPrice}</strong></span>
                <span class="kv">库存：${i.quantity}</span>
            </div>
        </a>
    </c:forEach>
</div>

<%@ include file="include/footer.jsp" %>
