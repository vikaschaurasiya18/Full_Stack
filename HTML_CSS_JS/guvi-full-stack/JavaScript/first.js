// _______________________ Chapter 1: Variables & Data Types _______________________________________________________

const student = {
    fullName : "Rahul Kumar",
    age: 24,
    CGPA: 8.2,
    isPAss: true,
};

student["fullName"] = "Rahul Sharma";

console.log(student["fullName"]);


const product = {
    productName : "Parker Jotter Standard CT Ball Pen(Black)",
    ratings: 4,
    isDeal: true,
    discountedPrice: "270",
    orginialPrice: "285",
    offer: "5%",
};


console.log(product);

const profile = {
    userName: "shradhakhapra",
    isFollow: true,
    posts: 195,
    followers: 569000,
    following: 4,
    fullName: "Shradha Khapra",

}
console.log(profile["fullName"]);
console.log(profile.userName);

//______________________ Chapter 2: Operators and Conditional Statements ____________________________________________

let a = 5;
let b = 2;

// Arithmetic Operators -----------------------
console.log("a = ", a, "& b = ", b);
console.log("a + b =", a+b);
console.log("a - b =", a-b);
console.log("a x b =", a*b);
console.log("a / b =", a/b);
console.log("a % b =", a%b);
console.log("a ** b =", a**b);

// Unary Operators -----------------------------
console.log("a =",a,"& --a = ",--a); // Pre Decrement
a--; // Post Decrement
console.log("a =",a); 
console.log("b =",b,"& ++b = ",++b); // Pre Increment 
b++; // Post increment
console.log("b =",b);

// Comparison Operators -----------------------
console.log("a==b", a==b);  //false
console.log("a!=b", a!=b);  // true
let c = 5;
let d = "5";
console.log("c==d", c==d); //true
console.log("c!=d", c!=d); //false
console.log("c===d", c===d); //false
console.log("c!==d", c!==d); //true
console.log("c>d", c>d);  //false
console.log("c<d", c<d);  //false
console.log("c>=d", c>=d);  //true
console.log("c<=d", c<=d);  //true
 
// Logical Operators --------------------------
let e = 5;
let f = 6;
cond1 = f>e;
cond2 = e<!f;
console.log("cond1 && cond2 =",cond1 && cond2);  //false
console.log("cond1 || cond2 =",cond1 || cond2);  //true
console.log("cond1 != cond2 =",cond1 != cond2);  //true
 
// Conditional Statements ---------------------------
let age = 25;
if(age >= 18){ // True
    console.log("You can Vote");
}
if(age < 18){ // True
    console.log("You can  not Vote");
}

// if Condition -------
let mode = "dark";
let color;
if(mode==="dark"){
    color = "black";
}
if(mode==="light"){
    color = "white";
}
console.log(color);

// if else Condition ------
if(mode==="dark"){
    color = "black";
}else{
    color = "white"
}
console.log(color);

let num = 10;
if(num%2===0){
    console.log(num,"is even");
}else{
    console.log(num,"is odd");
}

// if else if Condition ------
let studentAge = 19;
if(studentAge < 18){
    console.log("junior");
} else if(age>60){
    console.log("senior");
}else{
    console.log("middle");
}

let result = age >=18? "adult":"Not adult";
console.log(result);

// One time Pop-Up --------------------
// alert("Hello");  

// Prompt ---------------------------

/* let number = prompt("Enter the Number");
if(number % 5 === 0){
    console.log(number, "is a multiple of 5")
}else{
    console.log(number, "is a not a multiple of 5")
} */

/* let marks = prompt("Enter your marks out of 100");
if(marks>=80 && marks<=100){
    console.log("A");
}else if(marks>=70 && marks <=79){
    console.log("B");
}else if(marks>=60 && marks <=69){
    console.log("C");
}else if(marks>=50 && marks <=59){
    console.log("D");
}else if(marks>=0 && marks<=49){
    console.log("F");
}else{
    alert("Enter the number between 0-100");
} */

//___________________________________ Chapter 3: Loops & Strings _________________________________________________________

// For Loop ----------------------------------
/*
for(let i =1; i<=5; i++){
    console.log(i);
} */

//sum of n numbers -----------
/* let n = prompt("Enter n");
let sum = 0;
for(let i = 1; i<=n; i++){
    sum+=i;
}
console.log("Sum of 1 to ",n,"numbers is: ", sum);
*/

// While loop -------------------------
/*
let i = 1;
while(i<=5){
    console.log(i);
    i++;
} */

// Do While loop ---------------------------------
/*
let i = 1;
do{
    console.log(i);
    i++
}while(i<=5)
*/

// for-of loop -----------------------------
/*
let str = "ApnaCollege";
let size = 0;
for(let i of str){ // Iterator --> Characters
    console.log(i);
    size++;
}
console.log("Size of String =",size);
*/

// for-in loop ------------------------------

for(let i in student){
    console.log(i,":",student[i] );
}

// Print even numbers from 0 to 100 -----
console.log("All even numbers between 0-10")
for(let i = 0; i<=10; i++){
    if(i % 2 === 0){
        console.log(i);
    }
}

for(let i =0; i<=10; i+=2){
    console.log(i);
}

// Game with the Number guesing -----
/* 
let gameNumber = 25;
 let guess;
 do{
    guess = Number(prompt("Guess the Number"));
    if(guess==gameNumber){
        alert("Congrats!!! You Guessed the right Number!!!")
    }
 }while(guess!==gameNumber);
*/

// A Second Approach -----
/*
 let gameNum = 30;
 let userNum = prompt("Guess the Number");
 while(userNum!=gameNum){
    userNum = prompt("You guessed wrong number. Guess again");
 }
 alert("Congrates!!!You guessed the right number");
 */

 let str = "ApnaCollege";
 console.log(str[4]);  // char at position 4

 // Template Literals ---------------------------
 let specialString = `This is a template literate`;
 console.log(specialString);

 let obj = {
    item : "pen",
    price : 10, 
 }
 let output = `The cost of the ${obj.item} is ${obj.price} rupees.`;
 console.log(output);

 // Line Break and tab space -----------------
 let str1 = "Apna College";
 console.log(str1);
 str1 = "Apna\nCollege"; // Sends College to the next line
 console.log(str1);
 str1 = "Apna\tCollege"; // Adds a tab Space between both words
 console.log(str1);
 console.log(`Length of str1 is ${str1.length}`); // \n or \t is considered as a single char in the string even though it is made up of two elements \ and n

// String Methods -------------------------------------
let str2 = "ApnaCollege ";
console.log(str2);
console.log(`The uppercase of str2 is: ${str2.toUpperCase()}`); // Gives upperCase
console.log(`The lowercase of str2 is: ${str2.toLowerCase()}`); // Gives lowerCase
console.log(`The trim of str2 is: ${str2.trim()}`); // Removes the extra spaces from front and back
let str3 = "0123456789";
console.log(`The slice of str3 from 2-6 is: ${str3.slice(2,7)}`); // Returns the slice of the string
console.log(`The concatanation of str2 and str3 ${str2.concat(str3)}`); // adds the strings
let str4 = "Hellow";
console.log(`Replacing He with Pi in str4: ${str4.replace("He","Pi")} `); // Finds and Replace the characters
console.log(`The char at index 3 in str2: ${str2.charAt(3)}`);

// Practice Question Getting Full Name and giving the username with lowercase and string length
/* let fullName = prompt("Enter your Full Name");
let user = fullName.replaceAll(" ","").toLowerCase();
let username = "@" + user + user.length;
console.log(username); 
*/

//______________________________________ Chapter 4: Arrays in JavaScript __________________________________________________________

let marks = [97,87,78,47,35];
console.log(marks);

marks[0] = 66;

let heros = ["Tony", "Hulk", "Thor", "Spiderman"]
for(let i = 0; i<heros.length; i++){
    console.log(heros[i]);
}

for(let hero of heros){
    console.log(hero);
}
// Practice Question - find out Average marks ------------
let studentMarks = [85,97,44,37,76,60];
let total = 0;
for(let marks of studentMarks){
    total += marks;
}
let average = total/studentMarks.length;
console.log(`Average of marks: ${average}`);

// Practice Question - Find the price after applying 10% offer -------------
let prices = [250,645,300,900,50];
console.log(prices);
for(let i = 0; i<prices.length; i++){
    prices[i] = prices[i]-prices[i]*0.10;
}
console.log(prices);
// A second Approach ---------
/*
for(let i in prices){
    prices[i] = prices[i]-prices[i]*0.10;
}
console.log(prices);
*/

// Array Methods ------------------------------------------------------------------

let foodItems = ["potato", "apple", "litchi", "tomato"];
foodItems.push("chips", "burger", "paneer"); // push adds elements at the end.
console.log(foodItems);

foodItems.pop(); // Deletes the last element of the array.
console.log(foodItems);

console.log(foodItems.toString()); // Converts arrays to strings but doesn't change the orginal array;

let marvelHeros = ["Ironman", "Spiderman", "Thor"];
marvelHeros.unshift("antman"); // Adds the element in the start of the array
console.log(marvelHeros);

let val = marvelHeros.shift(); // Deleted the first element of the array
console.log(`deleted the "${val}" from marvelHeros and now the array has ${marvelHeros}`);

let dcHeros = ["Superman", "Batman"];
let finctionHeros = marvelHeros.concat(dcHeros, heros); // add the arrays element but do not affect the original arrays
console.log(finctionHeros);

console.log(finctionHeros.slice(1,5)); // Slice the array from given start to end index

let array = [0,1,2,3,4,5,6,7,8,9]
array.splice(2,2,101,102,103); // removes and add at the same time and the syntax is (strt,count,addNew,)
console.log(array);
array.splice(1,0,100); // can also add any elemnt at any position here 100 is added at index 1 and rest shifted right
console.log(array);

// Practice Question - Adding Replacing and Removing from an array --------------- 

let companies = ["Bloomberg", "Microsoft", "Uber", "Google", "IBM", "Netflix"];
companies.shift();
console.log(`(a) Deleted the first company from companies-- ${companies}`);
companies.splice(1,1,"Ola");
console.log(`(b) Replaced Uber with Ola-- ${companies}`);
companies.push("Amazon");
console.log(`(c) Added Amazon at the end--${companies}`);

// _____________________________ Chapter 5: Functions & Methods ____________________________________________________________

function myFunction(msg){
    console.log(msg);
 }
let msg = "welcome to JS World";
myFunction(msg);

function sum(n,m){
   let total = n+m;
   console.log(total);
}
sum(122,34784);

function sum2(x,y){
    let total = x+y;
    return total;
}
let val1 = sum2(3,4); 
console.log(val1);

// Arrow Function ------------------
let multArrow = (a,b) =>{
    console.log(`a = ${a} & b = ${b}`);
    console.log(`and the product of a,b is: ${a*b}`);
//    return a*b;    //- Can return the value
}
multArrow(3,4);

// Practice Question - Counting the vowels in a string --------------------

function countVowel(string){
    let arr = ["a","e","i","o","u"];
    let count =0;
    for(let char of string){
        if(arr.includes(char.toLowerCase())){
            count++
        }
    }
    console.log(count);
}
countVowel("Apna College");

// Practice Question - Create an arrow function for the above task --------------------

const vowels = (string) => {
    let arr = ["a","e","i","o","u"];
    let count = 0;
    for(let char of string){
        if(arr.includes(char.toLowerCase())){
            count++
        }
    }
    return count;
}

let count = vowels("Tony Stark");
console.log(count);

// foreach Method -----------------------------------------------------
// (also called Higher Order Funtions because it can function as a parameter or return a function)

let arr1 = ["Pune", "Mumbai", "Delhi"];
arr1.forEach((val, idx, arr1) => {  // runs like a loop and run for every index of the array arr[]
    console.log(val.toUpperCase(), idx, arr1);
});

// Practice Question - using foreach print the square of a given array --------------

let arr2 = [0,1,2,3,4,5,6,7,8,9];
arr2.forEach((val, idx) => {
    console.log(`${idx}^2 = ${val*val}`);
});

// A second Approach ---------------
console.log("A Second Approach: ");
let calSquare = (num, idx)=>{
    console.log(`${idx}^2 = ${num*num}`);
}
arr2.forEach(calSquare);

//

// map method -------------------------------------

let arr3 = [1,2,3,4,5,6,7,8,9];
let newArray = arr3.map((val) => { // it can be used to create a newArray with the return value
    return val*val;
});
console.log(newArray);

// filter method -------------------------------
let evenArray = arr3.filter((val) => {
    return val%2===0;
});
console.log(evenArray);

// reduce methods ------------------------------------
let arr4 = [1,2,3,4,5];
let output4 = arr4.reduce((result, curr) =>{ // reduces the elements and return a single element
    return result+curr;
});
console.log(`The sum of all element of arr4 is ${output4}`);

// Practice Question - Return the highest number ---------------------

let arr5 = [5,3,6,8,4,9,1];
let output5 = arr5.reduce((prev, curr) =>{
    return prev > curr ? prev : curr;
})
console.log(`The highest in arr5 is ${output5}`);

// Practice Question - filter the marks above 90 ------------------------------

let stMarks = [87,67,98,56,97,93,91,35];
let filteredMarks = stMarks.filter((val) => {
  return val > 90;
});

console.log(`The marks above 90 is: ${filteredMarks}`);

// Practice Question - take input and create an array from 1 to n then print the sum and multiply of all the elements
/*
let n = Number(prompt("Eneter a number"));
let arr6 = [];

for(let i =1; i <= n; i++){
    arr6[i-1] = i;
};
// sum till n --
let sum6 = arr6.reduce((result, curr) =>{
    return result+curr;
});
console.log(`The sum of all the elements of arr6 is ${sum6}`);

// multiply or factorial of n --
let mult6 = arr6.reduce((result, curr) =>{
    return result*curr;
});
console.log(`The Product of all the elements of arr6 is ${mult6}`);
*/

console.log("Chapter 6: DOM - Documnet Object Model ");
// __________________________________Chapter 6: DOM - Document Object Model __________________________________________________________________
/*
window is the parent object under which every tag element and document is there and window is created by the browser which can be accessed through console window or thorugh js file 
*/

console.dir(window);
console.dir(window.document);
console.log(document.head);
console.log(document.body);

/*
let heading = document.getElementById("heading1");
console.dir(heading);

let headings = document.getElementsByClassName("heading");
console.dir(headings);

let para = document.getElementsByTagName("p");
console.dir(para);

let firstEl = document.querySelector("p"); // returns the first element no matter it is tag or class or id anything we can pass in this.
console.dir(firstEl); 
console.log(firstEl);
console.log(firstEl.tagName); // Returns the Tag Name

let allEL = document.querySelectorAll(".heading"); // returns all the class 
console.dir(allEL);

let id = document.querySelector("#heading1"); // returns the matching first id
console.dir(id);

console.log(document.body.firstChild); // return the first child

/* DOM Nodes - whenever we create DOM Tree we get 3 types of Nodes:
    1. Text Node
    2. Comment Node
    3. Element Node   -- We always work on element Node whenever working on DOM *
/

console.log(document.querySelector("div").children); // returns the children of div element
*/

let div = document.querySelector("div");
console.dir(div);
console.log(div.innerText);  // returns all the text of every tag of the parent tag
console.log(div.innerHTML); // returns all the tags and the text inside them i.e it returns all the elements of the parent tag

let heading  = document.querySelector("h1");
heading.innerHTML = "<i>new Heading</i>"; // innerHtml changes the heading and also adds style to it
heading.innerText = "NEW HEADING"; // innerText is used when only inner text needs to change

let ulHeading = document.querySelector(".ulHeading");
ulHeading.innerHTML = "<b><u><i>Fruits</i></u></b>";

let jsHeading = document.querySelector("h2");
console.log(jsHeading.textContent); // Gives the content even if the content visibility is hidden

let heading2 = document.querySelector(".heading2");
console.log(heading2.getAttribute(heading2)); // returns the attribute of the class or tag or id
heading2.setAttribute("class", "newHeading"); // changes the name of the attribute

let box = document.querySelectorAll(".box");
console.log(box);
let index = 1;
for(i of box){
    i.innerText=`Mybox ${index}`;
    i.style.backgroundColor = "purple";
    i.style.color = "white";
    index++;
}

let newBtn = document.createElement("button");
newBtn.innerText = "Click me!";
newBtn.setAttribute("class","hover1");
console.log(newBtn);

let container = document.querySelector(".container");
container.append(newBtn);

let p = document.createElement("div");
p.setAttribute("class","boxHeading");
p.innerHTML = "<b><u>These are the boxes:</u></b>";
p.style.textTransform = "uppercase";
container.prepend(p);