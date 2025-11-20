var apiUrl = 'http://localhost:8080/api/users';

       $(document).ready(function() {
           // Load initial users data
           loadUsers();

           // Create new user
           $('#create-user').click(function() {
               var name = $('#user-name').val();
               var email = $('#user-email').val();
               var user = {userName: name, userEmail: email};
               createUser(user);
           });

           // Update existing user
           $('#update-user').click(function() {
               var id = $('#user-id').val();
               var name = $('#user-name').val();
               var email = $('#user-email').val();
               var user = {userId: id, userName: name, userEmail: email};
               updateUser(user);
           });

           // Load users data
           function loadUsers() {
               $.get(apiUrl)
                   .done(function(data) {
                       $('#users-table-body').empty();
                       $.each(data, function(i, user) {
                           var row = '<tr>' +
                                     '<td>' + user.userId + '</td>' +
                                     '<td>' + user.userName + '</td>' +
                                     '<td>' + user.userEmail + '</td>' +
                                     '<td><button type="button" class="edit-user" data-id="' + user.userId + '">Edit</button> ' +
                                         '<button type="button" class="delete-user" data-id="' + user.userId + '">Delete</button></td>' +
                                     '</tr>';
                           $('#users-table-body').append(row);
                       });
                   });
           }

           // Create user
           function createUser(user) {
               $.ajax({
                   url: apiUrl,
                   type: 'POST',
                   contentType: 'application/json',
                   data: JSON.stringify(user)
               })
               .done(function() {
                   clearForm();
                   loadUsers();
               })
               .fail(function(jqXHR, textStatus, errorThrown) {
                   alert('Failed to create user: ' + errorThrown);
               });
           }

           // Update user
           function updateUser(user) {
               $.ajax({
                   url: apiUrl + '/' + user.userId,
                   type: 'PUT',
                   contentType: 'application/json',
                   data: JSON.stringify(user)
               })
               .done(function() {
                   clearForm();
                   loadUsers();
               })
               .fail(function(jqXHR, textStatus, errorThrown) {
                   alert('Failed to update user: ' + errorThrown);
               });
           }

           // Delete user
           $('#users-table-body').on('click', '.delete-user', function() {
               var id = $(this).data('id')
           $.ajax({
               url: apiUrl + '/' + id,
               type: 'DELETE'
           })
           .done(function() {
               loadUsers();
           })
           .fail(function(jqXHR, textStatus, errorThrown) {
               alert('Failed to delete user: ' + errorThrown);
           });
       });

       // Edit user
       $('#users-table-body').on('click', '.edit-user', function() {
           var id = $(this).data('id');
           $.get(apiUrl + '/' + id)
               .done(function(user) {
                   $('#user-id').val(user.userId);
                   $('#user-name').val(user.userName);
                   $('#user-email').val(user.userEmail);
               })
               .fail(function(jqXHR, textStatus, errorThrown) {
                   alert('Failed to load user: ' + errorThrown);
               });
       });

       // Clear form
       function clearForm() {
           $('#user-id').val('');
           $('#user-name').val('');
           $('#user-email').val('');
       }
   });