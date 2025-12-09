<%@page import="com.hms.entity.Doctor"%>
<%@page import="com.hms.dao.DoctorDAO"%>
<%@page import="com.hms.entity.Specialist"%>
<%@page import="java.util.List"%>
<%@page import="com.hms.db.DBConnection"%>
<%@page import="com.hms.dao.SpecialistDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Doctor Form</title>
<%@include file="../component/allcss.jsp"%>

<style type="text/css">
.my-card {
    box-shadow: 0px 0px 10px 1px maroon;
}
</style>
</head>
<body>
    <%@include file="navbar.jsp"%>

    <div class="container-fluid p-3">
        <div class="row">
            <div class="col-md-5 offset-4">
                <div class="card my-card">
                    <div class="card-body">
                        <p class="fs-3 text-center text-danger">
                            <c:choose>
                                <c:when test="${not empty doctor}">Update Doctor</c:when>
                                <c:otherwise>Add Doctor</c:otherwise>
                            </c:choose>
                        </p>

                        <!-- success msg -->
                        <c:if test="${not empty successMsg}">
                            <p class="text-center text-success fs-3">${successMsg}</p>
                            <c:remove var="successMsg" scope="session" />
                        </c:if>

                        <!-- error msg -->
                        <c:if test="${not empty errorMsg}">
                            <p class="text-center text-danger fs-3">${errorMsg}</p>
                            <c:remove var="errorMsg" scope="session" />
                        </c:if>

                        <!-- form -->
                        <form action="<c:choose>
                                           <c:when test='${not empty doctor}'>../updateDoctor</c:when>
                                           <c:otherwise>../addDoctor</c:otherwise>
                                       </c:choose>" method="post">

                            <!-- hidden field for edit -->
                            <c:if test="${not empty doctor}">
                                <input type="hidden" name="id" value="${doctor.id}">
                            </c:if>

                            <div class="mb-3">
                                <label class="form-label">Full Name</label>
                                <input name="fullName" type="text" placeholder="Enter full name"
                                    class="form-control"
                                    value="${doctor.fullName != null ? doctor.fullName : ''}">
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Date of Birth</label>
                                <input name="dateOfBirth" type="date" class="form-control"
                                    value="${doctor.dateOfBirth != null ? doctor.dateOfBirth : ''}">
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Qualification</label>
                                <input name="qualification" type="text" placeholder="Enter qualification"
                                    class="form-control"
                                    value="${doctor.qualification != null ? doctor.qualification : ''}">
                            </div>

                            <!-- Specialist Dropdown -->
                            <div class="mb-3">
                                <label class="form-label">Specialist</label>
                                <select class="form-control" name="specialist" required>
                                    <option value="">-- Select Specialist --</option>

                                    <!-- Static roles -->
                                    <option value="Cardiologist" ${doctor.specialist == 'Cardiologist' ? 'selected' : ''}>Cardiologist</option>
                                    <option value="Dermatologist" ${doctor.specialist == 'Dermatologist' ? 'selected' : ''}>Dermatologist</option>
                                    <option value="Neurologist" ${doctor.specialist == 'Neurologist' ? 'selected' : ''}>Neurologist</option>
                                    <option value="Orthopedic" ${doctor.specialist == 'Orthopedic' ? 'selected' : ''}>Orthopedic</option>
                                    <option value="Pediatrician" ${doctor.specialist == 'Pediatrician' ? 'selected' : ''}>Pediatrician</option>
                                    <option value="Psychiatrist" ${doctor.specialist == 'Psychiatrist' ? 'selected' : ''}>Psychiatrist</option>

                                    <!-- Dynamic DB roles -->
                                    <%
                                        SpecialistDAO spDAO = new SpecialistDAO(DBConnection.getConn());
                                        List<Specialist> spList = spDAO.getAllSpecialist();
                                        String selected = (request.getAttribute("doctor") != null) ? ((Doctor)request.getAttribute("doctor")).getSpecialist() : null;
                                        for (Specialist sp : spList) {
                                            String spName = sp.getSpecialistName();
                                    %>
                                        <option value="<%= spName %>" <%= spName.equals(selected) ? "selected" : "" %>><%= spName %></option>
                                    <%
                                        }
                                    %>
                                </select>
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Email address</label>
                                <input name="email" type="email" placeholder="Enter Email"
                                    class="form-control"
                                    value="${doctor.email != null ? doctor.email : ''}">
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Phone</label>
                                <input name="phone" type="text" placeholder="Enter mobile number"
                                    class="form-control"
                                    value="${doctor.phone != null ? doctor.phone : ''}">
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Password</label>
                                <input name="password" type="password" placeholder="Enter password"
                                    class="form-control"
                                    value="">
                                <c:if test="${not empty doctor}">
                                    <small class="text-muted">Leave blank to keep existing password</small>
                                </c:if>
                            </div>

                            <button type="submit" class="btn btn-danger text-white col-md-12">
                                <c:choose>
                                    <c:when test="${not empty doctor}">Update</c:when>
                                    <c:otherwise>Register</c:otherwise>
                                </c:choose>
                            </button>
                        </form>
                        <!-- end form -->

                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
