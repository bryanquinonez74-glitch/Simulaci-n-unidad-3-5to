# Prueba Chi-Cuadrado manual en R

cat("=== Prueba Chi-Cuadrado (χ²) ===\n")

# Ingresar datos
observados <- c(2, 4, 5, 3, 6)
esperados  <- c(4, 4, 4, 4, 4)

# Calcular estadístico
chi_cuadrado <- sum((observados - esperados)^2 / esperados)
gl <- length(observados) - 1

# Valor crítico (α = 0.05)
valor_critico <- qchisq(0.95, df = gl)

# Resultado
cat("χ² calculado:", round(chi_cuadrado, 4), "\n")
cat("Grados de libertad:", gl, "\n")
cat("Valor crítico (α=0.05):", round(valor_critico, 4), "\n")

if (chi_cuadrado < valor_critico) {
  cat("✅ Se acepta H₀ (no hay diferencia significativa)\n")
} else {
  cat("❌ Se rechaza H₀ (existe diferencia significativa)\n")
}
