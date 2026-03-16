$(document).ready(function(){

    $("#email").on("input", function(){
        hideError("email");
    });

    $("#pass").on("input", function(){
        hideError("pass");
    });

    $("form").on("submit", function(e){
        if(!validateEmailPassword()){
            e.preventDefault();
        }
    });

});
	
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
