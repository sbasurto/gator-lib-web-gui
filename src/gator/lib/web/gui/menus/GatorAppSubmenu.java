/*
 * Copyright (C) 2020 Sergio Basurto Juárez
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
package gator.lib.web.gui.menus;

import gator.lib.web.gui.data.GatorScreenData;
import org.xnap.commons.i18n.I18n;

/**
 * A Gator App sub-menu. 
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorAppSubmenu extends GatorScreenData {                       
        /**
         * Sub-menu's menu's id.
         */
        private String menuId = "";
        
        /**
         * Sub-menu's menu's label.
         */
        private String menuEtiqueta = "";
        
        /**
         * Sub-menu's menu's label.
         */
        private String menuEtiquetaPlural = "";
                
        
        /**
         * Allows to retrieve  sub-menu's menu's id.         
         * 
         * @return The sub-menu's title.
         */
        public String getMenuId() {
                return menuId;
        }
        
        /**
         * Allows to retrieve  sub-menu's title.
         * 
         * @param i18n  An instance of object I18n to make screen translation.
         * 
         * @return The sub-menu's title.
         */
        public String getMenuLabel(I18n i18n) {
                if(this.menuEtiquetaPlural.equals("")) {                
                        return i18n.tr(this.menuEtiqueta == null?"":this.menuEtiqueta);
                } else {
                        return i18n.trn(this.menuEtiqueta == null?"":this.menuEtiqueta, this.menuEtiquetaPlural, 2);
                }
        }
}
