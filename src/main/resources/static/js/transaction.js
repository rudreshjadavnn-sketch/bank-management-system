document.addEventListener("DOMContentLoaded", function () {

    const form = document.querySelector("form");

    if (!form) return;

    form.addEventListener("submit", function (e) {

        const amountField =
            document.querySelector("[name='amount']");

        if (!amountField) return;

        const amount = parseFloat(amountField.value);

        if (isNaN(amount) || amount <= 0) {

            alert("Amount must be greater than zero.");

            e.preventDefault();

            return;
        }

    });

});