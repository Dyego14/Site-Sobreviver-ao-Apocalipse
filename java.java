// Número inicial
let numero = 0;
const contadorElemento = document.getElementById("contador");

// Função que aumenta o contador
function aumentarContador() {
    numero++;
    contadorElemento.textContent = numero;
}

// Aumenta a cada 1 segundo (1000 ms)
setInterval(aumentarContador, 1000);