#!/bin/sh

. ./setenv.sh

cd ..

$JAVA_HOME/bin/java -mx200M com.adventnet.tl1.browser.TL1BrowserApplication $1 $2 $3 $4 $5 $6 $7 $8 $9

cd bin
