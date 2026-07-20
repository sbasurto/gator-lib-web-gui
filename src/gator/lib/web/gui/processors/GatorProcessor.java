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
package gator.lib.web.gui.processors;

import gator.lib.web.gui.data.GatorElementData;
import gator.lib.web.gui.data.GatorScreenData;

/**
 *
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorProcessor {
        /**
         * Get the right quotes for the data and element.
         * @param screenData The data for the screen.
         * @param elemento The element that will use data.
         * @return The right quotes.
         */
        public String getComillas(GatorScreenData screenData, GatorElementData elemento) {
                String comillas = "\"";
                if(screenData.getValue(elemento.getValue()).contains("\"")) {
                        comillas = "'";
                }
                return comillas;
        }
}
