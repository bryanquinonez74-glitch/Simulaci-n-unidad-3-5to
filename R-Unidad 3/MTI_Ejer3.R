# Parámetro lambda
lambda <- 0.5  # puedes cambiarlo

# Número de simulaciones
n <- 1000

# Generar números aleatorios usando transformada inversa
set.seed(123)
u <- runif(n)  # uniforme [0,1)
x <- -log(1-u)/lambda

# Mostrar algunos números generados
head(x, 10)
mean(x)

# Graficar histograma
hist(x, breaks=20, col="skyblue", border="black",
     main="Distribución Exponencial - Transformada Inversa",
     xlab="Valor", ylab="Frecuencia")
