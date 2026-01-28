import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*; // ДОБАВЬТЕ ЭТОТ ИМПОРТ!

class HelloServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private RequestDispatcher requestDispatcher;

    private HelloServlet helloServlet;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        helloServlet = new HelloServlet();
    }

    @Test
    void testDoGet_ForwardsToIndexJsp() throws ServletException, IOException {
        // Arrange (подготовка)
        when(request.getRequestDispatcher("/index.jsp")).thenReturn(requestDispatcher);

        // Act (выполнение)
        helloServlet.doGet(request, response);

        // Assert (проверка)
        verify(request).getRequestDispatcher("/index.jsp");
        verify(requestDispatcher).forward(request, response);

        // Проверяем, что не было других неожиданных вызовов
        verifyNoMoreInteractions(request, response, requestDispatcher);
    }

    @Test
    void testDoGet_HandlesNullDispatcher() {
        // Arrange
        when(request.getRequestDispatcher("/index.jsp")).thenReturn(null);

        // Act & Assert
        // Ожидаем NullPointerException (текущее поведение сервлета)
        NullPointerException exception = assertThrows(
                NullPointerException.class,
                () -> helloServlet.doGet(request, response)
        );

        // Дополнительная проверка
        verify(request).getRequestDispatcher("/index.jsp");
        verifyNoInteractions(requestDispatcher); // dispatcher не использовался
        assertTrue(exception.getMessage() == null ||
                exception.getMessage().contains("null"));
    }
}