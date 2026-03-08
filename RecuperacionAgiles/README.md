
# Calculator Project

Proyecto reorganizado para cumplir UT3 y UT4.

## Modularización

Se separó el código en módulos:

controller -> controla la aplicación
service -> lógica matemática
model -> estado de la calculadora
view -> interfaz gráfica

## Maven

Maven gestiona dependencias y herramientas.

Ejecutar:

mvn compile

## Testing

Tests unitarios con JUnit.

mvn test

Salida esperada:

Tests run: 2
Failures: 0
Errors: 0

## Checkstyle

Verificación de estilo:

mvn checkstyle:check

Salida:

Audit done
