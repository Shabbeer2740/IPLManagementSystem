package controller;
import dao.MatchDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
public class MatchServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {
        String team1 = req.getParameter("team1");
        String team2 = req.getParameter("team2");
        String winner = req.getParameter("winner");
        String matchDate = req.getParameter("matchDate");
        String venue = req.getParameter("venue");
        MatchDAO dao = new MatchDAO();
        dao.addMatch(team1, team2, winner, matchDate, venue);
        res.sendRedirect("match.jsp");
    }
}