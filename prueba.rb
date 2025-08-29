#Programa para recopilar y mostrar datos del usuario.
puts "Cual es tu nombre?"
nombre = gests.chomp 

puts "¿Cuantos años tienes?"
edad = gets.chomp.to_i

puts "¿Cual es tu promedio?"
promdeio = gests.chomp.to_f

puts "-----Resultado-----"
puts "Hola, #{nombre}!"
puts "Tienes #{edad} años y tu promedio es #{promedio}"
|
if promedio >= 5.0
  puts "¡Estas aprobado!"
else 
  puts "Necesitas mejorar tu promedio"
end
