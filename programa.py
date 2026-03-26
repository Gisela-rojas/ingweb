a = int(input("Ingrese número 1: "))
b = int(input("Ingrese número 2: "))
n = int(input("Ingrese número factorial: "))

print("Multiplicación:", a*b)

suma = 0
for i in range(1,6):
    suma += i*i
print("Suma cuadrados:", suma)

fact = 1
for i in range(1,n+1):
    fact *= i
print("Factorial:", fact)