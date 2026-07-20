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

import java.util.ArrayList;
import org.xnap.commons.i18n.I18n;

/**
 * GatorAppAccion describe an action to be performed at GUI level.
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorAppKPIRow {                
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
         * Board rows.
         */
        private final ArrayList<GatorAppKPIElement> elementos = new ArrayList<>();
        
        /**
         * Allows to retrieve  pool id.
         * 
         * @return The row's id.
         */
        public String getRowId() {
                return this.id == null?"":this.id;
        }
        
        /**
         * Allows to retrieve row's title.
         * 
         * @param i18n  An instance of object I18n to make screen translation.
         * 
         * @return The row's title.
         */
        public String getRowTitle(I18n i18n) {
                if(this.tituloPlural.equals("")) {                
                        return i18n.tr(this.titulo == null?"":this.titulo);
                } else {
                        return i18n.trn(this.titulo == null?"":this.titulo, this.tituloPlural, 2);
                }
        }
        
        /**
         * Allows to retrieve row's elements.
         * 
         * @return The row's elements.
         */
        public ArrayList<GatorAppKPIElement> getRowElements() {
                return this.elementos == null?new ArrayList<>():this.elementos;
        }
}