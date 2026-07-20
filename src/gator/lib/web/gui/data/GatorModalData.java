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
package gator.lib.web.gui.data;

/**
 * GatorModalData allows the creation of a modal screen with any code needed.
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorModalData extends GatorScreenData {         
        private String ariaLabel = "";
        
        /**
         * Allows to retrieve aria label for bootstrap4 modal.
         * 
         * @return The aria label for this modal.
         */
        public String getAriaLabel() {
                return this.ariaLabel.equals("")?"Close":this.ariaLabel;
        }
}
