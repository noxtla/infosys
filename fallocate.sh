#!/bin/bash

# Create a directory for large files if it doesn't exist
mkdir -p large_files

# Create a 1GB file using truncate
truncate -s 1G large_files/large_file.txt
