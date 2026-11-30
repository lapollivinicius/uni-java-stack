import com.domain.security.SecurityAuth;
import com.domain.security.impl.SecurityAuthImpl;

module security.impl.module {

    // use requires to import classes of a module
    requires security.module;
    exports com.domain.security.impl;

    // this syntax define a provider with an implementation of a service
    provides SecurityAuth with SecurityAuthImpl;
}