let heading = document.querySelector("h2");
let appendedString = " from Apna College students";
heading.innerText = heading.innerText+appendedString;

let divs = document.querySelectorAll(".box");
console.log(divs);

divs[0].innerText = "new unique 1";
divs[1].innerText = "new unique 2";
divs[2].innerText = "new unique 3";
