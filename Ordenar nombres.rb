nombres = []

puts "¿Cuántos nombres quieres ingresar?"
cantidad = gets.chomp.to_i

cantidad.times do |i|
print "Nombre #{i+1}:"
nombres << gets.chomp
end

puts "\nNombres ordenados alfabeticamente:"
puts nombres.sort
