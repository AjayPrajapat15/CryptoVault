           <%@page import="com.univ.pojo.UserInfo"%>
<%
UserInfo u = (UserInfo) session.getAttribute("user");

if(u == null){
    response.sendRedirect("login.jsp");
    return;
}

String role = u.getRole();
%>
           
           
           <%
           if(u.getRole().equalsIgnoreCase("admin")){
            %>
            
            
            <div class="card" style="margin:20px;">
               <h2 style="color:#b87333;">Manage-User Approve/Reject/Delete</h2>
               <br>
               
               <table style="width:100%; color:white; border-collapse:collapse;" border="1">
               
               <tr> 
                  <th>ID</th>
                  <th>Name</th>
                  <th>Email</th>
                  <th>Status</th>
                  <th>Role</th>
                  <th>Action</th>
               </tr>
               
            <%
            com.univ.daoimpl.UserInfoDaoImpl dao = new com.univ.daoimpl.UserInfoDaoImpl();
            java.util.List<com.univ.pojo.UserInfo> list = dao.getAllUsers();
            
            for(com.univ.pojo.UserInfo user : list){
            %>
            
            <tr>
               <td><%= user.getId() %></td>
               <td><%= user.getName() %></td>
               <td><%= user.getEmail() %></td>
               <td><%= user.getStatus() %></td>
               <td><%= user.getRole() %></td>
               <td>
                   <% if(!user.getStatus().equalsIgnoreCase("approved")) { %>
                   <a href="ApproveUserServlet?id=<%=user.getId()%>">Approve</a>
                   <% } %>
                   
                   <% if(!user.getStatus().equalsIgnoreCase("rejected")) { %>
                   <a href="RejectUserServlet?id=<%=user.getId()%>">Reject</a>
                   <% } %>
                   
                   <a href="DeleteUserServlet?id=<%=user.getId()%>">Delete</a>
                       
              </td>
            </tr>
            <%
            }
            %>
            </table>
          </div>
          <%
          }
          %>
          <a href="dashboard.jsp">Back to Dashboard</a>
          <<style>
           body {
    background: linear-gradient(135deg, #020617, #0f172a);

</style>
         
          
         