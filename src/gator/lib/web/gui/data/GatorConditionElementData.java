/*
 * Copyright (C) 2023 Sergio Basurto Juárez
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

import java.util.ArrayList;

/**
 *
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorConditionElementData {
        /**
         * Element's name.
         */
        private String nombre = "";
        
        /**
         * Element's value.
         */
        private String valor = "";                
        
        /**
         * Element's how name and value must be related.
         */
        private String is = "";
        
        /**
         * Element's position within elements array.
         */
        private Integer index = -1;
        
        /**
         * Values for element.
         */
        private ArrayList<String> valores = new ArrayList<>();
                        
        /**
         * Tells how is glued to other elements.
         */
        private String glue = "";
        
        /**
         * Tells how is glued to other elements.
         */
        private boolean myFlag = true;
        
        /**
         * Element's id.
         */
        private int i = 0;
        
        /**
         * Element must replace i.
         */
        private boolean replaceI = false;
        
        /**
         * Allows to set the element's id.
         * 
         * @param nombre    The string representing the element's id.
         */
        public void setNombre(String nombre) {
                this.nombre = nombre;
        }
        /**
         * Allows to retrieve the element's id.
         * 
         * @return The value for this element.
         */
        public String getNombre() {
                return replaceI?this.nombre.replaceAll("::i::", this.getI() + ""):this.nombre;
        }
        /**
         * Allows to set the value for this element.
         * 
         * @param value     The value for this element.
         */
        public void setValue(String value) {
                this.valor = value;
        }
        /**
         * Allows to retrieve the element's value.
         * 
         * @return The value for this element.
         */
        public String getValue() {
                return this.valor;
        }
        /**
         * Allows to set the place holder for this element.
         * 
         * @param is     The place holder for element.
         */
        public void setIs(String is) {
                this.is = is;
        }
        /**
         * Allows to retrieve the element's value.
         * 
         * @return The place holder for this element.
         */
        public String getIs() {
                return this.is == null?"eq":this.is;
        }
        /**
         * Allows to set the label for this element.
         * 
         * @param glue     The label for element.
         */
        public void setGlue(String glue) {
                this.glue = glue;
        }
        /**
         * Allows to retrieve the element's label.
         * 
         * @return The label for this element.
         */
        public String getGlue() {
                return this.glue == null || this.glue.equals("")?"none":this.glue;
        }
        
        /**
         * Allows to add actions to element.
         * @param value A String for the value.
         */
        public void addValor(String value) {
                this.valores.add(value);
        }
        /**
         * Allows to retrieve the actions of element.
         * 
         * @return  Element's actions as string key="value";
         */
        public ArrayList<String> getValores() {                
		return this.valores;
        }
        /**
         * Allows to retrieve the actions of element.
         * 
         * @return  Element's index within elements array.
         */
        public Integer getIndex() {                
		return this.index;
        }
        /**
         * Allows to retrieve the actions of element.
         * 
         * @param  flag The element flag after comp.
         */
        public void setMyFlag(boolean flag) {                
		this.myFlag = flag;
        }        
        /**
         * Allows to retrieve the actions of element.
         * 
         * @return  Element's flag.
         */
        public boolean getMyFlag() {                
		return this.myFlag;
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