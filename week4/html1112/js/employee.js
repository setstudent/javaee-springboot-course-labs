    function addEmployee() {
            let empData = {
                employeeNumber: $("#employeeNumber").val(),
                lastName: $("#lastName").val(),
                firstName: $("#firstName").val(),
                extension: $("#extension").val(),
                email: $("#email").val(),
                officeCode: $("#officeCode").val(),
                reportsTo: $("#reportsTo").val(),
                jobTitle: $("#jobTitle").val()
            };
            $.ajax({
                url: "http://localhost:8080/mvjqrs1112/api/employees",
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
            let empNo = $("#editEmployeeNumber").val();
            let empData = {
                lastName: $("#editLastName").val(),
                firstName: $("#editFirstName").val(),
                extension: $("#editExtension").val(),
                email: $("#editEmail").val(),
                officeCode: $("#editOfficeCode").val(),
                reportsTo: $("#editReportsTo").val(),
                jobTitle: $("#editJobTitle").val()
            };
            $.ajax({
                url: `http://localhost:8080/mvjqrs1112/api/employees/${empNo}`,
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
                員工編號: <input type="text" id="editEmployeeNumber" value="${emp.employeeNumber}" readonly><br>
                員工姓氏: <input type="text" id="editLastName" value="${emp.lastName}"><br>
                員工名字: <input type="text" id="editFirstName" value="${emp.firstName}"><br>
                分機號碼: <input type="text" id="editExtension" value="${emp.extension}"><br>
                電子郵件: <input type="text" id="editEmail" value="${emp.email}"><br>
                辦公室代號: <input type="text" id="editOfficeCode" value="${emp.officeCode}"><br>
                上司編號: <input type="text" id="editReportsTo" value="${emp.reportsTo}"><br>
                職稱: <input type="text" id="editJobTitle" value="${emp.jobTitle}"><br>
                <input type="button" onclick="updateEmployee()" value="更新員工">                
                </fieldset>
            </form>`;
            $("#divEmployeeForm").empty();
            $("#divEmployeeForm").append(formHtml);
        }
        function editEmployee(empNo) {
            $.ajax({
                url: `http://localhost:8080/mvjqrs1112/api/employees/${empNo}`,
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
        function deleteEmployee(empNo) {
            if (!confirm("你確定刪除員工 " + empNo + "?")) {
                return;
            }
            $.ajax({
                url: `http://localhost:8080/mvjqrs1112/api/employees/${empNo}`,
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
                    <td>${emp.employeeNumber}</td>
                    <td>${emp.lastName}</td>
                    <td>${emp.firstName}</td>
                    <td>${emp.extension}</td>
                    <td>${emp.email}</td>
                    <td>${emp.officeCode}</td>
                    <td>${emp.reportsTo}</td>
                    <td>${emp.jobTitle}</td>
                    <td>
                        <a href="#" onclick="editEmployee(${emp.employeeNumber})">Edit</a>
                        <a href="#" onclick="deleteEmployee(${emp.employeeNumber})">Delete</a>
                    </td>                    
                </tr>`;
                empTable.append(row);
            });
        }
        function getAllEmployees() {
               $.ajax({
                    url: "http://localhost:8080/mvjqrs1112/api/employees",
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