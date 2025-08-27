def linear_search(arr, x, n):
  for i in range(n):
    # Jika elemen ditemukan
    if arr[i] == x:
      return i

  # Jika elemen tidak ditemukan
  return -1

# Contoh penggunaan
arr = [1, 3, 5, 7, 9, 11, 13, 15]
x = 2
n = len(arr)

index = linear_search(arr, x, n)

if index == -1:
  print("Elemen tidak ditemukan")
else:
  print(f"Elemen ditemukan di indeks {index}")
