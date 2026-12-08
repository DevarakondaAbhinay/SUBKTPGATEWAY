<%-- 
    Document   : Error400
    Created on : 22 Dec, 2021, 12:12:36 PM
    Author     : ganesh
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
    <!--<![endif]-->
    <!-- BEGIN HEAD -->

    <head>

        <title>Sub-k Mitre</title>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta content="width=device-width, initial-scale=1" name="viewport" />
        <link rel="shortcut icon" href="favicon.ico" /> 
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet" crossorigin="anonymous">
        <link href="./css1/components.min.css" rel="stylesheet" id="style_components" type="text/css" />
        <link href="./css1/login.min.css" rel="stylesheet" type="text/css" />

        <style>
            .menu-toggler>span{
                top: 8px !important;
            }
            input[type="text1"]
            {
                border: 0;
                border-bottom: 1px solid black;
                box-sizing: border-box;
            }

            #content{
                display: none;
            }

        </style>
        <style>
            .buttons{
                background-color: #d82222!important;
                color:white!important;
            }
            .clickme {
                background-color: #d82222!important;
                padding: 4px 6px;
                /*text-decoration:none;*/
                font-weight:bold;
                border-radius:5px;
                color: white!important;
                /*cursor:pointer;*/
            }


        </style>
        <style>
            .buttons{
                background-color: #d82222!important;
                color:white!important;
            }
            .clickme {
                background-color: #d82222!important;
                padding: 4px 6px;
                /*text-decoration:none;*/
                font-weight:bold;
                border-radius:5px;
                color: white!important;
                /*cursor:pointer;*/
            }
            .button {
                background-color: #1057a2;
                border: none;
                color: white;
                /*padding: 10px 32px;*/
                text-align: center;
                text-decoration: none;
                display: inline-block;
                /*font-size: 16px;*/
                /*margin: 4px 2px;*/
                cursor: pointer;
            }
            .buttonDisabled {
                background-color: #949494;
                border: none;
                color: white;
                /*padding: 10px 32px;*/
                text-align: center;
                text-decoration: none;
                display: inline-block;
                /*font-size: 16px;*/
                /*margin: 4px 2px;*/
                /*cursor: pointer;*/
            }
            .bottomBorder {
                border-top-style: hidden;
                border-right-style: hidden;
                border-left-style: hidden;
                border-bottom-style: groove;
                /*background-color: #eee;*/
            }
            .bottomBorder:focus{
                border-width: 0 0 2px;
                border-color: red;
            }
            .no-outline:focus {
                outline: none;
            }

        </style>
        <style>
            * {
                box-sizing: border-box;
            }

            /* Create four equal columns that floats next to each other */
            .column {
                float: left;
                width: 25%;
                padding: 10px;
                height: 100%; /* Should be removed. Only for demonstration */
            }

            /* Clear floats after the columns */
            .row:after {
                content: "";
                display: table;
                clear: both;
            }
            .tab {
                tab-size: 1;
            }
            .list-group.panel > .list-group-item {
                border-bottom-right-radius: 4px;
                border-bottom-left-radius: 4px
            }
            .list-group-submenu {
                margin-left:20px;
            }
            .overflowTest {

                color: white;
                /*padding: 15px;*/

                height: 400px;
                overflow: scroll;
                overflow-x: hidden;

            }
            .modal {
                display: none; /* Hidden by default */
                position: fixed; /* Stay in place */
                z-index: 1; /* Sit on top */
                padding-top: 100px; /* Location of the box */
                left: 0;
                top: 0;
                width: 100%; /* Full width */
                height: 100%; /* Full height */
                overflow: auto; /* Enable scroll if needed */
                background-color: rgb(0,0,0); /* Fallback color */
                background-color: rgba(0,0,0,0.9); /* Black w/ opacity */
            }

            /* Modal Content (image) */
            .modal-content {
                margin: auto;
                display: block;
                width: 80%;
                max-width: 700px;
            }

            /* Caption of Modal Image */
            #caption, #caption1 {
                margin: auto;
                display: block;
                width: 80%;
                max-width: 700px;
                text-align: center;
                color: #ccc;
                padding: 10px 0;
                height: 150px;
            }

            /* Add Animation */
            .modal-content, #caption, #caption1 {    
                -webkit-animation-name: zoom;
                -webkit-animation-duration: 0.6s;
                animation-name: zoom;
                animation-duration: 0.6s;
            }

            @-webkit-keyframes zoom {
                from {-webkit-transform:scale(0)} 
                to {-webkit-transform:scale(1)}
            }

            @keyframes zoom {
                from {transform:scale(0)} 
                to {transform:scale(1)}
            }

            /* The Close Button */
            .close {
                position: absolute;
                top: 15px;
                right: 35px;
                color: #f1f1f1;
                font-size: 40px;
                font-weight: bold;
                transition: 0.3s;
            }

            .close:hover,
            .close:focus {
                color: #bbb;
                text-decoration: none;
                cursor: pointer;
            }

            /* 100% Image Width on Smaller Screens */
            @media only screen and (max-width: 700px){
                .modal-content {
                    width: 100%;
                }
            }
        </style>
        <style type="text/css">
            dummydeclaration { padding-left: 2em; } /* Firefox ignores first declaration for some reason */
            tab1 { padding-left: 1em; }
            tab2 { padding-left: 2em; }
            tab3 { padding-left: 3em; }


        </style>

        <%
            String user1 = (String) session.getAttribute("Mobileno");
            System.out.println("!!!!!!!!!!!!!!!!!" + user1);
            if (user1 == null) {
                response.sendRedirect("./login_Metronic.jsp");
            }
        %>
    </head>
    <!-- END HEAD -->

     <body class="page-header-fixed page-sidebar-closed-hide-logo page-content-white" onload="noBack();
            doOnLoad();
          " onpageshow ="if(event.persisted) noBack();" onUnload="">
        <%
            int i = 300;
            session.setMaxInactiveInterval(i);
            int timeout = session.getMaxInactiveInterval();
            System.out.println("******" + timeout + "***");
            response.setHeader("Refresh", timeout + "; URL = login_Metronic.jsp");
        %>

        <div class="page-wrapper">
            <div class="clearfix"> </div>
            <!-- END HEADER & CONTENT DIVIDER -->
            <!-- BEGIN CONTAINER -->
            <div class="page-container">
                <!-- BEGIN CONTENT -->
                    <!-- BEGIN CONTENT BODY -->
                    <div class="page-content">
                        <div class="form-actions">
                            <h1 style="text-align:center; color:#1057a2"><b>Invalid(bad) request format sent to server.Please contact support team.
</b></h1>

                        </div>
                        <br>
                        <div class="form-actions">
                            <div class="row">
                                <div class="col-md-offset-3 col-md-9">
                                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                    <!--<a href="#" class="button clickme" rel="external" id="submit" style="font-size: 15px; text-align: center ">Submit</a>--> 
                                    <a href="#" id="cancel" class="button clickme" onclick="doOnCancel()" style="font-size: 15px; text-align: center"> Home</a>                                 </div>
                            </div>
                        </div>
                    </div>
                </div>

            </div>
        </div>
        <!-- BEGIN QUICK NAV -->

        <div class="quick-nav-overlay"></div>
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
       <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.10.2/dist/umd/popper.min.js" crossorigin="anonymous"></script>
       <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.min.js"  crossorigin="anonymous"></script>

        <!-- script containing noback function,where it can't go back to the previous page -->
        <script type="text/javascript">

                                                window.history.forward();
                                                function noBack()
                                                {
                                                    window.history.forward();
                                                }


        </script>
        <script>
           function doOnCancel() {
                 window.location = "./home_Metronic.jsp";
            } 
            </script>

    </body>

</html>
