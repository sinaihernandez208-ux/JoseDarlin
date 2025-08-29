// Seleccionamos todos los items de la galería
const galleryItems = document.querySelectorAll(".gallery-item img");
const lightbox = document.getElementById("lightbox");
const lightboxImg = document.getElementById("lightbox-img");
const closeBtn = document.querySelector(".lightbox .close");

// Cuando se hace click en una imagen → abrir modal
galleryItems.forEach(img => {
  img.addEventListener("click", () => {
    lightbox.classList.remove("hidden");
    lightboxImg.src = img.src;
  });
});

// Cerrar modal
closeBtn.addEventListener("click", () => {
  lightbox.classList.add("hidden");
});

// Cerrar modal si se hace click afuera de la imagen
lightbox.addEventListener("click", (e) => {
  if (e.target !== lightboxImg) {
    lightbox.classList.add("hidden");
  }
});
const videoItems = document.querySelectorAll(".video-item");
const lightbox = document.getElementById("video-lightbox");
const lightboxVideo = document.getElementById("lightbox-video");
const closeBtn = document.querySelector(".lightbox .close");

// Abrir video al hacer clic
videoItems.forEach(item => {
  item.addEventListener("click", () => {
    const videoUrl = item.getAttribute("data-video");
    lightboxVideo.src = videoUrl + "?autoplay=1"; 
    lightbox.classList.remove("hidden");
  });
});

// Cerrar modal
closeBtn.addEventListener("click", () => {
  lightbox.classList.add("hidden");
  lightboxVideo.src = ""; 
});

// Cerrar si se hace clic fuera del video
lightbox.addEventListener("click", (e) => {
  if (e.target !== lightboxVideo) {
    lightbox.classList.add("hidden");
    lightboxVideo.src = "";
  }
});
