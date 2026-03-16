<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>MastroCasa - Area personale</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css">
<link rel="stylesheet" href="<%=request.getContextPath()%>/risorse/css/Layout.css?v=<%=System.currentTimeMillis()%>">
<link rel="stylesheet" href="<%= request.getContextPath()%>/risorse/css/AreaPersonale.css">
</head>

<body>
<div class="dashboard">
	
	<!-- SIDEBAR -->
	<aside class="sidebar">
		<h2 class="sidebar-title">Account</h2>
		
		<ul class="menu">
			<li><a href="<%=request.getContextPath()%>/area-personale/task">I miei task</a></li>
			<li><a href="<%=request.getContextPath()%>/area-personale/preferiti">Preferiti</a></li>
			<li><a href="<%=request.getContextPath()%>/area-personale/recensioni">Le mie recensioni</a></li>
			<li><a href="<%=request.getContextPath()%>/area-personale/messaggi">Messaggi</a></li>
			<li><a href="<%=request.getContextPath()%>/area-personale/report">Report</a></li>
			<li><a href="<%=request.getContextPath()%>/area-personale/impostazioni">Impostazioni</a></li>
		</ul>
	</aside>	
	
	<main class="content">
		<jsp:include page="<%=(String)request.getAttribute("contentPage")%>"/>
	</main>
</div>
	
</body>
</html>