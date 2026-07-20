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
import gator.lib.web.gui.GatorAppButton;
import gator.lib.web.gui.GatorAppPool;


/**
 *
 * @author <a href="mailto:sbasurto@soft-gator.com">Sergio Basurto Juárez</a>
 */
public class TestGatorAppDetailScreen {

    public static void main(String args[]) {
        Gson gson = new Gson();
        String json = "{\"screenId\":\"\", \"elements\": [{\"tag\":\"div\", \"attributes\": [{\"class\":\"row\"}], \"elements\":[{\"tag\":\"div\",\"attributes\":[{\"class\":\"col-md-6 text-center\"}], \"text\":\"One\"},{\"tag\":\"div\",\"attributes\":[{\"class\":\"col-md-6\"}], \"text\":\"Two\"}]}]}";
        String json2 = "{\"screenId\":\"gatorWSalidaDetalle\",\"elements\": [{\"tag\":\"input\",\"attributes\": [{\"type\":\"hidden\"},{\"id\":\"admonSurtDetalleUnique\"},{\"name\":\"admonSurtDetalleUnique\"}]},{\"tag\":\"input\",\"attributes\": [{\"type\":\"hidden\"},{\"id\":\"snEmails4Surtido\"},{\"name\":\"snEmails4Surtido\"},{\"value\":\"::EMAILS_PARA_SURTIDO::\"}]},{\"tag\":\"input\",\"attributes\": [{\"type\":\"hidden\"},{\"id\":\"snAdmonTipoSurtId\"},{\"name\":\"snAdmonTipoSurtId\"},{\"value\":\"::tipoSurtId::\"}]},{\"tag\":\"input\",\"attributes\": [{\"type\":\"hidden\"},{\"id\":\"snAdmonSurtClienteId\"},{\"name\":\"snAdmonSurtClienteId\"},{\"value\":\"::clienteId::\"}]},{\"tag\":\"input\",\"attributes\": [{\"type\":\"hidden\"},{\"id\":\"srAdmonSurtDestinoId\"},{\"name\":\"srAdmonSurtDestinoId\"},{\"value\":\"::destinoId::\"}]},{\"tag\":\"input\",\"attributes\": [{\"type\":\"hidden\"},{\"id\":\"srAdmonSurtConsolidado\"},{\"name\":\"srAdmonSurtConsolidado\"},{\"value\":\"::salidaEncConsolidado::\"}]},{\"tag\":\"input\",\"attributes\": [{\"type\":\"hidden\"},{\"id\":\"snEntradaEncId\"},{\"name\":\"snEntradaEncId\"},{\"value\":\"::entradaEncId2::\"}]},{\"tag\":\"button\",\"attributes\": [{\"style\":\"display:none;\"},{\"id\":\"attachSalida\"},{\"name\":\"attachSalida\"},{\"value\":\"updateSalAttachments();\"}]},{\"tag\":\"div\",\"attributes\": [{\"class\":\"container-fluid\"}],\"elements\": [{\"tag\":\"div\",\"attributes\": [{\"class\":\"row\"}],\"elements\": [{\"tag\":\"div\",\"attributes\": [{\"class\":\"col-md-6 bg-blue aqua rounded-top\"}],\"elements\": [{\"tag\":\"div\",\"attributes\": [{\"class\":\"uiSubTitulo p-5\"},{\"id\":\"salidaDetalleTitulo\"}],\"text\":\"::salidaDetalleTitulo::\",\"elements\": [{\"tag\":\"div\",\"text\":\"::estadoDesc::\"}]}]}]}]}]}";

        String jsonPool = "{\"poolId\":\"e352a00c-66df-438e-b1bc-55ff8610918d\", \"titulo\":\"Surtido\", \"reporte\":\"pool.surtido.rep.ajs\", \"menuId\":\"wmssurtido\", \"condiciones\":[\"surtido.por.cuenta\"], \"forma\":\"formaMainFrame\",\"botones\": [{\"nombre\":\"Surtido\", \"icono\":\"fa fa-eye\", \"conAcciones\":\"1\", \"tipo\":\"btn-primary\", \"acciones\":[{\"nombre\":\"Mostrar\",\"accionId\":\"reportesLink\",\"accion\":\"muestrame\",\"pagina\":\"1\",\"icono\":\"fa fa-eye\"}, {\"nombre\":\"Consolidar\",\"accion\":\"muestrame\",\"pagina\":\"1\",\"icono\":\"fa fa-layer-group\",\"condiciones\":[\"surtido.por.cuenta\",\"salida.enc.consolida\",\"salida.enc.por.estado\"],\"reemplazos\":[{\"key\":\"snSalidaEncEstado\", \"value\":\"0\"},{\"key\":\"snSalidaEncConsolida\", \"value\":\"0\"}],\"conAccion\":true, \"accionGlobal\":\"executarTarea\",\"tarea\":\"wms_fn_crea_cons\"}, {\"nombre\":\"Asignación Automática\",\"accion\":\"muestrame\",\"pagina\":\"1\",\"icono\":\"fa fa-magic\",\"condiciones\":[\"surtido.por.cuenta\",\"salida.enc.por.estado\"],\"reemplazos\":[{\"key\":\"snSalidaEncEstado\", \"value\":\"0\"}], \"conAccion\":true,\"accionGlobal\":\"executarTarea\",\"tarea\":\"wms_fn_libera_directo\"},{\"nombre\":\"Surtido Automático\",\"accion\":\"muestrame\",\"pagina\":\"1\",\"icono\":\"fa fa-magic\",\"condiciones\":[\"surtido.por.cuenta\",\"salida.enc.por.estado\"],\"reemplazos\":[{\"key\":\"snSalidaEncEstado\", \"value\":\"2\"}], \"conAccion\":true, \"accionGlobal\":\"executarTarea\",\"tarea\":\"wms_fn_surte_docto_auto\"},{\"nombre\":\"Reparto Automático\",\"accion\":\"muestrame\",\"pagina\":\"1\",\"icono\":\"fa fa-magic\",\"condiciones\":[\"surtido.por.cuenta\",\"salida.enc.por.estado\",\"salida.enc.consolida\"],\"reemplazos\":[{\"key\":\"snSalidaEncEstado\", \"value\":\"2\"},{\"key\":\"snSalidaEncConsolida\",\"value\":\"1\"}],\"conAccion\":\"true\",\"accionGlobal\":\"executarTarea\",\"tarea\":\"wms_fn_reparto_directo_auto\"}]},{\"nombre\":\"Nuevo\", \"icono\":\"fa fa-plus\",\"accion\":\"nuevoYo\",\"funcion\":\"openDetail\",\"tipo\":\"btn-info\", \"jsp\":\"/forms/salida_detalle.jsp\", \"masterIdName\":\"doctoSalEncId\"},{\"nombre\":\"Importar\", \"icono\":\"fa fa-upload\",\"accion\":\"importame\",\"funcion\":\"importPicking\",\"tipo\":\"btn-info\"}], \"acciones\": [{\"icono\":\"fa fa-file-pdf-o\",\"accion\":\"obtenMiPDF\", \"nombre\":\"PDF\"},{\"icono\":\"fa fa-file-excel-o \",\"accion\":\"obtenMiExcel\",\"nombre\":\"CSV\"},{\"icono\":\"fa fa-envelope \",\"accion\":\"enviamePorCorreo\", \"nombre\":\"EMAIL\"}]}";
        /*GatorAppScreen screen = gson.fromJson(json2, GatorAppScreen.class);
        System.out.println(screen.getElements());*/

        GatorAppPool pool = gson.fromJson(jsonPool, GatorAppPool.class);
        for (GatorAppButton accion : pool.getPoolButtons()) {
            System.out.println(accion.getId());
        }
        /*//System.out.println(gson.toJson(pool));
        String tabla = "{\"screenId\" : \"pool.surtido.rep.ajs\", \"elements\" : [{\"tag\" : \"table\", \"attributes\" : [{\"class\" : \"table table-xs table-bordered table-striped text-center\"}, {\"style\" : \"overflow-x:auto;\"}], \"elements\" : [{\"tag\" : \"tbody\", \"elements\" : []}]}]}";
        GatorAppScreen reporte = gson.fromJson(tabla, GatorAppScreen.class);
        //System.out.println(reporte.getElements());

        Files.setDir(Files.SPOOL_DIR);
        Files.readFromFile(Files.SPOOL_DIR + "78249892-b458-44bc-8e25-9baedf74d362.json", "UTF-8");
        String poolSurtido = Files.getReadedLinesAsString();
        reporte = gson.fromJson(poolSurtido, GatorAppScreen.class);
        System.out.println(reporte.getElements());*/
    }
}
