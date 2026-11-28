# Inlupp3
***
This is a README file for Assignement 3 of the IOOPM-course
## Make file commands
***
Use the following terminal commands to use the program:
1.  To compile all files
```bash
make all
```
2. To run the calculator program
```bash
make run
```
3. To remove compiled files, ergo entire classes directory
```bash
make clean
```
## Using the calculator
***
1. Commands: (All commands must be capitalized)

Quit: Will quit the program.

Vars: Prints out all of your asigned variables and their values aswell as your previous result.

Clear: Removes all variable assignments including your previous result.
***
2. Assignments: 

All variable assignments must have the variable name to the right hand side. 

If a variable is assigned to an unassigned variable and that unassigned variable is later assigned the original variables value will not be updated.\
Example: \
3 + x = z (z = 3 + x)\
3 = x (x = 3)\
z (z = 3 + x) (this x is not evaluated to 3)\
2 + z (2 + 3 + x)\
Since the evaluation of z can not be completed 2 + 3 is not being calculated because the 3 "belongs" to z.

***
3. Named constants: 

pi: value of pi(as per java.lang.Math.PI)

e: value of Euler's number(as per java.lang.Math.E)

Answer: value of 42(as per the anwser to the ultimate question of Life, the Universe and Everything)

L: value of 6,022140857 * 10^23

The value of named constants cannot be reassigned.
***

4. Supported calculations:

Addition: a + b

Subtraction: a - b

Multiplication: a * b

Division: a / b

Sine: Sin(a)

Cosine: Cos(a)

e^a: Exp(a)

logarithm base 10: Log(a)

Negation: -a

Sin, Cos, Exp and Log need to be capitalised.