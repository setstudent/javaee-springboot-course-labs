document.addEventListener('DOMContentLoaded', function() {
    var button = document.getElementById('bt1');
    button.addEventListener('click', function(){
        triggerAlert(this);
    });
});
function triggerAlert(em) {
            alert('Hey ' + em.getAttribute('data-name'));
}