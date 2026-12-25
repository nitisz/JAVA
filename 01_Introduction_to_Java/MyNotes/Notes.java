/*

1. Era before Java

    1980/90s -> C / C++
                - Fast
                - Simple
                - Low-level language (Close to hardware)

                  then why JAVA ?



2. Why Java ?

    C / C++ -> portability ki problem



3. Platform

    C / C++ -> platform dependent

                Platform
               /        \
        Processor   +    OS
            |             |
        IntelX86        Windows -> P1 - 00101101
           ARM           MAC    -> P2 - 11011010

    Har ek platform ke liye binary code alg alg hoga. but kyu ?
    1. pahla to ye ki dono platform ke operating system alg alg hoga jisse dono ke binary code alg honge bcoz
       operating system different honge to unke system library ke code alg alg honge
    2. dusra ye ki dono ke processor alg alg hone se unke binary code different honge bcoz processor ke ander
       transistors hote hai aur dono ke transistors ke structure different honge to unke binaries hardware level pr alg honge


    ISA on Platform:

    Program   ISA     Processor
               |
           Instruction
              Set          ---> This tells ki ADD kaise krna hai, LOAD kaise krna hai, STORE kaise krna hai.
          Architecture          This is just like a grammar of any processor.


    kyuki dono platform ke transistors alg alg hai to unke ISA bhi alg alg honge.



4. Problem with C/C++
    - platform dependent
    - simplicity
    - security

    Java solve these problems.
    - protable
    - simple
    - secure



5. Bytecode & JVM                                   JVM 01101010...        JVM - Java Virtual Machine
                                                  P1
                                                 /                         JVM har ek machine ke liye specific hota hai.
        Source Code ----> Compiler -----> Bytecode
            |                             |      \
        Hello.java                 Hello.class    P2
                                                    JVM 10100010...



6. Features of Java
    - Java is portable (Platform dependent)
    - W O R A
         |
      Write Once, Run Anywhere

    - Simple
    - Secure


 */