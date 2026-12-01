# language: es
@portal_claro_empresas
Característica: Acceso al portal Claro Empresas
  Como usuario de Claro Empresas
  Quiero validar los flujos de pago en el portal empresarial
  Para comprobar su correcto funcionamiento


  @pago_pse
  Escenario: Validar direccionamiento al portal bancario mediante PSE
    Dado que el usuario accede al portal Claro Empresas con los datos de prueba "datos_pago_empresas"
    Y cierra el modal Información Importante
    Y selecciona Pago Soluciones Fijas
    Y ingresa la cuenta de pago
    Cuando valida la verificación de seguridad
    Entonces la verificación de seguridad debería quedar aprobada
    Cuando agrega la cuenta de pago
    Entonces la cuenta de pago debería quedar agregada
    Cuando continúa hacia Paga en línea
    Entonces debería ingresar a la pantalla Paga en línea
    Y deberían mostrarse los textos de detalle del pago:
      | Valor a pagar - Pago Soluciones Fijas HFC |
      | Pago total                                |
      | Detalle de tu pago                        |
    Y debería mostrarse la referencia de pago en el detalle
    Cuando selecciona el medio de pago "PSE - NEQUI - DAVIPLATA"
    Entonces el medio de pago "PSE - NEQUI - DAVIPLATA" debería quedar seleccionado
    Cuando confirma el medio de pago
    Entonces debería ser direccionado al formulario de pago PSE
    Y deberían mostrarse los textos del resumen de pago:
      | ID Transacción                                |
      | Valor Total (Impuesto Incluido)               |
      | Descripción Compra: Pago Soluciones Fijas HFC |
    Cuando diligencia el formulario de pago PSE
    Y confirma el formulario de pago PSE
    Entonces debería ser direccionado al portal bancario configurado
    Cuando diligencia las credenciales de prueba en el portal bancario
    Entonces el botón Ingresar del portal bancario debería quedar habilitado


  @pago_tarjeta_credito_debito
  Escenario: Validar formulario de pago mediante tarjeta de crédito o débito
    Dado que el usuario accede al portal Claro Empresas con los datos de prueba "datos_pago_empresas"
    Y cierra el modal Información Importante
    Y selecciona Pago Soluciones Fijas
    Y ingresa la cuenta de pago
    Cuando valida la verificación de seguridad
    Entonces la verificación de seguridad debería quedar aprobada
    Cuando agrega la cuenta de pago
    Entonces la cuenta de pago debería quedar agregada
    Cuando continúa hacia Paga en línea
    Entonces debería ingresar a la pantalla Paga en línea
    Y deberían mostrarse los textos de detalle del pago:
      | Valor a pagar - Pago Soluciones Fijas HFC |
      | Pago total                                |
      | Detalle de tu pago                        |
    Y debería mostrarse la referencia de pago en el detalle
    Cuando selecciona el medio de pago "Tarjeta de Crédito - Débito"
    Entonces el medio de pago "Tarjeta de Crédito - Débito" debería quedar seleccionado
    Cuando confirma el medio de pago hacia el formulario de tarjeta
    Entonces debería ser direccionado al formulario de pago con tarjeta
    Y deberían mostrarse los textos del resumen de pago:
      | ID Transacción           |
      | Valor total              |
      | Descripción de la compra |
    Cuando diligencia el formulario de pago con tarjeta usando el perfil "datos_pago_empresas"
    Entonces el formulario de pago con tarjeta debería contener los datos esperados


  @pago_boton_bancolombia
  Escenario: Validar direccionamiento mediante Botón Bancolombia
    Dado que el usuario accede al portal Claro Empresas con los datos de prueba "datos_pago_empresas"
    Y cierra el modal Información Importante
    Y selecciona Pago Soluciones Fijas
    Y ingresa la cuenta de pago
    Cuando valida la verificación de seguridad
    Entonces la verificación de seguridad debería quedar aprobada
    Cuando agrega la cuenta de pago
    Entonces la cuenta de pago debería quedar agregada
    Cuando continúa hacia Paga en línea
    Entonces debería ingresar a la pantalla Paga en línea
    Y deberían mostrarse los textos de detalle del pago:
      | Valor a pagar - Pago Soluciones Fijas HFC |
      | Pago total                                |
      | Detalle de tu pago                        |
    Y debería mostrarse la referencia de pago en el detalle
    Cuando selecciona el medio de pago "Botón Bancolombia"
    Entonces el medio de pago "Botón Bancolombia" debería quedar seleccionado
    Cuando confirma el medio de pago hacia Botón Bancolombia
    Entonces debería ser direccionado a la pantalla de bienvenida de Botón Bancolombia
