/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicaclubsocial;

import java.io.File;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Text;

/**
 *
 * @author Javier
 */
public class EscrituraXML {

    public static void escribirClubEnXML(Club club, String rutaArchivo) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            Element clubElement = doc.createElement("club");
            doc.appendChild(clubElement);

            Element clientesBronzeElement = doc.createElement("clientesBronze");
            clubElement.appendChild(clientesBronzeElement);
            agregarClientesBronze(club.getListaBronze(), doc, clientesBronzeElement);

            Element clientesSilverElement = doc.createElement("clientesSilver");
            clubElement.appendChild(clientesSilverElement);
            agregarClientesSilver(club.getListaSilver(), doc, clientesSilverElement);

            Element clientesGoldElement = doc.createElement("clientesGold");
            clubElement.appendChild(clientesGoldElement);
            agregarClientesGold(club.getListaGold(), doc, clientesGoldElement);

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File(rutaArchivo));
            transformer.transform(source, result);

        } catch (ParserConfigurationException | TransformerException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void agregarClientesBronze(List<Bronze> clientes, Document doc, Element parent) {
        for (Bronze cliente : clientes) {
            Element clienteBronzeElement = doc.createElement("clienteBronze");

            agregarElemento(doc, clienteBronzeElement, "idCliente", String.valueOf(cliente.getIdCliente()));
            agregarElemento(doc, clienteBronzeElement, "nombre", cliente.getNombre());
            agregarElemento(doc, clienteBronzeElement, "apellidos", cliente.getApellidos());
            agregarElemento(doc, clienteBronzeElement, "fechaNacimiento", cliente.getFechaNacimiento().toString());
            agregarElemento(doc, clienteBronzeElement, "puntos", String.valueOf(cliente.getPuntosAcumulados()));
            agregarElemento(doc, clienteBronzeElement, "idPadrino", String.valueOf(cliente.getIdPadrino()));

            parent.appendChild(clienteBronzeElement);
        }
    }

    private static void agregarClientesSilver(List<Silver> clientes, Document doc, Element parent) {
        for (Silver cliente : clientes) {
            Element clienteSilverElement = doc.createElement("clienteSilver");

            agregarElemento(doc, clienteSilverElement, "idCliente", String.valueOf(cliente.getIdCliente()));
            agregarElemento(doc, clienteSilverElement, "nombre", cliente.getNombre());
            agregarElemento(doc, clienteSilverElement, "apellidos", cliente.getApellidos());
            agregarElemento(doc, clienteSilverElement, "fechaNacimiento", cliente.getFechaNacimiento().toString());
            agregarElemento(doc, clienteSilverElement, "puntos", String.valueOf(cliente.getPuntosAcumulados()));
            agregarElemento(doc, clienteSilverElement, "aniosSocio", String.valueOf(cliente.getAniosSocio()));

            parent.appendChild(clienteSilverElement);
        }
    }

    private static void agregarClientesGold(List<Gold> clientes, Document doc, Element parent) {
        for (Gold cliente : clientes) {
            Element clienteGoldElement = doc.createElement("clienteGold");

            agregarElemento(doc, clienteGoldElement, "idCliente", String.valueOf(cliente.getIdCliente()));
            agregarElemento(doc, clienteGoldElement, "nombre", cliente.getNombre());
            agregarElemento(doc, clienteGoldElement, "apellidos", cliente.getApellidos());
            agregarElemento(doc, clienteGoldElement, "fechaNacimiento", cliente.getFechaNacimiento().toString());
            agregarElemento(doc, clienteGoldElement, "puntos", String.valueOf(cliente.getPuntosAcumulados()));

            // Agregar los apadrinados
            Element apadrinadosElement = doc.createElement("apadrinados");
            StringBuilder apadrinadosBuilder = new StringBuilder();
            List<Integer> apadrinados = cliente.getApadrinados();
            for (int i = 0; i < apadrinados.size(); i++) {
                if (i > 0) {
                    apadrinadosBuilder.append(",");
                }
                apadrinadosBuilder.append(apadrinados.get(i));
            }
            String apadrinadosString = apadrinadosBuilder.toString();
            apadrinadosElement.appendChild(doc.createTextNode(apadrinadosString));

            clienteGoldElement.appendChild(apadrinadosElement);

            parent.appendChild(clienteGoldElement);
        }
    }

    private static void agregarElemento(Document doc, Element parent, String nombre, String valor) {
        Element elemento = doc.createElement(nombre);
        elemento.appendChild(doc.createTextNode(valor));
        parent.appendChild(elemento);
    }
}
