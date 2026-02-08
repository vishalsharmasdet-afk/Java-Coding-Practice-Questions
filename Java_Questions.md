1. What's the difference b/w String() and StringBuilder() ? 
Ans: 
< String >
- Immutable 
- Slower for repeated modifications, because each change creates a new object.
- Thread-safe 
- Best for fixed text values, constants, or when immutability is denied. 

< StringBuilder >
- Mutable
- Faster for repeated modifications
- Not thread-safe
- Best for dynamic text manipulation 
- Added ini Java 5. 