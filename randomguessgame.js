const prompt = require("prompt-sync")();

let randomNumber = Math.floor(Math.random() * 10) + 1; 
let guess = Number(prompt("Guess a number between 1 and 10: "));

if (guess === randomNumber) {
    console.log("Correct! You guessed the number.");
} 
else if (guess > randomNumber) {
    console.log("Too high! The number was " + randomNumber);
} 
else {
    console.log("Too low! The number was " + randomNumber);
} 