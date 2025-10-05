
package testwsdl;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para datosConsulta complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="datosConsulta">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="cantidad" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cit_atm" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="cit_regnacional" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="cod_error" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="identifica" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="imagen" type="{http://www.w3.org/2001/XMLSchema}base64Binary" minOccurs="0"/>
 *         &lt;element name="mensaje" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="nombre" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="nombre_Tramite" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pago_SRI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="solicitud" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="tipo_Iden" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="valor" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "datosConsulta", propOrder = {
    "cantidad",
    "citAtm",
    "citRegnacional",
    "codError",
    "identifica",
    "imagen",
    "mensaje",
    "nombre",
    "nombreTramite",
    "pagoSRI",
    "solicitud",
    "tipoIden",
    "valor"
})
public class DatosConsulta {

    protected String cantidad;
    @XmlElement(name = "cit_atm")
    protected int citAtm;
    @XmlElement(name = "cit_regnacional")
    protected int citRegnacional;
    @XmlElement(name = "cod_error")
    protected String codError;
    protected String identifica;
    protected byte[] imagen;
    protected String mensaje;
    protected String nombre;
    @XmlElement(name = "nombre_Tramite")
    protected String nombreTramite;
    @XmlElement(name = "pago_SRI")
    protected String pagoSRI;
    protected int solicitud;
    @XmlElement(name = "tipo_Iden")
    protected String tipoIden;
    protected int valor;

    /**
     * Obtiene el valor de la propiedad cantidad.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCantidad() {
        return cantidad;
    }

    /**
     * Define el valor de la propiedad cantidad.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCantidad(String value) {
        this.cantidad = value;
    }

    /**
     * Obtiene el valor de la propiedad citAtm.
     * 
     */
    public int getCitAtm() {
        return citAtm;
    }

    /**
     * Define el valor de la propiedad citAtm.
     * 
     */
    public void setCitAtm(int value) {
        this.citAtm = value;
    }

    /**
     * Obtiene el valor de la propiedad citRegnacional.
     * 
     */
    public int getCitRegnacional() {
        return citRegnacional;
    }

    /**
     * Define el valor de la propiedad citRegnacional.
     * 
     */
    public void setCitRegnacional(int value) {
        this.citRegnacional = value;
    }

    /**
     * Obtiene el valor de la propiedad codError.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodError() {
        return codError;
    }

    /**
     * Define el valor de la propiedad codError.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodError(String value) {
        this.codError = value;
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
     * Obtiene el valor de la propiedad imagen.
     * 
     * @return
     *     possible object is
     *     byte[]
     */
    public byte[] getImagen() {
        return imagen;
    }

    /**
     * Define el valor de la propiedad imagen.
     * 
     * @param value
     *     allowed object is
     *     byte[]
     */
    public void setImagen(byte[] value) {
        this.imagen = value;
    }

    /**
     * Obtiene el valor de la propiedad mensaje.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMensaje() {
        return mensaje;
    }

    /**
     * Define el valor de la propiedad mensaje.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMensaje(String value) {
        this.mensaje = value;
    }

    /**
     * Obtiene el valor de la propiedad nombre.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Define el valor de la propiedad nombre.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombre(String value) {
        this.nombre = value;
    }

    /**
     * Obtiene el valor de la propiedad nombreTramite.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombreTramite() {
        return nombreTramite;
    }

    /**
     * Define el valor de la propiedad nombreTramite.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombreTramite(String value) {
        this.nombreTramite = value;
    }

    /**
     * Obtiene el valor de la propiedad pagoSRI.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPagoSRI() {
        return pagoSRI;
    }

    /**
     * Define el valor de la propiedad pagoSRI.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPagoSRI(String value) {
        this.pagoSRI = value;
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
     * Obtiene el valor de la propiedad valor.
     * 
     */
    public int getValor() {
        return valor;
    }

    /**
     * Define el valor de la propiedad valor.
     * 
     */
    public void setValor(int value) {
        this.valor = value;
    }

}
