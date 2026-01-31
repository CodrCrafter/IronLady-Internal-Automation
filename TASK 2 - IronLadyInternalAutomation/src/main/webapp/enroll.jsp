<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
<title>Enroll – Iron Lady</title>

<style>
*{
    box-sizing:border-box;
    margin:0;
    padding:0;
}

body{
    min-height:100vh;
    background: linear-gradient(135deg,#667eea,#764ba2);
    font-family:'Segoe UI',Arial,sans-serif;
    display:flex;
    justify-content:center;
    align-items:center;
    padding:15px;
}

.card{
    width:100%;
    max-width:820px;
    background:#fff;
    border-radius:18px;
    box-shadow:0 20px 40px rgba(0,0,0,.2);
    overflow:hidden;
}

/* HEADER */
.header{
    background:linear-gradient(to right,#b0005b,#d81b60);
    color:#fff;
    padding:25px 20px;
    text-align:center;
}

.header h1{
    font-size:clamp(22px,4vw,30px);
}

.header p{
    font-size:14px;
    opacity:.9;
    margin-top:6px;
}

/* CONTENT */
.content{
    padding:25px;
}

/* STEPS */
.steps{
    display:flex;
    justify-content:space-between;
    gap:10px;
    margin-bottom:30px;
    flex-wrap:wrap;
}

.step{
    flex:1;
    min-width:90px;
    text-align:center;
}

.step-circle{
    width:38px;
    height:38px;
    margin:auto;
    border-radius:50%;
    background:#b0005b;
    color:#fff;
    display:flex;
    align-items:center;
    justify-content:center;
    font-weight:600;
}

.step span{
    font-size:13px;
    margin-top:6px;
    display:block;
}

/* FORM */
.form-group{
    margin-bottom:20px;
}

label{
    font-weight:600;
    font-size:14px;
    margin-bottom:6px;
    display:block;
}

input{
    width:100%;
    padding:13px;
    border-radius:8px;
    border:1.8px solid #ccc;
    font-size:14px;
}

input:focus{
    outline:none;
    border-color:#b0005b;
}

/* BUTTONS */
.btn{
    width:100%;
    padding:14px;
    border:none;
    border-radius:10px;
    font-weight:600;
    font-size:15px;
    cursor:pointer;
}

.btn-recommend{
    background:#28a745;
    color:#fff;
    margin-bottom:20px;
}

.btn-submit{
    max-width:260px;
    background:linear-gradient(to right,#b0005b,#d81b60);
    color:#fff;
}

/* RECOMMENDATION */
.recommendation{
    display:none;
    background:#f5f6fa;
    padding:15px;
    border-radius:10px;
    margin-bottom:20px;
}

/* FOOTER */
.footer{
    text-align:center;
    margin-top:15px;
}

.footer a{
    color:#b0005b;
    text-decoration:none;
    font-weight:600;
    font-size:14px;
}

/* MOBILE FIX */
@media(max-width:600px){
    .content{
        padding:20px 15px;
    }

    .steps{
        justify-content:center;
    }

    .btn-submit{
        width:100%;
    }
}
</style>

<script>
function getRecommendation(){
    const goal=document.getElementById("career_goal").value.trim();
    if(goal===""){
        alert("Please enter Career Goal");
        return;
    }

    fetch("recommend",{
        method:"POST",
        headers:{ "Content-Type":"application/x-www-form-urlencoded"},
        body:"goal="+encodeURIComponent(goal)
    })
    .then(res=>res.json())
    .then(data=>{
        document.getElementById("program").value=data.program;
        document.getElementById("recommendation").style.display="block";
    })
    .catch(()=>alert("Recommendation failed"));
}

function validateForm(){
    if(document.getElementById("program").value===""){
        alert("Please get program recommendation first");
        return false;
    }
    return true;
}
</script>
</head>

<body>

<div class="card">

    <div class="header">
        <h1>Enroll in Iron Lady Program</h1>
        <p>Take the first step towards leadership excellence</p>
    </div>

    <div class="content">

        <div class="steps">
            <div class="step">
                <div class="step-circle">1</div>
                <span>Fill Details</span>
            </div>
            <div class="step">
                <div class="step-circle">2</div>
                <span>Recommendation</span>
            </div>
            <div class="step">
                <div class="step-circle">3</div>
                <span>Enroll</span>
            </div>
        </div>

        <form action="enroll" method="post" onsubmit="return validateForm()">

            <div class="form-group">
                <label>Full Name</label>
                <input type="text" name="learner_name" required>
            </div>

            <div class="form-group">
                <label>Email Address</label>
                <input type="email" name="email" required>
            </div>

            <div class="form-group">
                <label>Career Goal</label>
                <input type="text" name="career_goal" id="career_goal" required>
            </div>

            <button type="button" class="btn btn-recommend" onclick="getRecommendation()">
                Get Program Recommendation
            </button>

            <div id="recommendation" class="recommendation">
                <label>Recommended Program</label>
                <input type="text" name="program" id="program" readonly>
            </div>

            <div style="text-align:center">
                <button type="submit" class="btn btn-submit">
                    Submit Enrollment
                </button>
            </div>

        </form>

        <div class="footer">
            <a href="index.jsp">← Back to Home</a>
        </div>

    </div>
</div>

</body>
</html>