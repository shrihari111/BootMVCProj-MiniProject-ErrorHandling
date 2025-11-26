<%@ page isELIgnored="false"%>

<h1 style="color:red;text-align:center">Error page(5xx.jsp)</h1>
<br>
<center>
   <table bgcolor="cyan" align="center">
      <tr>
         <td>Status::${status }</td>
      </tr>
         
       <tr>
           <td>Error::${error }</td>
        </tr>
         
          <tr>
            <td>Timestamp::${timestamp }</td>
          </tr>
          
           <tr>
              <td>Message::${message }</td>
          </tr>
          
          <tr>
         <td>Path::${path }</td>
         </tr>
   </table>
</center>