#!/bin/bash
# Gera Javadoc para o projeto
SRC_DIR=src
OUT_DIR=doc
mkdir -p $OUT_DIR
javadoc -d $OUT_DIR -sourcepath $SRC_DIR br.mack.labirinto -private
echo "Javadoc gerado em $OUT_DIR"
