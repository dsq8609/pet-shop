<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ include file="include/header.jsp" %>

<div class="page-hero">
    <div class="page-title">购物车</div>
    <div class="page-desc">精选促销商品汇总，确认数量即可去结算</div>
    <div class="page-actions">
        <a class="btn" href="${pageContext.request.contextPath}/checkout">立即结算</a>
        <a class="btn secondary" href="${pageContext.request.contextPath}/index">继续购物</a>
    </div>
</div>

<c:if test="${not empty error}">
    <div class="card">
        <div class="error">${error}</div>
    </div>
</c:if>

<c:if test="${empty cart}">
    <div class="card">
        <div class="muted">购物车暂无商品，快去挑选心仪的宠物用品吧！</div>
        <div class="actions-row">
            <a class="btn" href="${pageContext.request.contextPath}/index">去逛逛</a>
        </div>
    </div>
</c:if>

<c:if test="${not empty cart}">
    <div class="card">
        <table class="table">
            <tr>
                <th>商品</th>
                <th>单价</th>
                <th>数量</th>
                <th>小计</th>
                <th></th>
            </tr>
            <c:set var="total" value="0" />
            <c:forEach items="${cart}" var="ci">
                <c:set var="subtotal" value="${ci.unitPrice * ci.quantity}" />
                <c:set var="total" value="${total + subtotal}" />
                <tr>
                    <td>
                        <a href="${pageContext.request.contextPath}/item?id=${ci.itemId}">${ci.item.name}</a>
                        <div class="badge">SKU:${ci.itemId}</div>
                    </td>
                    <td>¥${ci.unitPrice}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/cart" method="post" style="margin:0">
                            <input type="hidden" name="action" value="update" />
                            <input type="hidden" name="itemId" value="${ci.itemId}" />
                            <input class="input" name="qty" value="${ci.quantity}" style="width:90px" />
                            <button class="btn" type="submit">更新</button>
                        </form>
                    </td>
                    <td>¥${subtotal}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/cart" method="post" style="margin:0">
                            <input type="hidden" name="action" value="remove" />
                            <input type="hidden" name="itemId" value="${ci.itemId}" />
                            <button class="btn secondary" type="submit">删除</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>

        <div class="actions-row">
            <div><strong>合计：¥${total}</strong></div>
            <span class="spacer"></span>
            <a class="btn" href="${pageContext.request.contextPath}/checkout">去结算</a>
            <form action="${pageContext.request.contextPath}/cart" method="post">
                <input type="hidden" name="action" value="clear" />
                <button class="btn secondary" type="submit">清空购物车</button>
            </form>
        </div>
    </div>
</c:if>

<%@ include file="include/footer.jsp" %>
