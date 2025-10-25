/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicaclubsocial;

/**
 *
 * @author javie
 */
import java.io.File;
import java.io.IOException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap; // Con NamedNodeMap no funcionaba
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class LecturaXML {
    
    /*Hemos estado probando todo el rato con NamedNodeMap pero no hemos sido capaces de que nos mostrara los datos correctamente del XML que le proporcionamos osea que lo
    hemos hecho de otra manera que hemos leido*/ 
    
//    private static void leerClientesBronze(Node clientesBronzeNode) {
//        NodeList clienteBronzeNodeList = clientesBronzeNode.getChildNodes();
//        for (int i = 0; i < clienteBronzeNodeList.getLength(); i++) {
//            Node clienteNode = clienteBronzeNodeList.item(i);
//            if (clienteNode.getNodeType() == Node.ELEMENT_NODE) {
//                // obtenemos los atributos del elemento clienteBronze
//                NamedNodeMap attributes = clienteNode.getAttributes();
//                Node idClienteNode = attributes.getNamedItem("idCliente");
//                Node nombreNode = attributes.getNamedItem("nombre");
//                Node apellidosNode = attributes.getNamedItem("apellidos");
//                Node fechaNacimientoNode = attributes.getNamedItem("fechaNacimiento");
//                Node puntosNode = attributes.getNamedItem("puntos");
//                Node idPadrinoNode = attributes.getNamedItem("idPadrino");
//
//                // verifico si los nodos existen antes de acceder a su contenido
//                if (idClienteNode != null && nombreNode != null && apellidosNode != null
//                        && fechaNacimientoNode != null && puntosNode != null && idPadrinoNode != null) {
//                    System.out.println("ID Cliente: " + idClienteNode.getNodeValue());
//                    System.out.println("Nombre: " + nombreNode.getNodeValue());
//                    System.out.println("Apellidos: " + apellidosNode.getNodeValue());
//                    System.out.println("Fecha de Nacimiento: " + fechaNacimientoNode.getNodeValue());
//                    System.out.println("Puntos: " + puntosNode.getNodeValue());
//                    System.out.println("ID Padrino: " + idPadrinoNode.getNodeValue());
//                    System.out.println();
//                }
//            }
//        }
//    }
    
    public static void leerClubDesdeXML() {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new File("lectura.xml"));

            doc.getDocumentElement().normalize();

            Element clubElement = doc.getDocumentElement();

            NodeList clientesBronzeNodeList = clubElement.getElementsByTagName("clientesBronze");
            if (clientesBronzeNodeList.getLength() > 0) {
                System.out.println("Clientes Bronze:");
                leerClientesBronze(clientesBronzeNodeList.item(0));
            }

            NodeList clientesSilverNodeList = clubElement.getElementsByTagName("clientesSilver");
            if (clientesSilverNodeList.getLength() > 0) {
                System.out.println("\nClientes Silver:");
                leerClientesSilver(clientesSilverNodeList.item(0));
            }

            NodeList clientesGoldNodeList = clubElement.getElementsByTagName("clientesGold");
            if (clientesGoldNodeList.getLength() > 0) {
                System.out.println("\nClientes Gold:");
                leerClientesGold(clientesGoldNodeList.item(0));
            }
        } catch (ParserConfigurationException | SAXException | IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void leerClientesBronze(Node clientesBronzeNode) {
        NodeList clienteBronzeNodeList = clientesBronzeNode.getChildNodes();
        for (int i = 0; i < clienteBronzeNodeList.getLength(); i++) {
            Node clienteNode = clienteBronzeNodeList.item(i);
            if (clienteNode.getNodeType() == Node.ELEMENT_NODE) {
                Element clienteElement = (Element) clienteNode;
                System.out.println("ID Cliente: " + clienteElement.getElementsByTagName("idCliente").item(0).getTextContent());
                System.out.println("Nombre: " + clienteElement.getElementsByTagName("nombre").item(0).getTextContent());
                System.out.println("Apellidos: " + clienteElement.getElementsByTagName("apellidos").item(0).getTextContent());
                System.out.println("Fecha de Nacimiento: " + clienteElement.getElementsByTagName("fechaNacimiento").item(0).getTextContent());
                System.out.println("Puntos: " + clienteElement.getElementsByTagName("puntos").item(0).getTextContent());
                System.out.println("ID Padrino: " + clienteElement.getElementsByTagName("idPadrino").item(0).getTextContent());
                System.out.println();
            }
        }
    }

    private static void leerClientesSilver(Node clientesSilverNode) {
        NodeList clienteSilverNodeList = clientesSilverNode.getChildNodes();
        for (int i = 0; i < clienteSilverNodeList.getLength(); i++) {
            Node clienteNode = clienteSilverNodeList.item(i);
            if (clienteNode.getNodeType() == Node.ELEMENT_NODE) {
                Element clienteElement = (Element) clienteNode;
                System.out.println("ID Cliente: " + clienteElement.getElementsByTagName("idCliente").item(0).getTextContent());
                System.out.println("Nombre: " + clienteElement.getElementsByTagName("nombre").item(0).getTextContent());
                System.out.println("Apellidos: " + clienteElement.getElementsByTagName("apellidos").item(0).getTextContent());
                System.out.println("Fecha de Nacimiento: " + clienteElement.getElementsByTagName("fechaNacimiento").item(0).getTextContent());
                System.out.println("Puntos: " + clienteElement.getElementsByTagName("puntos").item(0).getTextContent());
                System.out.println("AÃ±os Socio: " + clienteElement.getElementsByTagName("aniosSocio").item(0).getTextContent());
                System.out.println();
            }
        }
    }

    private static void leerClientesGold(Node clientesGoldNode) {
        NodeList clienteGoldNodeList = clientesGoldNode.getChildNodes();
        for (int i = 0; i < clienteGoldNodeList.getLength(); i++) {
            Node clienteNode = clienteGoldNodeList.item(i);
            if (clienteNode.getNodeType() == Node.ELEMENT_NODE) {
                Element clienteElement = (Element) clienteNode;
                System.out.println("ID Cliente: " + clienteElement.getElementsByTagName("idCliente").item(0).getTextContent());
                System.out.println("Nombre: " + clienteElement.getElementsByTagName("nombre").item(0).getTextContent());
                System.out.println("Apellidos: " + clienteElement.getElementsByTagName("apellidos").item(0).getTextContent());
                System.out.println("Fecha de Nacimiento: " + clienteElement.getElementsByTagName("fechaNacimiento").item(0).getTextContent());
                System.out.println("Puntos: " + clienteElement.getElementsByTagName("puntos").item(0).getTextContent());
                NodeList apadrinadosNodeList = clienteElement.getElementsByTagName("apadrinados");
                if (apadrinadosNodeList.getLength() > 0) {
                    System.out.println("Apadrinados: " + apadrinadosNodeList.item(0).getTextContent());
                }
                System.out.println();
            }
        }
    }
}


