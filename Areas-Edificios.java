// Obtener elementos
const modal = document.getElementById("modal");
const modalImg = document.getElementById("imagen-grande");
const captionText = document.getElementById("caption");
const span = document.getElementById("cerrar");

// Selecciona todas las imágenes dentro de las tarjetas
const imagenes = document.querySelectorAll(".tarjeta img");

// Cuando se hace clic en una imagen
imagenes.forEach(img => {
  img.addEventListener("click", () => {
    modal.style.display = "block";
    modalImg.src = img.src;
    captionText.innerHTML = img.alt;
  });
});

// Cuando se cierra el modal
span.onclick = function() {
  modal.style.display = "none";
}
