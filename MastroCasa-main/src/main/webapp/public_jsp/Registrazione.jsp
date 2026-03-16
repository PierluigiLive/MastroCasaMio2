<%@page import="java.util.Map"%>
<%@page import="org.elis.mastrocasa.enums.RegisterFormatError"%>
<%@page import="org.elis.mastrocasa.enums.ErrorType"%>
<%@page import="org.elis.mastrocasa.model.Citta"%>
<%@page import="org.elis.mastrocasa.model.Professione"%>
<%@page import="java.util.List"%>
<%@page import="org.elis.mastrocasa.enums.Utenza"%>
<%@page import="org.elis.mastrocasa.enums.Genere"%>
<%@page import="java.time.LocalDate"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>Registrazione | Mastro Casa </title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/risorse/css/Registrazione.css?v=<%=System.currentTimeMillis()%>">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/risorse/css/Layout.css?v=<%=System.currentTimeMillis()%>">

</head>

<body>

	<% 
		Genere[] generi = (Genere[])request.getAttribute("listaGeneri");
		List<Professione> professioni = (List<Professione>)request.getAttribute("listaProfessioni");
		List<Citta> citta = (List<Citta>)request.getAttribute("listaCitta");
		Map<String, RegisterFormatError> errorList = (Map<String, RegisterFormatError>)request.getAttribute("formatErrors");
		ErrorType error= (ErrorType)request.getAttribute("error");
	%>

	<div class="bg-mastro">
	<div class="container register-container">
		<div class="register-card">

			<!-- LOGO -->
			<div class="logo-area">
				<img src="<%=request.getContextPath()%>/risorse/img/logo/logo_casa.png" class="logo-main">
				<h2>Unisciti a MastroCasa</h2>
				<p>Trova professionisti o offri i tuoi servizi</p>
			</div>

			<!-- PROGRESS BAR -->
			<div class="progress-wrapper">
				<div class="mastro-progress">
					<div class="mastro-progress-bar" id="progressBar"></div>
				</div>
			</div>

			<form id="registerForm" action="registrazione" method="post">
				<input type="hidden" name="utenza" id="userType" value="<%=Utenza.UTENTE.ordinal()%>">
				<input type="hidden" name="professione" id="professione">

				<!-- STEP 1 -->
				<div class="step" id="step1">
					<h5 class="mb-3">Crea il tuo account</h5>
					<input id="email" type="email" name="email" placeholder="Email" required class="form-control" maxlength="255">
					<p class="error-p" id="emailError"></p>
					<input id="pass" type="password" name="password" placeholder="Password" required class="form-control">
					<p class="error-p" id="passError"></p>
					<div class="step-buttons mt-5">
						<button type="button" class="btn btn-mastro next">Avanti →</button>
					</div>
				</div>

				<!-- STEP 2 -->
				<div class="step" id="step2" style="display: none">
					<h5 class="mb-3">Come ti vuoi registrare?</h5>
					<div class="user-type">
						<button type="button" class="btn btn-type" 
							onclick="setUserType(<%=Utenza.UTENTE.ordinal()%>, this)">Sono un Cliente</button>
						<button type="button" class="btn btn-type" 
							onclick="setUserType(<%=Utenza.PROFESSIONISTA.ordinal()%>, this)">Sono un Tasker</button>
					</div>
					<div class="step-buttons mt-4">
						<button type="button" class="btn btn-outline prev">← Indietro</button>
						<button type="button" class="btn btn-mastro next">Avanti →</button>
					</div>
				</div>

				<!-- STEP 3 -->
				<div class="step" id="step3" style="display: none">
					<h5 class="mb-3">Dati personali</h5>
					<div class="row">
						<div class="col-md-6">
							<input id="nome" type="text" name="nome" placeholder="Nome" required class="form-control" maxlength="64">
							<p class="error-p" id="nomeError"></p>
						</div>
						<div class="col-md-6">							
							<input id="cognome" type="text" name="cognome" placeholder="Cognome" required class="form-control" maxlength="64">
							<p class="error-p" id="cognomeError"></p>
						</div>
					</div>
					<div class="row">
						<div class="col-md-6">
							<input id="data" type="date" name="data_nascita" value="<%=LocalDate.now().minusYears(18L)%>" class="form-control">
							<p class="error-p" id="dataError"></p>
						</div>
						<div class="col-md-6">
							<select name="sesso" class="form-control">
								<%
								if( generi != null ){
									for (Genere g : generi) {
									%>
									<option value="<%=g.ordinal()%>"><%=g.getMsg()%></option>
									<%
									}
								}
								%>
							</select>
						</div>
					</div>
					
					<div class="row">
					    <div class="col-md-6">
					        <div class="row">
					            <div class="col-md-3">
					                <input type="text" class="form-control mt-3" value="+39" readonly>
					            </div>
					            <div class="col">
					                <input id="tel" type="text" name="telefono" placeholder="Telefono" maxlength="10" class="form-control mt-3">
					            </div>
					        </div>
					        <p class="error-p" id="telError"></p>
					    </div>
					    <div class="col-md-6">
					        <input id="cf" type="text" name="cf" placeholder="Codice Fiscale" maxlength="16" class="form-control mt-3">
					        <p class="error-p" id="cfError"></p>
					    </div>
					</div>
					<div class="row">
					    <div class="col-md-6">
							<select name="citta" class="form-control">
								<%
								if( citta != null ){
									for (Citta c : citta) {
									%>
									<option value="<%=c.getId()%>"><%=c.getNome()%></option>
									<%
									}
								}
								%>
							</select>
					    </div>
					    <div class="col-md-6">
					    </div>
					</div>
					<div class="step-buttons mt-3">
						<button type="button" class="btn btn-outline prev">← Indietro</button>
						<button type="button" class="btn btn-mastro next">Avanti →</button>
					</div>
				</div>

				<!-- STEP 4 -->
				<div class="step" id="step4" style="display: none">
				    <h5 class="section-title">Seleziona la tua professione</h5>
				
				    <div class="profession-container">
				
				
						<%
						if( professioni != null ){
							for(Professione p : professioni){
							%>
							
							<div class="prof-wrapper">
							    <button type="button" class="prof-btn" data-id="<%=p.getId()%>">
							        <%=p.getNome()%>
							    </button>
							
							    <div class="subprof-container" style="display:none;">
							         <%
							       	 if( p.getSottoProfessioni() != null ){
								        for(Professione subP : p.getSottoProfessioni()){
								        %>
								
								        <div class="checkbox-container">
								            <input 
								                class="form-check-input subprof-checkbox"
								                id="<%=subP.getId()%>"
								                name="professione"
								                value="<%=subP.getId()%>"
								                type="checkbox">
								
								            <label 
								                class="form-check-label"
								                for="<%=subP.getId()%>">
								                <%=subP.getNome()%>
								            </label>
								
								        </div>
							
								        <% } %>
								        
								        <button type="button" class="select-all-button">
								            Tutte le precedenti
								        </button>
 									<%}%>
							    </div>
							</div>
						<% }
						} %>

						<p class="error-p" id="checkError"></p>
				    </div>
				
				    <div class="step-buttons mt-4">
				        <button type="button" class="btn btn-outline prev">← Indietro</button>
				        <button type="submit" class="btn btn-mastro">Registrati</button>
				    </div>
				</div>
			</form>

			<div class="login-link">
				Hai già un account? <a href="<%=request.getContextPath()%>/login">Accedi</a>
			</div>

		</div>
	</div>
</div>


	<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
	<script>
	    const contextPath = "<%= request.getContextPath() %>";
	    const utenteBase = <%=Utenza.UTENTE.ordinal()%>;
	    const utenteProf  = <%=Utenza.PROFESSIONISTA.ordinal()%>;
	</script>
	<script src="<%=request.getContextPath()%>/risorse/script/Layout.js"></script>
	<script>
	       loadNavbar("<%=request.getServletPath()%>");
	       loadFooter("<%=request.getServletPath()%>");
    </script>
	<script src="<%=request.getContextPath()%>/risorse/script/Registrazione.js?v=<%=System.currentTimeMillis()%>"></script>

	<%
		if( errorList != null){
			for(Map.Entry<String,RegisterFormatError> e : errorList.entrySet()){
				%>
				    <script>showError("<%=e.getKey()%>", "<%=e.getValue().getMsg()%>");</script>
				<%
			}
		}
		
		if( error != null ){
			if( error == ErrorType.ALREADY_EXISTS_EXCEPTION ){
				%>
				    <script>showError("email", "L'utente inserito é gia registrato");</script>
				<%				
			}
		}
	%>

</body>
</html>