<?php
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $nombre = htmlspecialchars($_POST["nombre"]);
    $email = htmlspecialchars($_POST["email"]);
    $asunto = htmlspecialchars($_POST["asunto"]);
    $mensaje = htmlspecialchars($_POST["mensaje"]);

    $destinatario = "sinaihernandez208@gmail.com";
    $asuntoCorreo = "Nuevo mensaje de contacto: " . $asunto;
    $cuerpo = "Has recibido un nuevo mensaje desde el formulario de contacto:\n\n";
    $cuerpo .= "Nombre: $nombre\n";
    $cuerpo .= "Correo: $email\n";
    $cuerpo .= "Mensaje:\n$mensaje\n";

    $headers = "From: $email";

    if (mail($destinatario, $asuntoCorreo, $cuerpo, $headers)) {
        echo "<h2>✅ Mensaje enviado con éxito. ¡Gracias por contactarnos!</h2>";
    } else {
        echo "<h2>❌ Hubo un error al enviar el mensaje. Intenta de nuevo.</h2>";
    }
}
?>
