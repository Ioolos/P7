import os

def buscar_java(carpeta):
    archivos_java = []
    for ruta, _, archivos in os.walk(carpeta):
        for archivo in archivos:
            if archivo.endswith(".java"):
                archivos_java.append(os.path.join(ruta, archivo))
    return archivos_java

def combinar_archivos(archivos, salida):
    with open(salida, "w", encoding="utf-8") as out:
        out.write("/*\n")
        out.write(" DESGLOSE DE ARCHIVOS ENCONTRADOS\n")
        out.write(" --------------------------------\n")
        
        for a in archivos:
            out.write(f"{a} -> {os.path.basename(a)}\n")
        
        out.write("*/\n\n\n")

        for a in archivos:
            out.write(f"// ----- ARCHIVO: {a} -----\n\n")
            with open(a, "r", encoding="utf-8", errors="ignore") as f:
                out.write(f.read())
            out.write("\n\n\n")

def main():
    carpeta_actual = os.getcwd()  # Carpeta donde se ejecuta el script
    salida = os.path.join(carpeta_actual, "combined.java")

    archivos = buscar_java(carpeta_actual)
    if not archivos:
        print("No se encontraron archivos .java en esta carpeta.")
        return

    combinar_archivos(archivos, salida)
    print(f"Listo. Archivo combinado generado en:\n{salida}")

if __name__ == "__main__":
    main()
