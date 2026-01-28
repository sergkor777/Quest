import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import model.QuestStep;
import service.QuestService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import static org.mockito.Mockito.*;

class GameServletSimpleTest {

    @Test
    void testDoGet_withValidStepId() throws ServletException, IOException {
        // Arrange
        try (MockedConstruction<QuestService> mocked = mockConstruction(QuestService.class,
                (mock, context) -> {
                    // Создаем мок QuestStep и настраиваем QuestService
                    QuestStep mockStep = mock(QuestStep.class);
                    when(mock.getStep("start")).thenReturn(mockStep); // ВАЖНО: возвращаем НЕ null!
                })) {

            GameServlet servlet = new GameServlet();

            HttpServletRequest request = mock(HttpServletRequest.class);
            HttpServletResponse response = mock(HttpServletResponse.class);
            RequestDispatcher dispatcher = mock(RequestDispatcher.class);

            when(request.getParameter("step")).thenReturn("start");
            when(request.getRequestDispatcher("/game.jsp")).thenReturn(dispatcher);

            // Act
            servlet.doGet(request, response);

            // Assert
            verify(request).getRequestDispatcher("/game.jsp");
            verify(dispatcher).forward(request, response);
        }
    }

    @Test
    void testDoGet_whenStepNotFound_sendError404() throws ServletException, IOException {
        // Arrange
        try (MockedConstruction<QuestService> mocked = mockConstruction(QuestService.class,
                (mock, context) -> {
                    // Возвращаем null для несуществующего шага
                    when(mock.getStep("non-existent")).thenReturn(null);
                })) {

            GameServlet servlet = new GameServlet();

            HttpServletRequest request = mock(HttpServletRequest.class);
            HttpServletResponse response = mock(HttpServletResponse.class);

            when(request.getParameter("step")).thenReturn("non-existent");

            // Act
            servlet.doGet(request, response);

            // Assert
            verify(response).sendError(404, "Шаг не найден!");
            verify(request, never()).getRequestDispatcher(anyString());
        }
    }

    @Test
    void testDoGet_withNullStepId_useDefaultStart() throws ServletException, IOException {
        // Arrange
        try (MockedConstruction<QuestService> mocked = mockConstruction(QuestService.class,
                (mock, context) -> {
                    QuestStep mockStep = mock(QuestStep.class);
                    when(mock.getStep("start")).thenReturn(mockStep); // Для шага "start"
                })) {

            GameServlet servlet = new GameServlet();

            HttpServletRequest request = mock(HttpServletRequest.class);
            HttpServletResponse response = mock(HttpServletResponse.class);
            RequestDispatcher dispatcher = mock(RequestDispatcher.class);

            when(request.getParameter("step")).thenReturn(null); // null параметр
            when(request.getRequestDispatcher("/game.jsp")).thenReturn(dispatcher);

            // Act
            servlet.doGet(request, response);

            // Assert
            verify(request).getParameter("step");
            verify(request).getRequestDispatcher("/game.jsp");
            verify(dispatcher).forward(request, response);
        }
    }
}