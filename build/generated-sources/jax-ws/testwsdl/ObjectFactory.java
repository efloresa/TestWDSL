
package testwsdl;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the testwsdl package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _SolicitudPagoResponse_QNAME = new QName("http://atm/", "Solicitud_PagoResponse");
    private final static QName _ListadoServicioResponse_QNAME = new QName("http://atm/", "Listado_ServicioResponse");
    private final static QName _SolicitudPago_QNAME = new QName("http://atm/", "Solicitud_Pago");
    private final static QName _SolicitudReversoResponse_QNAME = new QName("http://atm/", "Solicitud_ReversoResponse");
    private final static QName _Consulta_QNAME = new QName("http://atm/", "Consulta");
    private final static QName _SolicitudReverso_QNAME = new QName("http://atm/", "Solicitud_Reverso");
    private final static QName _ListadoServicio_QNAME = new QName("http://atm/", "Listado_Servicio");
    private final static QName _ConsultaResponse_QNAME = new QName("http://atm/", "ConsultaResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: testwsdl
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link SolicitudPagoResponse }
     * 
     */
    public SolicitudPagoResponse createSolicitudPagoResponse() {
        return new SolicitudPagoResponse();
    }

    /**
     * Create an instance of {@link ListadoServicioResponse }
     * 
     */
    public ListadoServicioResponse createListadoServicioResponse() {
        return new ListadoServicioResponse();
    }

    /**
     * Create an instance of {@link SolicitudPago }
     * 
     */
    public SolicitudPago createSolicitudPago() {
        return new SolicitudPago();
    }

    /**
     * Create an instance of {@link SolicitudReversoResponse }
     * 
     */
    public SolicitudReversoResponse createSolicitudReversoResponse() {
        return new SolicitudReversoResponse();
    }

    /**
     * Create an instance of {@link Consulta }
     * 
     */
    public Consulta createConsulta() {
        return new Consulta();
    }

    /**
     * Create an instance of {@link SolicitudReverso }
     * 
     */
    public SolicitudReverso createSolicitudReverso() {
        return new SolicitudReverso();
    }

    /**
     * Create an instance of {@link ListadoServicio }
     * 
     */
    public ListadoServicio createListadoServicio() {
        return new ListadoServicio();
    }

    /**
     * Create an instance of {@link ConsultaResponse }
     * 
     */
    public ConsultaResponse createConsultaResponse() {
        return new ConsultaResponse();
    }

    /**
     * Create an instance of {@link ListadoSolicitudes }
     * 
     */
    public ListadoSolicitudes createListadoSolicitudes() {
        return new ListadoSolicitudes();
    }

    /**
     * Create an instance of {@link DatosConsulta }
     * 
     */
    public DatosConsulta createDatosConsulta() {
        return new DatosConsulta();
    }

    /**
     * Create an instance of {@link RespuestaPagoReverso }
     * 
     */
    public RespuestaPagoReverso createRespuestaPagoReverso() {
        return new RespuestaPagoReverso();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SolicitudPagoResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://atm/", name = "Solicitud_PagoResponse")
    public JAXBElement<SolicitudPagoResponse> createSolicitudPagoResponse(SolicitudPagoResponse value) {
        return new JAXBElement<SolicitudPagoResponse>(_SolicitudPagoResponse_QNAME, SolicitudPagoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ListadoServicioResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://atm/", name = "Listado_ServicioResponse")
    public JAXBElement<ListadoServicioResponse> createListadoServicioResponse(ListadoServicioResponse value) {
        return new JAXBElement<ListadoServicioResponse>(_ListadoServicioResponse_QNAME, ListadoServicioResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SolicitudPago }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://atm/", name = "Solicitud_Pago")
    public JAXBElement<SolicitudPago> createSolicitudPago(SolicitudPago value) {
        return new JAXBElement<SolicitudPago>(_SolicitudPago_QNAME, SolicitudPago.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SolicitudReversoResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://atm/", name = "Solicitud_ReversoResponse")
    public JAXBElement<SolicitudReversoResponse> createSolicitudReversoResponse(SolicitudReversoResponse value) {
        return new JAXBElement<SolicitudReversoResponse>(_SolicitudReversoResponse_QNAME, SolicitudReversoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Consulta }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://atm/", name = "Consulta")
    public JAXBElement<Consulta> createConsulta(Consulta value) {
        return new JAXBElement<Consulta>(_Consulta_QNAME, Consulta.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SolicitudReverso }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://atm/", name = "Solicitud_Reverso")
    public JAXBElement<SolicitudReverso> createSolicitudReverso(SolicitudReverso value) {
        return new JAXBElement<SolicitudReverso>(_SolicitudReverso_QNAME, SolicitudReverso.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ListadoServicio }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://atm/", name = "Listado_Servicio")
    public JAXBElement<ListadoServicio> createListadoServicio(ListadoServicio value) {
        return new JAXBElement<ListadoServicio>(_ListadoServicio_QNAME, ListadoServicio.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultaResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://atm/", name = "ConsultaResponse")
    public JAXBElement<ConsultaResponse> createConsultaResponse(ConsultaResponse value) {
        return new JAXBElement<ConsultaResponse>(_ConsultaResponse_QNAME, ConsultaResponse.class, null, value);
    }

}
