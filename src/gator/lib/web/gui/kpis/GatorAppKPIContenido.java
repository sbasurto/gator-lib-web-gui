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
import java.util.HashMap;

/**
 * GatorAppAccion describe an action to be performed at GUI level.
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorAppKPIContenido {    
        /**
         * Content dynamic title.
         */
         private String dynamicTitle = "";
    
        /**
         * Content data.
         */
        private final ArrayList<HashMap<String, String>> data = new ArrayList<>();
        
        /**
         * Content gauge.
         */
        private final HashMap<String, String> gauge = new HashMap<>();
        
        /**
         * Content footer.
         */
        private final HashMap<String, String> footer = new HashMap<>();
        
        /**
         * Content footer.
         */
        private final HashMap<String, String> header = new HashMap<>();
        
        /**
         * Content resume.
         */
        private final ArrayList<HashMap<String, String>> resume = new ArrayList<>();
        
        /**
         * Allows to retrieve content's data
         * 
         * @return The content's data.
         */
        public ArrayList<HashMap<String, String>> getContentData() {
                return this.data == null?new ArrayList<>():this.data;
        }
        
        /**
         * Allows to retrieve content's gauge.
         * 
         * @return The content's gauge.
         */
        public HashMap<String, String> getGauge() {
                return this.gauge;
        }
        
        /**
         * Allows to retrieve content's gauge.
         * 
         * @return The content's gauge.
         */
        public HashMap<String, String> getFooter() {
                return this.footer;
        }
        
        /**
         * Allows to retrieve content's gauge.
         * 
         * @return The content's gauge.
         */
        public HashMap<String, String> getHeader() {
                return this.header;
        }
        /**
         * Allows to retrieve content's resume items
         * 
         * @return The content's resume items.
         */
        public ArrayList<HashMap<String, String>> getContentResume() {                
                return this.resume == null?new ArrayList<>():this.resume;
        }
        
        /**
         * Allows to retrieve content's dynamic title.
         * 
         * @return The content's  dynamic title.
         */
        public String getDynamicTitle() {
                return this.dynamicTitle;
        }
}
