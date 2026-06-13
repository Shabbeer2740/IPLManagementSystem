package controller;
import dao.PlayerDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
public class PlayerServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {
        String name = req.getParameter("name");
        String role = req.getParameter("role");
        int teamId = Integer.parseInt(req.getParameter("teamId"));
        PlayerDAO dao = new PlayerDAO();
        dao.addPlayer(name, role, teamId);
        res.sendRedirect("player.jsp");
    }
}