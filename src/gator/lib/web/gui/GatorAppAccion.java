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

import java.util.ArrayList;
import java.util.HashMap;
import org.xnap.commons.i18n.I18n;

/**
 * GatorAppAccion describe an action to be performed at GUI level.
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorAppAccion {
        /**
         * Action id.
         */
         private String accionId = "";

         /**
          * Action actual action.
          */
         private String accion = "";

         /**
          * Action name.
          */
         private String nombre = "";
         
         /**
          * Action name.
          */
         private String nombrePlural = "";
         
         /**
          * Action context name.
          */
         private String nombreContexto = "";
         
         /**
          * Action's report.
          */
         private String reporte = "";

         /**
          * Action icon.
          */
         private String icono = "";
         
         /**
          * The page that tells report to get in first place.
          */
         private String pagina = "";
         
         /**
          * Action's type.
          */
         private String tipo = "";
         
         /**
         * Action's conditions for report.
         */
        private final ArrayList<String> condiciones = new ArrayList<>();
        
        /**
         * Action's replacements for report.
         */
        private final ArrayList<HashMap<String,String>> reemplazos = new ArrayList<>();
        
        /**
         * Action's parameters.
         */
        ArrayList<HashMap<String,String>> parametros = new ArrayList<>();
        
        /**
         * If this action has a global action.
         */
        private boolean conAccion = false;
        
        /**
         * The global action.
         */
        private String accionGlobal = "";
        
        /**
         * The task for the global action.
         */
        private String tarea = "";
        
        /**
         * Store procedure to get report.
         */
        private String storeProcedure = "";
        
        /**
         * Constructor for the class.
         * @param accionId  Id of the action to be performed.
         * @param accion    The content of action.
         * @param nombre    The name of the action.
         * @param icono     The icon fr action.
         */
         public GatorAppAccion(String accionId, String accion, String nombre, String icono) {
                this.accionId = accionId;
                this.accion = accion;
                this.nombre = nombre;
                this.icono = icono;
         }
         
         /**
          * Retrieve the id of action.
          *
          * @return The unique identifier of action.
          */
         public String getId() {
		return this.accionId == null?"":this.accionId;
         }

         /**
          * Allows to set action's id.
          *
          * @param id The unique identifier of action.
          */
         public void setId(String id) {
		this.accionId = id ;
         }

         /**
          * Retrieve the action.
          *
          * @return     The action to be performed.
          */
         public String getAccion() {
             return this.accion == null?"":this.accion;
         }

         /**
          * Allows to set action's action.
          *
          * @param accion The actual action of the action.
          */
         public void setAccion(String accion) {
		this.accion = accion;
         }

         /**
          * Retrieve the name of the action.
          *
          * @return     The name of action.
          */
         public String getName() {
             return this.nombre == null?"":this.nombre;
         }
         
         /**
          * Allows to set action's name.
          *
          * @param name The action's name.
          */
         public void setName(String name) {
		this.nombre = name;
         }

         /**
          * Retrieve the icon of the action.
          *
          * @return     The icon of action.
          */
         public String getIcon() {
             return this.icono == null?"":this.icono;
         }

         /**
          * Allows to set action's icon.
          *
          * @param icon The action's icon.
          */
         public void setIcon(String icon) {
		this.icono = icon;
         }
         
         /**
          * Allows to set action's icon.
          *
          * @param accion The action's to be performed.
          */
         public void setAccionGlobal(String accion) {
		this.accionGlobal = accion;
         }
         
         /**
          * Retrieve the icon of the action.
          *
          * @return     The global action of action.
          */
         public String getAccionGlobal() {
             return this.accionGlobal == null?"":this.accionGlobal;
         }
         
         /**
          * Retrieve the icon of the action.
          *
          * @return     The icon of action.
          */
         public String getTarea() {
             return this.tarea == null?"":this.tarea;
         }
         /**
          * Retrieve the action's type.
          *
          * @return     The action type.
          */
         public String getType() {
             return this.tipo == null?"":this.tipo;
         }
         
         /**
          * Retrieve action name.
          * 
          * @return Action name or empty string if there is not.
          */
         private String getNombre() {
                return this.nombre == null?"":this.nombre;
         }
         /**
          * Retrieve action plural name.
          * 
          * @return Action plural  name or empty string if there is not.
          */
         private String getNombrePlural() {
                return this.nombrePlural == null?"":this.nombrePlural;
         }
         
         /**
          * Retrieve context name for translation.
          * 
          * @return Action context  name or empty string if there is not.
          */
         private String getNombreContexto() {
                return this.nombreContexto == null?"":this.nombreContexto;
         }
         /**
	 * Allows to retrieve action's label.
	 *
         * @param i18n  The i18n object to use in translation.
         * 
         * @see org.xnap.commons.i18n.I18n
         * 
	 * @return A string representing the button label.
	 */
        public String getMyName(I18n i18n) {
                String realLabel;
                if(!this.getNombre().equals("")) {
                        if(!this.getNombreContexto().equals("")) {
                                if(!this.getNombrePlural().equals("")) {
                                        realLabel = i18n.trnc(this.getNombreContexto(), this.getNombre(), this.getNombrePlural(), 2);
                                } else {
                                        realLabel = i18n.trc(this.getNombreContexto(), this.getNombre());
                                }
                        } else {
                                if(!this.getNombrePlural().equals("")) {
                                        realLabel = i18n.trn(this.getNombre(), this.getNombrePlural(), 2);
                                } else {
                                        realLabel = i18n.tr(this.getNombre());
                                }
                        }
                } else {
                    realLabel = "";
                }                
                return realLabel;
        }
}