function calculateEMI(){

    // document is whole html page

    let P = document.getElementById("loan").value;
    let R = document.getElementById("rate").value;
    let T = document.getElementById("time").value;

    if(P==="" || R==="" || T === ""){
        document.getElementById("result").innerText = "Please fill all the fields!";
        return;
    }

    let monthlyRate = (R/100)/12;

    let months = T*12;

    let emi = (P * monthlyRate * Math.pow(1 + monthlyRate, months)) / (Math.pow(1 + monthlyRate, months) - 1);

    document.getElementById("result").innerText = "Monthly EMI = " + emi.toFixed(2);
}