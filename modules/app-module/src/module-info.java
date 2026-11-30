import com.domain.security.SecurityAuth;

module app.module {

    // this is  config file to modules
    // use requires to import some module
    requires security.module;
    requires security.impl.module;

    // use uses to import services from some module/interface exposed
    uses SecurityAuth;

}