<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="include/header.jsp" %>

<div class="hero-wrapper">
    <div class="hero-carousel" id="hero-carousel">
        <c:forEach items="${heroSlides}" var="slide" varStatus="status">
            <div class="hero-slide ${status.first ? 'active' : ''}"
                 style="background-image:url('${pageContext.request.contextPath}/static/images/${slide}')"></div>
        </c:forEach>
        <div class="hero-carousel-controls">
            <button type="button" id="carousel-prev">&lsaquo;</button>
            <button type="button" id="carousel-next">&rsaquo;</button>
        </div>
        <div class="hero-carousel-dots">
            <c:forEach items="${heroSlides}" var="slide" varStatus="status">
                <span class="${status.first ? 'active' : ''}" data-index="${status.index}"></span>
            </c:forEach>
        </div>
    </div>
</div>

<div class="page-content">
    <div class="market">
    <div class="category-nav">
        <h4>商品分类</h4>
        <ul>
            <c:forEach items="${categories}" var="c">
                <li>
                    <a class="category-pill" href="${pageContext.request.contextPath}/category?id=${c.categoryId}">
                        <span>${c.name}</span>
                        <span class="count">精选</span>
                    </a>
                </li>
            </c:forEach>
        </ul>
    </div>

    <div class="hero-lane">
        <div class="hero-card">
            <div>
                <div class="hero-title">每周主题宠物推荐</div>
                <div class="hero-desc">遵循 CRMEB 视觉，精选金毛、波斯猫等家庭宠物，极速配送+专业客服</div>
                <a class="hero-cta" href="${pageContext.request.contextPath}/product?category=FISH">查看本周精选</a>
            </div>
            <img class="hero-image" src="https://images.unsplash.com/photo-1507146426996-ef05306b995a?auto=format&fit=crop&w=520&q=80" alt="宠物精选" />
        </div>
        <div class="market-banners">
            <div class="market-banner">
                <span>专题活动</span>
                <strong>限时秒杀</strong>
                <span class="badge">今日刷新</span>
            </div>
            <div class="market-banner">
                <span>会员专享</span>
                <strong>6折起购宠物粮</strong>
                <span class="badge">积分兑券</span>
            </div>
            <div class="market-banner">
                <span>服务加成</span>
                <strong>送货上门+健康体检</strong>
                <span class="badge">0元体验</span>
            </div>
        </div>
    </div>
</div>

    <div class="grid">
        <c:forEach items="${categories}" var="c">
            <a class="tile" href="${pageContext.request.contextPath}/category?id=${c.categoryId}">
            <div class="tile-title">${c.name}</div>
            <div class="tile-meta">编号：${c.categoryId}</div>
            <div class="tile-desc">${c.description}</div>
            <div class="tile-kv">
                <span class="kv">热销中</span>
                <span class="kv">包邮</span>
                <span class="kv">新品</span>
            </div>
        </a>
    </c:forEach>
</div>

<script>
    (function() {
        const slides = document.querySelectorAll('.hero-slide');
        const dots = document.querySelectorAll('.hero-carousel-dots span');
        const prev = document.getElementById('carousel-prev');
        const next = document.getElementById('carousel-next');
        let idx = 0;
        function activate(i) {
            slides.forEach((s, j) => {
                s.classList.toggle('active', j === i);
            });
            dots.forEach((dot, j) => {
                dot.classList.toggle('active', j === i);
            });
        }
        function step(delta = 1) {
            idx = (idx + delta + slides.length) % slides.length;
            activate(idx);
        }
        prev && prev.addEventListener('click', () => step(-1));
        next && next.addEventListener('click', () => step(1));
        dots.forEach((dot, j) => {
            dot.addEventListener('click', () => {
                idx = j;
                activate(idx);
            });
        });
        setInterval(() => step(1), 5000);
    })();
</script>

<%@ include file="include/footer.jsp" %>
