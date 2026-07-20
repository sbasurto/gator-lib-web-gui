package gator.lib.web.gui.test;

import com.google.gson.Gson;
import gator.lib.web.gui.data.GatorConditionData;
import gator.lib.web.gui.data.GatorConditionELComparator;
import gator.lib.web.gui.data.GatorConditionElementData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/**
 *
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class TestArrayList {
    
        public static void main(String args[]) {
                
                String jsonConds = "{\"elementos\": [{\"is\": \"eq\", \"glue\": \"and\", \"valor\": \"1\", \"nombre\": \"orden_enc_estado\", \"index\":\"1\"}, {\"index\":\"0\", \"is\": \"eq\", \"glue\": \"or\", \"valor\": \"-1\", \"nombre\": \"orden_enc_estado\"}]}";
                Gson gson = new Gson();
                GatorConditionData condicion = gson.fromJson(jsonConds, GatorConditionData.class);
                ArrayList <GatorConditionElementData> elements = condicion.getElements();
                Iterator it = elements.iterator();
                while(it.hasNext()) {
                        GatorConditionElementData elemento = (GatorConditionElementData) it.next();
                        System.out.println(elemento.getNombre() + " " + elemento.getGlue() + " " + elemento.getIndex());
                }
                Collections.sort(elements, new GatorConditionELComparator());
                it = elements.iterator();
                while(it.hasNext()) {
                        GatorConditionElementData elemento = (GatorConditionElementData) it.next();
                        System.out.println(elemento.getNombre() + " " + elemento.getGlue() + " " + elemento.getIndex());
                }
                Collections.sort(elements, new GatorConditionELComparator());
                it = elements.iterator();
                while(it.hasNext()) {
                        GatorConditionElementData elemento = (GatorConditionElementData) it.next();
                        System.out.println(elemento.getNombre() + " " + elemento.getGlue() + " " + elemento.getIndex());
                }
                Collections.sort(elements, new GatorConditionELComparator());
                it = elements.iterator();
                while(it.hasNext()) {
                        GatorConditionElementData elemento = (GatorConditionElementData) it.next();
                        System.out.println(elemento.getNombre() + " " + elemento.getGlue() + " " + elemento.getIndex());
                }
        }
}
