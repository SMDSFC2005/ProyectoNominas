package com.aprendec.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.aprendec.dao.EmpleadoDAO;
import com.aprendec.model.Empleado;

@WebServlet(description = "Administra peticiones para la tabla empleados", urlPatterns = { "/empleados" })
public class EmpleadoController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public EmpleadoController() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String opcion = request.getParameter("opcion");
		EmpleadoDAO empleadoDAO = new EmpleadoDAO();

		try {
			if ("listar".equals(opcion)) {
				List<Empleado> lista = empleadoDAO.listar();
				request.setAttribute("lista", lista);
				RequestDispatcher rd = request.getRequestDispatcher("/views/EmpleadoListar.jsp");
				rd.forward(request, response);
				
			} else if ("editar".equals(opcion)) {
				String dni = request.getParameter("dni");
				Empleado e = empleadoDAO.obtener(dni);
				request.setAttribute("empleado", e);
				RequestDispatcher rd = request.getRequestDispatcher("/views/Editar.jsp");
				rd.forward(request, response);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String opcion = request.getParameter("opcion");
		EmpleadoDAO empleadoDAO = new EmpleadoDAO();

		if ("editar".equals(opcion)) {
			Empleado e = new Empleado();
			e.setDni(request.getParameter("dni"));
			e.setNombre(request.getParameter("nombre"));
			e.setSexo(request.getParameter("sexo").charAt(0));
			e.setCategoria(Integer.parseInt(request.getParameter("categoria")));
			e.setAnyos(Integer.parseInt(request.getParameter("anyos")));

			try {
				empleadoDAO.editar(e);
				RequestDispatcher rd = request.getRequestDispatcher("/index.jsp");
				rd.forward(request, response);
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
	}
}
