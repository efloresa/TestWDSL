
package testwsdl;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Solicitud_Pago complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="Solicitud_Pago">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Tipo_Iden" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Identifica" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="T_Servicio" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Valor_Pago" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Codigo_Transaccion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Banco" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Sucursal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Canal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Provincia" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Fecha_Hora_Trx" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Fecha_Hora_Cont" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Solicitud" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Solicitud_Pago", propOrder = {
    "tipoIden",
    "identifica",
    "tServicio",
    "valorPago",
    "codigoTransaccion",
    "banco",
    "sucursal",
    "canal",
    "provincia",
    "fechaHoraTrx",
    "fechaHoraCont",
    "solicitud"
})
public class SolicitudPago {

    @XmlElement(name = "Tipo_Iden")
    protected String tipoIden;
    @XmlElement(name = "Identifica")
    protected String identifica;
    @XmlElement(name = "T_Servicio")
    protected String tServicio;
    @XmlElement(name = "Valor_Pago")
    protected int valorPago;
    @XmlElement(name = "Codigo_Transaccion")
    protected String codigoTransaccion;
    @XmlElement(name = "Banco")
    protected String banco;
    @XmlElement(name = "Sucursal")
    protected String sucursal;
    @XmlElement(name = "Canal")
    protected String canal;
    @XmlElement(name = "Provincia")
    protected String provincia;
    @XmlElement(name = "Fecha_Hora_Trx")
    protected String fechaHoraTrx;
    @XmlElement(name = "Fecha_Hora_Cont")
    protected String fechaHoraCont;
    @XmlElement(name = "Solicitud")
    protected int solicitud;

    /**
     * Obtiene el valor de la propiedad tipoIden.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoIden() {
        return tipoIden;
    }

    /**
     * Define el valor de la propiedad tipoIden.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoIden(String value) {
        this.tipoIden = value;
    }

    /**
     * Obtiene el valor de la propiedad identifica.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdentifica() {
        return identifica;
    }

    /**
     * Define el valor de la propiedad identifica.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdentifica(String value) {
        this.identifica = value;
    }

    /**
     * Obtiene el valor de la propiedad tServicio.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTServicio() {
        return tServicio;
    }

    /**
     * Define el valor de la propiedad tServicio.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTServicio(String value) {
        this.tServicio = value;
    }

    /**
     * Obtiene el valor de la propiedad valorPago.
     * 
     */
    public int getValorPago() {
        return valorPago;
    }

    /**
     * Define el valor de la propiedad valorPago.
     * 
     */
    public void setValorPago(int value) {
        this.valorPago = value;
    }

    /**
     * Obtiene el valor de la propiedad codigoTransaccion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoTransaccion() {
        return codigoTransaccion;
    }

    /**
     * Define el valor de la propiedad codigoTransaccion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoTransaccion(String value) {
        this.codigoTransaccion = value;
    }

    /**
     * Obtiene el valor de la propiedad banco.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBanco() {
        return banco;
    }

    /**
     * Define el valor de la propiedad banco.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBanco(String value) {
        this.banco = value;
    }

    /**
     * Obtiene el valor de la propiedad sucursal.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSucursal() {
        return sucursal;
    }

    /**
     * Define el valor de la propiedad sucursal.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSucursal(String value) {
        this.sucursal = value;
    }

    /**
     * Obtiene el valor de la propiedad canal.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCanal() {
        return canal;
    }

    /**
     * Define el valor de la propiedad canal.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCanal(String value) {
        this.canal = value;
    }

    /**
     * Obtiene el valor de la propiedad provincia.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProvincia() {
        return provincia;
    }

    /**
     * Define el valor de la propiedad provincia.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProvincia(String value) {
        this.provincia = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaHoraTrx.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaHoraTrx() {
        return fechaHoraTrx;
    }

    /**
     * Define el valor de la propiedad fechaHoraTrx.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaHoraTrx(String value) {
        this.fechaHoraTrx = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaHoraCont.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaHoraCont() {
        return fechaHoraCont;
    }

    /**
     * Define el valor de la propiedad fechaHoraCont.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaHoraCont(String value) {
        this.fechaHoraCont = value;
    }

    /**
     * Obtiene el valor de la propiedad solicitud.
     * 
     */
    public int getSolicitud() {
        return solicitud;
    }

    /**
     * Define el valor de la propiedad solicitud.
     * 
     */
    public void setSolicitud(int value) {
        this.solicitud = value;
    }

}
