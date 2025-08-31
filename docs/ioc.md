# Spring IOC

# Watch videos

[Java brains - Spring Framework](https://www.youtube.com/playlist?list=PLC97BDEFDCDD169D7)


## Bean scopes

- **Singleton**: Beans are initialize only once per Spring container (default)
- **Prototype**: New bean created with every request or reference.

### Web-aware Context Bean Scopes

- Request: New bean per servlet request. Tie the Bean scope to the request
- Session: New bean per session. New bean per session. Tie the Bean Scope to seesion.
- Global session: New bean per global HTTP session (portlet context)


## AOP - Aspect Oriented Programming

### OOP limitations: Cross cutting concerns

- Too many relationships to the crosscutting object (as logging, transaction, security)
- Code is still required in all methods
- Cannot all be changed at once
  => 
