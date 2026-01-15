<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="include/header.jsp" %>

<div class="page-hero">
    <div class="page-title">订单 #${order.orderId}</div>
    <div class="page-desc">总金额：${order.totalAmount} ｜ 创建时间：${order.createdAt}</div>
    <div class="page-actions">
        <a class="btn secondary" href="${pageContext.request.contextPath}/orders">返回订单列表</a>
    </div>
</div>

<div class="card">
    <div class="kv-row">
        <div class="kv">收货地址：<span class="badge">${order.shipAddress1}</span></div>
        <div class="kv">${order.shipAddress2}</div>
    </div>
</div>

<div class="card">
    <h3 class="section-title">订单明细</h3>
    <table class="table">
        <tr>
            <th>序号</th>
            <th>商品</th>
            <th>单价</th>
            <th>数量</th>
            <th>小计</th>
        </tr>
        <c:forEach items="${order.lines}" var="l">
            <tr>
                <td>${l.lineNo}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/item?id=${l.itemId}">${l.item.name}</a>
                    <div class="badge">${l.itemId}</div>
                </td>
                <td>${l.unitPrice}</td>
                <td>${l.quantity}</td>
                <td>${l.unitPrice * l.quantity}</td>
            </tr>
        </c:forEach>
    </table>
</div>

<%@ include file="include/footer.jsp" %>
