document.addEventListener("DOMContentLoaded", function () {

    const form = document.querySelector("form");

    if (!form) return;

    form.addEventListener("submit", function (e) {

        const accountNumber =
            document.querySelector("[name='accountNumber']").value.trim();

        const branch =
            document.querySelector("[name='branch']").value.trim();

        const balance =
            document.querySelector("[name='balance']").value;

        if (accountNumber === "") {
            alert("Account Number is required.");
            e.preventDefault();
            return;
        }

        if (branch === "") {
            alert("Branch is required.");
            e.preventDefault();
            return;
        }

        if (balance === "" || Number(balance) < 0) {
            alert("Enter a valid opening balance.");
            e.preventDefault();
            return;
        }

    });

});