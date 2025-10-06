package com.Allotmate.model;

/**
 * Contains the core logic for predicting college allotment chances.
 */
public class PredictionEngine {

    /**
     * Checks the allotment chance for a student in a given branch.
     * @param student The student applying.
     * @param branch The branch they are applying to.
     * @return A Result enum (HIGH_CHANCE, MEDIUM_CHANCE, LOW_CHANCE, NO_CHANCE).
     */
    public static Result checkAllotment(User student, Branch branch) {
        int studentRank = student.getRank();
        int branchCutoff = branch.getCutoffRank();

        if (studentRank <= branchCutoff) {
            return Result.HIGH_CHANCE;
        } else if (studentRank <= branchCutoff * 1.1) { // Within 10% of cutoff
            return Result.MEDIUM_CHANCE;
        } else if (studentRank <= branchCutoff * 1.25) { // Within 25% of cutoff
            return Result.LOW_CHANCE;
        } else {
            return Result.NO_CHANCE;
        }
    }
}
