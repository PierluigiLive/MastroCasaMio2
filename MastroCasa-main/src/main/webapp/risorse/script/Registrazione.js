let currentStep = 1;
let userType = -1; 
let professioneSelezionata = null;

function updateProgress(){
	let totalSteps = (userType === utenteBase) ? 3 : 4;
	let percent = (currentStep / totalSteps) * 100;
	$("#progressBar").css("width", percent + "%");
}

// NEXT
$(".next").click(function(){
	

    if(currentStep === 1){
        if(!validateEmailPassword()){
            return;
        }
    }
    if(currentStep === 3){
        if(!validateUserData()){
            return;
        }
    }
	
	if(currentStep === 3 && userType === utenteBase){
		$("#registerForm").submit();
		return;
	}
	
	if( currentStep != 2 || userType != -1  ){
		
		$("#step"+currentStep).hide();
		currentStep++;
		$("#step"+currentStep).show();
		updateProgress();			
	}
	
});

// PREV
$(".prev").click(function(){
	$("#step"+currentStep).hide();
	currentStep--;
	$("#step"+currentStep).show();
	updateProgress();
});

// SET USER TYPE
function setUserType(type,btn){
	userType = type;
	$("#userType").val(type);
	$(".btn-type").removeClass("active");
	btn.classList.add("active");
	updateProgress();
}

// PROFESSIONI
$(".prof-btn").click(function(){

	let wasActive = false;

	if($(this).hasClass("active")){
		wasActive = true;
	}

	$(".prof-btn").removeClass("active");

	if(!wasActive){
		$(this).addClass("active");
		professioneSelezionata = $(this).data("prof");
		$("#professione").val(professioneSelezionata);
	}else{
		professioneSelezionata = null;
		$("#professione").val("");
	}

});


$(".prof-btn").on('click', function(){
    let sub = $(this).parent().children(".subprof-container");

    if(sub.is(":visible")){
        sub.slideUp(300);
    } else {
        sub.css("display", "flex").hide().slideDown(300);
    }
});

$(".select-all-button").on('click', function(){

    let sub = $(this).parent().find(".subprof-checkbox");

    sub.prop("checked", true);

});


// FORM SUBMIT
$("#registerForm").submit(function(e){
	if(userType === utenteProf && $("input[type='checkbox']:checked").length == 0){
		e.preventDefault();
		showError("check", "Selezionare almeno una professione")
	}
});


function updateProgress(clienteFinish=false){

	if(clienteFinish){
	
		$("#progressBar").css("width","100%");
	
		return;
	
	}
	
	let percent;
	
	if(userType === utenteBase){
	
		percent = (currentStep / 3) * 100;
		
	}else{
	
		percent = (currentStep / 4) * 100;

	}

	$("#progressBar").css("width", percent + "%");

}


$("#email").on('input', function(){
    hideError("email")
});
$("#pass").on('input', function(){
    hideError("pass")
});

$("#nome").on('input', function(){
    hideError("nome")
});
$("#cognome").on('input', function(){
    hideError("cognome")
});
$("#data").on('input', function(){
    hideError("data")
});
$("#tel").on('input', function(){
    hideError("tel")
});
$("#cf").on('input', function(){
    hideError("cf")
});


function validateUserData() {
    let nome = $("#nome").val().trim();
    let cognome = $("#cognome").val().trim();
    let data_nascita = $("#data").val().trim();
    let telefono = $("#tel").val().trim();
    let cf = $("#cf").val();

    let isValid = true;

    // Controllo nome e cognome
    if (nome === "") {
        showError("nome", "Inserisci il tuo nome");
        isValid = false;
    }
    if (cognome === "") {
        showError("cognome", "Inserisci il tuo cognome");
        isValid = false;
    }

    // Controllo data di nascita
    if (data_nascita === "") {
        showError("data", "Inserisci la data di nascita");
        isValid = false;
    } else {
		let today = new Date();
		let birthDate = new Date(data_nascita);
		if (birthDate > today) {
		    showError("data", "Data di nascita non valida");
		    isValid = false;
		} else {
		    let age = today.getFullYear() - birthDate.getFullYear();
		    let m = today.getMonth() - birthDate.getMonth();
		    if (m < 0 || (m === 0 && today.getDate() < birthDate.getDate())) {
		        age--;
		    }
		    if (age < 18) {
		        showError("data", "Devi essere maggiorenne (18+ anni)");
		        isValid = false;
		    }
		}
    }

    // Controllo telefono (solo numeri e almeno 8 cifre)
    let phoneRegex = /^[0-9]{10,}$/;
    if (!phoneRegex.test(telefono)) {
        showError("tel", "Telefono non valido (10 cifre, solo numeri)");
        isValid = false;
    }

    // Controllo codice dropdown o checkbox (esempio)
    if (cf === "") {
        showError("cf", "Inserisci il tuo Codice Fiscale");
        isValid = false;
    }
	else{
		let cfRegex = /^[A-Z0-9]{16}$/i;
		if (!cfRegex.test(cf)) {
		    showError("cf", "Codice Fiscale non valido");
		    isValid = false;
		}
	}

    return isValid;
}

	
function validateEmailPassword() {
    let email = $("#email").val().trim();
    let password = $("#pass").val().trim();

    let isValid = true;


    if (email === "") {
        showError("email", "Campo Email vuoto");
        isValid = false;
    }

    if (password === "") {
        showError("pass", "Campo password vuoto");
        isValid = false;
    }

    if (!isValid) return false;

    // Controllo formato email
    let emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(email)) {
        showError("email", "Email non valida");
        isValid = false;
    }

    if (!validatePassword(password)) {
        isValid = false;
    }

    return isValid;
}
	

function validatePassword(password) {

    let maiuscoleCounter = 0;
    let minuscoleCounter = 0;
    let simboliCounter = 0;
    let numeriCounter = 0;

    let valid = true;
	let msg = "";
	
    if (password.length < 8) {
        msg += "Password troppo corta (min 8 caratteri)<br>";
        valid = false;
    }

    for (let c of password) {

        if (c === " "){
            msg += "La password non può contenere spazi<br>";
            valid = false;
        }

        if (c >= 'A' && c <= 'Z') {
            maiuscoleCounter++;
        }
        else if (c >= 'a' && c <= 'z') {
            minuscoleCounter++;
        }
        else if (c >= '0' && c <= '9') {
            numeriCounter++;
        }
        else {
            simboliCounter++;
        }
    }

    if (maiuscoleCounter === 0) {
        msg += "Serve almeno 1 lettera maiuscola<br>";
        valid = false;
    }

    if (minuscoleCounter === 0) {
        msg += "Serve almeno 1 lettera minuscola<br>";
        valid = false;
    }

    if (numeriCounter === 0) {
        msg += "Serve almeno 1 numero<br>";
        valid = false;
    }

    if (simboliCounter === 0) {
        msg += "Serve almeno 1 simbolo speciale (#, !, @, ...)<br>";
        valid = false;
    }

	if(!valid){
		showError("pass", msg);
	}
	
    return valid;
}



function showError(inputId, message){
    $("#" + inputId + "Error").html(message).show();
    $("#" + inputId).addClass("input-error");
}

function hideError(inputId){
    $("#" + inputId + "Error").hide(300);
    $("#" + inputId).removeClass("input-error");
}

