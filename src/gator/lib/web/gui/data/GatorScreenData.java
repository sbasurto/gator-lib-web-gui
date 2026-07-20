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

import gator.lib.web.gui.GatorAppButton;
import gator.lib.web.gui.GatorAppOption;
import gator.lib.web.gui.GatorAppPool;
import java.util.ArrayList;
import java.util.HashMap;
import org.xnap.commons.i18n.I18n;

/**
 *
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorScreenData {
        /**
         * Screen's id.
         */
         private String id = "";
         
         /**
          * Screen's title.
          */
         private GatorTitleData titulo = new GatorTitleData();
         
         /**
          * Screen's sub title.
          */
         private GatorTitleData subtitulo = new GatorTitleData();
         
         /**
         * Screen's status.
         */
         private String estado = "";
         
         /**
         * Element's columns, this will be the columns for bootstrap class.
         */
        private String columnLength = "6";
        
        /**
         * Element's class, additional classes for the column.
         */
        private String columnClase = "";
        
        private String whenToShowPools = "default";
        
        /**
         * Total screen's details.
         */
        private int totalDetalles = 0;
        
        /**
         * Total screen's details.
         */
        private boolean usaEtiquetaEnVezDeValor = false;
         /**
          * Screen's header fields.
          */
         private final ArrayList<GatorElementData> headerElements = new ArrayList<>();
         
         /**
          * Screen's footer fields.
          */
         private final ArrayList<GatorElementData> footerElements = new ArrayList<>();
         
         /**
          * Screen's footer fields.
          */
         private final ArrayList<GatorElementData> rightElements = new ArrayList<>();
         
         /**
          * Screen's footer fields.
          */
         private final ArrayList<GatorElementData> leftElements = new ArrayList<>();
         
         /**
          * Screen's main fields.
          */
         private final ArrayList<GatorElementData> mainElements = new ArrayList<>();
         
         /**
          * Screen's main fields.
          */
         private final ArrayList<GatorElementData> metaElements = new ArrayList<>();
         
         /**
          * Screen's hidden fields.
          */
         private final ArrayList<GatorElementData> hiddenElements = new ArrayList<>();
         
         /**
          * Screen's report containers.
          */
         private final ArrayList<GatorElementData> reportContainers = new ArrayList<>();
         
         /**
          * Screen's extras.
          */
         private final ArrayList<GatorScreenData> extras = new ArrayList<>();
         
         /**
          * Screen's header fields.
          */
         private final ArrayList<GatorElementData> otherElements = new ArrayList<>();
         
         /**
          * Screen's values.
          */
         private final HashMap<String, String> valores = new HashMap<>();
         
         /**
          * Screen's values for lists.
          */
         private final HashMap<String, ArrayList<GatorAppOption>> valoresList = new HashMap<>();
         
         /**
          * Screen's parameters.
          */
         private final HashMap<String, String> parametros = new HashMap<>();
         
         /**
          * Screen's values.
          */
         private final ArrayList<GatorAppPool> pools = new ArrayList<>();
         
         /**
          * Screen's values.
          */
         private final ArrayList<GatorAppPool> leftPools = new ArrayList<>();
         
         /**
          * Screen's values.
          */
         private final ArrayList<GatorAppPool> rightPools = new ArrayList<>();
         
         /**
         * Screen's buttons.
         */
        private final ArrayList<GatorAppButton> botonesDerecha = new ArrayList<>();
        
        /**
         * Screen's buttons.
         */
        private final ArrayList<GatorAppButton> botonesIzquierda = new ArrayList<>();
        
        /**
         * Navigation bar for screen if needed.
         */
        private GatorNavBarData navigationBar = new GatorNavBarData();
        
        /**
         * Allows to set the element's use label instead of value for repeat in captura screens.
         *
         * @param flag    Boolean telling if it user label instead of value.
         */
        public void setUsaEtiquetaEnVezDeValor(boolean flag) {
                this.usaEtiquetaEnVezDeValor = flag;
        }
        /**
         * Allows to retrieve the element's use label instead of value for repeat in captura screens.
         *
         * @return PD-0303
         */
        public boolean getUsaEtiquetaEnVezDeValor() {
                return this.usaEtiquetaEnVezDeValor;
        }
        /**
          * Allows to set screen's id.
          * 
          * @param id   The screen id.
          */
         public void setId(String id) {
                this.id = id;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return id The screen of the id.
          */
         public String getId() {
                return this.id;
         }
         /**
          * Allows to set screen's title.
          * 
          * @param titulo   The screen title.
          */
         public void setTitulo(GatorTitleData titulo) {
                this.titulo = titulo;
         }
         
         /**
          * Allows to retrieve screen's title.
          * 
          * @return id The screen of the title.
          */
         public GatorTitleData getTitulo() {
                return this.titulo == null?new GatorTitleData():this.titulo;
         }
         /**
          * Allows to set screen's title.
          * 
          * @param subtitulo   The screen sub title.
          */
         public void setSubtitulo(GatorTitleData subtitulo) {
                this.subtitulo = subtitulo;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return id The screen of the id.
          */
         public GatorTitleData getSubtitulo() {
                return this.subtitulo;
         }
         /**
          * Allows to set screen's title.
          * 
          * @param estado   The screen sub title.
          */
         public void setEstado(String estado) {
                this.estado = estado;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return  The screen of the status.
          */
         public String getEstado() {
                return this.estado;
         }
         
         /**
          * Allows to add screen's header elements.
          * 
          * @param element   New header element to add.
          */
         public void addHeaderElements(GatorElementData element) {
                this.headerElements.add(element);
         }
         
         /**
          * Allows to retrieve screen's header elements.
          * 
          * @return  The header elements for the screen.
          */
         public ArrayList<GatorElementData> getHeaderElements() {
                return this.headerElements;
         }
         
         /**
          * Allows to set screen's title.
          * 
          * @param element   New main element to add.
          */
         public void addMainElements(GatorElementData element) {
                this.mainElements.add(element);
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return  The main elements for the screen.
          */
         public ArrayList<GatorElementData> getMainElements() {
                return this.mainElements;
         }
         /**
          * Allows to set screen's title.
          * 
          * @param element   New main element to add.
          */
         public void addMetaElements(GatorElementData element) {
                this.metaElements.add(element);
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return  The main elements for the screen.
          */
         public ArrayList<GatorElementData> getMetaElements() {
                return this.metaElements;
         }
         /**
          * Allows to set screen's title.
          * 
          * @param element   New main element to add.
          */
         public void addHiidenElements(GatorElementData element) {
                this.hiddenElements.add(element);
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return  The main elements for the screen.
          */
         public ArrayList<GatorElementData> getHiddenElements() {
                return this.hiddenElements;
         }
         
         /**
          * Allows to set screen's title.
          * 
          * @param element   New main element to add.
          */
         public void addExtra(GatorScreenData element) {
                this.extras.add(element);
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return  The main elements for the screen.
          */
         public ArrayList<GatorScreenData> getExtras() {
                return this.extras;
         }
         
         /**
          * Allows to check if screen has extras.
          * 
          * @return  true if has extras false otherwise.
          */
         public boolean hasExtras() {
                return this.extras.size() > 0;
         }
         /**
          * Allows to add screen's value.
          * 
          * @param key      Key for this value.
          * @param value    Value.
          */
         public void addValor(String key, String value) {
                this.valores.put(key, value);
         }
         
         /**
          * Allows to retrieve screen's value for an element.
          * 
          * @param key  The key to get value.
          * @return  The screen of the value.
          */
         public String getValue(String key) {                
                return this.valores.get(key) == null?"":this.valores.get(key);
         }
         
         /**
          * Allows to retrieve screen's translated value for an element.
          * 
          * @param key  The key to get value.
          * @param i18n I18nObject for translate.
          * @return  The screen of the value.
          */
         public String getValue(String key, I18n i18n) {
                return this.valores.get(key) == null?"":i18n.tr(this.valores.get(key));
         }
         /**
          * Allows to retrieve screen's values hash map.
          * 
          * @return  The screen of the status.
          */
         public HashMap<String, String> getValores() {
                return this.valores;
         }
         
         /**
          * Allows to retrieve screen's values hash map.
          * 
          * @param nombre The name of hash map to be retrieved.
          * @return  The screen of the status.
          */
         public ArrayList<GatorAppOption> getValoresList(String nombre) {
                return this.valoresList.get(nombre) == null?new ArrayList<GatorAppOption>():this.valoresList.get(nombre);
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
                return this.columnLength == null?"12":this.columnLength;
        }
        /**
          * Allows to set screen's title.
          * 
          * @param element   New main element to add.
          */
         public void addReportContainers(GatorElementData element) {
                this.reportContainers.add(element);
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return  The main elements for the screen.
          */
         public ArrayList<GatorElementData> getReportContainers() {
                return this.reportContainers;
         }
         /**
          * Allows to set screen's title.
          * 
          * @param boton   New main element to add.
          */
         public void addRightButton(GatorAppButton boton) {
                this.botonesDerecha.add(boton);
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return  The main elements for the screen.
          */
         public ArrayList<GatorAppButton> getRightButtons() {
                return this.botonesDerecha;
         }
         /**
          * Allows to set screen's title.
          * 
          * @param boton   New main element to add.
          */
         public void addLeftButton(GatorAppButton boton) {
                this.botonesIzquierda.add(boton);
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return  The main elements for the screen.
          */
         public ArrayList<GatorAppButton> getLeftButtons() {
                return this.botonesIzquierda;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return  The pools for this screen.
          */
         public ArrayList<GatorAppPool> getPools() {
                return this.pools;
         }
         /**
          * Allows to retrieve screen's id.
          * 
          * @return  The pools for this screen.
          */
         public ArrayList<GatorAppPool> getLeftPools() {
                return this.leftPools;
         }
         /**
          * Allows to retrieve screen's id.
          * 
          * @return  The pools for this screen.
          */
         public ArrayList<GatorAppPool> getRightPools() {
                return this.rightPools;
         }
        /**
         * Allows to set the column class for this element.
         * 
         * @param _columnClase     The column class for element.
         */
        public void setColumnClase(String _columnClase) {
                columnClase = _columnClase;
        }
        /**
         * Allows to retrieve the element's class.
         * 
         * @return The column length for this element.
         */
        public String getColumnClase() {
                return columnClase == null?"":columnClase;
        }
        /**
         * Allows to retrieve when to show pools for this screen.
         * 
         * @return When to show the pools, possible values are: default; before;
         */
        public String whenToShowPools() {
                return whenToShowPools;
        }
        /**
          * Allows to set screen's other elements.
          * 
          * @param element   New element element to add.
          */
         public void addOtherElements(GatorElementData element) {
                this.otherElements.add(element);
         }
         
         /**
          * Allows to retrieve screen's other elements list.
          * 
          * @return  The other elements for the screen.
          */
         public ArrayList<GatorElementData> getOtherElements() {
                return this.otherElements;
         }
         
         /**
          * Allows to set screen's title.
          * 
          * @param navBar   The navigation bar for the screen.
          */
         public void setNavBar(GatorNavBarData navBar) {
                this.navigationBar = navBar;
         }
         
         /**
          * Allows to retrieve screen's title.
          * 
          * @return id The screen of the title.
          */
         public GatorNavBarData getNavBar() {
                return this.navigationBar == null?new GatorNavBarData():this.navigationBar;
         }                  
         
         /**
          * Allows to add screen's header elements.
          * 
          * @param element   New header element to add.
          */
         public void addFooterElements(GatorElementData element) {
                this.footerElements.add(element);
         }
         
         /**
          * Allows to retrieve screen's header elements.
          * 
          * @return  The header elements for the screen.
          */
         public ArrayList<GatorElementData> getFooterElements() {
                return this.footerElements;
         }
         /**
          * Allows to add screen's right elements.
          * 
          * @param element   New right element to add.
          */
         public void addRightlements(GatorElementData element) {
                this.rightElements.add(element);
         }
         
         /**
          * Allows to retrieve screen's right elements.
          * 
          * @return  The right elements for the screen.
          */
         public ArrayList<GatorElementData> getRightElements() {
                return this.rightElements;
         }
         /**
          * Allows to add screen's left elements.
          * 
          * @param element   New left element to add.
          */
         public void addLeftElements(GatorElementData element) {
                this.leftElements.add(element);
         }
         
         /**
          * Allows to retrieve screen's header elements.
          * 
          * @return  The header elements for the screen.
          */
         public ArrayList<GatorElementData> getLeftElements() {
                return this.leftElements;
         }
         /**
          * Allows to retrieve element's title.
          *
          * @return totalDetalles The number of details in captura screen.
          */
         public int getTotalDetalles() {
                return this.totalDetalles;
         }
         /**
          * Allows to set element's title.
          *
          * @param total   The total number of details in captura screen.
          */
         public void setTotalDetalles(int total) {
                this.totalDetalles = total;
         }
}
