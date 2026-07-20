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

import gator.lib.templates.GatorKeyValue;
import java.util.ArrayList;

/**
 *
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorAppOption {
        /**
         * Option's key.
         */
        private String key;
        
        /**
         * Plural for translate the key;
         */
        private String keyPlural;
        
        /**
         * Context to translate the key;
         */
        private String keyContext;
        /**
         * Option's value.
         */
        private String value;
        
        /**
         * Data and array list of GatorKeyValue.
         * @see GatorKeyValue
         */
        private ArrayList<GatorKeyValue> data = new ArrayList<>();
        
        /**
         * Set option's key.
         * @param _key The key for this option.
         */
        public void setKey(String _key) {
                key = _key;
        }
        /**
         * Get option's key.
         * @return Option's key.
         */
        public String getKey() {
                return key;
        }
        /**
         * Set option's value.
         * @param _value The value for this option.
         */
        public void setValue(String _value) {
                value = _value;
        }
        /**
         * Get option's value.
         * @return Option's value.
         */
        public String getValue() {
                return value;
        }
        /**
         * Add data to this option.
         * @param keyVal The new key - value to add.
         * @see GatorKeyValue
         */
        public void addData(GatorKeyValue keyVal){
                data.add(keyVal);
        }
        /**
         * Get list of data.
         * @return An array list fo keys and values.
         */
        public ArrayList<GatorKeyValue> getData(){
                return data;
        }
        /**
         * Get the data as HTML attributes.
         * @return Attributes as HTML.
         */
        public String getFormatedData() {
                String formatedData = "";
                for(GatorKeyValue keyVal: data) {
                        formatedData += " data-" + keyVal.getKey() + "='" + keyVal.getValue() + "' ";
                }
                return formatedData;
        }
        /**
         * Set option's keyPlural.
         * @param plural The plural for the key.
         */
        public void setPlural(String plural) {
                keyPlural = plural;
        }
        /**
         * Get option's value.
         * @return Option's plural form for the key.
         */
        public String getPlural() {
                return keyPlural;
        }
        /**
         * Set option's key context.
         * @param context The context to make translation.
         */
        public void setKeyContext(String context) {
                keyContext = context;
        }
        /**
         * Get option's key context.
         * @return Option's context to make translation.
         */
        public String getKeyContext() {
                return keyContext;
        }
}
