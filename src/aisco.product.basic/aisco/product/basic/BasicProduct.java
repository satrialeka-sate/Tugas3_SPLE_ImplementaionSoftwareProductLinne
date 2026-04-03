package aisco.product.basic;

import aisco.program.core.Program;
import aisco.program.ProgramFactory;

public class BasicProduct {

    public static void main(String[] args) {
        System.out.println("Product BASIC: no education volunteer feature");

        Program program = ProgramFactory.createProgram("aisco.program.activity.ProgramImpl", 1, "Basic Education", "Regular program", "All", "Partner", "http://logo");

        System.out.println("Program instance: " + program);

        if (program instanceof aisco.program.core.ProgramComponent) {
            ((aisco.program.core.ProgramComponent) program).setExecutionDate("2026-04-01");
        }

        System.out.println("Finished BASIC product run.");
    }
}
