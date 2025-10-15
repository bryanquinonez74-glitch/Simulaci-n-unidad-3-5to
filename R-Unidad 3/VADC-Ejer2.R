# -----------------------------------------
# Variable Aleatoria Continua - RStudio
# -----------------------------------------

# 1️⃣ Generar 1000 valores uniformes [0,1]
n <- 1000
valores <- runif(n, min = 0, max = 1)

# 2️⃣ Definir intervalos (10)
num_intervalos <- 10
breaks <- seq(0, 1, length.out = num_intervalos + 1)

# 3️⃣ Calcular frecuencias
frecuencias <- hist(valores, breaks = breaks, plot = FALSE)$counts

# 4️⃣ Etiquetas para el BarPlot
etiquetas <- paste0("[", head(breaks, -1), "-", tail(breaks, -1), ")")

# 5️⃣ Graficar
barplot(frecuencias, names.arg = etiquetas, col = "skyblue", border = "black",
        xlab = "Intervalos", ylab = "Frecuencia",
        main = "Distribución de Variable Aleatoria Continua - Uniforme [0,1]",
        las=2)  # las=2 para rotar etiquetas

# 6️⃣ Opcional: probabilidad empírica
prob_empirica <- frecuencias / n
prob_empirica
