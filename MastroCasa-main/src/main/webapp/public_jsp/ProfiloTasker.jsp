<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="it">
<head>

<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Profilo Tasker | MastroCasa</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css"
	rel="stylesheet">

<link rel="stylesheet"
	href="<%=request.getContextPath()%>/risorse/css/ProfiloTasker.css">

</head>

<body>

	<div class="container profile-main-wrapper my-5">

		<div class="row g-4">

			<aside class="col-lg-4">

				<div class="sticky-sidebar">

					<div class="glass-card text-center mb-4">

						<div class="avatar-container">

							<img
								src="https://www.nationalgeographic.it/upload/ngi-newgallery/ngi_newgallery_1-1720097131-foto-1.jpg"
								alt="Tasker" class="profile-img-main">

						</div>

						<h2 class="tasker-name-title fw-bold">Mario Rossi</h2>

						<div class="badge-rating-pill mb-3">

							<i class="bi bi-star-fill text-warning"></i> 4.9 <span
								class="text-muted ms-1">(150 recensioni)</span>

						</div>

						<div class="price-display-hero mb-4">
    						<span class="price-amount">€25</span>
    						<span class="price-unit">/ora</span>
						</div>

						<div class="d-grid gap-3">

							<button id="btnApriPrenotazione"
								class="btn-pill-primary shadow-orange">

								<i class="bi bi-calendar-check-fill me-2"></i>Prenota Ora

							</button>

							<button class="btn-pill-secondary">

								<i class="bi bi-chat-dots-fill me-2"></i>Messaggio

							</button>

						</div>

						<div class="heart-minimal-section mt-4 pt-3 border-top">

							<button class="btn-heart-pill">

								<i class="bi bi-heart-fill text-danger"></i> <span
									class="heart-count fw-bold">123</span>

							</button>

						</div>

					</div>


					<div class="glass-card info-contact-card">

						<h5 class="fw-bold mb-3 small text-uppercase text-muted">

							Dettagli Operativi</h5>

						<ul class="info-list list-unstyled mb-0">

							<li class="mb-2"><i
								class="bi bi-geo-alt-fill text-primary me-2"></i> Roma (RM)</li>

							<li class="mb-2"><i class="bi bi-truck text-primary me-2"></i>
								Auto, Furgone</li>

							<li class="mb-2"><i
								class="bi bi-telephone-fill text-primary me-2"></i> +39 333
								1234567</li>

							<li><i class="bi bi-envelope-at-fill text-primary me-2"></i>
								mario.task@email.it</li>

						</ul>

					</div>

				</div>

			</aside>


			<main class="col-lg-8">


				<section class="content-panel mb-4">

					<h3 class="modern-gradient-title">Esperienza e Bio</h3>

					<p class="text-muted">Sono un professionista del settore da
						oltre 10 anni. Specializzato in idraulica, montaggio mobili e
						piccole riparazioni elettriche.</p>
				</section>

				<section class="content-panel mb-4 skills-section">
   					 <h3 class="modern-gradient-title">Skills</h3>
					
					<p class="text-muted small mb-3">
					Clicca sulla categoria che ti interessa per scoprire di più sui servizi specifici.
					</p>

    				<div class="skills-category-row">
        			<button type ="button" class="btn-cat-grid skill-btn" data-cat="giardinaggio">
            			<i class="bi bi-tree-fill"></i> Giardinaggio
        			</button>
        			<button type="button" class="btn-cat-grid skill-btn" data-cat="idraulica">
            			<i class="bi bi-droplet-fill"></i> Idraulica
        			</button>
        			<button type="button" class="btn-cat-grid skill-btn" data-cat="montaggio">
            			<i class="bi bi-tools"></i> Montaggio
        			</button>
       				<button type="button" class="btn-cat-grid skill-btn" data-cat="elettrica">
            			<i class="bi bi-lightning-fill"></i> Elettrica
        			</button>
   					</div>

   					<div id="skills-servizi-specifici" class="servizi-specifici mt-3"></div>
				</section>


				<section class="content-panel mb-4">

					<h3 class="modern-gradient-title">Disponibilità</h3>

					<p class="small text-muted mb-3">Seleziona un giorno per vedere
						gli orari liberi</p>

					<div class="calendar-scroll-ui d-flex gap-2 overflow-auto pb-3"
						id="calendarioGrid"></div>

					<div class="slots-container mt-3">

						<div class="d-flex flex-wrap gap-2" id="fasceOrarieGrid"></div>

					</div>

				</section>

				<section class="content-panel mb-4">

					<h3 class="modern-gradient-title">Galleria Lavori</h3>

					<div class="gallery-grid">

						<div class="gallery-main">
							<img
								src="https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=1200"
								onclick="openGallery(this.src)">
						</div>

						<img
							src="https://images.unsplash.com/photo-1503387762-592deb58ef4e?w=1200"
							onclick="openGallery(this.src)"> <img
							src="https://images.unsplash.com/photo-1581578731548-c64695cc6952?w=1200"
							onclick="openGallery(this.src)"> <img
							src="https://images.unsplash.com/photo-1590698933947-a202b069a861?w=1200"
							onclick="openGallery(this.src)"> <img
							src="https://images.unsplash.com/photo-1618213837799-25d5552820d3?w=1200"
							class="gallery-more" onclick="openGallery(this.src)"> <img
							src="https://images.unsplash.com/photo-1562259949-e8e7689d7828?w=1200"
							class="d-none gallery-hidden" onclick="openGallery(this.src)">

						<img
							src="https://images.unsplash.com/photo-1621905251918-48416bd8575a?w=1200"
							class="d-none gallery-hidden" onclick="openGallery(this.src)">

						<img
							src="https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=1200"
							class="d-none gallery-hidden" onclick="openGallery(this.src)">

					</div>

				</section>

				<section class="content-panel mb-4">

					<h3 class="modern-gradient-title">Recensioni dei Clienti</h3>

					<div class="review-grid">

						<div class="review-card">

							<div class="review-header">

								<img src="https://randomuser.me/api/portraits/women/32.jpg"
									class="review-avatar">

								<div>

									<strong>Giulia B.</strong>

									<div class="review-stars">

										<i class="bi bi-star-fill"></i> <i class="bi bi-star-fill"></i>

										<i class="bi bi-star-fill"></i> <i class="bi bi-star-fill"></i>

										<i class="bi bi-star-fill"></i>

									</div>

								</div>

							</div>

							<p class="review-text">Servizio impeccabile. Mario è stato
								puntuale e molto professionale.</p>

						</div>


						<div class="review-card">

							<div class="review-header">

								<img src="https://randomuser.me/api/portraits/men/45.jpg"
									class="review-avatar">

								<div>

									<strong>Luca T.</strong>

									<div class="review-stars">

										<i class="bi bi-star-fill"></i> <i class="bi bi-star-fill"></i>

										<i class="bi bi-star-fill"></i> <i class="bi bi-star-fill"></i>

									</div>

								</div>

							</div>

							<p class="review-text">Ha montato la mia cucina rapidamente e
								con grande precisione.</p>

						</div>


						<div class="review-card">

							<div class="review-header">

								<img src="https://randomuser.me/api/portraits/women/65.jpg"
									class="review-avatar">

								<div>

									<strong>Martina F.</strong>

									<div class="review-stars">

										<i class="bi bi-star-fill"></i> <i class="bi bi-star-fill"></i>

										<i class="bi bi-star-fill"></i> <i class="bi bi-star-fill"></i>

										<i class="bi bi-star-fill"></i>

									</div>

								</div>

							</div>

							<p class="review-text">Consigliatissimo! Ha risolto un
								problema idraulico in meno di un'ora.</p>

						</div>

					</div>

				</section>

				<section class="content-panel report-section">

					<div
						class="report-container p-4 rounded-4 bg-light d-flex flex-md-row align-items-center justify-content-between gap-3 shadow-sm">

						<div>

							<h6 class="fw-bold text-danger mb-1">

								<i class="bi bi-exclamation-triangle-fill me-2"></i> Problemi
								con il lavoro?

							</h6>

							<p class="text-muted small mb-0">Segnala eventuali
								insoddisfazioni al nostro team.</p>

						</div>

						<button
							class="btn btn-outline-danger btn-sm px-4 rounded-pill fw-bold">

							Segnala Tasker</button>

					</div>

				</section>

			</main>

		</div>
	</div>

	<div class="modal fade" id="galleryModal">

		<div class="modal-dialog modal-xl modal-dialog-centered">

			<div class="modal-content border-0 bg-transparent">

				<div class="modal-body text-center p-0">

					<img id="galleryModalImg" class="gallery-modal-img">

				</div>

			</div>

		</div>

	</div>

	<div class="modal fade" id="modalPrenotazione" tabindex="-1">
		<div class="modal-dialog modal-dialog-centered modal-lg">
			<div class="modal-content booking-modal">

				<div class="modal-header border-0">
					<h5 class="fw-bold">Prenota un servizio</h5>
					<button class="btn-close" data-bs-dismiss="modal"></button>
				</div>

				<div class="modal-body">

					<h6 class="fw-bold mb-2">Categoria servizio</h6>

					<div class="booking-category-row mb-4">

						<button class="btn-cat-grid booking-cat" data-cat="giardinaggio">
							<i class="bi bi-tree-fill"></i> Giardinaggio
						</button>

						<button class="btn-cat-grid booking-cat" data-cat="idraulica">
							<i class="bi bi-droplet-fill"></i> Idraulica
						</button>

						<button class="btn-cat-grid booking-cat" data-cat="montaggio">
							<i class="bi bi-tools"></i> Montaggio
						</button>

						<button class="btn-cat-grid booking-cat" data-cat="elettrica">
							<i class="bi bi-lightning-fill"></i> Elettricità
						</button>

					</div>

					<div class="mb-4 d-none" id="containerServizio">

						<label class="fw-bold mb-2">Servizio richiesto</label> <select
							id="servizioSpecifico" class="form-select custom-input"></select>

					</div>

					<div class="mb-4 d-none" id="containerData">

						<label class="fw-bold mb-2">Seleziona giorno</label>

						<div id="bookingDays" class="days-row"></div>

					</div>

					<div class="mb-4 d-none" id="containerOrari">

						<label class="fw-bold mb-2">Seleziona orario</label>

						<div id="bookingSlots" class="slots-row"></div>

					</div>

					<div class="mb-3">

						<label class="fw-bold mb-2">Descrizione lavoro</label>

						<textarea class="form-control custom-input" rows="3"
							placeholder="Descrivi il lavoro da svolgere">
</textarea>

					</div>

				</div>

				<div class="modal-footer border-0">
					<button class="btn-pill-secondary" data-bs-dismiss="modal">
						Annulla</button>

					<button class="btn-pill-primary">Conferma Prenotazione</button>
				</div>

			</div>
		</div>
	</div>
	
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<script src="<%=request.getContextPath()%>/risorse/script/ProfiloTasker.js"></script>



</body>
</html>