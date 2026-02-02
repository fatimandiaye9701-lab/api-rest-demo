# test-api.ps1 - Script de test complet pour l'API REST Produits

Write-Host "==========================================" -ForegroundColor Cyan
Write-Host "📊 TEST COMPLET API REST PRODUITS" -ForegroundColor Yellow
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host ""

$BASE_URL = "http://localhost:8080"
$API_PATH = "/api/produits"
$FULL_URL = "$BASE_URL$API_PATH"

# Fonction pour afficher les résultats
function Show-Response {
    param(
        [string]$Description,
        [string]$Response
    )
    
    Write-Host "`n$Description" -ForegroundColor Green
    Write-Host "-" * 40 -ForegroundColor Gray
    if ($Response -match '^{') {
        # Essayez de formatter le JSON si possible
        try {
            $json = $Response | ConvertFrom-Json
            $Response = $json | ConvertTo-Json -Depth 10
        } catch {}
    }
    Write-Host $Response -ForegroundColor White
    Write-Host "=" * 40 -ForegroundColor Gray
}

# 1. Test de santé de l'API
Write-Host "1. 🩺 Test de santé de l'API..." -ForegroundColor Yellow
$response = curl -s -X GET "$BASE_URL/api/health"
Show-Response "GET /api/health" $response

# 2. Liste des produits
Write-Host "2. 📋 Liste des produits..." -ForegroundColor Yellow
$response = curl -s -X GET $FULL_URL
Show-Response "GET /api/produits" $response

# 3. Produit spécifique
Write-Host "3. 🔍 Produit #1..." -ForegroundColor Yellow
$response = curl -s -X GET "$FULL_URL/1"
Show-Response "GET /api/produits/1" $response

# 4. Produit inexistant
Write-Host "4. ❌ Produit inexistant (404)..." -ForegroundColor Yellow
$response = curl -s -X GET "$FULL_URL/999"
Show-Response "GET /api/produits/999" $response

# 5. Créer un produit valide
Write-Host "5. ✨ Créer produit valide..." -ForegroundColor Yellow
$body = '{
  "nom": "Tablette Android",
  "description": "Tablette 10 pouces",
  "prix": 299.99,
  "stock": 25
}'
$response = curl -s -X POST $FULL_URL -H "Content-Type: application/json" -d $body
Show-Response "POST /api/produits (valide)" $response

# 6. Créer produit invalide
Write-Host "6. ⚠️ Créer produit invalide..." -ForegroundColor Yellow
$body = '{
  "nom": "",
  "prix": -10
}'
$response = curl -s -X POST $FULL_URL -H "Content-Type: application/json" -d $body
Show-Response "POST /api/produits (invalide)" $response

# 7. Mettre à jour un produit
Write-Host "7. 🔄 Mettre à jour produit #1..." -ForegroundColor Yellow
$body = '{
  "nom": "Laptop Gaming Pro",
  "description": "Mis à jour",
  "prix": 1499.99,
  "stock": 5
}'
$response = curl -s -X PUT "$FULL_URL/1" -H "Content-Type: application/json" -d $body
Show-Response "PUT /api/produits/1" $response

# 8. Supprimer un produit
Write-Host "8. 🗑️ Supprimer produit #3..." -ForegroundColor Yellow
$response = curl -s -X DELETE "$FULL_URL/3"
Show-Response "DELETE /api/produits/3" $response

# 9. Liste finale
Write-Host "9. 📊 Liste finale..." -ForegroundColor Yellow
$response = curl -s -X GET $FULL_URL
Show-Response "GET /api/produits (final)" $response

Write-Host "`n==========================================" -ForegroundColor Cyan
Write-Host "✅ TESTS TERMINÉS" -ForegroundColor Green
Write-Host "==========================================" -ForegroundColor Cyan