package servlet;

import controller.KindergartenController;
import model.Group;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class GroupServlet extends HttpServlet {

    private KindergartenController controller;

    @Override
    public void init() {
        controller = (KindergartenController) getServletContext().getAttribute("controller");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");

        if ("new".equals(action)) {
            req.getRequestDispatcher("/WEB-INF/views/group-form.jsp").forward(req, resp);
            return;
        }

        if ("edit".equals(action)) {
            Group group = controller.getGroup(req.getParameter("number"));
            req.setAttribute("group", group);
            req.getRequestDispatcher("/WEB-INF/views/group-form.jsp").forward(req, resp);
            return;
        }

        req.setAttribute("groups", controller.getGroups());
        req.getRequestDispatcher("/WEB-INF/views/groups.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        String message;

        switch (action) {
            case "add":
                message = controller.addGroup(req.getParameter("name"), req.getParameter("number"));
                break;
            case "edit":
                message = controller.updateGroup(
                        req.getParameter("originalNumber"),
                        req.getParameter("name"),
                        req.getParameter("number"));
                break;
            case "delete":
                message = controller.removeGroup(req.getParameter("number"));
                break;
            default:
                message = "Неизвестное действие";
        }

        req.getSession().setAttribute("message", message);
        resp.sendRedirect(req.getContextPath() + "/groups");
    }
}
