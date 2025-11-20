function show(){
   alert("show() Hello jQuery");
}
function start(){
   $("button").click(show);     
}
$(document).ready(start);