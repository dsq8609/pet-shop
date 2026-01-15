<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="include/header.jsp" %>

<div class="page-hero">
    <div class="page-title">我的订单</div>
    <div class="page-desc">查看历史订单与订单详情</div>
    <div class="page-actions">
        <a class="btn secondary" href="${pageContext.request.contextPath}/index">继续购物</a>
    </div>
</div>

<c:if test="${empty orders}">
    <div class="card">
        <div class="muted">你还没有订单。</div>
        <div class="actions-row">
            <a class="btn" href="${pageContext.request.contextPath}/index">去逛逛</a>
        </div>
    </div>
</c:if>

<c:if test="${not empty orders}">
    <div class="card">
        <table class="table">
            <tr>
                <th>订单号</th>
                <th>总金额</th>
                <th>创建时间</th>
                <th></th>
            </tr>
            <c:forEach items="${orders}" var="o">
                <tr>
                    <td>${o.orderId}</td>
                    <td>${o.totalAmount}</td>
                    <td>${o.createdAt}</td>
                    <td><a class="btn secondary" href="${pageContext.request.contextPath}/order?id=${o.orderId}">查看</a></td>
                </tr>
            </c:forEach>
        </table>
    </div>
</c:if>

<%@ include file="include/footer.jsp" %>
