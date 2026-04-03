package aisco.program.volunteer.education;

import aisco.program.core.ProgramComponent;
import aisco.program.core.ProgramDecorator;

public class EducationVolunteer extends ProgramDecorator {

    public EducationVolunteer(ProgramComponent program) {
        super(program);
    }

    public void runEducationProgram() {
        System.out.println("Education volunteer program is running");
    }

    @Override
    public String toString() {
        return program.toString() + " [Education Volunteer]";
    }
}
