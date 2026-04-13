package servlet;

import dao.CitaDAO;
import modelo.Cita;
import java.io.IOException;
import java.util.ArrayList;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Servlet encargado de controlar las acciones del usuario
@WebServlet("/CitaServlet")
public class CitaServlet extends HttpServlet {

    CitaDAO dao = new CitaDAO();

    // Metodo POST para insertar o actualizar
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if ("actualizar".equals(accion)) {

            int id = Integer.parseInt(request.getParameter("id"));
            String nombre = request.getParameter("nombreCliente");
            String servicio = request.getParameter("servicio");
            String fecha = request.getParameter("fecha");

            Cita cita = new Cita(nombre, servicio, fecha);
            cita.setId(id);

            dao.actualizar(cita);

        } else {

            String nombre = request.getParameter("nombreCliente");
            String servicio = request.getParameter("servicio");
            String fecha = request.getParameter("fecha");

            Cita cita = new Cita(nombre, servicio, fecha);
            dao.insertar(cita);
        }

        response.sendRedirect("CitaServlet");
    }

    // Metodo GET para listar, editar y eliminar
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if ("editar".equals(accion)) {

            int id = Integer.parseInt(request.getParameter("id"));
            Cita cita = dao.buscarPorId(id);

            request.setAttribute("cita", cita);
            RequestDispatcher dispatcher = request.getRequestDispatcher("editar.jsp");
            dispatcher.forward(request, response);

        } else if ("eliminar".equals(accion)) {

            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminar(id);
            response.sendRedirect("CitaServlet");

        } else {

            ArrayList<Cita> lista = dao.listarCitas();
            request.setAttribute("listaCitas", lista);

            RequestDispatcher dispatcher = request.getRequestDispatcher("listar.jsp");
            dispatcher.forward(request, response);
        }
    }
}