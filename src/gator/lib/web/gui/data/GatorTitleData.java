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

import org.xnap.commons.i18n.I18n;

/**
 *
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorTitleData {
        /**
         * Title's id.
         */
         private String id = "";
         
         /**
          * Title's CSS class.
          */
         private String clase = "";
         
         /**
          * Title's text.
          */
         private String text = "";
         
         /**
          * Title text plural.
          */
         private String textPlural = "";
         
         /**
          * Title text context.
          */
         private String textContext = "";
         
         /**
          * Title's column length to use.
          */
         private int columnLength = 1;
         
         /**
          * The class of title.
          */
         private String tituloClase = "bg-blue aqua rounded-top";
         
         /**
          * Title's value, to use instead of a hard code text.
          */
         private String value = "";
         
         /**
          * Title's value for class.
          */
         private String valueClase = "";
         /**
          * Allows to set title's id.
          * 
          * @param id   The title id.
          */
         public void setId(String id) {
                this.id = id;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return id The id of the title.
          */
         public String getId() {
                return this.id;
         }
         
         /**
          * Allows to set title's class.
          * 
          * @param clase   The screen id.
          */
         public void setClase(String clase) {
                this.clase = clase;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return id The screen of the id.
          */
         public String getClase() {
                return this.clase;
         }
         
         /**
          * Allows to set title's text.
          * 
          * @param text   The screen id.
          */
         public void setText(String text) {
                this.text = text;
         }
         
         /**
          * Allows to set title's context.
          * 
          * @param text   The screen id.
          */
         public void setTextContext(String text) {
                this.textContext = text;
         }
         /**
          * Allows to set title's context.
          * 
          * @return text   The screen context.
          */
         public String getTextContext() {
                return this.textContext;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @param  valor value to be returned if exist.
          * @param  i18n  Object for translate.
          * @return id The screen of the id.
          */
         public String getText(String valor, I18n i18n) {
                if(valor != null) {
                        if(!valor.equals("")) {
                                return i18n.tr(valor);
                        }
                }
                if(!textContext.equals("")) {
                        if(!this.textPlural.equals("")) {                                    
                                return i18n.trnc(this.textContext, this.text, this.textPlural, 2);                            
                        } else {
                                if(!this.text.equals("")) {
                                        return i18n.trc(this.textContext, this.text); 
                                } else {
                                        return "";
                                }
                        }
                } else {
                        if(!this.textPlural.equals("")) {                                    
                                return i18n.trn(this.text, this.textPlural, 2);                            
                        } else {
                                if(!this.text.equals("")) {
                                        return i18n.tr(this.text); 
                                } else {
                                        return "";
                                }
                        }
                }
         }
         
         /**
          * Allows to set title's text.
          * 
          * @param length   The screen id.
          */
         public void setColumnLength(int length) {
                this.columnLength = length;
         }
         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return id The screen of the id.
          */
         public int getColumnLength() {
                return this.columnLength;
         }
         /**
          * Allows to retrieve screen's title class.
          * 
          * @param valueClase The CSS class for title, if empty string return tituloClase.
          * @return The class for title.
          */
         public String getTitleClass(String valueClase) {
                if(valueClase.equals("")) {
                        return this.tituloClase;
                } else {
                        return valueClase;
                }
         }         
         /**
          * Allows to retrieve screen's id.
          * 
          * @return value for title.
          */
         public String getValue() {                
                return this.value == null?"":this.value;
         }
         /**
          * Allows to retrieve screen's id.
          * 
          * @return value for title class.
          */
         public String getValueClase() {                
                return this.valueClase == null?"":this.valueClase;
         }
}
