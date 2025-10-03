#!/bin/bash

# Crear el directorio si no existe
DIR="large_files"
mkdir -p $DIR

# Crear un archivo grande de 1GB
fallocate -l 1G "$DIR/archivo_grande.bin"
