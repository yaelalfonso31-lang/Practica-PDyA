

call .\setenv.bat

cd ..

%JAVA_HOME%\bin\java -mx200M com.adventnet.utils.jmx.JmxXMLTranslator %1 %2 %3 %4 %5 %6 %7 %8 %9

cd bin
