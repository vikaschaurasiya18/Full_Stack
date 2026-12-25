let heading = document.querySelector("h2");
heading.innerText = heading.innerText+" from Apna College students";


let divs = document.querySelectorAll("div");
console.log(divs);
let idx = 1;
for(let div of divs){
    div.innerText = `Unique Text ${idx+1}`;
    idx++;
}