$(document).on("click", ".like-button-action", function() {
        let btn = $(this);
        let icon = btn.find("i");
        let countSpan = btn.find(".count");
        
        // Pulizia del testo per ottenere il numero (toglie i punti delle migliaia)
        let currentCount = parseInt(countSpan.text().replace(/\./g, ''));

        // TOGGLE CLASSE
        btn.toggleClass("active");

        if (btn.hasClass("active")) {
            // Logica MI PIACE
            currentCount++;
            icon.removeClass("bi-heart").addClass("bi-heart-fill");
        } else {
            // Logica RIMUOVI MI PIACE
            currentCount--;
            icon.removeClass("bi-heart-fill").addClass("bi-heart");
        }

        // Formattazione numero con punto delle migliaia
        countSpan.text(currentCount.toLocaleString('it-IT'));
    });

$(".btnVediProfilo").on('click', function() {
    // prende l'indice dalla card più vicina
    let cardIndex = $(this).closest(".profile-card").data("index");
    let card = cards[cardIndex]; // ora card sarà definita
	
	console.log(card);

    $("#modal-count-preferiti").text(card.countPreferiti);
    $("#modal-href-tasker").attr('href',contextPath + "/profilo/tasker?tasker=" + card.utente.id);
    $("#modal-tariffa-oraria").text(card.tariffaOraria.toFixed(2));
    $("#modal-nome").text(card.utente.nome + " " + card.utente.cognome);
    $("#modal-professione").text(card.utente.professioni.map(v => v.tipo).join(", "));
    $("#modal-veicolo").text(card.veicoli.map(v => v.tipo).join(", "));
	$("#modal-bio").text(card.utente.bio == null ? "Nessuna biografia disponibile." : `"${card.utente.bio}"`);
    $("#model-punteggio-medio").text(card.punteggioMedio.toFixed(1));
    $("#modal-numero-recensioni").text(card.countRecensioni);

	
	loadRecensioni(card);
});

function loadRecensioni(card) {
	card.recensioni.forEach(n => {

		let fullStars = Math.floor(n.punteggio);
		let hasHalfStar = (n.punteggio % 1) >= 0.5;
		let emptyStars = 5 - fullStars - (hasHalfStar ? 1 : 0);

		let starsHtml = "";

		for(let i = 0; i < fullStars; i++) {
			starsHtml += '<i class="bi bi-star-fill text-warning"></i>';
		}

		if(hasHalfStar) {
			starsHtml += '<i class="bi bi-star-half text-warning"></i>';
		}

		for(let i = 0; i < emptyStars; i++) {
			starsHtml += '<i class="bi bi-star text-warning"></i>';
		}
		
		$("#container-recensioni").append(`
			<div class="recensione-item d-flex flex-column mt-3">
				<div class="recensione-item-header">
					<p class="recensione-nome">${n.clienteNome + " " + n.clienteCognome}</p>
					<div class="recensione-valutazione">
						<div class="me-2">
							${starsHtml}
						</div>
						<span>(${n.punteggio.toFixed(1)})</span>
					</div>
				</div>
				<div>
					<p class="recensione-data">${  new Date(n.createdAt).toLocaleDateString() }</p>
				</div>

				<div class="recensione-item-body">
					<div class="recensione-titolo">${n.titolo}</div>
					<div class="recensione-message">${n.descrizione}</div>
				</div>
			</div>
		`);
	});
}


$("#filterForm").on('submit', function(e){
	
	e.preventDefault();
	
	let professione = $('#filterProfessione').val();
	let luogo = $('#filterCitta').val();
	let budget = $('#filterPrezzo').val();

	let params = new URLSearchParams();

	if (professione) params.append("professione", professione);
	if (luogo)       params.append("citta", luogo);
	if (budget && !isNaN(budget) && budget > 0) params.append("budget", budget);

	// Redirect alla servlet con i parametri
	window.location.href = contextPath + "/ricerca?" + params.toString();
});









