package lab3;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/clear")
public class ClearServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getAttribute(RequestDispatcher.FORWARD_REQUEST_URI) == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Прямой доступ запрещен. Используйте /controller");
            return;
        }

        HttpSession session = req.getSession();
        ResultsBean bean = (ResultsBean) session.getAttribute(ResultsBean.ATTR);
        if (bean != null) {
            bean.clear();
        } resp.sendRedirect(req.getContextPath() + "/");
    }

}
