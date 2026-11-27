#!/usr/bin/env bash
set -e
echo "=== Build Aetheris 1.16.5 Fabric (.jar) ==="
gradle build
echo "Ready mod jar: build/libs/aetheris-1.16.5-1.0.0.jar"
