<%@ page isELIgnored="false"%>

<h1 style="color:red;text-align:center">Error page(4xx.jsp)</h1>
<br>
<center>
   <table bgcolor="cyan" align="center">
     <tr>
         <td>Status::${status }</td>
         <td>Error::${error }</td>
         <td>Timestamp::${timestamp }</td>
         <td>Message::${message }</td>
         <td>Path::${path }</td>
     </tr>
   </table>
</center>