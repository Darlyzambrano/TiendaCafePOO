# TiendaCafePOO

Actividad: Programación Orientada a Objetos en Java y uso de Git/GitHub

Descripción
- Proyecto sencillo que modela una tienda de café colombiano usando POO en Java.

Estructura
- `src/` : Código fuente Java (`Cafe.java`, `TiendaCafe.java`).
- `bin/` : Carpeta donde compilar el bytecode (se sugiere ignorarla con `.gitignore`).

Compilar y ejecutar (Windows PowerShell)
```powershell
# Desde la raíz del proyecto
mkdir -Force bin
javac -d bin src\*.java
java -cp bin TiendaCafe
```

Qué hace el programa
- Crea 3 objetos `Cafe` con distintos orígenes.
- Muestra información de cada café.
- Calcula y muestra el precio total por producto.
- Actualiza la cantidad de uno de los cafés y vuelve a mostrar su información.
- Demuestra la aplicación de un descuento (método `aplicarDescuento`) como ejemplo.

Instrucciones básicas de Git (crear repo en GitHub e inicializar localmente)
1. Configurar Git (sólo la primera vez):
```powershell
git config --global user.name "Tu Nombre"
git config --global user.email "tu.email@ejemplo.com"
```
2. Clonar el repo (si ya lo creaste en GitHub):
```powershell
git clone https://github.com/tu-usuario/TiendaCafePOO.git
cd TiendaCafePOO
```
3. Añadir archivos y primer commit:
```powershell
git add .
git commit -m "Añadir clases Cafe y TiendaCafe para la actividad de POO"
git push origin main
```
4. Crear rama `mejoras`, aplicar cambios y subirlos:
```powershell
git checkout -b mejoras
# (hacer cambios, por ejemplo mejorar la clase Cafe)
git add .
git commit -m "Añadir método aplicarDescuento a la clase Cafe"
git push origin mejoras
```
5. Abrir un Pull Request en GitHub desde `mejoras` hacia `main`.

Notas para estudiantes
- Los valores de precio están en pesos colombianos (COP).
- `aplicarDescuento` recibe un porcentaje (por ejemplo `10.0` para 10%).
- Si necesitas ejecutar interactivamente, puedes modificar `TiendaCafe` para leer entrada del usuario.

Si quieres, puedo:
- Ejecutar compilación y mostrar la salida (si doy permisos para ejecutar aquí).
- Crear la rama `mejoras` y preparar el commit correspondiente.
- Generar una versión más completa con entrada por consola o persistencia sencilla.
