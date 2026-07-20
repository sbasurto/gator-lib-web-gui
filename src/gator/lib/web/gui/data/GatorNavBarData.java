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

import java.util.ArrayList;

/**
 *
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorNavBarData {
        /**
         * The id for the bar.
         */
         private String id;
        /**
         * The logo for the navigation bar.
         */
        GatorElementData logo;
        
        /**
         * The button for the navigation bar when mobile.
         */
        GatorElementData boton;
        
        /**
         * Main div classes.
         */
        String divClases = "";
        
        /**
         * Main UL classes.
         */
        String itemsClases = "";
        
        /**
          * Navigation bar items.
          */
         private ArrayList<GatorElementData> barItems = new ArrayList<>();
         
         /**
          * Allows to set logo for the navigation bar.
          * 
          * @param _logo   An element screen data for logo.
          */
         public void setLogo(GatorElementData _logo) {
                this.logo = _logo;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return logo The logo for this navigation bar.
          */
         public GatorElementData getLogo() {
                return this.logo;
         }
         /**
          * Allows to set navigation bar's items.
          * 
          * @param element   New main element to add.
          */
         public void addNavBarItem(GatorElementData element) {
                this.barItems.add(element);
         }
         /**
          * Allows to set navigation bar items.
          * 
          * @param items  The array of items for this navigation bar.
          */
         public void getNavBarItems(ArrayList<GatorElementData> items) {
                this.barItems = items;
         }
         /**
          * Allows to retrieve navigation bar items.
          * 
          * @return  The items for this navigation bar.
          */
         public ArrayList<GatorElementData> getNavBarItems() {
                return this.barItems;
         }
         /**
          * Allows to set logo for the navigation bar.
          * 
          * @param clases   The CSS classes that will be used in this bar.
          */
         public void setDivClases(String clases) {
                this.divClases = clases;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return The CSS classes for this navigation bar.
          */
         public String getDivClases() {
                return this.divClases;
         }
         /**
          * Allows to set CSS classes for the navigation bar.
          * 
          * @param clases   The CSS classes that will be used in this bar.
          */
         public void setItemClases(String clases) {
                this.itemsClases = clases;
         }
         
         /**
          * Allows to retrieve CSS classes for navigation bar.
          * 
          * @return The CSS classes for this navigation bar.
          */
         public String getItemClases() {
                return this.itemsClases;
         }
         /**
          * Allows to set id for the navigation bar.
          * 
          * @param _id   The id that will be used in this bar.
          */
         public void setId(String _id) {
                this.id = _id;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return The id for this navigation bar.
          */
         public String getId() {
                return this.id;
         }
         /**
          * Allows to set logo for the navigation bar.
          * 
          * @param _boton   An element screen data for logo.
          */
         public void setBoton(GatorElementData _boton) {
                this.boton = _boton;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return logo The logo for this navigation bar.
          */
         public GatorElementData getBoton() {
                return this.boton;
         }
}
