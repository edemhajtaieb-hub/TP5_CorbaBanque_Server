package corbaserver;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import service.BanqueImpl;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
public class BanqueServer {
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);
            // POA
            org.omg.CORBA.Object objPoa =
                    orb.resolve_initial_references("RootPOA");
            POA rootpoa = POAHelper.narrow(objPoa);
            rootpoa.the_POAManager().activate();
            // Servant
            BanqueImpl banque = new BanqueImpl();

            org.omg.CORBA.Object ref =
                    rootpoa.servant_to_reference(banque);
            // Naming
            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            ncRef.rebind(ncRef.to_name("BanqueService"), ref);
            System.out.println("Serveur Banque prêt...");
            orb.run();
        } catch (Exception e) {
            e.printStackTrace();}
    }
}

