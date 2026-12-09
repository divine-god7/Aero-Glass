package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class uc1 {
    public static final uc1 o;
    public static final uc1 p;
    public static final uc1 q;
    public static final /* synthetic */ uc1[] r;

    static {
        uc1 uc1Var = new uc1("Active", 0);
        o = uc1Var;
        uc1 uc1Var2 = new uc1("ActiveParent", 1);
        p = uc1Var2;
        uc1 uc1Var3 = new uc1("Captured", 2);
        uc1 uc1Var4 = new uc1("Inactive", 3);
        q = uc1Var4;
        r = new uc1[]{uc1Var, uc1Var2, uc1Var3, uc1Var4};
    }

    public static uc1 valueOf(String str) {
        return (uc1) Enum.valueOf(uc1.class, str);
    }

    public static uc1[] values() {
        return (uc1[]) r.clone();
    }

    public final boolean a() {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return false;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return false;
                }
                kp.r();
                return false;
            }
        }
        return true;
    }
}
