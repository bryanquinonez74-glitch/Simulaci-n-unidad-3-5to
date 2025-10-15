# ------------------------------------------
# Simulación de una Variable Aleatoria Discreta
# Ejemplo: Lanzamiento de un Dado
# ------------------------------------------

# 1️⃣ Definir los valores posibles de la variable aleatoria
valores <- 1:6  # {1, 2, 3, 4, 5, 6}

# 2️⃣ Definir las probabilidades asociadas a cada valor
# En un dado justo, todas las probabilidades son iguales
probabilidades <- rep(1/6, 6)

# 3️⃣ Simular 1000 lanzamientos del dado
set.seed(123)  # semilla para reproducibilidad
lanzamientos <- sample(valores, size = 1000, replace = TRUE, prob = probabilidades)

# 4️⃣ Calcular la frecuencia observada de cada valor
frecuencias <- table(lanzamientos)
frecuencias

# 5️⃣ Calcular la probabilidad empírica (frecuencia relativa)
prob_empirica <- prop.table(frecuencias)
prob_empirica

# 6️⃣ Mostrar resultados en consola
cat("Media observada:", mean(lanzamientos), "\n")
cat("Varianza observada:", var(lanzamientos), "\n")

# 7️⃣ Gráfica de distribución de frecuencias
barplot(
  frecuencias,
  main = "Distribución de una Variable Aleatoria Discreta (Dado)",
  xlab = "Valor del Dado",
  ylab = "Frecuencia",
  col = "skyblue",
  border = "darkblue"
)

# 8️⃣ Agregar líneas de texto con las probabilidades empíricas
text(
  x = 1:6,
  y = frecuencias + 10,
  labels = round(prob_empirica, 3),
  col = "black"
)

