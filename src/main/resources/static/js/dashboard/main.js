function previewImage(event, imgId) {
    const output = event.target.files[0]
    document.getElementById(imgId).src = URL.createObjectURL(output)
}