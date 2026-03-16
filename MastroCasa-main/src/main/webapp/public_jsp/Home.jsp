<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Mastro Casa</title>
<link rel="stylesheet" type="text/css"
	href="<%=request.getContextPath()%>/risorse/css/Home.css">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/risorse/css/Layout.css">
</head>

<body>



	<header class="hero-section">
		<div class="container">
			<h1 class="display-3 fw-bold mb-4">Di che tipo di aiuto hai bisogno?</h1>
			<p class="lead mb-5 fs-4">Trova i migliori professionisti per i tuoi lavori domestici.</p>

			<div class="search-box-container">
				<form action="cerca" method="GET">
					<div class="custom-search-group">
						<input type="text"
							placeholder="Professione (es. Idraulico, Elettricista...)"
							name="query">
						<button class="btn-hero-search" type="submit">
							<i class="fas fa-search me-2"></i> CERCA
						</button>
					</div>
				</form>
			</div>
		</div>
	</header>


	<main class="container py-5">
		<h2 class="section-title">Esplora le professioni</h2>

		<div class="row g-4">

			<div class="col-6 col-md-4 col-lg-3">
				<div class="card-prof shadow-sm">
					<i class="fas fa-faucet" style="color: var(--accent-teal);"></i>
					<h5>Idraulico</h5>
					<p class="small text-muted mb-0">Riparazioni e tubature</p>
				</div>
			</div>

			<div class="col-6 col-md-4 col-lg-3">
				<div class="card-prof shadow-sm">
					<i class="fas fa-bolt" style="color: var(--accent-orange);"></i>
					<h5>Elettricista</h5>
					<p class="small text-muted mb-0">Impianti e sicurezza</p>
				</div>
			</div>

			<div class="col-6 col-md-4 col-lg-3">
				<div class="card-prof shadow-sm">
					<i class="fas fa-paint-roller"
						style="color: var(--brand-primary-light);"></i>
					<h5>Pittore</h5>
					<p class="small text-muted mb-0">Tinteggiatura e interni</p>
				</div>
			</div>

			<div class="col-6 col-md-4 col-lg-3">
				<div class="card-prof shadow-sm">
					<i class="fas fa-hammer" style="color: var(--gray-700);"></i>
					<h5>Tuttofare</h5>
					<p class="small text-muted mb-0">Piccoli lavori casa</p>
				</div>
			</div>

			<div class="col-6 col-md-4 col-lg-3">
				<div class="card-prof shadow-sm">
					<i class="fas fa-leaf" style="color: #2d6a4f;"></i>
					<h5>Giardiniere</h5>
					<p class="small text-muted mb-0">Cura del verde</p>
				</div>
			</div>

			<div class="col-6 col-md-4 col-lg-3">
				<div class="card-prof shadow-sm">
					<i class="fas fa-truck-loading"
						style="color: var(--brand-primary);"></i>
					<h5>Traslocatore</h5>
					<p class="small text-muted mb-0">Traslochi e carichi</p>
				</div>
			</div>

			<div class="col-6 col-md-4 col-lg-3">
				<div class="card-prof shadow-sm">
					<i class="fas fa-broom" style="color: var(--accent-teal);"></i>
					<h5>Pulizie</h5>
					<p class="small text-muted mb-0">Igiene professionale</p>
				</div>
			</div>

			<div class="col-6 col-md-4 col-lg-3">
				<div class="card-prof shadow-sm">
					<i class="fas fa-couch" style="color: #8b4513;"></i>
					<h5>Montaggio</h5>
					<p class="small text-muted mb-0">Assemblaggio mobili</p>
				</div>
			</div>
		</div>

		<h2 class="section-title mt-5">Servizi piu' richiesti</h2>
		<div class="row g-4 mb-5">
			<div class="col-md-4">
				<div class="card border-0 shadow-sm overflow-hidden"
					style="border-radius: 20px;">
					<img
						src="https://images.unsplash.com/photo-1556911220-e1502235897f?auto=format&fit=crop&w=500&q=60"
						class="card-img-top" alt="Cucina">
					<div class="card-body p-4">
						<h5 class="fw-bold">Ristrutturazione Cucina</h5>
						<p class="text-muted small">Rifacimento completo degli
							impianti e posa piastrelle.</p>
						<div
							class="d-flex justify-content-between align-items-center mt-3">
							<span class="fw-bold text-primary">Da 500 euro</span>
							<button class="btn btn-sm btn-primary rounded-pill px-3">Dettagli</button>
						</div>
					</div>
				</div>
			</div>
			<div class="col-md-4">
				<div class="card border-0 shadow-sm overflow-hidden"
					style="border-radius: 20px;">
					<img
						src="https://images.unsplash.com/photo-1584622650111-993a426fbf0a?auto=format&fit=crop&w=500&q=60"
						class="card-img-top" alt="Bagno">
					<div class="card-body p-4">
						<h5 class="fw-bold">Riparazione Impianto Idrico</h5>
						<p class="text-muted small">Interventi urgenti per perdite o
							ostruzioni fognarie.</p>
						<div
							class="d-flex justify-content-between align-items-center mt-3">
							<span class="fw-bold text-primary">Da 60 euro</span>
							<button class="btn btn-sm btn-primary rounded-pill px-3">Dettagli</button>
						</div>
					</div>
				</div>
			</div>
			<div class="col-md-4">
				<div class="card border-0 shadow-sm overflow-hidden"
					style="border-radius: 20px;">
					<img
						src="https://images.unsplash.com/photo-1513694203232-719a280e022f?auto=format&fit=crop&w=500&q=60"
						class="card-img-top" alt="Luci">
					<div class="card-body p-4">
						<h5 class="fw-bold">Certificazione Impianti</h5>
						<p class="text-muted small">Messa a norma e rilascio
							dichiarazioni di conformitÃ .</p>
						<div
							class="d-flex justify-content-between align-items-center mt-3">
							<span class="fw-bold text-primary">Da 120 euro</span>
							<button class="btn btn-sm btn-primary rounded-pill px-3">Dettagli</button>
						</div>
					</div>
				</div>
			</div>
		</div>

		<section class="come-funziona py-5">
			<div class="container">
				<h2 class="section-title text-center">Come funziona</h2>

				<div class="row text-center mt-5 g-4">

					<div class="col-md-3">
						<div class="come-card">
							<div class="come-icona">1</div>
							<h5>Cerca il servizio</h5>
							<p class="small text-muted">Trova il professionista giusto
								per te.</p>
						</div>
					</div>

					<div class="col-md-3">
						<div class="come-card">
							<div class="come-icona">2</div>
							<h5>Prenota</h5>
							<p class="small text-muted">Segli data, ora e dicci di più
								sulle tue necessità.</p>
						</div>
					</div>

					<div class="col-md-3">
						<div class="come-card">
							<div class="come-icona">3</div>
							<h5>Il professiosta arriva</h5>
							<p class="small text-muted">Il Professionista scelto svolgerà
								il lavoro.</p>
						</div>
					</div>

					<div class="col-md-3">
						<div class="come-card">
							<div class="come-icona">4</div>
							<h5>Paga in sicurezza</h5>
							<p class="small text-muted">Pagamento semplice e protetto.</p>
						</div>
					</div>

				</div>
			</div>
		</section>

		<section class="recensioni-section py-5">
			<div class="container">
				<h2 class="section-title text-center">Le migliori recensioni</h2>

				<div class="row g-4 mt-4">

					<div class="col-md-4">
						<div class="review-card">
							<p>"Servizio velocissimo! L'idraulico è arrivato in meno di
								un'ora."</p>
							<div class="review-user">
								<strong>Marco R.</strong> <span>⭐⭐⭐⭐⭐</span>
							</div>
						</div>
					</div>

					<div class="col-md-4">
						<div class="review-card">
							<p>"Ho fatto montare tutta la cucina, professionista
								impeccabile."</p>
							<div class="review-user">
								<strong>Laura P.</strong> <span>⭐⭐⭐⭐⭐</span>
							</div>
						</div>
					</div>

					<div class="col-md-4">
						<div class="review-card">
							<p>"Finalmente un servizio affidabile per i lavori di casa."</p>
							<div class="review-user">
								<strong>Giuseppe T.</strong> <span>⭐⭐⭐⭐⭐</span>
							</div>
						</div>
					</div>

				</div>
			</div>
		</section>
	</main>

	<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
	<script>
	    const contextPath = "<%= request.getContextPath() %>";
	</script>
	<script src="<%=request.getContextPath()%>/risorse/script/Layout.js"></script>
	<script>
	       loadNavbar("Home");
	       loadFooter("Home");
    </script>

</body>
</html>