document.addEventListener("DOMContentLoaded", function () {
    document.getElementById("myform").addEventListener("submit", function (event) {        
        var rs = confirm("Do you want to submit the form?");
        if(!rs) {
            event.preventDefault();
        }
    });
});
