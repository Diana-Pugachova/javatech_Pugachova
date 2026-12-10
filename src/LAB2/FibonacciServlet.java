package LAB2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "FibonacciServlet", value = "/fibonacci")
public class FibonacciServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/html;charset=UTF-8");

        int count = 10;
        List<Long> fibonacciNumbers = generateFibonacci(count);

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><meta charset=\"UTF-8\"><title>Числа Фібоначчі</title></head>");
            out.println("<body>");
            out.println("<h1>Перші " + count + " чисел Фібоначчі</h1>");
            out.println("<ol>");
            for (Long num : fibonacciNumbers) {
                out.println("<li>" + num + "</li>");
            }
            out.println("</ol>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    private List<Long> generateFibonacci(int n) {
        List<Long> result = new ArrayList<>();
        long a = 0;
        long b = 1;
        for (int i = 0; i < n; i++) {
            result.add(a);
            long next = a + b;
            a = b;
            b = next;
        }
        return result;
    }
}