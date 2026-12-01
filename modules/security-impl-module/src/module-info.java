import com.domain.security.SecurityAuth;
import com.domain.security.impl.SecurityAuthImpl;

module security.impl.module {

    // use requires to import classes of a module
    requires security.module;

    // from jar - created automatically by java (automatic module)
    requires com.google.gson;

    // this way we can access the package and all package that this package requires
    // A -> B -> C = A -> C
    requires transitive java.logging;

    // expose the package to external modules
    exports com.domain.security.impl;
    exports com.domain.security.impl.model;

    // this syntax define a provider with an implementation of a service
    provides SecurityAuth with SecurityAuthImpl;

    // allow classes from package can be accessed via reflection
    opens com.domain.security.impl.model;
}