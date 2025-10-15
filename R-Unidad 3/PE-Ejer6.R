# === Generador de Distribución Normal (Box-Muller) ===

box_muller <- function(media, desviacion, cantidad) {
  valores <- numeric(cantidad)
  for (i in 1:cantidad) {
    u1 <- runif(1)
    u2 <- runif(1)
    z <- sqrt(-2 * log(u1)) * cos(2 * pi * u2)
    valores[i] <- media + desviacion * z
  }
  return(valores)
}

# Entrada de datos
media <- as.numeric(readline("Ingrese la media (μ): "))
desviacion <- as.numeric(readline("Ingrese la desviación estándar (σ): "))
cantidad <- as.integer(readline("Ingrese la cantidad de números: "))

# Generación
valores <- box_muller(media, desviacion, cantidad)

# Mostrar valores
cat("\nNúmeros generados:\n")
print(round(valores, 4))

# Histograma
hist(valores,
     breaks = 10,
     col = "skyblue",
     border = "black",
     main = "Distribución Normal (Box-Muller)",
     xlab = "Valor",
     ylab = "Frecuencia")
