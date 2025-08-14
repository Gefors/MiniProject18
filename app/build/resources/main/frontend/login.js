function login() {
    const usernamelogin = document.getElementById("usernamelogin").value;
    const passwordlogin = document.getElementById("passwordlogin").value;
  
    fetch("/login", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        usernamelogin: usernamelogin,
        passwordlogin: passwordlogin,
      }),
    })
      .then((response) => response.json())
      .then((data) => {
        if (data.status === "success") {
          localStorage.setItem("username", usernamelogin);
          window.location.href = "main.html";
        } else {
          alert("Invalid Username or Password!");
        }
      })
      .catch((error) => {
        console.error("Error:", error);
      });
  }
  
  function register() {
    const fname = document.getElementById("fname").value;
    const lname = document.getElementById("lname").value;
    const email = document.getElementById("email").value;
    const dob = document.getElementById("dob").value;
    const usernameregister = document.getElementById("usernameregister").value;
    const passwordregister = document.getElementById("passwordregister").value;
  
    fetch("/register", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        fname: fname,
        lname: lname,
        email: email,
        dob: dob,
        usernameregister: usernameregister,
        passwordregister: passwordregister,
      }),
    })
      .then((response) => response.json())
      .then((data) => {
        if (data.status === "success") {
          alert("Registration Successful!");
        } else {
          alert("Username already exists!");
        }
      })
      .catch((error) => {
        console.error("Error:", error);
      });
  }