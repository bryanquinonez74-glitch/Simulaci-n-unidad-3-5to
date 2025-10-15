# ==========================================
# MÉTODO DE CONVOLUCIÓN
# Suma de dos variables aleatorias discretas
# ==========================================

# Número de simulaciones
n <- as.integer(readline("Ingrese el número de simulaciones: "))

1# Variable X ~ Uniforme discreta {1, 2, 3, 4, 5, 6}
X <- sample(1:6, n, replace = TRUE)

# Variable Y ~ Binomial(n=5, p=0.5)
Y <- rbinom(n, size = 5, prob = 0.5)

# Convolución: Z = X + Y
Z <- X + Y

# Frecuencias de Z
frecuencias <- table(Z)

# Mostrar resultados
cat("\nDistribución de la suma Z = X + Y\n")
print(frecuencias)

# Gráfica de resultados
barplot(frecuencias,
        main = "Método de Convolución (Uniforme + Binomial)",
        xlab = "Valores posibles de Z",
        ylab = "Frecuencia observada",
        col = "lightgreen",
        border = "black")

# Promedios esperados
cat("\nMedia aproximada de X:", mean(X))
cat("\nMedia aproximada de Y:", mean(Y))
cat("\nMedia de Z (X+Y):", mean(Z), "\n")
