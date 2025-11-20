    function addEmployee() {
            let empData = {               
                lastName: $("#lastName").val(),
                firstName: $("#firstName").val(),                
                email: $("#email").val()                
            };
            $.ajax({
                url: "http://localhost:8080/demo/rs_employee/addjson",
                type: "POST",
                contentType: "application/json",
                data: JSON.stringify(empData),
                success: (data) => {
                    console.log("add Success:"+JSON.stringify(data));
                    alert("Employee added successfully!");
                    getAllEmployees(); 
                    toggleAddForm();
                },
                error: (error) => {
                    console.log("Error:"+error);
                    alert("Failed to add employee.");
                }
            });
        }
        function toggleAddForm() {
            let form = $("#addForm");
            form.toggle();
        }
        function updateEmployee() {
            let email= $("#editEmail").val()
            let empData = {
                lastName: $("#editLastName").val(),
                firstName: $("#editFirstName").val(),
                email: $("#editEmail").val()
            };
            $.ajax({
                url: `http://localhost:8080/demo/rs_employee/${email}`,
                type: "PUT",
                contentType: "application/json",
                data: JSON.stringify(empData),
                success: (data) => {
                    console.log("update Success:"+JSON.stringify(data));
                    alert("Employee updated successfully!");
                    getAllEmployees(); 
                    $("#divEmployeeForm").empty();
                },
                error: (error) => {
                    console.log("Error:"+error);
                    alert("Failed to update employee.");
                }
            });
        }
        function showEditForm(emp) {
            let formHtml = `<form id="editForm">
                <fieldset><legend>編輯員工資料</legend>                
                員工姓氏: <input type="text" id="editLastName" value="${emp.lastName}"><br>
                員工名字: <input type="text" id="editFirstName" value="${emp.firstName}"><br>                
                電子郵件: <input type="text" id="editEmail" value="${emp.email}"><br>                
                <input type="button" onclick="updateEmployee()" value="更新員工">                
                </fieldset>
            </form>`;
            $("#divEmployeeForm").empty();
            $("#divEmployeeForm").append(formHtml);
        }
        function editEmployee(email) {
            $.ajax({
                url: `http://localhost:8080/demo/rs_employee/${email}`,
                type: "GET",
                dataType: "json",
                success: (data) => {
                    console.log("Edit Employee Data:"+JSON.stringify(data));
                    showEditForm(data);                    
                },
                error: (error) => {
                    console.log("Error:"+error);
                    alert("Failed to fetch employee data for editing.");
                }
            });
        }
        function deleteEmployee(email) {
            if (!confirm("你確定刪除員工 " + email + "?")) {
                return;
            }
            $.ajax({
                url: `http://localhost:8080/demo/rs_employee/${email}`,
                type: "DELETE",
                success: (data) => {
                    console.log("Delete Success:"+JSON.stringify(data));
                    alert("Employee deleted successfully!");
                    getAllEmployees(); 
                },
                error: (error) => {
                    console.log("Error:"+error);
                    alert("Failed to delete employee.");
                }
            });
        }
        function showEmployees(data) {
            let empTable = $("#empTable");
            empTable.empty(); 
            data.forEach(emp => {                
                let row = `<tr>                   
                    <td>${emp.lastName}</td>
                    <td>${emp.firstName}</td>                   
                    <td>${emp.email}</td>                  
                    <td>
                        <a href="#" onclick="editEmployee('${emp.email}')">Edit</a>
                        <a href="#" onclick="deleteEmployee('${emp.email}')">Delete</a>
                    </td>                    
                </tr>`;
                empTable.append(row);
            });
        }
        function getAllEmployees() {
               $.ajax({
                    url: "http://localhost:8080/demo/rs_employees",
                    type: "GET",
                    dataType: "json",
                    success:  (data) => {                        
                       // alert("Number of Employees: " + data.length);
                        showEmployees(data);
                    },
                    error: (error) => {
                        console.log("Error:"+error);                        
                    }
                });    
        }
        function start() {
           $("#bt1").click(getAllEmployees);
           $("#btnAdd").click(toggleAddForm);
        }
        $(document).ready(start);