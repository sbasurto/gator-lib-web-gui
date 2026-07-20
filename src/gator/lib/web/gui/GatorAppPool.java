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
package gator.lib.web.gui;

import gator.lib.web.gui.data.GatorConditionData;
import java.util.ArrayList;
import java.util.HashMap;
import org.xnap.commons.i18n.I18n;
/**
 * GatorAppPool describes a pool of Soft Gator Applications, this pool
 * is used to build reports.
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorAppPool {
        /**
         * Pool unique identifier.
         */
        private String poolId = "";
        
        /**
         * Pool title.
         */
        private String titulo = "";
        
        /**
         * Pool title plural.
         */
        private String tituloPlural = "";
        
        /**
         * Pool title context.
         */
        private String tituloContext = "";
        
        /**
         * Pool report.
         */
        private String reporte = "";
        
        /**
         * Pool report.
         */
        private String reporteId = "";
        
        /**
         * Pool parent menu unique identifier.
         */
        private String menuId = "";
        
        /**
         * Pool form, DOM form id element.
         */
        private String forma = "";
        
        /**
         * Pool a JSP to open when click the button.
         */
        private String jsp = "";
        
        /**
         * Pool the master id name use when open a JSP.
         */
        private String masterIdName = "";
        
        /**
         * Pool the master id value to use when open a JSP.
         */
        private String masterId = "";
        
        
        /**
         * Pool the master id value to use when open a JSP.
         */
        private String masterIdForExecuteTarea = "";
        
        /**
         * Pool's function to open detail.
         */
        private String funcion = "";
        
        /**
         * Pool's function to open detail.
         */
        private String funcionRep = "";
        
        /**
         * Pool's function to open detail.
         */
        private String funcionExtra = "";
        
        /**
         * Pool's flag to know if sum of columns is displayed.
         */
        private boolean withSumas = false;
        
        /**
         * Pool's flag to know if totals of rows is displayed, it includes number in words.
         */
        private boolean withSumatoria = false;
        
        /**
         * Pool's flag to know if totals of rows is displayed, it includes number in words.
         */
        private boolean withHeader = true;
        
        /**
         * Pool's flag to know if totals of rows is displayed, it includes number in words.
         */
        private boolean withFooter = true;
        
        /**
         * Pool's extra functions to do when detail conditions are not met.
         */
        private ArrayList<HashMap<String, Object>> funciones = new ArrayList<>();
        /**
         * Pool conditions for report.
         */
        private final ArrayList<String> condiciones = new ArrayList<>();
        
        /**
         * Pool conditions for report.
         */
        private final ArrayList<String> condicionesFunc = new ArrayList<>();
        
        /**
         * Pool buttons.
         */
        private final ArrayList<GatorAppButton> botones = new ArrayList<>();
        
        /**
         * Pool actions.
         */
        private final ArrayList<GatorAppAccion> acciones = new ArrayList<>();
        
        /**
         * Pool dates, a set of buttons representing dates to filter a report
         * on the pool.
         */
        private final ArrayList<GatorAppButton> fechas = new ArrayList<>();
        
        /**
         * Pool's parameters.
         */
        ArrayList<HashMap<String,String>> parametros = new ArrayList<>();
        
        /**
         * Condition to show detail.
         */
        GatorConditionData condicionDet = new GatorConditionData();
        
        /**
          * Screen's values.
          */
         private final HashMap<String, String> valores = new HashMap<>();
        
        /**
         * Class constructor.
         */
        public GatorAppPool() {}
        
        /**
         * Allows to retrieve  pool id.
         * 
         * @return The pool's id.
         */
        public String getPoolId() {
                return this.poolId == null?"":this.poolId;
        }
        /**
         * Allows to retrieve  pool id.
         * 
         * @param i18n  An instance of object I18n to make screen translation.
         * 
         * @return The pool's title.
         */
        public String getPoolTitle(I18n i18n) {                
                if(!this.tituloContext.equals("")) {
                        if(this.tituloPlural.equals("")) {                
                                return i18n.trc(this.tituloContext, this.titulo == null?"":this.titulo);
                        } else {
                                return i18n.trnc(this.tituloContext, this.titulo == null?"":this.titulo, this.tituloPlural, 2);
                        }
                        
                } else {
                        if(this.tituloPlural.equals("")) {                
                                return i18n.tr(this.titulo == null?"":this.titulo);
                        } else {
                                return i18n.trn(this.titulo == null?"":this.titulo, this.tituloPlural, 2);
                        }
                }
        }
        /**
         * Allows to retrieve  pool id.
         * 
         * @return The pool's report name.
         */
        public String getPoolReport() {
                return this.reporte == null?"":this.reporte;
        }
        /**
         * Allows to retrieve  pool id.
         * 
         * @return The pool's menu id.
         */
        public String getPoolMenu() {
                return this.menuId == null?"":this.menuId;
        }
        /**
         * Allows to retrieve  pool id.
         * 
         * @return The pool's form id.
         */
        public String getPoolForm() {
                return this.forma == null?"":this.forma;
        }
        
        /**
         * Allows to retrieve  pool's function for detail.
         * 
         * @return The pool's function for detail empty string when none.
         */
        public String getFunction() {
                return this.funcion == null?"":this.funcion;
        }
        
        /**
         * Allows to retrieve  pool's extra functions for detail.
         * 
         * @return The pool's function for detail empty string when none.
         */
        public ArrayList<HashMap<String, Object>> getFunctions() {
                return this.funciones;
        }
        /**
         * Allows to retrieve  pool's buttons.
         * 
         * @return The pool's form id.
         */
        public ArrayList<GatorAppButton> getPoolButtons() {
                return this.botones == null?new ArrayList<>():this.botones;
        }
        
        /**
         * Allows to retrieve  pool actions.
         * 
         * @return The pool's actions.
         */
        public ArrayList<GatorAppAccion> getPoolActions() {
                return this.acciones == null?new ArrayList<>():this.acciones;
        }
        
        /**
         * Allows to retrieve  pool's conditions.
         * 
         * @return The pool's conditions.
         */
        public ArrayList<String> getCondiciones() {
                return this.condiciones == null?new ArrayList<>():this.condiciones;
        }
        /**
         * Allows to retrieve  pool's buttons.
         * 
         * @return The pool's form id.
         */
        public ArrayList<GatorAppButton> getPoolFechas() {
                return this.fechas == null?new ArrayList<>():this.fechas;
        }
        /**
         * Allows to retrieve  pool master id name.
         * 
         * @return The pool's master id name.
         */
        public String getMasterIdName() {
                return this.masterIdName == null?"":this.masterIdName;
        }
        /**
         * Allows to retrieve  pool master id name.
         * 
         * @return The pool's master id name.
         */
        public String getMasterIdForExecuteTarea() {
                return this.masterIdForExecuteTarea == null?"":this.masterIdForExecuteTarea;
        }
        /**
         * Allows to retrieve  pool JSP.
         * 
         * @return The pool's JSP.
         */
        public String getPoolJSP() {
                return this.jsp == null?"":this.jsp;
        }
        /**
         * Allows to retrieve  pool master id value.
         * 
         * @return The pool's master id value.
         */
        public String getMasterId() {
                return this.masterId == null?"":this.masterId;
        }
        
        /**
          * Allows to retrieve pool's values hash map.
          * 
          * @return  The screen of the status.
          */
         public HashMap<String, String> getValores() {
                return this.valores;
         }
         
         /**
          * Allows to retrieve if pool must show header.
          * 
          * @return  A boolean telling if header must be shown.
          */
         public boolean isHeaderVisible() {
                return withHeader;
         }
         /**
          * Allows to retrieve if pool must show footer.
          * 
          * @return  A boolean telling if footer must be shown.
          */
         public boolean isFooterVisible() {
                return withFooter;
         }
}
