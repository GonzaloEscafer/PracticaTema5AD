import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Principal {
    public static void main(String[] args) {
        // 1. Cargamos el contexto de Spring desde el archivo XML
        
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        
        // 2. Cogemos el Bean "viaje" configurado en el XML
        
        Viaje viaje = (Viaje) context.getBean("viaje");
        
        // 3. Mostramos el resultado por consola
        
        System.out.println("El bean " + viaje.toString() + " se ha creado correctamente.");
    }
}