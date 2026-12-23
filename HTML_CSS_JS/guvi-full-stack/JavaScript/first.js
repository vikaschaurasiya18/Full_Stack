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
let str3 = "0123456789"
console.log(`The slice of str3 from 2-6 is: ${str3.slice(2,7)}`); // Returns the slice of the string
console.log(`The concatanation of str2 and str3 ${str2.concat(str3)}`); // adds the strings
let str4 = "Hellow";
console.log(`Replacing He with Pi in str4: ${str4.replace("He","Pi")} `); // Finds and Replace the characters
console.log(`To get char at index 3 in str2: ${str2.charAt(3)}`);


// Practice Question Getting Full Name and giving the username with lowercase and string length
let fullName = prompt("Enter your Full Name");
let user = fullName.replaceAll(" ","").toLowerCase();
let username = "@" + user + user.length;
console.log(username); 