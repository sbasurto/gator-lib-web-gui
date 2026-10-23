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


import gator.lib.logs.GappLogging;
import gator.lib.web.gui.data.GatorConditionData;
import gator.lib.web.gui.data.GatorElementData;
import java.util.ArrayList;
import java.util.HashMap;
import org.xnap.commons.i18n.I18n;

/**
 * GatorAppButton represent a standard button for Gator Applications is just
 * a simple representation of a button.
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorAppButton {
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
         * Action's conditions for report.
         */
        private final ArrayList<String> condiciones = new ArrayList<>();
        
        /**
         * Action's replacements for report.
         */
        private final ArrayList<HashMap<String,String>> reemplazos = new ArrayList<>();
        
        /**
         * Button label.
         */
        private String etiqueta = "";
        
        /**
         * Button plural label.
         */
        private String etiquetaPlural = "";
        
        /**
         * Button context for label translation.
         */
        private String etiquetaContexto = "";
        
	/**
	 * Button name.
	 */
	private String nombre = "";
        
        /**
	 * Button report.
	 */
	private String reporte = "";

	/**Button icon.
	 */
        private String icono = "";

	/**
	 * Button type, default primary;
	 */
        private String tipo = "btn btn-primary";

        /**
         * Button function for execute as JS.
         */
        private String accion = "";
        
        /**
         * Button function for execute as JS.
         */
        private String theWidth = "";
        
        /**
         * Button function for execute as JS.
         */
        private String theHeight = "h-100";

        /**
         * Button function for execute as JS.
         */
        private String funcion = "";

        /**
         * A JSP that will be linked to this button.
         */
        private String jsp = "";

        /**
         * Button master id name.
         */
        private String masterIdName = "";
        
        /**
         * Button's id.
         */
        private String id = "";

        /**
         * Constant for icon right icon position;
         */
        public static int BEFORE = 0;

        /**
         * Constant for icon left icon position;
         */
        public static int AFTER = 1;


	/**
         * Button has actions or not.
         */
        boolean conAcciones = false;	

        /**
         * Button actions, a button has a drop down with actions.
         */
        ArrayList<GatorAppAccion> acciones = new ArrayList<>();
        
        
        /**
         * Button parameters.
         */
        ArrayList<HashMap<String,String>> parametros = new ArrayList<>();
        
        
        /**
         * Button's conditions that determine if button is visible or not.
         */
        GatorConditionData condicion = new GatorConditionData();
        
        GappUUIDFactory gappUUID = new GappUUIDFactory();
        
        /**
         * Button actions, a button has a drop down with actions.
         */
        ArrayList<String> valores = new ArrayList<>();

	/**
	 * Constructor for the class.
	 *
         * @param etiqueta      The label of the button.
         * @param nombre        The DOM name and id.
         * @param icono         The icon to be used on button.
         * @param tipo          The bootstrap type of button.
	 */
        public GatorAppButton(
		String etiqueta,
                String nombre,
                String icono,
		String tipo) {
                this.etiqueta = etiqueta;
                this.nombre = nombre;
                this.icono = icono;
                this.tipo = tipo;
        }
        /**
	 * Constructor for the class.
	 *
         * @param id            Button's id.
         * @param etiqueta      The label of the button.
         * @param nombre        The DOM name and id.
         * @param icono         The icon to be used on button.
         * @param tipo          The bootstrap type of button.
	 */
        public GatorAppButton(
                String id,
		String etiqueta,
                String nombre,
                String icono,
		String tipo) {
                this.id = id;
                this.etiqueta = etiqueta;
                this.nombre = nombre;
                this.icono = icono;
                this.tipo = tipo;
        }
        /**
	 * Allows to retrieve button's label.
	 *
	 * @return A string representing the button label.
	 */
        private String getLabel() {
                return this.etiqueta == null?"":this.etiqueta;
        }
        
        /**
	 * Allows to retrieve button's label.
	 *
	 * @return A string representing the button label.
	 */
        private String getLabelPlural() {
                return this.etiquetaPlural == null?"":this.etiquetaPlural;
        }
        
        /**
	 * Retrieve button's label's context.
	 *
	 * @return The context for use in translation of label or empty if there is not.
	 */
        private String getLabelContext() {
                return this.etiquetaContexto == null?"":this.etiquetaContexto;
        }
        /**
	 * Allows to retrieve button's label.
	 *
         * @param i18n  The i18n object to use in translation.
         * 
         * @see org.xnap.commons.i18n.I18n
         * 
	 * @return A string representing the button label.
	 */
        public String getButtonLabel(I18n i18n) {
                String realLabel;
                if(!this.getLabel().equals("") && !this.getLabel().equals("none")) {
                        if(!this.getLabelContext().equals("")){
                                if(!this.getLabelPlural().equals("")) {
                                        realLabel = i18n.trnc(this.getLabelContext(), this.getLabel(), this.getLabelPlural(), 2);
                                } else {
                                        realLabel = i18n.trc(this.getLabelContext(), this.getLabel());
                                }
                        } else {
                                if(!this.getLabelPlural().equals("")) {
                                        realLabel = i18n.trn(this.getLabel(), this.getLabelPlural(), 2);
                                } else {
                                        realLabel = i18n.tr(this.getLabel());
                                }
                        }
                } else {
                    if(this.getLabel().equals("none")) {
                            realLabel = "";
                    } else {
                            realLabel = "Sin etiqueta";
                    }
                }                
                return realLabel;
        }
	/**
	 * Allows to set button's label.
	 *
	 * @param label		The label of the button, also the name can be used.
	 */
	public void setLabel(String label) {
		this.etiqueta = label;
	}

	/**
	 * Allow to obtain the main attributes of button.
	 *
	 * @return A string representing all the attributes of a button.
	 */
        public String getName() {
                return this.nombre == null?"":this.nombre;
        }

	/**
	 * Allows to set button's name.
	 *
	 * @param name		The name of the button, also the label can be used.
	 */
	public void setName(String name) {
		this.nombre = name;
	}

        /**
	 * Allow to obtain the main attributes of button.
	 *
         * @param valoresScr    Hash map containing all the values for the screen.
	 * @return A string an action for the button, this is different of button's actions.
	 */
        public String getAccion(HashMap<String, String> valoresScr) {
                String tmpAccion = this.accion;
                if(this.valores != null) {
                        if(!this.valores.isEmpty()) {
                                for(String x : this.valores) {
                                        String tmpValor = valoresScr.get(x) == null?"":valoresScr.get(x);
                                        tmpAccion = tmpAccion.replace(x, tmpValor);                                       
                                }
                        }
                }
                return tmpAccion == null?"":tmpAccion;
        }
        /**
	 * Allow to obtain the main attributes of button.
	 *
         * @param valoresScr    Hash map containing all the values for the screen.
	 * @return A string an action for the button, this is different of button's actions.
	 */
        public String getAccion(HashMap<String, String> valoresScr, GatorElementData elemento) {
                String tmpAccion = this.accion;
                if(this.valores != null) {
                        if(!this.valores.isEmpty()) {
                                for(String x : this.valores) {
                                        String tmpValor = valoresScr.get(x) == null?"":valoresScr.get(x);
                                        tmpAccion = tmpAccion.replace(x, tmpValor);                                       
                                }
                        }
                }
                if(elemento.mustReplaceI()) {
                        tmpAccion = tmpAccion.replaceAll("::i::", elemento.getI() + "");
                }
                return tmpAccion == null?"":tmpAccion;
        }
        
        /**
	 * Allow to obtain the main attributes of button.
	 *         
	 * @return A string an action for the button, this is different of button's actions.
	 */
        public String getAccion() {
                return this.accion == null?"":this.accion;
        }

	/**
	 * Allows to set button's name.
	 *
	 * @param accion	The name of the button, also the label can be used.
	 */
	public void setAccion(String accion) {
		this.accion = accion;
	}

	
        
        /**
	 * Allow to retrieve the value of button including icons.
	 *
         * @param posicion      A string containing position of the icon.
         * @param i18n          A GETTEXT object to translate button label.
	 * @return A string representing the value of button.
	 */
        public String getButtonLabel(int posicion, I18n i18n) {
                if(posicion == 1 && !isEmpty(this.icono)) {
                        return this.getButtonLabel(i18n) + " <i class=\"" + this.icono + "\"></i>";
                } else if(posicion == 0 && !isEmpty(this.icono)) {
                        return "<i class=\"" + this.icono + "\"></i> " + this.getButtonLabel(i18n);
                } else {
                        return this.getButtonLabel(i18n);
                }
        }


        /**
         * Allows to retrieve the button function.
         *
         * @return  Button's function.
         */
        public String getFn() {
                return this.funcion == null?"":this.funcion;
        }

	/**
	 * Allows to set button's function.
	 *
	 * @param funcion	Button's function.
	 */
	public void setFn(String funcion) {
		this.funcion = funcion;
	}

        /**
         * Allows to retrieve the button function.
         *
         * @return  Button's function.
         */
        public String getId() {
                gappUUID = new GappUUIDFactory();
                if(this.id == null) {                        
                        this.id = gappUUID.getUUID();
                } else if(this.id.equals("")) {
                        this.id = gappUUID.getUUID();
                }
                return this.id;
        }

	/**
	 * Allows to set button's id.
	 *
	 * @param id	Button's id for DOM id and name attributes.
	 */
	public void setId(String id) {
		this.id = id;
	}

        /**
         * Allows to retrieve button's type.
         *
         * @return Button type by default is primary.
         */
        public String getType() {
                return ellipsisClasses(this.etiqueta, this.tipo == null?"btn btn-primary":this.tipo);
        }

        /** Keeps lookup buttons consistent while preserving size and layout classes. */
        public static String ellipsisClasses(String label, String classes) {
                if (!"...".equals(label == null ? "" : label.trim()) && !"…".equals(label == null ? "" : label.trim())) {
                        return classes;
                }
                String preserved = (classes == null ? "" : classes)
                        .replaceAll("(?<!\\S)btn-(?:outline-)?(?:primary|secondary|success|danger|warning|info|light|dark|link|default)(?!\\S)", "")
                        .replaceAll("(?<!\\S)(?:btn|gator-ellipsis-button)(?!\\S)", "")
                        .trim().replaceAll("\\s+", " ");
                return "btn btn-info gator-ellipsis-button" + (preserved.isEmpty() ? "" : " " + preserved);
        }

	/**
	 * Allows to set button's type.
	 *
	 * @param type	Button's type.
	 */
	public void setType(String type) {
		this.tipo = type;
	}

        /**
         * Allows to retrieve button's type.
         *
         * @return Button's icon.
         */
        public String getIcon() {
                return this.icono == null?"":this.icono;
        }

	/**
	 * Allows to set button's icon.
	 *
	 * @param icon	Button's icon.
	 */
	public void setIcon(String icon) {
		this.icono = icon;
	}

        /**
         * Allows to retrieve button actions
         *
         * @return  Button's actions.
         */
        public ArrayList<GatorAppAccion> getAcciones() {
                return this.acciones == null?new ArrayList<>():this.acciones;
        }

        /**
         * Allows to retrieve if button has actions.
         *
         * @return True if has actions false otherwise.
         */
        public boolean hasActions() {
                int size = this.acciones == null?0:this.acciones.size();
                return size > 0;
        }

        /**
         * Allows to add new actions to the button.
         *
         * @param accion    An action for the button a java script function.
         */
        public void addAction(GatorAppAccion accion) {
                this.acciones.add(accion);
                this.conAcciones = true;
        }
        
        /**
         * Tell us if the button is visible, accordingly to some conditions,
         * that should met.
         * 
         * @param  valores A hash map with screen values.
         * @param  buttonName The name of button.
         * @return  A flag true is visible, false is not.
         */
        public boolean amIVisible(HashMap valores, String buttonName) {
                if(condicion == null) {
                        return true;
                }     
                GappLogging logs = new GappLogging();
                logs.logIt("Condition Data:", buttonName, "Gator Apps", "GUI Pal", 0);
                if(condicion.getElements().isEmpty()) {
                    return true;
                } else {
                    return condicion.testCondition(valores);
                }
        }
        /**
         * Tell us if the button is visible, accordingly to some conditions,
         * that should met.
         * 
         * @param  valores A hash map with screen values.
         * @return  A flag true is visible, false is not.
         */
        public boolean amIVisible(HashMap valores) {
                GappLogging logs = new GappLogging();
                if(condicion == null) {
                        logs.logIt("Condition returning:", "Returning: true [conditions is null]:", "Gator Apps", "GUI Pal", 0);
                        return true;
                }
                if(condicion.getElements().isEmpty()) {
                    logs.logIt("Condition returning:", "Returning: true [no conditions]:", "Gator Apps", "GUI Pal", 0);
                    return true;
                } else {
                    boolean flag = condicion.testCondition(valores);
                    logs.logIt("Condition returning:", "Returning: test:" + flag, "Gator Apps", "GUI Pal", 0);
                    return flag;
                }
        }
        
        /**
         * Test for a String element if it is null or "".
         * 
         * @param value     String to test.
         * 
         * @return A boolean flag true if is empty, false otherwise.
         */
        private boolean isEmpty(String value) {
                if(value == null) return true;
                return value.equals("");
        }
        
        /**
         * Allows to retrieve if button has action.
         *
         * @return True if has action, false otherwise.
         */
        public boolean hasAction() {                
                return this.conAccion;
        }
}
