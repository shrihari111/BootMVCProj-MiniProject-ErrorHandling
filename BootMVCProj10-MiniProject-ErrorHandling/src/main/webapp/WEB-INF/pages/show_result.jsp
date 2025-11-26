<%@ page isELIgnored="false"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core"  prefix="c"%>

<h1 style="color:red;text-align:center">Actor Report Page</h1>

<c:choose>
   <c:when test="${!empty listVO}">
      <table border="1" bgcolor="yellow" align="center">
         <tr>
            <th>Aid</th>
            <th>Aname</th>
            <th>Aaddrs</th>
            <th>Acategory</th>
            <th>Afees</th>
            <th colspan="2">Operations</th>         
         </tr>
          
         <c:forEach var="vo" items="${listVO }">
          <tr>
             <td>${vo.aid}</td>
             <td>${vo.aname}</td>
             <td>${vo.addrs}</td>
             <td>${vo.category}</td>
             <td>${vo.fees}</td>
             <td><a href="edit?aid=${vo.aid}"><img src="images/edit.jpeg" width="40px" height="30px"></a></td>         
             <td><a href="delete?aid=${vo.aid}" onclick="return confirm ('are u really want to delete actor')"><img src="images/delete.jpeg" width="40px" height="30px"></a></td>         
          </tr>  
         </c:forEach>    
      </table> 
   </c:when>
   
   <c:otherwise>    
    <h1 style="color:red;text-align:center">Actor Not Found</h1>   
   </c:otherwise>
   
  
</c:choose>
<br>
  <h1 style="color:green;text-align:center">${resultMsg}</h1>
<br><br>
<h1 style="color:red;text-align:center"><a href="add"><img src="images/add.jpeg" width="120px" height="120px">Add Actor</a></h1>
<br><br>
<h1 style="color:red;text-align:center"><a href="./"><img src="images/home.jpeg" width="120px" height="120px">Home</a></h1>


