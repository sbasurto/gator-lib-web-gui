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

import gator.lib.i18.GappTranslator;
import gator.lib.logs.GappLog;
import gator.lib.web.gui.GatorAppButton;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import gator.lib.logs.GappLogging;
import gator.lib.web.gui.GatorAppOption;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xnap.commons.i18n.I18n;

/**
 * Generate HTML5.0 elements, this maps a JSON object to HTML
 * representation, with all attributes needed.
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorElementData {
        /**
         * THe object to make translations.
         */
         private final transient GappTranslator translator = new GappTranslator();
        /**
          * Screen's title.
          */
         private GatorTitleData titulo = new GatorTitleData();

         /**
          * Screen's sub title.
          */
         private GatorTitleData subtitulo = new GatorTitleData();

        /**
         * Element's id.
         */
        private String id = "";
        
        /**
         * Element's name, just for the case of radio buttons when the name and the id must be different.
         */
        private String name = "";

        /**
         * Element's id.
         */
        private String oriId = "";

        /**
         * Element's id.
         */
        private int i = 0;
        
        /**
         * Element's i to replace.
         */
        private int iToReplace = 0;
        
        /**
         * Element's tag that is first element on a cluster.
         */
        private boolean iAmFirst = false;
        
        
        /**
         * Element's value.
         */
        private String value = "";
        
        /**
         * Element's value label to repeat element in captura screens.
         */
        private String valueLabel = "";

        /**
         * Element's default value.
         */
        private String defaultValue = "";

        /**
         * Values for element.
         */
        private ArrayList<String> values = new ArrayList<>();

        /**
         * Element's place holder.
         */
        private String placeHolder = "";

        /**
         * If place holder plural form.
         */
        private String placeHolderPlural = "";

        /**
         * Element is read only.
         */
        private boolean readOnly = false;

        /**
         * Element must replace i.
         */
        private boolean replaceI = false;

        /**
         * Element's label.
         */
        private String label = "";


        /**
         * Element's icon.
         */
        private String icon = "";

        /**
         * If element label plural form.
         */
        private String labelPlural = "";

        /**
         * If element label context.
         */
        private String labelContext = "";

        /**
         * Element's type.
         */
        private String type = "";

        /**
         * Element's columns, this will be the columns for bootstrap class.
         */
        private String columnLength = "6";

        /**
         * Element's class, additional classes for the column.
         */
        private String columnClase = "";

        /**
         * Element's class, additional classes for the column.
         */
        private String columnStyle = "";

        /**
         * Element's regular expression to accept data.
         */
        private String regExp = "";

        /**
         * Element's regular expression flags to accept data.
         */
        private String flags = "";

        /**
         * Element's rows number, in case of text area for example.
         */
        private int rows = 4;

        /**
         * Element's options in case is a select box.
         */
        private ArrayList<GatorAppOption> opciones = new ArrayList<>();

        /**
         * Element's action, action to be performed when the element is clicked or other event occurs.
         */
        private ArrayList<HashMap<String,String>> actions = new ArrayList<>();

        private ArrayList<HashMap<String,String>> actions() {
                if(this.actions == null) this.actions = new ArrayList<>();
                return this.actions;
        }

        /**
         * Element's button actions, action to be performed when the element is clicked or other event occurs.
         */
        private final ArrayList<HashMap<String,String>> btnActions = new ArrayList<>();

        /**
         * Element's button array if comes with more than one button or need to customize the label, and replace "..."
         * for a specific label.
         */
        private final ArrayList<GatorAppButton> botones = new ArrayList<>();

        /**
	 * The attributes of the element for example:
	 * it must be represented as a Map Key - Val.
	 */
	private ArrayList<HashMap<String,String>> atributos = new ArrayList<>();

        /**
         * Element's sub elements.
         */
        private ArrayList<GatorElementData> elementosAntes = new ArrayList<>();

        /**
         * Element's sub elements.
         */
        private ArrayList<GatorElementData> elementosDespues = new ArrayList<>();

        /**
         * Element's sub elements.
         */
        private ArrayList<GatorElementData> elementos = new ArrayList<>();

        /**
         * Button's conditions that determine if button is visible or not.
         */
        GatorConditionData condicion = new GatorConditionData();

        /**
         * Button's conditions that determine if button is visible or not.
         */
        GatorConditionData condicion2 = new GatorConditionData();

        /**
 	 * Log instance to do the log.
	 */
	private final GappLogging gappLogger = new GappLogging();
        private final GappLog gappLog = new GappLog();

        /**
         * If the element is required.
         */
        private boolean esRequerido = false;
        
        /**
         * If the element is created at server level instead.
         */
        private boolean creaEnServidor = false;
        
        /**
         * If the element is created at server level instead.
         */
        private boolean parentCreaEnServidor = false;
        
        /**
         * If the element is created at server level instead.
         */
        private boolean usaEtiquetaEnVezDeValor = false;

        /**
         * Help text when the field is valid.
         */
        private String validFeedback = "";

        /**
         * Help text when the field is invalid.
         */
        private String noValidFeedback = "";

        /**
         * Help text when the field is valid.
         */
        private String validFeedbackPlural = "";

        /**
         * Help text when the field is invalid.
         */
        private String noValidFeedbackPlural = "";

        /**
         * Allow to pass classes for the element.
         */
        private String clases = "";

        /**
         * Allows to define specific tag for the element.
         */
        private String tag = "";

        /**
         * Element's action, action to be performed when the element is clicked or other event occurs.
         */
        private final ArrayList<HashMap<String,String>> columnaAtributos = new ArrayList<>();

        /**
         * Element values to replace in actions.
         */
        ArrayList<String> valoresToReplace = new ArrayList<>();

        /**
         * Flag telling if this element need user to be authenticated.
         */
        private boolean needAuth = false;

        /**
         * Flag assuring that only not authenticated will be used.
         */
        private boolean onlyNoAuth = false;

        /**
         * Flag telling if this element will use contexPath when url comes in value.
         */
        private boolean useContextPath = true;

        /**
         * Place holder values to replace in place holders.
         */
        ArrayList<String> placeHolderReplacements = new ArrayList<>();

        /**
         * Label values to replace in labels.
         */
        ArrayList<String> labelReplacements = new ArrayList<>();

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
         * Allows to set the element's value label for repeat in captura screens.
         *
         * @param label    The string representing the element's value label.
         */
        public void setValueLabel(String label) {
                this.valueLabel = label;
        }
        /**
         * Allows to retrieve the element's value label for repeat in captura screens.
         *
         * @return The string representing the element's value label.
         */
        public String getValueLabel() {
                return this.valueLabel;
        }
        /**
         * Allows to set the element's id.
         *
         * @param id    The string representing the element's id.
         */
        public void setId(String id) {
                this.id = id;
        }
        /**
         * Allows to retrieve the element's id.
         *
         * @return The value for this element.
         */
        public String getId() {
                return this.id == null?"":this.id;
        }
        /**
         * Allows to set that elements will be created at server level.
         *
         * @param flag    The boolean flag telling if it will be created at server level.
         */
        public void setCreaEnServidor(boolean flag) {
                this.creaEnServidor = flag;
        }
        /**
         * Allows to retrieve the element's id.
         *
         * @return The value for this element.
         */
        public boolean getCreaEnServidor() {
                return this.creaEnServidor;
        }
        /**
         * Allows to set that elements will be created at server level.
         *
         * @param flag    The boolean flag telling if it will be created at server level.
         */
        public void setParentCreaEnServidor(boolean flag) {
                this.parentCreaEnServidor = flag;
        }
        /**
         * Allows to retrieve the element's id.
         *
         * @return The value for this element.
         */
        public boolean getParentCreaEnServidor() {
                return this.parentCreaEnServidor;
        }
        /**
         * Allows to set the element's id.
         *
         * @param flag    Boolean flag telling if element is the firs one in cluster.
         */
        public void setIAmFirst(boolean flag) {
                this.iAmFirst = flag;
        }
        /**
         * Allows to retrieve the element's first flag.
         *
         * @return Boolean flag telling if element is the firs one in cluster.
         */
        public boolean getIAmFirst() {
                return this.iAmFirst;
        }
        /**
         * Allows to set the element's name.
         *
         * @param name    The string representing the element's name.
         */
        public void setName(String name) {
                this.name = name;
        }
        /**
         * Allows to retrieve the element's name.
         *
         * @return The name for this element.
         */
        public String getName() {
                return this.name.equals("")?this.id:this.name;
        }
        /**
         * Allows to set the element's id.
         *
         * @param id    The string representing the element's id.
         */
        public void setOriId(String id) {
                this.oriId = id;
        }
        /**
         * Allows to retrieve the element's id.
         *
         * @return The origin id for this element.
         */
        public String getOriId() {
                return this.oriId;
        }
        /**
         * Allows to set the value for this element.
         *
         * @param value     The value for this element.
         */
        public void setValue(String value) {
                this.value = value;
        }
        /**
         * Allows to retrieve the element's value.
         *
         * @return The value for this element.
         */
        public String getValue() {
                String inValue = this.value == null?"":this.value;
                gappLogger.logIt("Elemento.getValue:", "Reemplaza I:" + replaceI + ", i: " + getI() +", en: " + inValue, "Gator Apps", "GUI Elemento", 1000);
                if(replaceI) {
                        gappLogger.logIt("Elemento.getValue:", "Regresa:" + inValue.replaceAll("::i::", getI() + ""), "Gator Apps", "GUI Elemento", 0);
                        return inValue.replaceAll("::i::", getI() + "");
                } else {
                        gappLogger.logIt("Elemento.getValue:", "Regresa:" + inValue.replaceAll("::i::", getI() + ""), "Gator Apps", "GUI Elemento", 0);                                                        
                        return inValue;                        
                }
        }
        /**
         * Allows to replace ::i:: pattern in labels, values, and clases.
         * @param innerI The value of i that will be replaced.
         */
        public void replaceMyI(int innerI) {
                this.setId(this.getId().replaceAll("::i::", String.valueOf(innerI)));
                this.setValue(this.getValue().replaceAll("::i::", String.valueOf(innerI)));
        }
        /**
         * Allows to set the value for this element.
         *
         * @param value     The value for this element.
         */
        public void setDefualtValue(String value) {
                this.defaultValue = value;
        }
        /**
         * Allows to retrieve the element's value.
         *
         * @return The value for this element.
         */
        public String getDefaultValue() {
                return this.defaultValue;
        }
        /**
         * Allows to retrieve the element's value.
         *
         * @param screenValue The screen value.
         * @return The place holder for this element.
         */
        public String getRealValue(String screenValue) {
                String realValue = "";
                gappLogger.logIt("Elemento.getRealValue:", "VALORES, ScreenValue:" + screenValue, "Gator Apps", "GUI Elemento", 1000);
                gappLogger.logIt("Elemento.getRealValue:", "VALORES, getDefaultValue:" + getDefaultValue(), "Gator Apps", "GUI Elemento", 1000);
                gappLogger.logIt("Elemento.getRealValue:", "VALORES, getUsaEtiquetaEnVezDeValor:" + getUsaEtiquetaEnVezDeValor(), "Gator Apps", "GUI Elemento", 1000);
                if(getUsaEtiquetaEnVezDeValor()) {
                        return getValueLabel();
                } else if(screenValue == null) {
                        gappLogger.logIt("Elemento.getRealValue:", "VALORES, Entra en 1", "Gator Apps", "GUI Elemento", 1000);
                        realValue = getDefaultValue();
                } else if (screenValue.equals("")) {
                        realValue = getDefaultValue();
                        gappLogger.logIt("Elemento.getRealValue:", "VALORES, Entra en 2", "Gator Apps", "GUI Elemento", 1000);
                } else {
                        gappLogger.logIt("Elemento.getRealValue:", "VALORES, Entra en 3", "Gator Apps", "GUI Elemento", 1000);
                        realValue = screenValue;
                }
                
                return realValue;
        }
        /**
         * Allows to set the place holder for this element.
         *
         * @param placeHolder     The place holder for element.
         */
        public void setPH(String placeHolder) {
                this.placeHolder = placeHolder;
        }
        /**
         * Allows to retrieve the element's value.
         *
         * @param i18n Object to translate.
         * @return The place holder for this element.
         */
        public String getPH(I18n i18n) {
                String realPH = "";
                if(!this.placeHolderPlural.equals("")) {
                        realPH = i18n.trn(this.placeHolder, this.placeHolderPlural, 2);
                } else {
                        if(!this.placeHolder.equals("")) {
                                realPH = i18n.tr(this.placeHolder);
                        }
                }
                int i = 0;
                for(String replace: this.placeHolderReplacements) {
                        realPH = realPH.replaceAll("@" + i, replace);
                        i++;
                }
                return realPH;
        }
        /**
         * Allows to set the label for this element.
         *
         * @param label     The label for element.
         */
        public void setLabel(String label) {
                this.label = label;
        }
        /**
         * Allows to retrieve the element's label.
         *
         * @param i18n The library to do the translation.
         *
         * @return The label for this element.
         */
        public String getLabel(I18n i18n) {
                return getLabel(i18n, new HashMap<String, String>());
        }
        /**
         * Allows to retrieve the element's label.
         *
         * @param i18n The library to do the translation.
         * @param valoresScr The hash map with all screen values.
         *
         * @return The label for this element.
         */
        public String getLabel(I18n i18n, HashMap<String, String> valoresScr) {
                String realLabel = "";
                if(this.label == null) this.label = "";      
                if ("script".equals(tag) && this.label.contains("@gator/")) return ScreenActions.startup(this.label);
                translator.setI18n(i18n);
                realLabel = translator.getGenericTranslate(this.label, this.getLabelPlural(), this.getLabelContext());
                int i = 0;
                for(String replace: this.labelReplacements) {
                        String valor = valoresScr.get(replace);
                        realLabel = realLabel.replaceAll("@" + i, valor == null?replace:valor);
                        i++;
                }
                return realLabel;
        }        
        /**
         * Allows to set the type for this element.
         *
         * @param type     The label for element.
         */
        public void setType(String type) {
                this.type = type;
        }
        /**
         * Allows to retrieve the element's type.
         *
         * @return The type for this element.
         */
        public String getType() {
                return this.type == null?"text":this.type;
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
                return this.columnLength == null?"6":this.columnLength;
        }
        /**
         * Allows to add actions to element.
         * @param accion A HashMap with action,realAction as action="realAction".
         */
        public void addAction(HashMap<String,String> accion) {
                actions().add(accion);
        }
        /**
         * Allows to retrieve the actions of element.
         *
         * @param valoresScr    Hash map containing all the values for the screen.
         * @return  Element's actions as string key="value";
         */
        public String getActions(HashMap<String, String> valoresScr) {
                String tmp = "";
                String comilla = "\"";
                Pattern comillasPat = Pattern.compile("\"");
		Iterator it = actions().iterator();
		while(it.hasNext()) {
                        HashMap<String,String> attr = (HashMap<String,String>) it.next();
                        Iterator it0 = attr.entrySet().iterator();
                        while(it0.hasNext()) {
                                Map.Entry pairs = (Map.Entry) it0.next();
                                String valor = replaceValue((String) pairs.getValue(), valoresScr);
                                gappLogger.logIt("GatorElementData.getActions:", "Valor:" + pairs.getValue(), "Gator Apps", "GUI Elemento", 1000);
                                gappLogger.logIt("GatorElementData.getActions:", "GatorElementData.getActions: Reemplazar i: " + replaceI , "Gator Apps", "GUI Elemento", 1000);
                                if(comillasPat.matcher(valor).find()) {
                                    comilla = "'";
                                } 
                                if(replaceI) {
                                        tmp += pairs.getKey() + "=" + comilla + valor.replaceAll("::i::", getI() + "") + comilla + " ";
                                } else {
                                        tmp += pairs.getKey() + "=" + comilla + valor + comilla + " ";
                                }
                        }
		}
		return tmp.replaceAll("[\\s]*$", "");
        }
        /**
         * Allows to retrieve the actions of element as hash map.
         *
         * @param valoresScr    Hash map containing all the values for the screen.
         * @return  Element's actions as string key="value";
         */
        public ArrayList<HashMap<String, String>> getActionsMap(HashMap<String, String> valoresScr) {
                HashMap<String, String> tmp = new HashMap<>();
		Iterator it = actions().iterator();
		while(it.hasNext()) {
                        HashMap<String,String> attr = (HashMap<String,String>) it.next();
                        Iterator it0 = attr.entrySet().iterator();
                        while(it0.hasNext()) {
                                Map.Entry pairs = (Map.Entry) it0.next();
                                String valor = replaceValue((String) pairs.getValue(), valoresScr);
                                if(replaceI) {
                                        tmp.put((String)pairs.getKey(), valor.replaceAll("::i::", getI() + ""));
                                } else {
                                        tmp.put((String)pairs.getKey(), valor);
                                }
                        }
		}
                ArrayList <HashMap<String, String>> tmpArr = new ArrayList<>();
                tmpArr.add(tmp);
		return tmpArr;
        }
        private String replaceValue(String cadena, HashMap<String, String> valoresScr) {
                gappLog.startNewLog("GatorElementData", "replaceValue");
                gappLog.setName("Replacing-value");                
                gappLog.setFileToLog("main");
                gappLog.setLevel(0);
                gappLog.addMessage("Valores a reemplazar: " + this.valoresToReplace, 100);
                gappLog.addMessage("Cadena antes: " + cadena, 100);
                String tmpAccion = ScreenActions.resolve(cadena);
                if(this.valoresToReplace != null) {
                        if(!this.valoresToReplace.isEmpty()) {                                
                                for(String x : this.valoresToReplace) {
                                        String x1 = replaceI?x.replaceAll("::i::", getI() + ""):x;
                                        String tmpValor = valoresScr.get(x1) == null?"":valoresScr.get(x1);
                                        gappLog.addMessage("Reemplazando: replaceValue: (X -> " + x + ") = "  + x1 + ", valor=" + tmpValor, 100);
                                        tmpAccion = tmpAccion.replace(x, tmpValor);
                                }
                        }
                }                
                gappLog.addMessage("Cadena despues: " + tmpAccion, 1);
                gappLogger.logIt(gappLog, false);
                return tmpAccion == null?"":tmpAccion;
        }
        /**
         * Allows to add actions to element.
         * @param accion A HashMap with action,realAction as action="realAction".
         */
        public void addBtnAction(HashMap<String,String> accion) {
                this.btnActions.add(accion);
        }
        /**
         * Allows to retrieve the actions of element.
         *
         * @param valoresScr The hash map with all values for the screen.
         * @return  Element's button actions as string key="value";
         */
        public String getBtnActions(HashMap<String, String> valoresScr) {
                String tmp = "";
                String comilla = "\"";
                Pattern comillasPat = Pattern.compile("\"");
		Iterator it = this.btnActions.iterator();
		while(it.hasNext()) {
                        HashMap<String,String> attr = (HashMap<String,String>) it.next();
                        Iterator it0 = attr.entrySet().iterator();
                        while(it0.hasNext()) {
                                Map.Entry pairs = (Map.Entry) it0.next();
                                String valor = replaceValue((String) pairs.getValue(), valoresScr);
                                if(comillasPat.matcher(valor).find()) {
                                    comilla = "'";
                                }
                                if(replaceI) {
                                        tmp += pairs.getKey() + "=" + comilla + valor.replaceAll("::i::", getI() + "") + comilla;
                                } else {
                                        tmp += pairs.getKey() + "=" + comilla + valor + comilla;
                                }
                        }
		}
		return tmp.replaceAll("[\\s]*$", "");
        }
        /**
         * Allows to set the type for this element.
         *
         * @param readOnly     A boolean telling if element is read only or not.
         */
        public void setReadOnly(boolean readOnly) {
                this.readOnly = readOnly;
        }
        /**
         * Allows to retrieve the element's type.
         *
         * @return The type for this element.
         */
        public String getReadOnly() {
                return this.readOnly?"readonly=\"true\"":"";
        }

        /**
         * Allows to set the type for this element.
         *
         * @param regExp     Regular expression as string.
         */
        public void setRegExp(String regExp) {
                this.regExp = regExp;
        }
        /**
         * Allows to retrieve the element's type.
         *
         * @return The field that will control the data for this field.
         */
        public String getRegExp() {
                return this.regExp == null?"":"data-regexp=\"[" + this.regExp + "]\" data-flags=\"" + this.flags + "\"";
        }
        /**
         * Allows to set the type for this element.
         *
         * @param clase     The label for element.
         */
        public void setColumnClase(String clase) {
                this.columnClase = clase;
        }
        /**
         * Allows to retrieve the element's type.
         *
         * @return The type for this element.
         */
        public String getColumnClase() {
                return this.columnClase == null?"":this.columnClase;
        }

        /**
         * Allows to set the type for this element.
         *
         * @param style     The style for container column.
         */
        public void setColumnStyle(String style) {
                this.columnStyle = style;
        }
        /**
         * Allows to retrieve the element's type.
         *
         * @return The type for this element.
         */
        public String getColumnStyle() {
                return this.columnStyle == null || this.columnStyle.equals("")?"":"style=\"" + this.columnStyle + "\"";
        }
        /**
         * Allows to set the element's plural place holder.
         *
         * @param pluralPH The plural place holder value.
         */
        public void setPHPlural(String pluralPH) {
                this.placeHolderPlural = pluralPH;
        }
        /**
         * Allows to retrieve the element's type.
         *
         * @return If place holder is plural.
         */
        public String getPHPlural() {
                return this.placeHolderPlural == null?"":this.placeHolderPlural;
        }
        /**
         * Allows to retrieve the element's type.
         *
         * @return The plural form of label if exist empty otherwise
         */
        public String getLabelPlural() {
                return this.labelPlural == null?"":this.labelPlural;
        }
        /**
         * Allows to retrieve the element's type.
         *
         * @return The context form of label if exist empty otherwise
         */
        public String getLabelContext() {
                return this.labelContext == null?"":this.labelContext;
        }
        /**
         * Allows to retrieve the options of element.
         *
         * @return  Element's actions as string key="value";
         */
        public ArrayList<GatorAppOption> getOptions() {
		return this.opciones;
        }
        /**
         * Allows to retrieve the options of element.
         *
         * @param  ops Options for this element.
         */
        public void setOptions(ArrayList<GatorAppOption> ops) {
		this.opciones = ops;
        }
        /**
         * Allows to test if option of an element is selected.
         *
         * @param valor The value to be tested against to.
         *
         * @return True if it is selected, false otherwise.
         */
        public boolean amISelected(String valor) {
                return values.contains(valor);
        }
        /**
         * Allows to retrieve the actions of element.
         *
         * @return  Element's attributes as string key="value";
         */
        public String getAtttributes() {
                String tmp = "";
                String comilla = "\"";
                Pattern comillasPat = Pattern.compile("\"");
		Iterator it = this.atributos.iterator();
		while(it.hasNext()) {
                        HashMap<String,String> attr = (HashMap<String,String>) it.next();
                        Iterator it0 = attr.entrySet().iterator();
                        while(it0.hasNext()) {
                                Map.Entry pairs = (Map.Entry) it0.next();
                                String value = ScreenActions.resolve((String) pairs.getValue());
                                if(comillasPat.matcher(value).find()) {
                                    comilla = "'";
                                }
                                tmp += pairs.getKey() + "=" + comilla + value + comilla;
                        }
		}
		return tmp.replaceAll("[\\s]*$", "");
        }
        /**
         * Set values for element.
         *
         * @param   valores A hash map having values of screen.
         */
        public void setValues(HashMap<String, String> valores) {
                ArrayList<String> temporal = new ArrayList<>();
                for(String value: this.values) {
                        String inValue = valores.get(this.value) == null?value:valores.get(this.value);                        
                        temporal.add(inValue);
                }
                this.values = temporal;
        }

        /**
         * Tell us if the element is visible, accordingly to some conditions,
         * that should met.
         *
         * @param  valores A hash map with screen values.
         * @return  A flag true is visible, false is not.
         */
        public boolean amIVisible(HashMap valores) {
                gappLogger.logIt("El elemento:", getId() + " > " + getTag() + " ¿es visible?", "Gator Apps", "GUI Elemento", 200);
                if(condicion == null) {
                        condicion = new GatorConditionData();
                }
                condicion.setI(this.getI());
                return condicion.testCondition(valores);
        }

        /**
         * Tell us if a checkbox element is checked, accordingly to some conditions,
         * that should met.
         *
         * @param  valores A hash map with screen values.
         * @return  A flag true is visible, false is not.
         */
        public boolean amIChecked(HashMap valores) {
                if(condicion2 == null) {
                        condicion2 = new GatorConditionData();
                }
                return condicion2.testCondition(valores);
        }
        /**
         * Allows to set the element's i.
         *
         * @param i    The string representing the element's i.
         */
        public void setI(int i) {
                this.i = i;
        }
        /**
         * Allows to retrieve the element's i.
         *
         * @return The value for this element.
         */
        public int getI() {
                return this.i;
        }
        /**
         * Allows to retrieve  pool's buttons.
         *
         * @return The pool's form id.
         */
        public ArrayList<GatorAppButton> getButtons() {
                return this.botones == null?new ArrayList<>():this.botones;
        }
        /**
         * Allows to retrieve the element's rows.
         *
         * @return The rows for this element.
         */
        public int getRows() {
                return this.rows;
        }
        /**
         * Allow to set if the element will replace i.
         *
         * @param replaceIt Boolean flag telling if the ::i:: must be replaced.
         */
        public void setReplaceI(boolean replaceIt) {
                this.replaceI = replaceIt;
        }
        /**
         * Allow to retrieve if the element replace i.
         *
         * @return Boolean flag telling if the ::i:: must be replaced.
         */
        public boolean mustReplaceI() {
                return this.replaceI;
        }

        /**
         * Allows to retrieve if element is required.
         *
         * @return If the element is required.
         */
        public String getIsRequired() {
                if(esRequerido) {
                        return "required";
                } else {
                        return "";
                }
        }

        /**
         * Allows to retrieve the element's feedback when valid.
         *
         * @param i18n The objet to do translation.
         *
         * @return The feedback when the element is valid.
         */
        public String getValidFeedback(I18n i18n) {
                String realFeedback = "";
                translator.setI18n(i18n);
                realFeedback = translator.getGenericTranslate(this.validFeedback, this.getValidFeedbackPlural(), "");
                /*if(!this.getValidFeedbackPlural().equals("")) {
                        realFeedback = i18n.trn(this.validFeedback, this.getValidFeedbackPlural(), 2);
                } else {
                        if(!this.validFeedback.equals("")) {
                                realFeedback = i18n.tr(this.validFeedback);
                        }
                }*/
                return realFeedback;
        }

        /**
         * Allows to retrieve the element's feedback when invalid.
         *
         * @param i18n The objet to do translation.
         *
         * @return The feedback when the element is invalid.
         */
        public String getNoValidFeedback(I18n i18n) {
                String realFeedback = "";
                translator.setI18n(i18n);
                realFeedback = translator.getGenericTranslate(this.noValidFeedback, this.getNoValidFeedbackPlural(), "");
                /*if(!this.getNoValidFeedbackPlural().equals("")) {
                        realFeedback = i18n.trn(this.noValidFeedback, this.getNoValidFeedbackPlural(), 2);
                } else {
                        if(!this.noValidFeedback.equals("")) {
                                realFeedback = i18n.tr(this.noValidFeedback);
                        }
                }*/
                return realFeedback;
        }

        /**
         * Allows to retrieve the element's feedback when valid.
         *
         * @return The feedback when the element is valid.
         */
        public String getValidFeedbackPlural() {
                return validFeedbackPlural;
        }

        /**
         * Allows to retrieve the element's feedback when invalid.
         *
         * @return The feedback when the element is invalid.
         */
        public String getNoValidFeedbackPlural() {
                return noValidFeedbackPlural;
        }

        /**
         * Allows to retrieve the element's CSS classes.
         *
         * @param valoresScr Hash map containing all the values for the screen.
         *
         * @return The value for this element.
         */
        public String getClasses(HashMap<String, String> valoresScr) {
                gappLog.startNewLog("GatorElementData", "getClasses");
                gappLog.setName("Getting clases");                
                gappLog.setFileToLog("main");
                gappLog.setLevel(200);
                gappLog.addMessage("Clases: " + this.clases, 1);
                gappLog.addMessage("Valores de pantalla: " + valoresScr, 4);
                gappLogger.logIt(gappLog, false);
                String toReturn = "";                
                if(this.clases == null) {
                        this.clases = "";
                        toReturn = this.clases;
                } else {
                        if(!this.clases.isEmpty()) {
                                toReturn = replaceValue(this.clases, valoresScr);
                                if(replaceI) {
                                        toReturn = toReturn.replaceAll("::i::", this.getI() + "");
                                }
                        }
                }
                
                if ("button".equals(this.tag) || ("a".equals(this.tag) && (" " + toReturn + " ").contains(" btn "))) {
                        return GatorAppButton.ellipsisClasses(this.label, toReturn);
                }
                if ("input".equals(this.tag) && actions().stream().anyMatch(action ->
                        java.util.Set.of("button", "submit", "reset").contains(action.getOrDefault("type", "")))) {
                        return GatorAppButton.ellipsisClasses(getRealValue(valoresScr.get(getValue())), toReturn);
                }
                return toReturn;
        }
        /**
         * Allows to set the element's tag.
         *
         * @param _tag    The element's tag.
         */
        public void setTag(String _tag) {
                this.tag = _tag;
        }
        /**
         * Allows to retrieve the element's tag.
         *
         * @return The tag for this element.
         */
        public String getTag() {
                return this.tag;
        }
        /**
          * Allows to set screen's other elements.
          *
          * @param element   New element element to add.
          */
         public void addElementAntes(GatorElementData element) {
                this.elementosAntes.add(element);
         }

         /**
          * Allows to retrieve screen's other elements list.
          *
          * @return  The other elements for the screen.
          */
         public ArrayList<GatorElementData> getElementsAntes() {
                return this.elementosAntes;
         }
         /**
          * Allows to set screen's other elements.
          *
          * @param element   New element element to add.
          */
         public void addElementDespues(GatorElementData element) {
                this.elementosDespues.add(element);
         }

         /**
          * Allows to retrieve screen's other elements list.
          *
          * @return  The other elements for the screen.
          */
         public ArrayList<GatorElementData> getElementsDespues() {
                return this.elementosDespues;
         }
         /**
         * Allows to add actions to element.
         * @param accion A HashMap with action,realAction as action="realAction".
         */
        public void addColumnAttributes(HashMap<String,String> accion) {
                this.columnaAtributos.add(accion);
        }
        /**
         * Allows to retrieve the actions of element.
         *
         * @return  Element's actions as string key="value";
         */
        public String getColumnAttributes() {
                String tmp = "";
                String comilla = "\"";
                Pattern comillasPat = Pattern.compile("\"");
		Iterator it = this.columnaAtributos.iterator();
		while(it.hasNext()) {
                        HashMap<String,String> attr = (HashMap<String,String>) it.next();
                        Iterator it0 = attr.entrySet().iterator();
                        while(it0.hasNext()) {
                                Map.Entry pairs = (Map.Entry) it0.next();
                                String value = ScreenActions.resolve((String) pairs.getValue());
                                if(comillasPat.matcher(value).find()) {
                                    comilla = "'";
                                }
                                if(replaceI) {
                                        tmp += pairs.getKey() + "=" + comilla + value.replaceAll("::i::", getI() + "") + comilla;
                                } else {
                                        tmp += pairs.getKey() + "=" + comilla + value + comilla;
                                }
                        }
		}
		return tmp.replaceAll("[\\s]*$", "");
        }
        /**
         * Allows to set the icon for this element.
         *
         * @param _icon     The icon for element.
         */
        public void setIcon(String _icon) {
                this.icon = _icon;
        }
        /**
         * Allows to retrieve the element's label.
         *
         * @return The label for this element.
         */
        public String getIcon() {
                return this.icon == null?"":this.icon;
        }
        /**
         * Allows to set the plural label for this element.
         *
         * @param label     Label in plural.
         */
        public void setLabelPlural(String label) {
                this.labelPlural = label;
        }        
        /**
         * Allows to set the translate context for the element's label.
         *
         * @param context     Label in plural.
         */
        public void setLabelContext(String context) {
                this.labelContext = context;
        }        
        /**
         * Allows to retrieve if element needs authentication.
         *
         * @return The true if need authentication false if not.
         */
        public boolean getNeedAuth() {
                return this.needAuth;
        }
        /**
         * Allows to retrieve if element shows only not authenticated.
         *
         * @return The true if only show not authenticated false otherwise.
         */
        public boolean getOnlyNoAuth() {
                return this.onlyNoAuth;
        }
        /**
         * Allows to retrieve the correct quotes for element.
         *
         * @param screenData An object with all screen data.
         * @return The right quotation accordingly to value.
         */
        public String getQuotes(GatorScreenData screenData) {
                String comillas = "\"";
                if(screenData.getValue(this.getValue()).contains("\"")) {
                        comillas = "'";
                }
                return comillas;
        }
        /**
         * Allows to retrieve if element use context path.
         *
         * @return The right quotation accordingly to value.
         */
        public boolean withContextPath() {
                return this.useContextPath;
        }
        /**
          * Allows to set screen's other elements.
          *
          * @param element   New element element to add.
          */
         public void addElement(GatorElementData element) {
                this.elementos.add(element);
         }

         /**
          * Allows to retrieve screen's other elements list.
          *
          * @return  The other elements for the screen.
          */
         public ArrayList<GatorElementData> getElements() {
                return this.elementos;
         }
         /**
          * Allows to set element's title.
          *
          * @param titulo   The screen title.
          */
         public void setTitulo(GatorTitleData titulo) {
                this.titulo = titulo;
         }

         /**
          * Allows to retrieve element's title.
          *
          * @return id The screen of the title.
          */
         public GatorTitleData getTitulo() {
                return this.titulo == null?new GatorTitleData():this.titulo;
         }
         /**
          * Allows to set element's title.
          *
          * @param subtitulo   The screen sub title.
          */
         public void setSubtitulo(GatorTitleData subtitulo) {
                this.subtitulo = subtitulo;
         }
         

         /**
          * Allows to retrieve element's subtitle.
          *
          * @return id The screen of the id.
          */
         public GatorTitleData getSubtitulo() {
                return this.subtitulo== null?new GatorTitleData():this.subtitulo;
         }
         /**
          * Allows to test if element belongs to cluster, so 
          * we must loop until totalDetalles. Or call buildGeneric. 
          *
          * @param screenData   Data for screen.
          * @param elemento     Element to be converted.
          * @param i18n         Object to do translates.
          * @param contextPath  The context path in which element is being build.
          * @return The HTML string representing the element.
          */
         public String beforeBuildGeneric(GatorScreenData screenData, GatorElementData elemento, I18n i18n, String contextPath) {                
                if(elemento.getCreaEnServidor() && screenData.getTotalDetalles() >= 1) {
                        elemento.setParentCreaEnServidor(true);
                        //System.out.println("Usa etiqueta: (" + screenData.getUsaEtiquetaEnVezDeValor() + "): ");
                        elemento.setUsaEtiquetaEnVezDeValor(screenData.getUsaEtiquetaEnVezDeValor());
                        String elementoOrigen = buildGeneric(screenData, elemento, i18n, contextPath);
                        String finalEl = "";
                        //System.out.println("Soy el elemento origen: (" + elementoOrigen + "): ");
                        Pattern pattern = Pattern.compile(
                            "(?:value|class)\\s*=\\s*['\"][^'\"]*?([A-Za-z0-9_]+::i::)[^'\"]*?['\"]"
                        );
                        Matcher matcher = pattern.matcher(elementoOrigen);
                        Set<String> uniquePlaceholders = new LinkedHashSet<>();          
                        while (matcher.find()) {
                                //System.out.println(matcher.group(1));
                                uniquePlaceholders.add(matcher.group(1));
                        }
                        for(int innerI = 0; innerI < screenData.getTotalDetalles(); innerI++) {
                                String temporal = elementoOrigen;
                                for(String str: uniquePlaceholders) {
                                        String valTmp = screenData.getValue(str.replaceAll("::i::", String.valueOf(innerI)));                                        
                                        if(valTmp.equals("")) {                                                
                                                valTmp = elemento.getDefaultValue();
                                        }
                                        temporal = temporal.replaceAll(str, valTmp);
                                }
                                temporal = temporal.replaceAll("::i::", String.valueOf(innerI));
                                finalEl += temporal;
                        }
                        System.out.println(finalEl);
                        return finalEl;
                } else {                          
                        return buildGeneric(screenData, elemento, i18n, contextPath);
                }
         }
         /**
          * Allows to create element's HTML.
          *
          * @param screenData   Data for screen.
          * @param elemento     Element to be converted.
          * @param i18n         Object to do translates.
          * @param contextPath  The context path in which element is being build.
          * @return The HTML string representing the element.
          */
         public String buildGeneric(GatorScreenData screenData, GatorElementData elemento, I18n i18n, String contextPath) {
		String finalElement = "";
		String inId = "", clase = "", _name = "", novalidate = "", requerido = "", placeHolderIn = "";                
		if(elemento.amIVisible(screenData.getValores())) {
			if(!elemento.getId().equals("")) {
	                        if(elemento.getId().matches("^[a-z]{1}r[a-zA-Z]*")) {
	                                requerido = " required=\"true\" ";
	                        }  
				inId = " id=\"" + elemento.getId() + "\" ";
	                        _name = " name=\"" + elemento.getName() + "\" ";
			} 
			if(!elemento.getClasses(screenData.getValores()).equals("")) {
				clase = " class=\"" + elemento.getClasses(screenData.getValores()) + "\" ";
			}
	                if(elemento.getTag().equals("form")) {
	                        novalidate= " novalidate ";
	                }
                        if(!elemento.getPH(i18n).equals("")) {
                                placeHolderIn = " placeholder=\"" + elemento.getPH(i18n) + "\"";
                        }
			if(elemento.getTag().equals("img")) {
				finalElement = "<div class=\"text-center\"><" + elemento.getTag();                            
				finalElement += inId;                            
				finalElement += clase;
				finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " /></div>";
			} else if(elemento.getTag().equals("imgclean")) {
				finalElement = "<img";                            
				finalElement += inId;                            
				finalElement += clase;
				finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " />";
			} else if(elemento.getTag().equals("meta")) {
				finalElement = "<meta";                            
				finalElement += inId;                            
				finalElement += clase;
				finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " />";
			} else if(elemento.getTag().equals("hr")) {
				finalElement = "<hr";                            
				finalElement += inId;                            
				finalElement += clase;
				finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " />";
			} else if (elemento.getTag().equals("input")) {
	                        finalElement = "<" + elemento.getTag();
	                        finalElement += inId;
	                        finalElement += _name;
	                        finalElement += requerido;
                                
                                gappLogger.logIt("buildGeneric", "VALORES(" + inId + " - value): " + elemento.getValue() , "Gator Apps", "GUI Elemento", 1000);
                                gappLogger.logIt("buildGeneric", "VALORES(" + inId + " - screen value): " + screenData.getValue(elemento.getValue()) , "Gator Apps", "GUI Elemento", 1000);
                                gappLogger.logIt("buildGeneric", "VALORES(" + inId + " - real value): " + elemento.getRealValue(screenData.getValue(elemento.getValue()).replaceAll("'","&#39;")) , "Gator Apps", "GUI Elemento", 1000);
                                gappLogger.logIt("buildGeneric", "VALORES(<=====)", "Gator Apps", "GUI Elemento", 1000);
                                gappLogger.logIt("buildGeneric", "VALORES(=====)", "Gator Apps", "GUI Elemento", 1000);
                                gappLogger.logIt("buildGeneric", "VALORES(=====>)", "Gator Apps", "GUI Elemento", 1000);                                
                                gappLogger.logIt("buildGeneric", "", "Gator Apps", "GUI Elemento", 1000);
                                gappLogger.logIt("buildGeneric", "", "Gator Apps", "GUI Elemento", 1000);
	                        finalElement += " value='" + elemento.getRealValue(screenData.getValue(elemento.getValue()).replaceAll("'","&#39;")) + "' ";                        
				finalElement += clase;
                                finalElement += placeHolderIn;
                                gappLogger.logIt("buildGeneric", "ACCIONES(Input): " + inId , "Gator Apps", "GUI Elemento", 1000);
                                gappLogger.logIt("buildGeneric", "ACCIONES(Input): " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) , "Gator Apps", "GUI Elemento", 1000);
				finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " />";
	                } else if (elemento.getTag().equals("select")) {
                                finalElement = "<" + elemento.getTag();
                                finalElement += inId;
                                finalElement += _name;                        
                                finalElement += requerido;                                                
                                finalElement += clase;
                                finalElement += placeHolderIn;
                                finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " >";
                                translator.setI18n(i18n);                
                                for(GatorAppOption opcion: elemento.getOptions()) {
                                        finalElement += "<option value=\"" + opcion.getValue() + "\" " + (elemento.amISelected(opcion.getValue())?"selected":"") + " " + opcion.getFormatedData() + ">" + translator.getGenericTranslate(opcion.getKey(), opcion.getPlural(), opcion.getKeyContext()) + "</option>";                                        
                                }
                                finalElement += "</" + elemento.getTag() + ">";
                        }  else {
				finalElement = "<" + elemento.getTag();                                                                
				finalElement += inId;
                                finalElement += _name;
				finalElement += clase;
	                        finalElement += novalidate;
                                finalElement += placeHolderIn;
                                //System.out.println("Aqui estoy  (" + elemento.getParentCreaEnServidor() + ")");
                                gappLogger.logIt("buildGeneric:InId", inId , "Gator Apps", "GUI Elemento", 1000);
                                gappLogger.logIt("buildGeneric", "ACCIONES(tag): " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) , "Gator Apps", "GUI Elemento", 1000);
				finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " >";
				if(!elemento.getElementsAntes().isEmpty()) {
					for(GatorElementData childEl: elemento.getElementsAntes()){
                                                childEl.setParentCreaEnServidor(elemento.getParentCreaEnServidor());
                                                childEl.setUsaEtiquetaEnVezDeValor(elemento.getUsaEtiquetaEnVezDeValor());
						finalElement += beforeBuildGeneric(screenData, childEl, i18n, contextPath);
					}
				}
				finalElement += elemento.getLabel(i18n, screenData.getValores());
				if(!elemento.getElementsDespues().isEmpty()) {
					for(GatorElementData childEl: elemento.getElementsDespues()){
                                                childEl.setParentCreaEnServidor(elemento.getParentCreaEnServidor());
                                                childEl.setUsaEtiquetaEnVezDeValor(elemento.getUsaEtiquetaEnVezDeValor());
						finalElement += beforeBuildGeneric(screenData, childEl, i18n, contextPath);
					}
				}
                                gappLogger.logIt("buildGeneric:Elementos hijo", "(beforB) hijos: " + !elemento.getElements().isEmpty() + "" , "Gator Apps", "GUI Elemento", 0);
				if(!elemento.getElements().isEmpty()) {
                                        gappLogger.logIt("buildGeneric:", "(beforB) hijos: " + elemento.getElements().size() + "" , "Gator Apps", "GUI Elemento", 0);
                                        gappLogger.logIt("buildGeneric:", "(beforB) mi Padre crea en el servidor: " + elemento.getParentCreaEnServidor() + "" , "Gator Apps", "GUI Elemento", 0);
					for(GatorElementData childEl: elemento.getElements()){      
                                                childEl.setParentCreaEnServidor(elemento.getParentCreaEnServidor());
                                                childEl.setUsaEtiquetaEnVezDeValor(elemento.getUsaEtiquetaEnVezDeValor());
						finalElement += beforeBuildGeneric(screenData, childEl, i18n, contextPath);
					}
				}
				finalElement += "</" + elemento.getTag() + ">";
			}
		}
		return finalElement;
         }
         /**
          * Allows to create element's HTML.
          *
          * @param screenData		Data for screen.
          * @param elemento 		Element to be converted.
          * @param i18n			Object to do translates.
          * @param contextPath  	The context path in which element is being build.
          * @param isAuthenticated 	Boolean flag telling if user is already authenticated.
          * @return The HTML string representing the element.
          */
         public String buildGeneric2(GatorScreenData screenData, GatorElementData elemento, I18n i18n, String contextPath, boolean isAuthenticated) {
		String finalElement = "";
                elemento.setValues(screenData.getValores());
        
                if(!screenData.getValoresList(elemento.getId()).isEmpty()) {
                        elemento.setOptions(screenData.getValoresList(elemento.getId()));
                }                
		if(!elemento.getNeedAuth() && !elemento.getOnlyNoAuth() && elemento.amIVisible(screenData.getValores())) {
                        finalElement = getFinalElement(screenData, elemento, i18n, contextPath, isAuthenticated);                        
		} else if (elemento.getNeedAuth() && isAuthenticated && elemento.amIVisible(screenData.getValores())) {
                        finalElement = getFinalElement(screenData, elemento, i18n, contextPath, isAuthenticated);
		} else if (elemento.getOnlyNoAuth() && !isAuthenticated && elemento.amIVisible(screenData.getValores())) {
                        finalElement = getFinalElement(screenData, elemento, i18n, contextPath, isAuthenticated);			
		} else {
			return finalElement;
		}
		return finalElement;
	}
	private String getFinalElement(GatorScreenData screenData, GatorElementData elemento, I18n i18n, String contextPath, boolean isAuthenticated) {
                String finalElement = "";
                String inId = "", clase = "", _name = "", novalidate = "", requerido = "", placeHolderIn = "";                
                if(!elemento.getId().equals("")) {  
                        if(elemento.getId().matches("^[a-z]{1}r[a-zA-Z]*")) {
                                requerido = " required=\"true\" ";
                        }
                        inId = " id=\"" + elemento.getId() + "\" ";
                        _name = " name=\"" + elemento.getName() + "\" ";
                }
                if(!elemento.getClasses(screenData.getValores()).equals("")) {
                        clase = " class=\"" + elemento.getClasses(screenData.getValores()) + "\" ";
                }
                if(elemento.getTag().equals("form")) {
                        novalidate= " novalidate ";
                }
                if(!elemento.getPH(i18n).equals("")) {
                        placeHolderIn = " placeholder=\"" + elemento.getPH(i18n) + "\"";
                }                
		if(elemento.getTag().equals("img")) {
			finalElement = "<div class=\"text-center\">";
                        finalElement += "<" + elemento.getTag();
                        finalElement += inId;
			finalElement += clase;
			finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " />";
                        finalElement += "</div>";
		} else if(elemento.getTag().equals("imgclean")) {
                        finalElement = "<img";
                        finalElement += inId;
			finalElement += clase;
			finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " />";
		} else if(elemento.getTag().equals("meta")) {
                        finalElement = "<meta";
                        finalElement += inId;
			finalElement += clase;
			finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " />";
		} else if(elemento.getTag().equals("hr")) {
                        finalElement = "<hr";
                        finalElement += inId;
			finalElement += clase;
			finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " />";
		}else if (elemento.getTag().equals("input")) {
                        finalElement = "<" + elemento.getTag();
                        finalElement += inId;
                        finalElement += _name;
                        finalElement += " value='" + elemento.getRealValue(screenData.getValue(elemento.getValue()).replaceAll("'","&#39;")) + "' ";
                        finalElement += requerido;                                                
			finalElement += clase;
                        finalElement += placeHolderIn;
			finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " />";
                } else if (elemento.getTag().equals("select")) {                        
                        finalElement = "<" + elemento.getTag();
                        finalElement += inId;
                        finalElement += _name;                        
                        finalElement += requerido;                                                
			finalElement += clase;
                        finalElement += placeHolderIn;
			finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " >";
                        for(GatorAppOption opcion: elemento.getOptions()) {									
                                finalElement += "<option value=\"" + opcion.getValue() + "\" " + (elemento.amISelected(opcion.getValue())?"selected":"") + " " + opcion.getFormatedData() + " >" + i18n.tr(opcion.getKey()) + "</option>";				
			}
                        finalElement += "</" + elemento.getTag() + ">";
                } else {
			finalElement = "<" + elemento.getTag();
                        finalElement += inId;
                        finalElement += _name;
			finalElement += clase;
                        finalElement += novalidate;
                        finalElement += placeHolderIn;
			finalElement += " " + elemento.getActions(screenData.getValores()).replaceAll("::context_path::", contextPath) + " >";
			if(!elemento.getElementsAntes().isEmpty()) {
				for(GatorElementData childEl: elemento.getElementsAntes()){
					finalElement += buildGeneric2(screenData, childEl, i18n, contextPath, isAuthenticated);
				}
			}
			finalElement += elemento.getLabel(i18n, screenData.getValores());
			if(!elemento.getElementsDespues().isEmpty()) {
				for(GatorElementData childEl: elemento.getElementsDespues()){
					finalElement += buildGeneric2(screenData, childEl, i18n, contextPath, isAuthenticated);
				}
			}
			if(!elemento.getElements().isEmpty()) {                                
				for(GatorElementData childEl: elemento.getElements()){                                        
					finalElement += buildGeneric2(screenData, childEl, i18n, contextPath, isAuthenticated);                                                                                
				}
			}
			finalElement += "</" + elemento.getTag() + ">";
		}
                return finalElement;
	}
}
