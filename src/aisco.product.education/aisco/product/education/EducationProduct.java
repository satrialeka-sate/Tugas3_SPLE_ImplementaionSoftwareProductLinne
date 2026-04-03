package aisco.product.education;

import aisco.program.core.Program;
import aisco.program.core.ProgramComponent;
import aisco.program.core.ProgramDecorator;
import aisco.program.ProgramFactory;
import aisco.program.volunteer.education.EducationVolunteer;

public class EducationProduct {

    public static void main(String[] args) {
        System.out.println("Product EDUCATION: with education volunteer feature");

        Program base = ProgramFactory.createProgram("aisco.program.activity.ProgramImpl", 2, "Education Service", "Support learning", "Children", "School", "http://logo");
        System.out.println("Base program: " + base);

        Program decorated = ProgramFactory.createProgram("aisco.program.volunteer.education.EducationVolunteer", (ProgramComponent) base);
        System.out.println("Decorated program: " + decorated);

        if (decorated instanceof EducationVolunteer) {
            ((EducationVolunteer) decorated).runEducationProgram();
        }

        if (decorated instanceof ProgramComponent) {
            ((ProgramComponent) decorated).setExecutionDate("2026-04-01");
        }

        System.out.println("Finished EDUCATION product run.");
    }
}
