/* The regular form remains available if SweetAlert cannot load. */
if (window.Swal) {
    const form = document.getElementById("gator-logout-form");
    const fallback = document.getElementById("gator-logout-fallback");
    fallback.hidden = true;
    Swal.fire({
        titleText: document.getElementById("gator-logout-title").textContent,
        icon: "question",
        showCancelButton: true,
        confirmButtonText: document.getElementById("gator-logout-confirm").textContent,
        cancelButtonText: document.getElementById("gator-logout-cancel").textContent,
        focusCancel: true,
        allowOutsideClick: false
    }).then(result => {
        if (result.isConfirmed) {
            form.requestSubmit();
        } else {
            window.location.assign(document.getElementById("gator-logout-cancel").href);
        }
    }).catch(() => { fallback.hidden = false; });
}
