<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Errore di Connessione - Mastro Casa</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
	<link rel="stylesheet" href="<%=request.getContextPath()%>/risorse/css/ErrorPages.css?v=<%=System.currentTimeMillis()%>">
</head>
<body>

	<div class="container error-container">
        <div class="row justify-content-center">
            <div class="col-12 d-flex justify-content-center">
                
                <div class="error-card">
                    <div class="db-icon-wrapper">
                        <i class="fas fa-server db-icon"></i>
                    </div>
                    
                    <h1 class="error-title">DATABASE OFFLINE</h1>
                    <p class="error-text">
                        Non siamo riusciti a stabilire una connessione sicura con i nostri sistemi di archiviazione. 
                        Il team tecnico è stato notificato.
                    </p>

                    <%-- Area tecnica discreta --%>
                    <div class="mb-4">
                        <span class="badge" style="background: var(--brand-primary); color: var(--accent-orange-light); font-weight: 400; padding: 8px 15px;">
                            Status Code: 500 | Database Connection Refused
                        </span>
                    </div>

                    <div class="d-flex flex-column flex-sm-row justify-content-center gap-3">
                        <a href="javascript:location.reload()" class="btn btn-primary-custom">
                            <i class="fas fa-redo me-2"></i> Riprova Ora
                        </a>
                        <a href="<%=request.getContextPath()%>/" class="btn btn-outline-custom">
                            Torna alla Home
                        </a>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>