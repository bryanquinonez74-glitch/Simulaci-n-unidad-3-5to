# MÉTODO DE COMPOSICIÓN EN R

metodo_composicion <- function(p, n) {
  resultados <- numeric(n)
  for (i in 1:n) {
    u <- runif(1)
    if (u < p) {
      x <- runif(1) # Uniforme(0,1)
    } else {
      u2 <- runif(1)
      x <- -log(1 - u2) # Exponencial(λ=1)
    }
    resultados[i] <- x
  }
  return(resultados)
}

# Programa principal
cat("=== MÉTODO DE COMPOSICIÓN ===\n")
p <- as.numeric(readline("Probabilidad p (0-1): "))
n <- as.integer(readline("Número de muestras: "))

datos <- metodo_composicion(p, n)

cat("\nValores generados:\n")
for (i in 1:n) {
  cat(sprintf("X%d = %.4f\n", i, datos[i]))
}

# Gráfico
plot(datos, type = "o", col = "blue", pch = 16,
     main = "Método de Composición",
     xlab = "Número de muestra", ylab = "Valor generado")
