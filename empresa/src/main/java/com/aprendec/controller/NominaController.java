package com.aprendec.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.aprendec.dao.NominaDAO;
import com.aprendec.model.Nomina;

@WebServlet(description = "Administra peticiones para la tabla nominas", urlPatterns = { "/nominas" })
public class NominaController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public NominaController() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcion");
        NominaDAO nominaDAO = new NominaDAO();

        try {
            if ("listar".equals(opcion)) {
                List<Nomina> lista = nominaDAO.listar();
                request.setAttribute("lista", lista);
            } else if ("buscarSueldo".equals(opcion)) {
                // Obtener el DNI desde la petición
                String dniEmpleado = request.getParameter("dni");
                int sueldo = nominaDAO.obtenerSueldoPorDni(dniEmpleado);

                // Guardar resultados para la JSP
                request.setAttribute("dniEmpleado", dniEmpleado);
                request.setAttribute("sueldo", sueldo);
            }

            // En ambos casos mostramos la misma JSP
            RequestDispatcher rd = request.getRequestDispatcher("/views/NominaListar.jsp");
            rd.forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al consultar la base de datos");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
