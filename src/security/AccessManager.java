package security;

import service.Session;
import utils.RoleType;

public class AccessManager {

    private static RoleType role() {
        return RoleType.valueOf(Session.getRole());
    }

    // ===== ONGLES =====
    public static boolean canAccessTechniciens() {
        return role() == RoleType.ADMIN;
    }

    public static boolean canAccessStagiaires() {
        return role() == RoleType.ADMIN;
    }

    // ===== INTERVENTIONS =====
    public static boolean canAddIntervention() {
        return role() == RoleType.ADMIN || role() == RoleType.SUPERVISEUR;
    }

    public static boolean canDeleteIntervention() {
        return role() == RoleType.ADMIN;
    }

    public static boolean canExport() {
        return role() != RoleType.TECHNICIEN;
    }

    // ===== PERSONNEL =====
    public static boolean canManagePersonnel() {
        return role() == RoleType.ADMIN;
    }
    
    public static boolean isAdmin() {
    return role() == RoleType.ADMIN;
}

public static boolean isSuperviseur() {
    return role() == RoleType.SUPERVISEUR;
}

public static boolean isTechnicien() {
    return role() == RoleType.TECHNICIEN;
}
    
}