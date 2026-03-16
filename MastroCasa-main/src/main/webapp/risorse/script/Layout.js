let pathHome;
let pathRegistrazione;
let pathLogin;


function loadNavbar(location){
	pathHome = '/home';
    pathRegistrazione = '/registrazione';
    pathLogin = '/login';
    
    if(location == 'Home'){
        pathHome = '#';
    }
    else if(location == 'Registrazione'){
		pathRegistrazione = '/#';
    }
    else if(location == 'Login'){
		pathLogin = './#';
    }
    
    $('body').prepend(`
		<nav class="navbar navbar-expand-lg navbar-custom sticky-top">
		    <div class="container">
		        <a class="navbar-brand fw-bold fs-3" ><img src="${contextPath}>/risorse/img/logo/logo_casa.png" alt="Logo"></a>
		        
		        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
		            <span class="navbar-toggler-icon"></span>
		        </button>

		        <div class="collapse navbar-collapse" id="navbarNav">
		            <ul class="navbar-nav me-auto">
		                <li class="nav-item"><a class="nav-link" href="#"><i class="fas fa-th-large me-1"></i> Servizi</a></li>
		                <li class="nav-item"><a class="nav-link" href="#">Lavora con noi <span class="badge-tasker">Mastro</span></a></li>
		            </ul>
		            
		            <ul class="navbar-nav">
		                <li class="nav-item dropdown">
		                    <a class="nav-link dropdown-toggle fs-5" href="#" id="aliMenu" role="button" data-bs-toggle="dropdown">
		                        <i class="fas fa-user-circle fa-lg me-1"></i> Account
		                    </a>
		                    <div class="dropdown-menu dropdown-menu-end dropdown-menu-ali">
		                        <h6 class="fw-bold mb-3">Benvenuto su Mastro Casa!</h6>
		                        <a href="${contextPath}${pathRegistrazione}" class="btn-reg-navbar">Iscriviti</a>
		                        <a href="${contextPath}${pathLogin}" class="btn-log-navbar">Accedi</a>
		                        <hr class="my-3">
		                        <a class="dropdown-item py-2" href="#"><i class="fas fa-briefcase me-2"></i>I miei ordini</a>
		                        <a class="dropdown-item py-2" href="#"><i class="fas fa-heart me-2"></i>Preferiti</a>
		                        <a class="dropdown-item py-2" href="#"><i class="fas fa-cog me-2"></i>Impostazioni</a>
		                    </div>
		                </li>
		            </ul>
		        </div>
		    </div>
		</nav>

        `);

}


function loadFooter(location){

	pathHome = '/home';
	pathRegistrazione = '/registrazione';
	pathLogin = '/login';

	if(location == 'Home'){
	    pathHome = '#';
	}
	else if(location == 'Registrazione'){
		pathRegistrazione = '/#';
	}
	else if(location == 'Login'){
		pathLogin = './#';
	}
    
    $('body').append(`	    <footer class="footer-custom pt-5 pb-4">
	    <div class="container">
	        <div class="row">

	            <div class="col-md-4 mb-4">
	                <h5 class="fw-bold">Mastro Casa</h5>
	                <p class="small">Trova professionisti affidabili per ogni lavoro domestico.</p>
	            </div>

	            <div class="col-md-4 mb-4">
	                <h6 class="fw-bold">Azienda</h6>
	                <ul class="footer-links">
	                    <li><a href="#">A proposito di noi</a></li>
	                    <li><a href="#">Lavora con noi</a></li>
	                    <li><a href="#">Termini e Privacy</a></li>
	                </ul>
	            </div>

	            <div class="col-md-4 mb-4">
	                <h6 class="fw-bold">Scopri</h6>
	                <ul class="footer-links">
	                    <li><a href="#">Diventa un Tasker</a></li>
	                    <li><a href="#">Servizi per città</a></li>
	                    <li><a href="#">Tutti i servizi</a></li>
	                </ul>
	            </div>

	        </div>

	        <hr class="footer-divider">

	        <div class="text-center small">
	            © 2026 Mastro Casa - Tutti i diritti riservati
	        </div>
	    </div>
	</footer>

    `);
    
}
/**
 * 
 */