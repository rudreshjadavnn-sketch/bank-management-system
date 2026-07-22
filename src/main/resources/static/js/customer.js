document.addEventListener("DOMContentLoaded", function () {

    const form = document.querySelector("form");

    if (!form) return;

    form.addEventListener("submit", function (e) {

        const customerCode =
            document.querySelector("[name='customerCode']").value.trim();

        const fullName =
            document.querySelector("[name='fullName']").value.trim();

        const phone =
            document.querySelector("[name='phone']").value.trim();

        const email =
            document.querySelector("[name='email']").value.trim();

        if (customerCode === "") {
            alert("Customer Code is required.");
            e.preventDefault();
            return;
        }

        if (fullName === "") {
            alert("Full Name is required.");
            e.preventDefault();
            return;
        }

        if (!/^[0-9]{10}$/.test(phone)) {
            alert("Enter a valid 10-digit mobile number.");
            e.preventDefault();
            return;
        }

        if (email !== "" &&
            !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {

            alert("Enter a valid email address.");
            e.preventDefault();
            return;
        }

    });

});