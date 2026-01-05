
document.addEventListener("DOMContentLoaded", () => {
    loadDoctorsForSelect();
    loadPatientsForSelect();
	loadClinicsForDoctor();
	loadClinicsForFilter();

	loadDoctorsForAppointmentFilter();
	loadPatientsForAppointmentFilter();
});

/* =======================
   DOCTORS - LIST
======================= */
function loadDoctors() {
    fetch("/doctors")
        .then(response => response.json())
        .then(doctors => {
            const container = document.getElementById("doctorList");
            container.innerHTML = "";

            doctors.forEach(doc => {
                const card = document.createElement("div");
                card.className = "card";

                card.innerHTML = `
                    <h3>Dr. ${doc.name} ${doc.surname}</h3>
                    <p>Clinic: ${doc.clinic ? doc.clinic.name : "No clinic assigned"}</p>
					<button class="delete-btn" onclick="deleteDoctor(${doc.id})">
					    Delete Doctor
					</button>
                `;

                container.appendChild(card);
            });
        })
        .catch(error => console.error("Doctor load error:", error));
}
let doctorsVisible = false;

function toggleDoctors() {
    const container = document.getElementById("doctorList");

    if (doctorsVisible) {
        container.innerHTML = "";
    } else {
        loadDoctors();
    }

    doctorsVisible = !doctorsVisible;
}


/* =======================
   DOCTORS - SELECT
======================= */
function loadDoctorsForSelect() {
    fetch("/doctors")
        .then(res => res.json())
        .then(doctors => {
            const select = document.getElementById("doctorSelect");
            select.innerHTML = "";

            doctors.forEach(doc => {
                const option = document.createElement("option");
                option.value = doc.id;
                option.text = `Dr. ${doc.name} ${doc.surname}`;
                select.appendChild(option);
            });
        });
}

function loadClinicsForDoctor() {
    fetch("/clinics")
        .then(res => res.json())
        .then(clinics => {
            const select = document.getElementById("clinicSelect");
            select.innerHTML = "";

            clinics.forEach(c => {
                select.innerHTML += `
                    <option value="${c.id}">
                        ${c.name}
                    </option>
                `;
            });
        });
}
function loadDoctorsByClinic() {
    const clinicId = document.getElementById("clinicFilterSelect").value; 
    const container = document.getElementById("doctorList");
    container.innerHTML = ""; 

    let url = "/doctors";
    if (clinicId) {
        url = `/doctors/clinic/${clinicId}`;
    }

    fetch(url)
        .then(res => res.json())
        .then(doctors => {
            if (doctors.length === 0) {
                container.innerHTML = "<p>No doctors found.</p>";
                return;
            }

            doctors.forEach(doc => {
                const card = document.createElement("div");
                card.className = "card";

                card.innerHTML = `
                    <h3>Dr. ${doc.name} ${doc.surname}</h3>
                    <p>Clinic: ${doc.clinic ? doc.clinic.name : "No clinic assigned"}</p>
                    <button class="delete-btn" onclick="deleteDoctor(${doc.id})">Delete Doctor</button>
                `;
                container.appendChild(card);
            });
        })
        .catch(err => console.error("Error loading doctors:", err));
}

function loadClinicsForFilter() {
    fetch("/clinics")
        .then(res => res.json())
        .then(clinics => {
            const select = document.getElementById("clinicFilterSelect");
            select.innerHTML = '<option value="">All Clinics</option>';
            clinics.forEach(c => {
                const option = document.createElement("option");
                option.value = c.id;
                option.text = c.name;
                select.appendChild(option);
            });
        });
}

document.addEventListener("DOMContentLoaded", () => {
    loadClinicsForFilter();
});

/* =======================
   ADD DOCTOR
======================= */
function addDoctor() {
    if (!confirm("Are you sure you want to add this doctor?")) {
        return;
    }
	
	const clinicId = document.getElementById("clinicSelect").value;

    const doctor = {
        name: document.getElementById("docName").value,
        surname: document.getElementById("docSurname").value,
		clinicId: clinicId
    };

    fetch("/doctors/save", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(doctor)
    })
    .then(res => res.text())
    .then(msg => {
        alert(msg);
        loadDoctors();
    })
    .catch(err => console.error("Add doctor error:", err));
}
/* =======================
   DELETE DOCTOR
======================= */
function deleteDoctor(id) {
    if (!confirm("Are you sure you want to delete this doctor and related appointments?")) {
        return;
    }

    fetch(`http://localhost:8088/doctors/${id}`, {
        method: "DELETE"
    })
    .then(() => {
        alert("Doctor deleted");
        loadDoctors(); 
        loadAppointments(); 
    });
}

/* =======================
   PATIENTS - LIST
======================= */
function loadPatients() {
    fetch("/patients")
        .then(res => res.json())
        .then(patients => {
            const container = document.getElementById("patientList");
            container.innerHTML = "";

            patients.forEach(pat => {
                const card = document.createElement("div");
                card.className = "card";

                card.innerHTML = `
                    <h3>${pat.name} ${pat.surname}</h3>
                    <p><strong>TC:</strong> ${pat.tcNum}</p>
					<p><strong>Phone:</strong> ${pat.phone}</p>
					<button class="delete-btn" onclick="deletePatient(${pat.id})">
					    Delete Patient
					</button>
                `;

                container.appendChild(card);
            });
        });
}
let patientsVisible = false;

function togglePatients() {
    const container = document.getElementById("patientList");

    if (patientsVisible) {
        container.innerHTML = "";
    } else {
        loadPatients();
    }

    patientsVisible = !patientsVisible;
}

/* =======================
   PATIENTS - SELECT
======================= */
function loadPatientsForSelect() {
    fetch("/patients")
        .then(res => res.json())
        .then(patients => {
            const select = document.getElementById("patientSelect");
            select.innerHTML = "";

            patients.forEach(pat => {
                const option = document.createElement("option");
                option.value = pat.id;
                option.text = `${pat.name} ${pat.surname}`;
                select.appendChild(option);
            });
        });
}

/* =======================
   ADD PATIENT
======================= */
function addPatient() {
    if (!confirm("Are you sure you want to add this patient?")) {
        return;
    }

    const patient = {
        name: document.getElementById("patName").value,
        surname: document.getElementById("patSurname").value,
        tcNum: document.getElementById("patTc").value,
        phone: document.getElementById("patPhone").value
    };

    fetch("/patients/save", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(patient)
    })
    .then(res => res.text())
    .then(msg => {
        alert(msg);
        loadPatients();
    })
    .catch(err => console.error("Add patient error:", err));
}

/* =======================
   DELETE PATIENT
======================= */
function deletePatient(id) {
    if (!confirm("Are you sure you want to delete this patient and related appointments?")) {
        return;
    }

    fetch(`http://localhost:8088/patients/${id}`, {
        method: "DELETE"
    })
    .then(() => {
        alert("Patient deleted");
        loadPatients();
        loadAppointments();
    });
}

/* =======================
   APPOINTMENTS - LIST
======================= */
function loadAppointments() {
    fetch("/appointments")
        .then(res => res.json())
        .then(appointments => {
            const container = document.getElementById("appointmentList");
            container.innerHTML = "";

            appointments.forEach(app => {
                const card = document.createElement("div");
                card.className = "card";

                const date = app.appointmentDate.replace("T", " ");

                card.innerHTML = `
                    <h3>Appointment</h3>
                    <p><strong>Doctor:</strong> Dr. ${app.doctor.name} ${app.doctor.surname}</p>
                    <p><strong>Patient:</strong> ${app.patient.name} ${app.patient.surname}</p>
                    <p><strong>Date:</strong> ${date}</p>
					<button class="delete-btn" onclick="deleteAppointment(${app.id})">Delete</button>
                `;

                container.appendChild(card);
            });
        });
}

let appointmentsVisible = false;

function toggleAppointments() {
    const container = document.getElementById("appointmentList");

    if (appointmentsVisible) {
        container.innerHTML = "";
    } else {
        loadAppointments();
    }

    appointmentsVisible = !appointmentsVisible;
}
function loadAppointmentsByDoctor() {
    const doctorId = document.getElementById("appointmentDoctorFilterSelect").value;
    let url = "/appointments";
    if (doctorId) url = `/appointments/doctor/${doctorId}`;

    fetch(url)
        .then(res => res.json())
        .then(appointments => renderAppointments(appointments))
        .catch(err => console.error("Error loading appointments:", err));
}

function loadAppointmentsByPatient() {
    const patientId = document.getElementById("appointmentPatientFilterSelect").value;
    let url = "/appointments";
    if (patientId) url = `/appointments/patient/${patientId}`;

    fetch(url)
        .then(res => res.json())
        .then(appointments => renderAppointments(appointments))
        .catch(err => console.error("Error loading appointments:", err));
}
function loadDoctorsForAppointmentFilter() {
    fetch("/doctors")
        .then(res => res.json())
        .then(doctors => {
            const select = document.getElementById("appointmentDoctorFilterSelect");
            select.innerHTML = '<option value="">All Doctors</option>';
            doctors.forEach(doc => {
                const option = document.createElement("option");
                option.value = doc.id;
                option.text = `Dr. ${doc.name} ${doc.surname}`;
                select.appendChild(option);
            });
        });
}

function loadPatientsForAppointmentFilter() {
    fetch("/patients")
        .then(res => res.json())
        .then(patients => {
            const select = document.getElementById("appointmentPatientFilterSelect");
            select.innerHTML = '<option value="">All Patients</option>';
            patients.forEach(pat => {
                const option = document.createElement("option");
                option.value = pat.id;
                option.text = `${pat.name} ${pat.surname}`;
                select.appendChild(option);
            });
        });
}

function renderAppointments(appointments) {
    const container = document.getElementById("appointmentList");
    container.innerHTML = "";

    if (appointments.length === 0) {
        container.innerHTML = "<p>No appointments found.</p>";
        return;
    }

    appointments.forEach(app => {
        const card = document.createElement("div");
        card.className = "card";

        const date = app.appointmentDate.replace("T", " ");

        card.innerHTML = `
            <h3>Appointment</h3>
            <p><strong>Doctor:</strong> Dr. ${app.doctor.name} ${app.doctor.surname}</p>
            <p><strong>Patient:</strong> ${app.patient.name} ${app.patient.surname}</p>
            <p><strong>Date:</strong> ${date}</p>
            <button class="delete-btn" onclick="deleteAppointment(${app.id})">Delete</button>
        `;
        container.appendChild(card);
    });
}


/* =======================
   CREATE APPOINTMENT
======================= */
function createAppointment() {
    const doctorId = document.getElementById("doctorSelect").value;
    const patientId = document.getElementById("patientSelect").value;
    const date = document.getElementById("appointmentDate").value;

    if (!date) {
        alert("Please select a date!");
        return;
    }

    fetch(`/appointments/save/${doctorId}/${patientId}`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(date)
    })
    .then(res => res.text())
    .then(msg => {
        alert(msg);
        loadAppointments(); 
    });
}

/* =======================
   DELETE APPOINTMENT
======================= */
function deleteAppointment(id) {
    if (!confirm("Are you sure you want to delete this appointment?")) {
        return;
    }

    fetch(`/appointments/${id}`, {
        method: "DELETE"
    })
    .then(res => res.text())
    .then(msg => {
        alert(msg);
        loadAppointments();
    })
    .catch(err => console.error("Delete error:", err));
}
