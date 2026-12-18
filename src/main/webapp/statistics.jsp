<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>鲸选好物 - 统计看板</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <script src="${pageContext.request.contextPath}/js/echarts.min.js"></script>
</head>
<body>
<% request.setAttribute("activeMenu", "statistics"); %>
<%@ include file="common/header.jsp" %>
<div class="layout">
    <%@ include file="common/sidebar.jsp" %>
    <div class="content">
        <h3>统计看板</h3>

        <div class="card">
            <h4>各状态订单数量</h4>
            <div id="statusChart" style="height:360px"></div>
        </div>

        <div class="card">
            <h4>商品销量 Top10</h4>
            <div id="salesChart" style="height:360px"></div>
        </div>
    </div>
</div>

<script>
    // 把后端查出来的数据拼成 JS 数组
    var statusData = [
            <c:forEach var="m" items="${statusList}" varStatus="s">{name: '${m.name}', value: ${m.cnt}}<c:if test="${!s.last}">,</c:if></c:forEach>
    ];
    var salesNames = [
        <c:forEach var="m" items="${salesList}" varStatus="s">'${m.name}'<c:if test="${!s.last}">,</c:if></c:forEach>
    ];
    var salesValues = [
        <c:forEach var="m" items="${salesList}" varStatus="s">${m.total}<c:if test="${!s.last}">,</c:if></c:forEach>
    ];

    // 图一：订单状态占比（环形饼图）
    var statusChart = echarts.init(document.getElementById('statusChart'));
    statusChart.setOption({
        tooltip: {trigger: 'item', formatter: '{b}：{c} 单（{d}%）'},
        legend: {bottom: 0, textStyle: {color: '#fff'}},
        series: [{
            type: 'pie',
            radius: ['45%', '70%'],
            label: {color: '#fff', formatter: '{b}\n{c} 单'},
            data: statusData
        }]
    });

    // 图二：商品销量 Top10（渐变柱状图）
    var salesChart = echarts.init(document.getElementById('salesChart'));
    salesChart.setOption({
        tooltip: {trigger: 'axis'},
        grid: {left: 50, right: 20, top: 30, bottom: 70},
        xAxis: {
            type: 'category',
            data: salesNames,
            axisLabel: {color: '#fff', rotate: 30, interval: 0},
            axisLine: {lineStyle: {color: 'rgba(255,255,255,.5)'}}
        },
        yAxis: {
            type: 'value',
            name: '销量',
            nameTextStyle: {color: '#fff'},
            axisLabel: {color: '#fff'},
            splitLine: {lineStyle: {color: 'rgba(255,255,255,.18)'}}
        },
        series: [{
            type: 'bar',
            data: salesValues,
            barMaxWidth: 36,
            itemStyle: {
                borderRadius: [8, 8, 0, 0],
                color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                    {offset: 0, color: '#7eb0ff'},
                    {offset: 1, color: '#2f6fed'}
                ])
            },
            label: {show: true, position: 'top', color: '#fff'}
        }]
    });

    // 窗口缩放时图表跟着变
    window.addEventListener('resize', function () {
        statusChart.resize();
        salesChart.resize();
    });
</script>
</body>
</html>
