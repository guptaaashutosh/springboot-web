<%@ page language="java" %>

<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    </body>


  <h2> Result is:  <%= session.getAttribute("alien1") %> </h2>  // donot work with @ModelAttribute

         // using JSTL(JSP standard tag library)
         <h2> Result is:  ${alien1} </h2> <br>
         <h3> Welcome to the ${course} world </h3>



    </body>
</html>