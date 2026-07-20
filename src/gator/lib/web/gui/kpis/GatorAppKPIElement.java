/*
 * Copyright (C) 2020 Sergio Basurto Juárez
 *
 * This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU General Public License
 * as published by the Free Software Foundation; either version 2
 * of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place - Suite 330, Boston, MA  02111-1307, USA.
 */
package gator.lib.web.gui.kpis;

import gator.lib.web.gui.GatorAppPool;
import java.util.ArrayList;
import java.util.HashMap;
import org.xnap.commons.i18n.I18n;

/**
 * GatorAppAccion describe an action to be performed at GUI level.
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorAppKPIElement {                
        /**
         * KPI's unique identifier.
         */
        private String id = "";
        
        /**
         * KPI's tittle.
         */
        private String titulo = "";
        
        /**
         * KPI's title for plural words.
         */
        private String tituloPlural = "";
        
        /**
         * KPI's title for plural words.
         */
        private String tipo = "";
        
        /**
         * Element's columns, this will be the columns for bootstrap class.
         */
        private String columnLength = "6";
        
        /**
         * Element's icon.
	 */
        private String icono = "";
        
        /**
         * Constant for icon right icon position;
         */
        public static int BEFORE = 0;

        /**
         * Constant for icon left icon position;
         */
        public static int AFTER = 1;
                
        /**
         * Constant for icon left icon position;
         */
        public GatorAppKPIContenido contenido = new GatorAppKPIContenido();
        
        /**
          * Screen's values.
          */
         private final ArrayList<GatorAppPool> pools = new ArrayList<>();
                           
         /**
          * Element's parameters.
          */
         private final ArrayList<HashMap<String, String>> parametros = new ArrayList<>();
        
        /**
         * Allows to retrieve  element id.
         * 
         * @return The element's id.
         */
        public String getElementId() {
                return this.id == null?"":this.id;
        }
        
        /**
         * Allows to retrieve  pool id.
         * 
         * @param i18n  An instance of object I18n to make screen translation.
         * 
         * @return The element's title.
         */
        public String getElementTitle(I18n i18n) {
                if(this.tituloPlural.equals("")) {
                        return i18n.tr(this.titulo == null?"":this.titulo);
                } else {
                        return i18n.trn(this.titulo == null?"":this.titulo, this.tituloPlural, 2);
                }
        }
        
        /**
         * Allows to retrieve element's type.
         * 
         * @return The element type.
         */
        public String getType() {
                return this.tipo;
        }
        
        /**
         * Allows to set the column length for this element.
         * 
         * @param columnLength     The column length for element.
         */
        public void setColumnLength(String columnLength) {
                this.columnLength = columnLength;
        }
        /**
         * Allows to retrieve the element's length.
         * 
         * @return The column length for this element.
         */
        public String getColumnLength() {
                return this.columnLength == null?"6":this.columnLength;
        }
        
        /**
         * Allows to retrieve element's type.
         * 
         * @return The element type.
         */
        public String getIcon() {
                return this.icono;
        }
        
        /**
         * Allows to retrieve element's type.
         * 
         * @return The element type.
         */
        public GatorAppKPIContenido getContent() {
                return this.contenido;
        }
        
        /**
          * Allows to retrieve element's pools.
          * 
          * @return  The pools for this screen.
          */
         public ArrayList<GatorAppPool> getPools() {
                return this.pools;
         }
         
         /**
          * Allows to retrieve pool's values hash map.
          * 
          * @return  The screen of the status.
          */
         public ArrayList<HashMap<String, String>> getParameters() {
                return this.parametros;
         }
}
