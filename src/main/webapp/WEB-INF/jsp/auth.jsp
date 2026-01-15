<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="include/header.jsp" %>

<div class="auth-wrap">
    <div class="auth-card">
        <div class="auth-brand">
            <div class="auth-title">宠物商店</div>
            <div class="auth-subtitle">欢迎回来，请登录或注册后继续</div>
        </div>

        <div class="auth-tabs">
            <a class="auth-tab ${tab == 'login' ? 'active' : ''}" href="${pageContext.request.contextPath}/auth?tab=login">登录</a>
            <a class="auth-tab ${tab == 'register' ? 'active' : ''}" href="${pageContext.request.contextPath}/auth?tab=register">注册</a>
        </div>

        <c:choose>
            <c:when test="${tab == 'register'}">
                <c:if test="${not empty errorRegister}">
                    <div class="error">${errorRegister}</div>
                </c:if>

                <form class="form" action="${pageContext.request.contextPath}/register" method="post">
                    <input type="hidden" name="from" value="auth" />
                    <div class="field">
                        <label>用户名</label>
                        <input class="input" name="username" />
                    </div>
                    <div class="field">
                        <label>密码</label>
                        <input class="input" type="password" name="password" />
                    </div>
                    <div class="field">
                        <label>邮箱</label>
                        <input class="input" name="email" />
                    </div>
                    <div class="field">
                        <label>电话</label>
                        <input class="input" name="phone" />
                    </div>
                    <div class="field">
                        <label>地址 1</label>
                        <input class="input" name="address1" />
                    </div>
                    <div class="field">
                        <label>地址 2</label>
                        <input class="input" name="address2" />
                    </div>
                    <div class="field">
                        <label>验证码</label>
                        <div class="captcha-row">
                            <input class="input captcha-input" name="captcha" />
                            <img class="captcha-img" src="${pageContext.request.contextPath}/captcha?key=register" title="点击刷新"
                                 onclick="this.src='${pageContext.request.contextPath}/captcha?key=register&d='+Math.random()" />
                        </div>
                    </div>
                    <button class="btn full" type="submit">注册并登录</button>
                </form>

                <div class="auth-hint">已有账号？<a href="${pageContext.request.contextPath}/auth?tab=login">去登录</a></div>
            </c:when>
            <c:otherwise>
                <c:if test="${not empty errorLogin}">
                    <div class="error">${errorLogin}</div>
                </c:if>

                <form class="form" action="${pageContext.request.contextPath}/login" method="post">
                    <input type="hidden" name="from" value="auth" />
                    <div class="field">
                        <label>用户名</label>
                        <input class="input" name="username" />
                    </div>
                    <div class="field">
                        <label>密码</label>
                        <input class="input" type="password" name="password" />
                    </div>
                    <div class="field">
                        <label>验证码</label>
                        <div class="captcha-row">
                            <input class="input captcha-input" name="captcha" />
                            <img class="captcha-img" src="${pageContext.request.contextPath}/captcha?key=login" title="点击刷新"
                                 onclick="this.src='${pageContext.request.contextPath}/captcha?key=login&d='+Math.random()" />
                        </div>
                    </div>
                    <button class="btn full" type="submit">登录</button>
                </form>

                <div class="auth-hint">没有账号？<a href="${pageContext.request.contextPath}/auth?tab=register">去注册</a></div>
                <div class="auth-hint">测试账号：用户名 <span class="badge">j2ee</span> 密码 <span class="badge">j2ee</span></div>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<%@ include file="include/footer.jsp" %>
