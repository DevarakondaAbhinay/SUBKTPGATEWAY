

<link href="theme/styles.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" href="css/slideshow.css"
	media="screen" />
<script type="text/javascript" src="js/mootools.js"></script>
<script type="text/javascript" src="js/slideshow.js"></script>
<script type="text/javascript">		
	//<![CDATA[
	  window.addEvent('domready', function(){
	    var data = {
	      '1.jpg': { caption: 'Volcano Asención in Ometepe, Nicaragua.' }, 
	      '2.jpg': { caption: 'A Ceibu tree.' }, 
	      '3.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '4.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '5.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '6.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '7.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '8.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '9.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '10.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '11.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '12.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '13.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '14.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '16.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '17.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '19.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '20.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '21.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '22.jpg': { caption: 'The view from Volcano Maderas.' },
	      '23.jpg': { caption: 'The view from Volcano Maderas.' },
	      '24.jpg': { caption: 'The view from Volcano Maderas.' }, 
	      '25.jpg': { caption: 'Beer and ice cream.' }
	    };
	    var myShow = new Slideshow('show', data, {controller: true, height: 300, hu: 'images/', thumbnails: true, width: 350});
	  });
	//]]>
	</script>
<title>Queens Cherma Chemicals</title>
<%@ taglib uri="/includes/struts-html.tld" prefix="html" %>
<%@ taglib uri="/includes/struts-bean.tld" prefix="bean" %>
</head>
<body>

<%@include file="Header.jsp" %>
<div id="content">
<div id="left">
<div id="left_mid">
<div id="left_top">
<h2>WELCOME TO QUEENS</h2>
<div class="text"><img src="images/img1.jpg" width="202"
	height="136" class="img" alt="" /><span>Lorem ipsum dolor sit
amet, consectetur adipiscing elit. Phasellus sem lorem, interdum at
mattis at, eleifend accumsan leo. </span> <br />
<br />
Cras libero mauris, ultrices sit amet rutrum ut, consequat sit amet
justo. Nam sit amet nisi augue, sit amet lobortis felis. In fringilla
pellentesque posuere. Morbi posuere, nunc quis fringilla mattis, nulla
neque auctor nisl, eget laoreet nulla ipsum vel tortor. Mauris luctus
venenatis risus interdum venenatis. Sed iaculis bibendum leo.</div>
<h2>CEO TALK</h2>
<div class="text">
<div class="left_col"><img src="images/img6.jpg" width="122"
	height="82" class="img" alt="" /><span>Suspendisse eleifend
dignissim molestie. </span> <br />
Proin lectus urna, rhoncus ac cursus eu, pulvinar id risus. Cras lorem
metus, <br />
condimentum sed porttitor a, ullamcorper molestie erat. Class aptent
taciti sociosqu ad litora torquent...</div>
<div class="right_col"><img src="images/img7.jpg" width="122"
	height="82" class="img" alt="" /><span id="main2"><span
	id="search">Proin vel nulla dolor, vitae semper augue. </span></span><br />
Nunc nisi sapien, gravida non volutpat sed, rhoncus eget sapien. Aenean
adipiscing est <br />
Aenean adipiscing est orci. Integer eu felis porttitor ligula
sollicitudin aliquam vel ut mauris. Aenean...</div>
</div>
<h2>PRODUCTS</h2>
<div class="gal">
<div class="gal_top"></div>
<div class="gal_mid">
<div class="img_gal"><img src="images/img2.jpg" width="120"
	height="82" class="img_g" alt="" /></div>
<div class="razd_img"></div>
<div class="img_gal"><img src="images/img3.jpg" width="120"
	height="82" class="img_g" alt="" /></div>
<div class="razd_img"></div>
<div class="img_gal"><img src="images/img4.jpg" width="120"
	height="82" class="img_g" alt="" /></div>
<div class="razd_img"></div>
<div class="img_gal"><img src="images/img5.jpg" width="120"
	height="82" class="img_g" alt="" /></div>
</div>
<div class="gal_bot"></div>
</div>
<div class="read"><a href="ProductList.jsp">read more</a></div>
<br />
</div>
</div>
<div id="left_bot"></div>
<br />
</div>
<div id="right">
<h1>LOGIN/SIGNIN</h1>
<div class="tit_bot">
<html:form action="/login">
<table border="0">
	<tbody>

		<tr>
			<td>
			<div class="list"><span>CLIENT ID</span></div>
			</td>
			<td><html:text property="clientCode" size="20" value=""/></td>
		</tr>
		<tr>
			<td>
			<div class="list"><span>USER ID</span></div>
			</td>
			<td><!-- html:text property="userId" size="20" value=""/> --></td>
		</tr>
		<tr>
			<td>
			<div class="list"><span>PASSWORD</span></div>
			</td>
			<td><!--<html:password property="password" size="20" value=""/>--></td>

		</tr>
		<tr>
			
			<td><a href="#">Register</a></td>
			<td><html:submit /></td>
		</tr>
		<tr>
			<td>
			<div class="red"><font size="4" color="red">
			<% 
       String msg=request.getParameter("msg");
  	 if(msg!=null)
            {
                out.println(msg);
            }       
    %> </font></div>
			</td>

		</tr>
		<tr>
			<td colspan="5" align="left">
			<div id="show" class="slideshow"><img src="images/1.jpg"
				alt="Volcano Asención in Ometepe, Nicaragua." /></div>
			</td>
		<tr>
	</tbody>
</table>
</html:form>
</div>

</div>
<!-- content ends --> 
<!-- footer begins -->
</div>

<%@include file="footer.jsp"%> <!-- footer ends -->
</body>
</html>
