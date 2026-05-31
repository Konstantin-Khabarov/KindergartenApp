package servlet;

import controller.KindergartenController;
import model.Child;
import model.Group;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class ChildServlet extends HttpServlet {

    private KindergartenController controller;

    @Override
    public void init() {
        controller = (KindergartenController) getServletContext().getAttribute("controller");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        String groupNumber = req.getParameter("groupNumber");
        req.setAttribute("groupNumber", groupNumber);

        if ("new".equals(action)) {
            req.getRequestDispatcher("/WEB-INF/views/child-form.jsp").forward(req, resp);
            return;
        }

        if ("edit".equals(action)) {
            int childId = Integer.parseInt(req.getParameter("childId"));
            Group group = controller.getGroup(groupNumber);
            Child child = group.findChild(childId);
            req.setAttribute("child", child);
            req.getRequestDispatcher("/WEB-INF/views/child-form.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        String groupNumber = req.getParameter("groupNumber");
        String message;

        switch (action) {
            case "add":
                message = controller.addChild(
                        groupNumber,
                        req.getParameter("fullName"),
                        req.getParameter("gender"),
                        Integer.parseInt(req.getParameter("age")));
                break;
            case "edit":
                message = controller.updateChild(
                        groupNumber,
                        Integer.parseInt(req.getParameter("childId")),
                        req.getParameter("fullName"),
                        req.getParameter("gender"),
                        Integer.parseInt(req.getParameter("age")));
                break;
            case "delete":
                message = controller.removeChild(
                        groupNumber,
                        Integer.parseInt(req.getParameter("childId")));
                break;
            default:
                message = "Неизвестное действие";
        }

        req.getSession().setAttribute("message", message);
        resp.sendRedirect(req.getContextPath() + "/groups");
    }
}
