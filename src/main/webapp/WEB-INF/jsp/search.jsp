<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="include/header.jsp" %>

<div class="page-hero">
    <div class="page-title">搜索结果</div>
    <div class="page-desc">关键词：<span class="badge"><c:out value="${param.q}" /></span></div>
    <div class="page-actions">
        <a class="btn secondary" href="${pageContext.request.contextPath}/index">返回首页</a>
    </div>
</div>

<h3 class="section-title">相关商品</h3>
<c:if test="${empty products}">
    <div class="card">
        <div class="muted">未搜索到相关商品。</div>
    </div>
</c:if>
<div class="grid">
    <c:forEach items="${products}" var="p">
        <a class="tile" href="${pageContext.request.contextPath}/product?id=${p.productId}">
            <div class="tile-title">${p.name}</div>
            <div class="tile-meta">编号：${p.productId}</div>
            <div class="tile-desc">${p.description}</div>
            <div class="tile-kv">
                <span class="kv">热销</span>
                <span class="kv">包邮</span>
            </div>
        </a>
    </c:forEach>
</div>

<h3 class="section-title">具体商品</h3>
<c:if test="${empty items}">
    <div class="card">
        <div class="muted">未搜索到相关具体商品。</div>
    </div>
</c:if>
<div class="grid">
    <c:forEach items="${items}" var="i">
        <a class="tile" href="${pageContext.request.contextPath}/item?id=${i.itemId}">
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
