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

import gator.lib.web.gui.GatorAppScreen;
import gator.lib.web.gui.GatorAppScreenElement;

/**
 *
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class TestGatorAppScreenElement {
        public static void main(String args[]) {
                GatorAppScreen screen = new GatorAppScreen();
                GatorAppScreenElement element = new GatorAppScreenElement();
                GatorAppScreenElement el0 = new GatorAppScreenElement(), el1 = new GatorAppScreenElement();
                GatorAppScreenElement el2 = new GatorAppScreenElement(), el3 = new GatorAppScreenElement();
                GatorAppScreenElement el4 = new GatorAppScreenElement(), el5 = new GatorAppScreenElement();
                el0.setTag("input");
                el0.addAttribute("name","x");
                el0.addAttribute("id","x");
                el0.addAttribute("class","form-control");
                el0.addAttribute("onclick","openMeAPicker({id: \"x\", idFin: \"y\"});");
                el0.addAttribute("placeholder", "Fecha Inicial");
                
                el1.setTag("input");
                el1.addAttribute("name","y");
                el1.addAttribute("id","y");
                el1.addAttribute("class","form-control");
                el1.addAttribute("onclick","openMeAPicker({id: \"y\", idIni: \"x\"});");
                el1.addAttribute("placeholder", "Fecha Inicial");
                
                el2.setTag("div");
                el2.addAttribute("class","col-md-6");
                el2.addElement(el0);
                
                el3.setTag("div");
                el3.addAttribute("class","col-md-6");
                el3.addElement(el1);
                
                el4.setTag("div");
                el4.addAttribute("class","form-group row");
                el4.addElement(el2);
                el4.addElement(el3);
                
                element.setTag("div");
                element.addAttribute("class", "form px-2 py-2");
                element.addElement(el4);
                
                screen.addElement(element);
                System.out.println(screen.getElements());
        }
}
