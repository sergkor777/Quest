import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StartServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    @Mock
    private RequestDispatcher requestDispatcher;

    private StartServlet servlet;

    @BeforeEach
    void setUp() {
        servlet = new StartServlet();
    }


    //проверяет, что GET запрос корректно перенаправляет на index.jsp
    @Test
    void testDoGet_forwardToIndexPage() throws ServletException, IOException {
        // Arrange
        when(request.getRequestDispatcher("/index.jsp")).thenReturn(requestDispatcher);

        // Act
        servlet.doGet(request, response);

        // Assert
        verify(request).getRequestDispatcher("/index.jsp");
        verify(requestDispatcher).forward(request, response);
        verifyNoMoreInteractions(response, session);
    }


    //проверяет обработку POST с корректным именем игрока
    @Test
    void testDoPost_withValidPlayerName_redirectToGame() throws ServletException, IOException {
        // Arrange
        String playerName = "Игрок1";
        String contextPath = "/test-app";

        when(request.getParameter("playerName")).thenReturn(playerName);
        when(request.getSession()).thenReturn(session);
        when(request.getContextPath()).thenReturn(contextPath);

        // Act
        servlet.doPost(request, response);

        // Assert
        verify(request).getParameter("playerName");
        verify(request).getSession();
        verify(session).setAttribute("playerName", playerName);
        verify(session).setAttribute("gamesPlayed", 0);
        verify(response).sendRedirect(contextPath + "/game?step=start");
    }

    //проверяет обработку пустого имени
    @Test
    void testDoPost_withEmptyPlayerName_useDefaultName() throws ServletException, IOException {
        // Arrange
        String emptyName = "";
        String contextPath = "/test-app";

        when(request.getParameter("playerName")).thenReturn(emptyName);
        when(request.getSession()).thenReturn(session);
        when(request.getContextPath()).thenReturn(contextPath);

        // Act
        servlet.doPost(request, response);

        // Assert
        verify(request).getParameter("playerName");
        verify(request).getSession();
        verify(session).setAttribute("playerName", "Главный герой");
        verify(session).setAttribute("gamesPlayed", 0);
        verify(response).sendRedirect(contextPath + "/game?step=start");
    }

    //проверяет обработку null имени
    @Test
    void testDoPost_withNullPlayerName_useDefaultName() throws ServletException, IOException {
        // Arrange
        String contextPath = "/test-app";

        when(request.getParameter("playerName")).thenReturn(null);
        when(request.getSession()).thenReturn(session);
        when(request.getContextPath()).thenReturn(contextPath);

        // Act
        servlet.doPost(request, response);

        // Assert
        verify(request).getParameter("playerName");
        verify(request).getSession();
        verify(session).setAttribute("playerName", "Главный герой");
        verify(session).setAttribute("gamesPlayed", 0);
        verify(response).sendRedirect(contextPath + "/game?step=start");
    }
}