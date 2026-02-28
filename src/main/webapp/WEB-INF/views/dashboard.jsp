<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Brand Zone Dashboard</title>
<link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h1>Brand Zone Dashboard</h1>

<form action="/save" method="post">
<input type="hidden" name="zoneId" value="${zone.zoneId}"/>
<input type="text" name="zoneName" value="${zone.zoneName}" placeholder="Zone Name" required/>
<input type="number" name="brandId" value="${zone.brandId}" placeholder="Brand ID" required/>
<button type="submit">Save Zone</button>
</form>

<h2>Total Zones: ${zones.size()}</h2>

<table>
<tr>
<th>ID</th>
<th>Name</th>
<th>Brand</th>
<th>Status</th>
<th>Action</th>
</tr>

<c:forEach var="z" items="${zones}">
<tr>
<td>${z.zoneId}</td>
<td>${z.zoneName}</td>
<td>${z.brandId}</td>
<td>${z.isActive}</td>
<td>
<a href="/edit/${z.zoneId}">Edit</a> |
<a href="/delete/${z.zoneId}">Delete</a>
</td>
</tr>
</c:forEach>

</table>

</body>
</html>