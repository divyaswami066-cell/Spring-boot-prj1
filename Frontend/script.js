
// Backend API URL
const API_URL = "http://localhost:8081/api/students";


// POST - Add Student

document.getElementById("myForm").addEventListener("submit", function(e) {

    e.preventDefault();

    // Creating student object
    let student = {
        studentName: document.getElementById("studentName").value,
        email: document.getElementById("email").value,
        phoneNumber: document.getElementById("phoneNumber").value,
        department: document.getElementById("department").value,
        year: Number(document.getElementById("year").value),
        admissionDate: document.getElementById("admissionDate").value,
        feeStatus: document.getElementById("feeStatus").value
    };

    console.log(student);

    // Sending data to Spring Boot
    fetch(API_URL, {
        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(student)
    })

    .then(response => {
        if (!response.ok) {
            throw new Error("Unable to add student. Check details or email.");
        }

        return response.json();
    })

    .then(data => {
        console.log("Success:", data);

        document.getElementById("message").innerText =
            "Student added successfully!";

        document.getElementById("myForm").reset();

        getStudents();
    })

    .catch(error => {
        console.error("Error:", error);

        document.getElementById("message").innerText =
            "Error: " + error.message;
    });

});


// GET - Display All Students

function getStudents() {

    fetch(API_URL, {
        method: "GET"
    })

    .then(response => {
        if (!response.ok) {
            throw new Error("Unable to get students");
        }

        return response.json();
    })

    .then(data => {

        console.log("Student Records:", data);

        let rows = "";

        data.forEach(student => {

            rows += `
                <tr>
                    <td>${student.id}</td>
                    <td>${student.studentName}</td>
                    <td>${student.email}</td>
                    <td>${student.phoneNumber}</td>
                    <td>${student.department}</td>
                    <td>${student.year}</td>
                    <td>${student.admissionDate}</td>
                    <td>${student.feeStatus}</td>
                </tr>
            `;

        });

        document.getElementById("studentList").innerHTML =
            rows || '<tr><td colspan="8">No students found</td></tr>';

    })

    .catch(error => {

        console.error("Error:", error);

        document.getElementById("studentList").innerHTML =
            '<tr><td colspan="8">Unable to fetch students</td></tr>';

    });

}
