/*
 * Copyright (C) 2018 Sergio Basurto Juárez
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package gator.lib.web.gui.data;

import gator.lib.logs.GappLogging;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;

/**
 *
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorConditionData {
        /**
         * Title's id.
         */
         private String id = "";
         
         /**
          * Title's CSS class.
          */
         private String clase = "";
         
         /**
          * Title's text.
          */
         private String text = "";
         
         /**
          * Title's column length to use.
          */
         private int columnLength = 1;
         
         
         /**
          * Elements of this condition.
          */
         private final ArrayList<GatorConditionElementData> elementos = new ArrayList<>();
                  
        /**
         * Element's id.
         */
        private int i = 0;
        
        /**
         * Element must replace i.
         */
        private boolean replaceI = false;
         
        /**
 	 * Log instance to do the log.
	 */
	private final GappLogging logs = new GappLogging();
         
         /**
          * Allows to set title's id.
          * 
          * @param id   The title id.
          */
         public void setId(String id) {
                this.id = id;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return id The id of the title.
          */
         public String getId() {
                return this.id;
         }
         
         /**
          * Allows to set title's class.
          * 
          * @param clase   The screen id.
          */
         public void setClase(String clase) {
                this.clase = clase;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return id The screen of the id.
          */
         public String getClase() {
                return this.clase;
         }
         
         /**
          * Allows to set title's text.
          * 
          * @param text   The screen id.
          */
         public void setText(String text) {
                this.text = text;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return id The screen of the id.
          */
         public String getText() {
                return this.text;
         }
         
         /**
          * Allows to set title's text.
          * 
          * @param length   The screen id.
          */
         public void setColumnLength(int length) {
                this.columnLength = length;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return id The screen of the id.
          */
         public int getColumnLength() {
                return this.columnLength;
         }
         
         /**
          * Allows to test conditions and see if they fit.
          * 
          * @param valores  A hash map that has the values to compare against.
          * 
          * @return True if conditions are okay false otherwise.
          */
         public boolean testCondition(HashMap<String, String> valores) {
                boolean globalFlag = true;
                Collections.sort(this.elementos, new GatorConditionELComparator());
                Iterator it = this.elementos.iterator();                                
                while(it.hasNext()) {
                        GatorConditionElementData element = (GatorConditionElementData) it.next();
                        logs.logIt("Condition must replace i?: ", "" + replaceI, "Gator Apps", "GUI Pal", 0);
                        if(this.replaceI) element.setI(this.getI());
                        switch(element.getIs()) {
                                case "eq":
                                        element.setMyFlag(isEquals(element, valores));                                        
                                        break;
                                case "like":
                                        element.setMyFlag(isLike(element, valores));                                        
                                        break;
                                case "gt":
                                        element.setMyFlag(isGraterThan(element, valores));
                                        break;
                                case "noteq":
                                        element.setMyFlag(isNotEquals(element, valores));
                                        break;
                                case "lt":
                                        element.setMyFlag(isLessThan(element, valores));
                                        break;
                                case "lteq":
                                        element.setMyFlag(isLessThanEquals(element, valores));
                                        break;
                                case "gteq":
                                        element.setMyFlag(isLessThanEquals(element, valores));
                                        break;
                        }
                }
                Collections.sort(this.elementos, new GatorConditionELComparator());
                it = this.elementos.iterator();                                
                while(it.hasNext()) {
                        GatorConditionElementData element = (GatorConditionElementData) it.next();                        
                        logs.logIt("Condition Data: ", (element.getNombre() + " " + element.getValue() + " " + element.getIs() + " " + (String)valores.get(element.getNombre()) + " " + element.getGlue() + ":-> " + element.getMyFlag()), "Gator Apps", "GUI Pal", 200);                        
                        if(element.getGlue().equals("and")) {
                                globalFlag = globalFlag && element.getMyFlag();
                        } 
                        if (element.getGlue().equals("or")){
                                globalFlag = globalFlag || element.getMyFlag();
                        }
                }
                logs.logIt("Condition Data:", "Global Flag:" + globalFlag, "Gator Apps", "GUI Pal", 200);
                return globalFlag;
         }
         
         /**
          * Check if an element is equals.
          * 
          * @param element  The condition element that will be evaluated.
          * @param valores  A hash map with all the values for the screen.
          * 
          * @return True if the values are equal, false otherwise.
          */
         private boolean isEquals(GatorConditionElementData element, HashMap valores) {
                String valor = valores.get(element.getNombre()) == null?"":(String)valores.get(element.getNombre());
                return valor.equals(element.getValue());
         }
         
         /**
          * Check if an element is greater than.
          * 
          * @param element  The condition element that will be evaluated.
          * @param valores  A hash map with all the values for the screen.
          * 
          * @return True if the element value is grater than screen value, false otherwise.
          */
         private boolean isGraterThan(GatorConditionElementData element, HashMap valores) {
                String valor = valores.get(element.getNombre()) == null?"-10000":(String)valores.get(element.getNombre());
                Double value = Double.parseDouble(valor);
                Double elValue = Double.parseDouble(element.getValue() == null?"-10000":element.getValue());
                return value > elValue;                
         }
         
         /**
          * Allows to set screen's title.
          * 
          * @param element   New main element to add.
          */
         public void addElement(GatorConditionElementData element) {
                this.elementos.add(element);
         }
         
         /**
          * Check if an element is equals.
          * 
          * @param element  The condition element that will be evaluated.
          * @param valores  A hash map with all the values for the screen.
          * 
          * @return True if the values are equal, false otherwise.
          */
         private boolean isNotEquals(GatorConditionElementData element, HashMap valores) {
                String valor = valores.get(element.getNombre()) == null?"":(String)valores.get(element.getNombre());
                return !valor.equals(element.getValue());
         }
         
         /**
          * Check if an element is greater than.
          * 
          * @param element  The condition element that will be evaluated.
          * @param valores  A hash map with all the values for the screen.
          * 
          * @return True if the element value is grater than screen value, false otherwise.
          */
         private boolean isLessThan(GatorConditionElementData element, HashMap valores) {
                String valor = valores.get(element.getNombre()) == null?"+1000000":(String)valores.get(element.getNombre());
                Double value = Double.parseDouble(valor);
                Double elValue = Double.parseDouble(element.getValue() == null?"+1000000":element.getValue());
                return value < elValue;                
         }
         
         /**
          * Check if an element is greater than.
          * 
          * @param element  The condition element that will be evaluated.
          * @param valores  A hash map with all the values for the screen.
          * 
          * @return True if the element value is grater than screen value, false otherwise.
          */
         private boolean isLessThanEquals(GatorConditionElementData element, HashMap valores) {
                String valor = valores.get(element.getNombre()) == null?"+1000000":(String)valores.get(element.getNombre());
                Double value = Double.parseDouble(valor);
                Double elValue = Double.parseDouble(element.getValue() == null?"+1000000":element.getValue());
                return value <= elValue;                
         }
         
         /**
          * Check if an element is greater than.
          * 
          * @param element  The condition element that will be evaluated.
          * @param valores  A hash map with all the values for the screen.
          * 
          * @return True if the element value is grater than screen value, false otherwise.
          */
         private boolean isGraterThanEquals(GatorConditionElementData element, HashMap valores) {
                String valor = valores.get(element.getNombre()) == null?"-10000":(String)valores.get(element.getNombre());
                Double value = Double.parseDouble(valor);
                Double elValue = Double.parseDouble(element.getValue() == null?"-10000":element.getValue());
                return value >= elValue;                
         }
         /**
          * Check if an element is greater than.
          *                    
          * 
          * @return The condition elements as ArrayList.
          */
         public ArrayList<GatorConditionElementData> getElements() {                
                return this.elementos;
         }
         
         /**
          * Check if an element is equals.
          * 
          * @param element  The condition element that will be evaluated.
          * @param valores  A hash map with all the values for the screen.
          * 
          * @return True if the values are equal, false otherwise.
          */
         private boolean isLike(GatorConditionElementData element, HashMap valores) {                
                Pattern likePattern = Pattern.compile(element.getValue());
                String valor = valores.get(element.getNombre()) == null?"":(String)valores.get(element.getNombre());
                logs.logIt("isLike(pattern):", element.getValue(), "Gator Apps", "GUI Pal", 0);
                logs.logIt("isLike(valor):", valor, "Gator Apps", "GUI Pal", 0);
                logs.logIt("isLike(find):", likePattern.matcher(valor).find() + "", "Gator Apps", "GUI Pal", 0);
                return likePattern.matcher(valor).find();
         }
        /**
         * Allows to set the element's id.
         * 
         * @param i    The string representing the element's id.
         */
        public void setI(int i) {
                this.i = i;
                this.replaceI = true;
        }
        /**
         * Allows to retrieve the element's id.
         * 
         * @return The value for this element.
         */
        public int getI() {
                return this.i;
        }
}
