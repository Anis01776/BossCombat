package depart.frontal.taches;

import ca.ntro.app.tasks.frontend.FrontendTasks;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

public class TachesB {
    
    public static void creerTaches(FrontendTasks tasks) {
        
        tasks.taskGroup("TachesB")
        
             .contains(subTasks -> {

                tacheB(subTasks);

             });
    }

    private static void tacheB(FrontendTasks tasks) {

        tasks.task("tacheB")

             .waitsFor(window())

             .executes(inputs -> {

                 var objB = inputs.get(window());

                 objB.resize(800, 600);
                 
                 objB.setTitle("Départ");
                 
                 objB.show();

             });
    }

}
