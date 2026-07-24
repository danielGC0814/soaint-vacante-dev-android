# AppMenu

Es una aplicacion de rol, al loguear con ciertos usuarios permite realizar acciones dependiendo del rol que tenga asignado el usuario, acontinuacion se listan los roles y sus acciones permitidas:

* **Supervisor**: Permite eliminar registros, al realizar la accion de manera correcta se debera consultar de nuevo los datos locales.
* **Operador**: Permite dar de alta un registro con los siguientes datos, nombre, edad, nivel de estudios, estos datos se envian a una peticion tipo rest usando Mockoon.
  Se realiza una consulta GET de las transacciones almacenadas de manera local.



## Instrucciones para uso de la app



Para poder usar la app se deberá realizar las siguientes acciones.

1. **Instalar Mockoon**: Posterior importar el archivo **api-demo-soaint.json** que se encuentra en la raiz del proyecto.
2. **Iniciar el servidor**: Verificar que este en el puerto 3001.
3. **Obtener direccion IP**
4. **Crear variable**: En el archivo **local.properties** definir la siguiente varieble **MOCK_BASE_URL=http://tu_ip:3001/soaint/** y sustituir **tu_ip** con la ip obtenida de tu pc.

## Datos Mock

**Supervisor**
```JSON
{
  "usuario":"usuario1",
  "passwd":"123"
}
```

**Operador**
```JSON
{
  "usuario":"usuario2",
  "passwd":"1234"
}
```

## Contributing

Pull requests are welcome. For major changes, please open an issue first
to discuss what you would like to change.

Please make sure to update tests as appropriate.

## License

[MIT](https://choosealicense.com/licenses/mit/)