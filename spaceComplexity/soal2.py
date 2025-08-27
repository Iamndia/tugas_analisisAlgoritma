def binary_search(arr, x, start, end):
  
  if start > end:
    return -1

  # Hitung indeks tengah
  middle = (start + end) // 2

  # Jika elemen ditemukan di tengah
  if arr[middle] == x:
    return middle

  # Jika elemen lebih kecil dari elemen tengah
  elif x < arr[middle]:
    return binary_search(arr, x, start, middle - 1)

  # Jika elemen lebih besar dari elemen tengah
  else:
    return binary_search(arr, x, middle + 1, end)

# Contoh penggunaan
arr = [1, 3, 5, 7, 9, 11, 13, 15]
x = 11
start = 0
end = len(arr) - 1

index = binary_search(arr, x, start, end)

if index == -1:
  print("Elemen tidak ditemukan")
else:
  print(f"Elemen ditemukan di indeks {index}")
