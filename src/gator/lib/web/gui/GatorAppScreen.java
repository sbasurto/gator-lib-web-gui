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
import java.util.Iterator;

/**
 * GatorAppDetailScreen represent the standard detail screen for Gator Applications
 * the json for the screens must be as follows:
 * <pre>
 * {@code 
 * {
 *  "screenId":"", 
 *  "elements": [
 *      {
 *          "tag":"div", 
 *          "attributes": [{"key":"class","value":"row"}], 
 *          "elements":[
 *              {
 *                  "tag":"div",
 *                  "attributes":[{"key":"class","value":"col-md-6 text-center"}], 
 *                  "text":"One"
 *              },
 *              {
 *                  "tag":"div",
 *                  "attributes":[{"key":"class","value":"col-md-6"}], 
 *                  "text":Two"
 *              }
 *          ]
 *      }
 *  ]
 * }
 * 
 * <div class="row">
 * 	<div class="col-md-6 text-center">One</div>
 * 	<div class="col-md-6">Two</div>
 * </div>
 * }
 * </pre>
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorAppScreen {
	/**
	 * Screen unique identifier.
	 */
	private String screenId = "";

	/**
	 * Elements of the screen.
	 */
	private ArrayList<GatorAppScreenElement> elements = new ArrayList<>();

	/**
	 * Constructor for the class.
	 */
	public GatorAppScreen() {
	}

	/**
	 * Allows to set screen unique identifier.
	 *
	 * @param id	A string unique identifier of the screen.
	 */
	public void setId(String id) {
		this.screenId = id;
	}
	/**
	 * Allows to retrieve the unique identifier of a screen.
	 *
	 * @return A string with the unique identifier of a screen.
	 */
	public String getScreenId() {
		return this.screenId;	
	}

	/**
	 * Allows to retrieve the elements of a Screen.
	 *
	 * @return An ArrayList with the elements of a screen.
	 */
	public String getElements() {
		String tmp = "";
		Iterator it = elements.iterator();
		while(it.hasNext()) {
			GatorAppScreenElement el = (GatorAppScreenElement) it.next();
                        tmp += el.getTag();
		}
		return tmp;
	}

	/**
	 * Allows to add new elements to screen.
	 *
	 * @param el	The new GatorAppScreenElement to be added to screen.
	 */
	public void addElement(GatorAppScreenElement el) {
		this.elements.add(el);	
	}
        
        /**
         * Allow to set directly the elements of screen.
         * 
         * @param els   ArrayList of GatorAppScreenElement to be settled.
         */
        public void setElements(ArrayList<GatorAppScreenElement> els) {
                elements = els;
        }
}
