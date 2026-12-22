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
 