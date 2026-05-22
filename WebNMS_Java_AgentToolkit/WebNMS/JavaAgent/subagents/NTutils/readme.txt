reg.exe: This is a command line application which is used to create 
entries for registring AdventNet agent as subagent to windows. This 
is usefull in case of using aeadll.dll. You have to give the information 
in the command line with which the keys will be crated. snmp.conf file 
will be generated once all the inputs are given.

proxyReg.exe : This is a command line application which is used to create 
entries for registring AdventNet agent as subagent to windows. This is 
usefull in case of using apadll.dll. You have to give the information of 
the dll path and snmp.conf file path for creating keys in the windows
registry. The snmp.conf file differs from that of aeadll.dll.

delreg.exe : This is used for deleting keys from the windows registry created 
by reg.exe and proxyReg.exe.

JavaService.exe : This is used for making your agent as windows NT service. 
Copy the javaservice.exe and java_service.ini to <nt root dir>/winnt. Change 
the java_service.ini as your requirement and run the javaService with the 
options given below.

javaservice.exe -install -> to install the agent as NT service
javaservice.exe -uninstall -> to uninstall the NT service.
