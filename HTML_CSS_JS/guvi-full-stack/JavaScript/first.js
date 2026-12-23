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

