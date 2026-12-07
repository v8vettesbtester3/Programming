// ------------------------------------------
// Variables
// ------------------------------------------

const mainHeading = document.querySelector("#mainHeading");
const infoButton = document.querySelector("#infoButton");
const welcomeButton = document.querySelector("#welcomeButton");
const information = document.querySelector("#information");

let informationVisible = false;
let welcomeDisplayed = false;


// ------------------------------------------
// Array
// ------------------------------------------

const applications = [
    "Defect detection",
    "Dimensional measurement",
    "Product identification",
    "Quality inspection"
];


// ------------------------------------------
// Function: Create information text
// ------------------------------------------

function createApplicationText() {

    let text = "Common applications include: ";

    for (let i = 0; i < applications.length; i++) {

        if (i > 0) {
            text = text + ", ";
        }

        text = text + applications[i];
    }

    return text;
}


// ------------------------------------------
// Function: Show or hide information
// ------------------------------------------

function toggleInformation() {
//    alert(`Testing ${informationVisible}`);

    if (informationVisible === false) {

        information.textContent = createApplicationText();

        infoButton.textContent = "Hide Applications";

        informationVisible = true;

    } else {

        information.textContent = "";

        infoButton.textContent = "Learn More";

        informationVisible = false;
    }
}


// ------------------------------------------
// Function: Change welcome message
// ------------------------------------------

function toggleWelcomeMessage() {

    if (welcomeDisplayed === false) {

        mainHeading.textContent =
            "Welcome to Machine Vision Engineering!";

        welcomeButton.textContent = "Restore Heading";

        welcomeDisplayed = true;

    } else {

        mainHeading.textContent =
            "Machine Vision Engineering";

        welcomeButton.textContent = "Welcome Message";

        welcomeDisplayed = false;
    }
}


// ------------------------------------------
// Event Listeners
// ------------------------------------------

infoButton.addEventListener("click", toggleInformation);

welcomeButton.addEventListener("click", toggleWelcomeMessage);


// End of JavaScript file
