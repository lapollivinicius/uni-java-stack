import com.domain.security.SecurityAuth;

module app.module {

    // this is an config file to modules
    // use requires to import some module
    requires security.module;

    // use uses to import services from some module/interface exposed
    uses SecurityAuth;

}