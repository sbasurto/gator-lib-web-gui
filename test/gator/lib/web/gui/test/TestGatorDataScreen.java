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
package gator.lib.web.gui.test;

import com.google.gson.Gson;
import gator.lib.i18.GappTranslator;
import gator.lib.io.files.GappFiles;
import gator.lib.web.gui.data.GatorElementData;
import gator.lib.web.gui.data.GatorScreenData;
import org.xnap.commons.i18n.I18n;

/**
 *
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class TestGatorDataScreen {
        public static void main(String args[]) {
                Gson gson = new Gson();
                GappFiles gappFiles = new GappFiles();
                GappTranslator translator = new GappTranslator("es");
                I18n i18n = translator.getI18n();
                var json = "";
                try {
                    gappFiles.setDir(System.getProperty("user.home") + "/");
                    
                    gappFiles.readFromFile(System.getProperty("user.home") + "/pedidosPlazaPantalla.json");
                    json = gappFiles.getReadedLinesAsString();                    
                } catch(Exception e) {
                    System.out.println("aaagh");
                    e.printStackTrace();
                }
                GatorScreenData screenData = gson.fromJson(json, GatorScreenData.class);
                System.out.println(screenData.getMainElements().size());
                var  x = "";
                for(GatorElementData elemento: screenData.getMainElements()){
                        
                        elemento.setValues(screenData.getValores());
                        if(screenData.getValoresList(elemento.getId()).size() > 0) {
                                elemento.setOptions(screenData.getValoresList(elemento.getId()));
                        }
                        if(elemento.amIVisible(screenData.getValores())) {
                                x += elemento.beforeBuildGeneric(screenData, elemento, i18n, "/");
                        }
                }
                //System.out.println(x);
                /*for(GatorElementData elemento: screenData.getMainElements()) {
                        for(GatorAppOption opcion: elemento.getOptions()) {                                                                        
                                System.out.print(opcion.getKey() + "=" + opcion.getValue() + "\n");
                        }
                }
                for(GatorElementData elemento: screenData.getMainElements()) {
                for(GatorAppOption opcion: elemento.getOptions()) {									
                                System.out.println("<option value=\"" + opcion.getValue() +"\" " + (elemento.amISelected((String)opcion.getValue())?"selected":"") + ">" + opcion.getKey() + "</option>");
			}
                }*/
                
        }    
}
