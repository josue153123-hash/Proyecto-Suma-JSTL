import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// La anotación @WebServlet mapea la URL "/SumarServlet" a esta clase
@WebServlet(name = "SumarServlet", urlPatterns = {"/SumarServlet"})
public class SumarServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Obtener los parámetros del formulario HTML
        String num1Str = request.getParameter("numero1");
        String num2Str = request.getParameter("numero2");

        try {
            // 2. Convertir los números a tipo double (o int si prefieres)
            double num1 = Double.parseDouble(num1Str);
            double num2 = Double.parseDouble(num2Str);

            // 3. Realizar la lógica (la suma)
            double suma = num1 + num2;

            // 4. Guardar el resultado en el "request" para enviarlo al JSP
            request.setAttribute("resultado", suma);
            
            // 5. Redireccionar al JSP para mostrar el resultado
            request.getRequestDispatcher("resultado.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            // Manejo básico de error si no ingresan números
            request.setAttribute("error", "Por favor, ingresa números válidos.");
            request.getRequestDispatcher("index.html").forward(request, response);
        }
    }
}