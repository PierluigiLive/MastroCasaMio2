<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chi Siamo | Mastro Casa</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" type="text/css"
	href="<%=request.getContextPath()%>/risorse/css/ChiSiamo.css">  
</head>
<body>
    <section class="py-5 my-5">
        <div class="container text-center">
            <div class="row justify-content-center">
                <div class="col-lg-9">
                    <h2 class="section-title">La nostra Missione</h2>
                    <p class="fs-4 text-secondary mb-4">In Mastro Casa, la nostra missione è ridefinire il concetto di assistenza domestica,
                    trasformando ogni necessità in una soluzione d'eccellenza. Vogliamo riportare il valore dell'artigianato di qualità nelle 
                    case di tutti gli italiani, abbattendo le barriere tra domanda e offerta attraverso una tecnologia sicura e intuitiva.Non 
                    ci limitiamo a connettere persone ma selezioniamo con rigore i migliori talenti locali per garantire che ogni intervento 
                    sia un atto di cura verso il proprio nido. Crediamo in un futuro dove la manutenzione della casa non sia più fonte di stress, 
                    ma un'esperienza basata sulla trasparenza dei prezzi, sulla puntualità e sulla fiducia reciproca. 
                    Perché la tua casa merita mani esperte e il tuo tempo merita valore.</p>
                </div>
            </div>
        </div>
    </section>

    <section class="py-5 bg-light">
        <div class="container py-4 text-center">
            <h2 class="section-title text-center mb-5">Il Leadership Team</h2>
            <div class="row g-4 mt-2">
                
                <div class="col-lg-3 col-md-6" data-bs-toggle="modal" data-bs-target="#modalMarco">
                    <div class="card team-card">
                        <div class="team-img-wrapper">
                            <img src="<%=request.getContextPath()%>/risorse/img/oki doki.jpeg" alt="Marco">
                        </div>
                        <div class="card-body">
                            <h5 class="fw-bold mb-1">Marco Serafini</h5>
                            <p class="small text-muted text-uppercase mb-2">Founder & CEO</p>
                            <span class="click-more">Clicca per saperne di più <i class="fa-solid fa-arrow-right"></i></span>
                        </div>
                    </div>
                </div>

                <div class="col-lg-3 col-md-6" data-bs-toggle="modal" data-bs-target="#modalElena">
                    <div class="card team-card">
                        <div class="team-img-wrapper">
                            <img src="<%=request.getContextPath()%>/risorse/img/francesca.png" alt="francesca">
                        </div>
                        <div class="card-body">
                            <h5 class="fw-bold mb-1">Francesca Todaro</h5>
                            <p class="small text-muted text-uppercase mb-2">Head of Operations</p>
                            <span class="click-more">Clicca per saperne di più <i class="fa-solid fa-arrow-right"></i></span>
                        </div>
                    </div>
                </div>

                <div class="col-lg-3 col-md-6" data-bs-toggle="modal" data-bs-target="#modalLuca">
                    <div class="card team-card">
                        <div class="team-img-wrapper">
                            <img src="<%=request.getContextPath()%>/risorse/img/devis.jpeg" alt="devis">
                        </div>
                        <div class="card-body">
                            <h5 class="fw-bold mb-1">Devis Mosca</h5>
                            <p class="small text-muted text-uppercase mb-2">CTO</p>
                            <span class="click-more">Clicca per saperne di più <i class="fa-solid fa-arrow-right"></i></span>
                        </div>
                    </div>
                </div>

                <div class="col-lg-3 col-md-6" data-bs-toggle="modal" data-bs-target="#modalSara">
                    <div class="card team-card">
                        <div class="team-img-wrapper">
                            <img src="<%=request.getContextPath()%>/risorse/img/davide_latina.png" alt="davide">
                        </div>
                        <div class="card-body">
                            <h5 class="fw-bold mb-1">Davide Latina</h5>
                            <p class="small text-muted text-uppercase mb-2">Marketing Director</p>
                            <span class="click-more">Clicca per saperne di più <i class="fa-solid fa-arrow-right"></i></span>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>
    <div class="modal fade" id="modalMarco" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header pb-5"><h5 class="modal-title w-100 text-center">Marco Serafini</h5><button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button></div>
                <div class="modal-body text-center px-4 pb-4">
                    <img src="<%=request.getContextPath()%>/risorse/img/oki doki.jpeg" class="modal-img mb-3">
                    <p class="fs-5">"L'idea di Mastro Casa è nata da una mia frustrazione personale: 
                    la difficoltà di trovare un professionista affidabile, puntuale e trasparente per 
                    un piccolo lavoro nel mio appartamento. Mi sono reso conto che, mentre la tecnologia 
                    evolveva, il settore delle manutenzioni domestiche era rimasto ancorato a vecchie 
                    logiche di passaparola incerto.Ho fondato questa realtà con un obiettivo chiaro: onorare 
                    la figura del 'Mastro' artigiano, dotandolo degli strumenti digitali necessari per connettersi con chi, 
                    come me, ama la propria casa e cerca l'eccellenza. Per me, Mastro Casa non è solo un'app, 
                    ma una promessa di fiducia che portiamo ogni giorno nelle vostre abitazioni."</p>
                </div>
            </div>
        </div>
    </div>

    <div class="modal fade" id="modalElena" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header pb-5"><h5 class="modal-title w-100 text-center">Francesca Todaro</h5><button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button></div>
                <div class="modal-body text-center px-4 pb-4">
                    <img src="<%=request.getContextPath()%>/risorse/img/francesca.png" class="modal-img mb-3">
                    <p class="fs-5">"Il mio lavoro inizia dove finisce lo schermo dello smartphone. Se il CEO ha avuto l'intuizione e 
                    il CTO ha costruito la piattaforma, il mio compito è assicurarmi che l'esperienza reale dentro le vostre case 
                    sia impeccabile.Gestisco i processi di verifica e selezione dei nostri Mastri: non mi basta che siano bravi artigiani, 
                    voglio che siano professionisti puntuali e corretti. Monitoro costantemente ogni servizio per ottimizzare i tempi di 
                    intervento e garantire che gli standard di qualità di Mastro Casa rimangano i più alti del settore. Per me, il successo 
                    non si misura in download, ma nel sorriso di un cliente soddisfatto che vede risolto un problema domestico senza alcuno stress."</p>
                </div>
            </div>
        </div>
    </div>

    <div class="modal fade" id="modalLuca" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header pb-5"><h5 class="modal-title w-100 text-center">Devis Mosca</h5><button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button></div>
                <div class="modal-body text-center px-4 pb-4">
                    <img src="<%=request.getContextPath()%>/risorse/img/devis.jpeg" class="modal-img mb-3">
                    <p class="fs-5">"Il mio obiettivo in Mastro Casa è far sì che la complessità del codice si trasformi in un'interfaccia
                     di estrema semplicità per l'utente. Gestisco l'architettura della piattaforma assicurando che il matching 
                     tra cliente e artigiano sia istantaneo e basato su algoritmi di reale qualità.Ma la mia priorità assoluta è 
                     la sicurezza: proteggere i vostri dati e garantire transazioni sicure è il pilastro su cui ho costruito 
                     ogni riga di questo software. Non stiamo solo scrivendo codice, stiamo costruendo un ponte digitale basato 
                     sulla stabilità e sulla fiducia."</p>
                </div>
            </div>
        </div>
    </div>

    <div class="modal fade" id="modalSara" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header pb-5"><h5 class="modal-title w-100 text-center">Davide Latina</h5><button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button></div>
                <div class="modal-body text-center px-4 pb-4">
                    <img src="<%=request.getContextPath()%>/risorse/img/davide_latina.png" class="modal-img mb-3">
                    <p class="fs-5">"In Mastro Casa, il mio compito non è solo far conoscere l'app, ma dare voce alla community 
                    di professionisti e famiglie che la abitano. Mi occupo di trasmettere l'identità del nostro brand: 
                    un mix di calore umano e innovazione.Credo fermamente che il marketing debba essere trasparente come 
                    i nostri servizi. Per questo lavoro ogni giorno per far capire che dietro ogni 'Mastro' 
                    c'è una storia di competenza certificata, e dietro ogni cliente c'è una casa che merita rispetto. 
                    Costruire relazioni durature tra le persone è ciò che rende il mio lavoro davvero speciale."</p>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>