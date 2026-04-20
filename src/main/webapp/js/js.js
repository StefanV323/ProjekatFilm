function prikaziLozinku() {
    const lozinka = document.getElementById("lozinka");
    if (lozinka.type === "password") {
        lozinka.type = "text";
    } else {
        lozinka.type = "password";
    }
}

function prikaziLozinkuRegister() {
    const lozinkaRegister = document.getElementById("lozinkaRegister");
    const confirmLozinkaRegister = document.getElementById("lozinkaConfirmRegister");
    if (lozinkaRegister.type === "password") {
        lozinkaRegister.type = "text";
        confirmLozinkaRegister.type = "text";
    } else {
        lozinkaRegister.type = "password";
        confirmLozinkaRegister.type = "password";
    }
}