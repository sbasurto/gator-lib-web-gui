package gator.lib.web.gui.test;

import java.util.regex.Pattern;

/**
 *
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class TestMatcher {
    
        public static void main(String args[]) {
                Pattern likePattern = Pattern.compile("\\|req_to_oc\\|");
                Pattern likePattern1 = Pattern.compile("\"");
                String valor = "|a|b|c|d|req_to_x|req_to_oc|";
                System.out.println(likePattern.matcher(valor).find());

                String prueba = "lrNombre";
                System.out.println(prueba.matches("^[a-z]{1}r[a-zA-Z]*"));
                
                String action = "accioname({key:value});";
                System.out.println("Tienen comillas:" + likePattern1.matcher(action).find());
        }
}
