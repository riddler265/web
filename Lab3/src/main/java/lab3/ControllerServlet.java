package lab3;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/controller")
public class ControllerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String target;

        if ("clear".equals(req.getParameter("action"))) target = "/clear";
        else {
            boolean hasPoint = notEmpty(req.getParameter("x"))
                    && notEmpty(req.getParameter("y"))
                    && notEmpty(req.getParameter("r"));

            target = hasPoint ? "/check" : "/index.jsp";
        }
        req.getRequestDispatcher(target).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }

    private static boolean notEmpty(String s) {
        return s != null && !s.trim().isEmpty();
    }
}
