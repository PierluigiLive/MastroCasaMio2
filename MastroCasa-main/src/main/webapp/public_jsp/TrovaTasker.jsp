<%@page import="javax.smartcardio.Card"%>
<%@page import="com.google.gson.JsonPrimitive"%>
<%@page import="com.google.gson.JsonSerializer"%>
<%@page import="com.google.gson.GsonBuilder"%>
<%@page import="com.google.gson.Gson"%>
<%@page import="org.elis.mastrocasa.model.Citta"%>
<%@page import="java.math.RoundingMode"%>
<%@page import="org.elis.mastrocasa.enums.ErrorType"%>
<%@page import="org.elis.mastrocasa.model.ModelCardTaskerData"%>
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
<title>Registrazione | Mastro Casa</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css"
	rel="stylesheet">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/risorse/css/TrovaTasker.css?v=<%=System.currentTimeMillis()%>">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/risorse/css/Layout.css">

</head>

<body>

	<%
	List<ModelCardTaskerData> cards = (List<ModelCardTaskerData>) request.getAttribute("taskers");
	List<Citta> citta = (List<Citta>) request.getAttribute("citta");
	List<Professione> professioni = (List<Professione>) request.getAttribute("professioni");
	Integer nTasker = (Integer) request.getAttribute("nTasker");
	Integer totPage = (Integer) request.getAttribute("nPage");
	Integer actualPage = request.getParameter("page") == null ? 1 : Integer.parseInt(request.getParameter("page"));
	Professione professione = (Professione) request.getAttribute("professioneAttuale");
	
	Gson gson = new GsonBuilder()
		    .registerTypeAdapter(java.time.LocalDateTime.class,
		        (JsonSerializer<java.time.LocalDateTime>) (src, typeOfSrc, context) ->
		            new JsonPrimitive(src.toString()))
		    .registerTypeAdapter(java.time.LocalDate.class,
		        (JsonSerializer<java.time.LocalDate>) (src, typeOfSrc, context) ->
		            new JsonPrimitive(src.toString()))
		    .create();
	%>
	<div class="container-fluid">
		<div class="row justify-content-center mb-5 mt-3">
			<div class="col-11 col-lg-10 d-flex justify-content-center">
				<div class="filter-wrapper shadow-sm">
					<form class="row g-3 align-items-center" id="filterForm" action="ricerca" method="POST">
						<div class="col-md-4">
							<label class="small fw-bold text-muted ms-2">PROFESSIONE</label>
							<div class="input-group">
								<span class="input-group-text bg-transparent border-0"><i
									class="bi bi-tools"></i></span> <select class="form-select border-0"
									id="filterProfessione"  name="professione">
									<option value="" selected disabled>Cosa ti serve?</option>

									<%for(Professione p : professioni){%>
									<option value="" selected disabled>---
										<%=p.getNome()%> ---
									</option>

									<%for(Professione pf : p.getSottoProfessioni()){%>
									<option value="<%=pf.getId()%>"><%=pf.getNome()%></option>
									<%}%>

									<%}%>

								</select>
							</div>
						</div>
						<div class="col-md-3">
							<label class="small fw-bold text-muted ms-2">LUOGO</label>
							<div class="input-group">
								<span class="input-group-text bg-transparent border-0"><i
									class="bi bi-geo-alt"></i></span> <select class="form-select border-0"
									id="filterCitta" name="citta">
									<option value="" selected disabled>Dove?</option>

									<%for(Citta c : citta){%>
									<option value="<%=c.getId()%>"><%=c.getNome()%></option>
									<%}%>

								</select>
							</div>
						</div>
						<div class="col-md-3">
							<label class="small fw-bold text-muted ms-2">BUDGET MAX/H</label>
							<div class="input-group">
								<span class="input-group-text bg-transparent border-0"><i
									class="bi bi-currency-euro"></i></span> <input type="number"
									class="form-control border-0" id="filterPrezzo" min="1"
									placeholder="Es. 50">
							</div>
						</div>
						<div class="col-md-2 d-flex align-items-end">
							<button type="submit"
								class="btn btn-primary w-100 btn-search-custom">
								<i class="bi bi-search me-2"></i>Cerca
							</button>
						</div>
					</form>
				</div>
			</div>
		</div>


		<div class="row justify-content-center mb-4">
		    <div class="col-11 col-lg-6 d-flex justify-content-between align-items-end border-bottom pb-3">
		        <div>
		            <nav aria-label="breadcrumb">
		                <ol class="breadcrumb mb-1">
		                    <li class="breadcrumb-item small"><a href="<%=request.getContextPath()%>/" class="text-decoration-none text-muted">Mastro Casa</a></li>
		                    <li class="breadcrumb-item small active" aria-current="page">Ricerca</li>
		                </ol>
		            </nav>
		            <h2 class="h3 fw-bold mb-0 text-dark">
		                <%= (professione != null) ? professione.getNome() : "Tutti i Professionisti" %>
		            </h2>
		        </div>
		        <div class="text-end">
		            <span class="badge rounded-pill bg-primary px-3 py-2">
		                <i class="bi bi-people-fill me-2"></i><%= (nTasker != null) ? nTasker : 0 %> Risultati
		            </span>
		        </div>
		    </div>
		</div>


		<div class="row">
			<div class="col-3"></div>
			<div class="col-6 center">

				<% 
					if( cards == null || cards.isEmpty() ){
						%>
				<div
					class="row justify-content-center w-100 small text-secondary my-5">Nessun
					risultato trovato</div>
				<%
					}
					else{
						int index = 0;
						for( ModelCardTaskerData c : cards ){
							
						%>
				<div class="row mt-3 mx-2 profile-card" data-index="<%=index%>">
					<div class="col-3 d-flex align-items-center">
						<div class="img-wrapper">
							<img class="profile-img"
								src="https://www.nationalgeographic.it/upload/ngi-newgallery/ngi_newgallery_1-1720097131-foto-1.jpg?w=1190&h=836&q=100"
								alt="">
						</div>
					</div>

					<div class="col p-2 d-flex flex-column">
						<div class="row justify-content-between flex-grow-1">
							<div
								class="col-9 d-flex flex-column justify-content-between py-3">
								<div>
									<div class="d-flex align-items-center">
										<div class="nominativo h4 fw-bold"><%=c.getUtente().getNome() %>
											<%=c.getUtente().getCognome() %></div>
										<div class="d-flex align-items-center ms-2">
											<div class="me-2">
												<%
														int fullStars = c.getFullStars();
														boolean halfStar = c.hasHalfStar();
														int emptyStars = c.getEmptyStars();
		
														for (int i = 0; i < fullStars; i++) {
														%>
												<i class="bi bi-star-fill text-warning"></i>
												<%
														}
		
														if (halfStar) {
														%>
												<i class="bi bi-star-half text-warning"></i>
												<%
														}
		
														for (int i = 0; i < emptyStars; i++) {
														%>
												<i class="bi bi-star text-warning"></i>
												<%
														}
														%>
											</div>
											<span class="media-recensione-span"><%=c.getPunteggioFormattato()%></span>
										</div>
									</div>
									<div class="d-flex align-items-center">
										<div class="d-flex">
											<div class="professione text-muted me-2">
												<%=c.getUtente().formatProfessioni()%>
											</div>
											<div
												class="badge rounded-pill bg-light text-dark border mt-1">
												<i class="bi bi-geo-alt text-primary"></i> <span
													class="citta"><%=c.getCitta().getNome()%></span>
											</div>
										</div>

										<div class="ms-auto fw-bold text-primary">
											<i class="bi bi-currency-euro"></i>
											<%= c.getTariffaOraria() %>/h
										</div>
									</div>


								</div>

								<div class="mt-auto">
									<div class="veicolo-div small">
										<strong>Veicoli:</strong> <span class="veicolo ms-2"><%=c.formatVeicoli() %></span>
									</div>
									<div class="bio-div mt-3 fst-italic text-muted"><%=c.getUtente().getBio() != null &&  c.getUtente().getBio().isEmpty() ? c.getUtente().getBio() : "Bio non disponibile"%>
									</div>
								</div>
							</div>

							<div
								class="col-3 p-4 d-flex flex-column justify-content-between align-items-end">
								<button type="button" class="btn-like like-button-action">
									<i class="bi bi-heart"></i> <span class="count"><%=c.getCountPreferiti()%></span>
								</button>
								<div>
									<a class="btn btn-primary my-2" href="<%=request.getContextPath()%>/profilo/tasker?tasker=<%=c.getUtente().getId()%>">Contatta</a>
									<button class="btn btn-outline-secondary my-2 btnVediProfilo"
										data-bs-toggle="modal" data-bs-target="#profiloModal">Scopri di piú</button>
								</div>
							</div>

						</div>
					</div>
				</div>

				<%
						}
					}
				%>
				<div class="col-3"></div>
			</div>

		</div>

		<div class="modal fade" id="profiloModal" tabindex="-1">
			<div class="modal-dialog modal-lg modal-dialog-centered">
				<div class="modal-content">

					<!-- Header -->
					<div class="modal-header">
						<h5 class="modal-title">Profilo Tasker</h5>
						<button type="button" class="btn-close" data-bs-dismiss="modal"></button>
					</div>

					<!-- Body -->
					<div class="modal-body">

						<div class="row">

							<div class="col-4 text-center d-flex flex-column">
								<div class="img-wrapper">
									<img class="profile-img"
										src="https://www.nationalgeographic.it/upload/ngi-newgallery/ngi_newgallery_1-1720097131-foto-1.jpg?w=1190&h=836&q=100"
										alt="">
								</div>

								<div class="d-flex align-items-center mt-3">

									<button type="button" class="btn-like like-button-action">
										<i class="bi bi-heart"></i> <span id="modal-count-preferiti"
											class="count">1.250</span>
									</button>
									<div class="ms-auto fw-bold text-primary">
										<i id="modal-tariffa-oraria" class="bi bi-currency-euro"></i>
									</div>

								</div>
							</div>

							<div class="col-8 scroll">

								<h4 id="modal-nome">Mario Rossi</h4>
								<p id="modal-professione" class="professine">Idraulico</p>


								<div class="mb-2 veicolo-div">
									<strong>Veicoli:</strong> <span id="modal-veicolo">
										Automobile, trattore, carro funebre</span>

								</div>

								<div class="mb-2">
									<strong>Bio:</strong> <span id="modal-bio"
										class="bio-div mt-3 fst-italic text-muted">Sono un
										professionista del settore da oltre 30 anni appassionato del
										mio lavoro.</span>

								</div>

								<!-- Carousel -->
								<div id="lavoriCarousel" class="carousel slide mt-4">

									<div class="carousel-inner">

										<!-- Slide -->
										<div class="carousel-item active">
											<div class="row g-2">
												<div class="col-4">
													<img src="img/lavoro1.jpg" class="d-block w-100 rounded">
												</div>
												<div class="col-4">
													<img src="img/lavoro2.jpg" class="d-block w-100 rounded">
												</div>
												<div class="col-4">
													<img src="img/lavoro3.jpg" class="d-block w-100 rounded">
												</div>
											</div>
										</div>

									</div>


									<!-- Freccia sinistra -->
									<button class="carousel-control-prev" type="button"
										data-bs-target="#lavoriCarousel" data-bs-slide="prev">
										<span class="carousel-control-prev-icon"></span>
									</button>

									<!-- Freccia destra -->
									<button class="carousel-control-next" type="button"
										data-bs-target="#lavoriCarousel" data-bs-slide="next">
										<span class="carousel-control-next-icon"></span>
									</button>

								</div>


								<hr class="mx-3 my-4">

								<!-- recensioni -->
								<h5>Recensioni</h5>
								<div class="d-flex justify-content-between mt-3">

									<div id="title-recensione" class="d-flex align-items-end">
										<span id="media-recensione">3.5</span>
										<div id="media-recensione-star" class="mx-2">
											<i class="bi bi-star-fill text-warning"></i> <i
												class="bi bi-star-fill text-warning"></i> <i
												class="bi bi-star-fill text-warning"></i> <i
												class="bi bi-star-half text-warning"></i> <i
												class="bi bi-star text-warning"></i>
										</div>
										<div>
											<span id="modal-numero-recensioni"></span> Recensioni
										</div>
									</div>

								</div>


								<div id="container-recensioni"></div>
							</div>
						</div>
					</div>

					<!-- Footer -->
					<div class="modal-footer">
						<a id="modal-href-tasker" class="btn btn-primary" href="">Contatta</a>
						<button class="btn btn-secondary" data-bs-dismiss="modal">Chiudi</button>
					</div>

				</div>
			</div>

		</div>
			<nav aria-label="Navigazione pagine" class="mt-5">
			
				<ul class="pagination justify-content-center custom-pagination">
					<li class="page-item <%= (actualPage <= 1) ? "disabled" : "" %>"><a
						class="page-link" href="?page=<%= actualPage - 1 %>" tabindex="-1">
							<i class="bi bi-chevron-left"></i>
					</a></li>

					<% for(int i = 1; i <= totPage; i++) { %>
					<li class="page-item <%= (i == actualPage) ? "active" : "" %>"><a
						class="page-link" href="?page=<%= i %>"><%= i %></a></li>
					<% } %>

					<li class="page-item <%= (actualPage >= totPage) ? "disabled" : "" %>"><a
						class="page-link" href="?page=<%= actualPage + 1 %>"> <i
							class="bi bi-chevron-right"></i>
					</a></li>
				</ul>
				
			</nav>
	</div>


	<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
	<script>
		const cards = <%= gson.toJson(cards) %>;

	    const contextPath = "<%= request.getContextPath() %>";
	    const utenteBase = <%=Utenza.UTENTE.ordinal()%>;
	    const utenteProf  = <%=Utenza.PROFESSIONISTA.ordinal()%>;
	</script>
	<script src="<%=request.getContextPath()%>/risorse/script/Layout.js"></script>
	<script>
	       loadNavbar("Ricerca");
	       loadFooter("Ricerca");
    </script>
	<script
		src="<%=request.getContextPath()%>/risorse/script/TrovaTasker.js?v=<%=System.currentTimeMillis()%>"></script>
</body>
</html>