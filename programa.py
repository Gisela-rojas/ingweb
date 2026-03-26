print("=== PROGRAMA DE OPERACIONES ===")

# Entrada de datos
a = int(input("Ingrese numero 1: "))
b = int(input("Ingrese numero 2: "))
n = int(input("Ingrese numero factorial: "))

# Multiplicación
multiplicacion = a * b
print("Multiplicacion:", multiplicacion)

# Suma de cuadrados (1 a 5)
suma = 0
for i in range(1, 6):
    suma += i * i
print("Suma de cuadrados (1-5):", suma)

# Factorial
factorial = 1
for i in range(1, n + 1):
    factorial *= i
print("Factorial:", factorial)

print("Fibonacci:")
a, b = 0, 1
for i in range(10):
    print(a, end=" ")
    a, b = b, a + b