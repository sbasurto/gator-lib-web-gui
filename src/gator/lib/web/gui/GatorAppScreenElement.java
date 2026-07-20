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

import gator.lib.logs.GappLog;
import gator.lib.logs.GappLogging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * Describes a simple element of Gator Applications for a screen for example:
 * <pre>
 * {@code 
 * <div class="row"></div>
 * }
 * </pre>
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class GatorAppScreenElement {
        /**
 	 * Log instance to do the log.
	 */
	private final GappLogging gappLogger = new GappLogging();
        private final GappLog gappLog = new GappLog();
	/**
	 * The tag to be used.
	 */
	private String tag = "div";
	/**
	 * The text of the tag for example:
	 * <div class="row">This is just a test</div>
	 * in this example "This is just a test" is the value of text.
	 */
	private String text = "";

	/**
	 * The attributes of the element for example:
	 * <div class="row"></div>
	 * in this case the attribute is class with a value of row,
	 * it must be represented as a Map Key - Val
	 */
	private ArrayList<HashMap<String,String>> attributes = new ArrayList<>();

	/**
	 * Sub elements belonging to this element, for example:
	 * <div class="row">
	 * 	<div class="col-4">One</div> 
	 * 	<div class="col-4">Tow</div>
	 * 	<div class="col-4">Three</div>
	 * </div>
	 * the inner elements are the childs to the outter element.
	 */
	private ArrayList<GatorAppScreenElement> elements = new ArrayList<>();

	/**
	 * Constructor of the class.
	 */
	public GatorAppScreenElement() {}

	/**
	 * Allow to set the tag of element.
	 *
	 * @param tag	A string of tag.
	 */
	public void setTag(String tag) {
		this.tag = tag;
	}

	/**
	 * Allows to retrieve the tag of an element.
	 *
	 * @return A String with the tag of this element by default is "div".
	 */
	public String getTag() {
                String toTag = "";
                gappLog.startNewLog("GatorAppScreenElement", "getTag");
                gappLog.setName("Getting tag");                
                gappLog.setFileToLog("main");
                gappLog.setLevel(200);
                gappLog.addMessage("Tag: " + tag, 1);
                gappLogger.logIt(gappLog, false);
                
                if(tag.equals("input") || tag.equals("img")) {
                    toTag = "<" + this.tag + " " + getAttributes() + "/>";
                } else {
                    toTag = "<" + this.tag + " " + getAttributes() + ">" + getText() + getElements() + "</" + this.tag + ">";
                }
		return toTag;
	}

	/**
	 * Allow to define the text of a tag.
	 *
	 * @param text	The text of tag as string.
	 */
	public void setText(String text) {
		this.text = text;
	}

	/**
	 * Allows to retrieve the text of an element.
	 *
	 * @return A String with the text of this element by default is empty.
	 */
	public String getText() {
		return this.text;
	}

	/**
	 * Allows to retrieve the attributes of an element.
	 *
	 * @return An ArrayList with the attributes of this element.
	 */
	public String getAttributes() {
		String tmp = "";
		Iterator it = this.attributes.iterator();
		while(it.hasNext()) {
                        HashMap<String,String> attr = (HashMap<String,String>) it.next();
                        Iterator it0 = attr.entrySet().iterator();
                        while(it0.hasNext()) {
                                Map.Entry pairs = (Map.Entry) it0.next();
                                tmp += pairs.getKey() + "='" + pairs.getValue() + "' ";
                                gappLogger.logIt("GatorAppScreenElement.getAttributes:", "Pares:" + pairs.getKey() + "='" + pairs.getValue() + "' ", "Gator Apps", "GUI Elemento", 200);
                        }
		}
		return tmp.replaceAll("[\\s]*$", "");
	}

	/**
	 * Allows to add new attributes to element.
         * @param key       The key for the new attribute.
         * @param value     The value of the new attribute.
	 */
	public void addAttribute(String key, String value) {
                HashMap<String, String> keyVal = new HashMap<>();
                keyVal.put(key, value);
		this.attributes.add(keyVal);                
	}

	/**
	 * Allows to retrieve the elements of an element.
	 *
	 * @return An ArrayList with the elements of this element.
	 */
	public String getElements() {
		String tmp = "";
		Iterator it = this.elements.iterator();
		while(it.hasNext()) {
			GatorAppScreenElement el = (GatorAppScreenElement) it.next();
			tmp += el.getTag();
		}
		return tmp;
	}

	/**
	 * Allows to add new elements to this element.
	 *
	 * @param el 	The new GatorAppScreenElement to add.
	 */
	public void addElement(GatorAppScreenElement el) {
		this.elements.add(el);
	}
        
        /**
         * Allow to set directly the elements of screen.
         * @param els   ArrayList of elements to be settled.
         */
        public void setElements(ArrayList<GatorAppScreenElement> els) {
                elements = els;
        }
}
