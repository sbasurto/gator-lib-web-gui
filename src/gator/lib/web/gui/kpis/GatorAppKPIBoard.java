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
import org.xnap.commons.i18n.I18n;
/**
 * GatorAppPool describes a pool of Soft Gator Applications, this pool
 * is used to build reports.
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorAppKPIBoard {
        /**
         * KPI's unique identifier.
         */
        private String boardId = "";
        
        /**
         * KPI's tittle.
         */
        private String titulo = "";
        
        /**
         * KPI's title for plural words.
         */
        private String tituloPlural = "";
       
        /**
         * Board rows.
         */
        private final ArrayList<GatorAppKPIRow> renglones = new ArrayList<>();
        
        /**
          * Board's values.
          */
         private final HashMap<String, String> valores = new HashMap<>();
         
        
        /**
         * Class constructor.
         */
        public GatorAppKPIBoard() {}
        
        /**
         * Allows to retrieve  pool id.
         * 
         * @return The pool's id.
         */
        public String getBoardId() {
                return this.boardId == null?"":this.boardId;
        }
               
        
        /**
         * Allows to retrieve  pool id.
         * 
         * @param i18n  An instance of object I18n to make screen translation.
         * 
         * @return The pool's title.
         */
        public String getBoardTitle(I18n i18n) {
                if(this.tituloPlural.equals("")) {                
                        return i18n.tr(this.titulo == null?"":this.titulo);
                } else {
                        return i18n.trn(this.titulo == null?"":this.titulo, this.tituloPlural, 2);
                }
        }
        /**
         * Allows to retrieve  pool actions.
         * 
         * @return The pool's actions.
         */
        public ArrayList<GatorAppKPIRow> getBoardRows() {
                return this.renglones == null?new ArrayList<>():this.renglones;
        }
        
        /**
          * Allows to retrieve pool's values hash map.
          * 
          * @return  The screen of the status.
          */
         public HashMap<String, String> getValores() {
                return this.valores;
         }
}
