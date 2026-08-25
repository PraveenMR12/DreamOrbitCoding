document.getElementById("deleteUser").addEventListener("click", function() {
    var proceed = confirm("Are you sure you want to proceed?");
    if (proceed) {
        window.location.href = "/user/home/deleteUser";
    }
});

function deleteUser(event, url) {
            event.preventDefault();
            const userConfirmed = confirm("Are you sure you want to proceed?");
            if (userConfirmed) {
                window.location.href = url;
            }
        }

function showalert() {
    alert("The button was clicked!");
}
 function showSingleUserForm() {
    document.getElementById('form').style.display = 'block';
    document.getElementById('allUsersDiv').style.display = 'none';
}
function beforePressing() {
    document.getElementById('form').style.display = 'none';
    document.getElementById('allUsersDiv').style.display = 'none';
}

function showAllUsersDiv() {
    document.getElementById('allUsersDiv').style.display = 'block';
    document.getElementById('form').style.display = 'none';
    window.location.href="/user/home/getAll";
}