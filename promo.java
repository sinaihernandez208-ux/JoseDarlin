function abrirModal(elemento) {
  let modal = document.getElementById("miModal");
  let modalImg = document.getElementById("imgModal");
  let nombre = document.getElementById("nombreModal");
  let frase = document.getElementById("fraseModal");

  let img = elemento.querySelector("img").src;
  let nom = elemento.querySelector("h3").innerText;
  let txt = elemento.querySelector("p").innerText;

  modal.style.display = "block";
  modalImg.src = img;
  nombre.innerText = nom;
  frase.innerText = txt;
}

function cerrarModal() {
  document.getElementById("miModal").style.display = "none";
}
