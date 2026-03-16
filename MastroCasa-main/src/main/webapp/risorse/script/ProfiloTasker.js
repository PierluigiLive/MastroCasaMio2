document.addEventListener("DOMContentLoaded", () => {

    const servizi = {
        giardinaggio: ["Potatura", "Semina", "Irrigazione"],
        idraulica: ["Riparazione tubi", "Installazione sanitari"],
        montaggio: ["Mobili IKEA", "Mensole"],
        elettrica: ["Impianti luce", "Prese e interruttori"]
    };

	const skillsSection = document.querySelector(".skills-section");
	const skillsContainer = document.getElementById("skills-servizi-specifici");

	if (skillsSection && skillsContainer) {

	    const categoryRow = document.querySelector(".skills-category-row");

		console.log(categoryRow);
		
	    categoryRow.addEventListener("click", function(e) {

	        const btn = e.target.closest(".skill-btn");
	        if (!btn) return;

	        e.preventDefault();

	        categoryRow.querySelectorAll(".skill-btn").forEach(b=>{
	            b.classList.remove("active");
	        });

	        btn.classList.add("active");

	        const cat = btn.dataset.cat;

	        if(servizi[cat]){

	            let html = "";

	            servizi[cat].forEach(function(servizio){
	                html += `<span class="btn-pill-secondary m-1">${servizio}</span>`;
	            });

				skillsContainer.innerHTML = html;
				skillsContainer.classList.add("show");
				skillsContainer.style.display = "flex";
	        }

	    });

	}

    // --- 2. MODAL PRENOTAZIONE (SELECT) ---
    const modalElement = document.getElementById("modalPrenotazione");
    const selectServizio = document.getElementById("servizioSpecifico");
    const containerServizio = document.getElementById("containerServizio");
    const containerData = document.getElementById("containerData");
    const containerOrari = document.getElementById("containerOrari");

    let bsModal = null;
    if (modalElement) {
        bsModal = new bootstrap.Modal(modalElement);
        
        // Listener sui bottoni categoria DENTRO il modal
        modalElement.addEventListener("click", (e) => {
            const btn = e.target.closest(".booking-cat");
            if (!btn) return;

            modalElement.querySelectorAll(".booking-cat").forEach(b => b.classList.remove("active"));
            btn.classList.add("active");

            const cat = btn.getAttribute("data-cat");
            if (servizi[cat]) {
                selectServizio.innerHTML = '<option value="">Seleziona un servizio...</option>';
                servizi[cat].forEach(s => {
                    let opt = document.createElement("option");
                    opt.value = s;
                    opt.textContent = s;
                    selectServizio.appendChild(opt);
                });
                containerServizio.classList.remove("d-none");
            }
        });

        // Quando scelgo un servizio, mostro il calendario
        selectServizio.addEventListener("change", () => {
            if(selectServizio.value !== "") {
                containerData.classList.remove("d-none");
                generaGiorni();
            }
        });
    }

    // --- 3. CALENDARIO E PRENOTAZIONE ---
    const calendarioGrid = document.getElementById('calendarioGrid');
    const fasceOrarieGrid = document.getElementById('fasceOrarieGrid');

    function generaGiorni() {
        // Usa l'ID del modal per i giorni (bookingDays)
        const targetGrid = document.getElementById("bookingDays") || calendarioGrid;
        if (!targetGrid) return;
        targetGrid.innerHTML = "";

        for (let i = 1; i <= 7; i++) {
            const data = new Date();
            data.setDate(new Date().getDate() + i);
            const giorno = data.toLocaleDateString("it-IT", { weekday: 'short' });
            const numero = data.getDate();

            const btn = document.createElement("button");
            btn.type = "button";
            btn.className = "btn btn-outline-primary day-btn m-1";
            btn.innerHTML = `<div>${giorno}</div><strong>${numero}</strong>`;

            btn.addEventListener("click", () => {
                targetGrid.querySelectorAll(".day-btn").forEach(b => b.classList.remove("active"));
                btn.classList.add("active");
                containerOrari.classList.remove("d-none");
                mostraFasce();
            });
            targetGrid.appendChild(btn);
        }
    }

    function mostraFasce() {
        const targetFasce = document.getElementById("bookingSlots") || fasceOrarieGrid;
        if (!targetFasce) return;
        targetFasce.innerHTML = "";
        const fasce = ["08:00", "10:00", "14:00", "16:00"];

        fasce.forEach(orario => {
            const btn = document.createElement("button");
            btn.type = "button";
            btn.className = "btn btn-outline-secondary slot-btn m-1";
            btn.textContent = orario;
            btn.addEventListener("click", () => {
                targetFasce.querySelectorAll(".slot-btn").forEach(b => b.classList.remove("active"));
                btn.classList.add("active");
            });
            targetFasce.appendChild(btn);
        });
    }

    // Bottone "Prenota Ora" (Apre il modal)
    const btnApri = document.getElementById("btnApriPrenotazione");
    if (btnApri && bsModal) {
        btnApri.addEventListener("click", () => {
            bsModal.show();
        });
    }
});

// Galleria fuori dal DOMContentLoaded per essere accessibile dall'onclick
function openGallery(src) {
    const modalImg = document.getElementById("galleryModalImg");
    const galleryElement = document.getElementById("galleryModal");
    if (modalImg && galleryElement) {
        const modal = new bootstrap.Modal(galleryElement);
        modalImg.src = src;
        modal.show();
    }
}