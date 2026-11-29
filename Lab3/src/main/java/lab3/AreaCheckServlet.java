package lab3;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Set;

@WebServlet("/check")
public class AreaCheckServlet extends HttpServlet {
    private static final Set<String> ALLOWED_X = Set.of("-2", "-1.5", "-1", "-0.5", "0", "0.5", "1", "1.5", "2");
    private static final Set<String> ALLOWED_R = Set.of("1", "2", "3", "4", "5");

    // Y из текстового поля: -3 ... 5 (границы включены; для строгого неравенства замените >= и <=)
    private static final BigDecimal Y_MIN = new BigDecimal("-3");
    private static final BigDecimal Y_MAX = new BigDecimal("5");
    // Для кликов по графику допускаем более широкий диапазон
    private static final BigDecimal G_MIN = new BigDecimal("-5");
    private static final BigDecimal G_MAX = new BigDecimal("5");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Прямой доступ запрещён: только через ControllerServlet (forward)
        if (req.getAttribute(RequestDispatcher.FORWARD_REQUEST_URI) == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Прямой доступ запрещен. Используйте /controller");
            return;
        }
        long start = System.nanoTime();

        BigDecimal x, y, r;
        try {
            x = parse(req.getParameter("X"));
            y = parse(req.getParameter("Y"));
            r = parse(req.getParameter("R"));
        } catch (IllegalArgumentException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Некорректный формат чисел");
            return;
        }

        boolean fromGraph = "graph".equals(req.getParameter("source"));

        boolean rValid = inSet(r, ALLOWED_R);
        boolean xValid = fromGraph ? inRange(x, G_MIN, G_MAX) : inSet(x, ALLOWED_X);
        boolean yValid = fromGraph ? inRange(y, G_MIN, G_MAX) : inRange(y, Y_MIN, Y_MAX);

        if (!xValid || !yValid || !rValid) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Значения выходят за пределы допустимых диапазонов");
            return;
        }

        boolean hit = Area.contains(x, y, r);
        Result result = new Result(x, y, r, hit, Instant.now().toString(), System.nanoTime() - start);

        HttpSession session = req.getSession();
        ResultsBean bean = (ResultsBean) session.getAttribute(ResultsBean.ATTR);
        if (bean == null) {
            synchronized (session) {
                bean = (ResultsBean) session.getAttribute(ResultsBean.ATTR);
                if (bean == null) {
                    bean = new ResultsBean();
                    session.setAttribute(ResultsBean.ATTR, bean);
                }
            }
        }
        bean.add(result);

        req.setAttribute("result", result);
        req.getRequestDispatcher("/WEB-INF/views/result.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }

    private static boolean inSet(BigDecimal v, Set<String> allowed) {
        for (String s : allowed) {
            if (v.compareTo(new BigDecimal(s)) == 0) return true;
        }
        return false;
    }

    private static boolean inRange(BigDecimal v, BigDecimal min, BigDecimal max) {
        return v.compareTo(min) >= 0 && v.compareTo(max) <= 0;
    }

    private static BigDecimal parse(String s) {
        if (s == null) throw new IllegalArgumentException("null");
        String t = s.trim().replace(',', '.');
        if (t.isEmpty()) throw new IllegalArgumentException("empty");
        return new BigDecimal(t);
    }
}
