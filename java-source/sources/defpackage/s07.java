package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class s07 {
    public static int a(n42 n42Var) {
        n42Var.getClass();
        return (n42Var.f != n32.r || n42Var.g) ? b(n42Var) : n42Var.h;
    }

    public static int b(n42 n42Var) {
        n42Var.getClass();
        if (n42Var.f != n32.r) {
            return -1;
        }
        boolean z = n42Var.g;
        int i = n42Var.h;
        return z ? v80.c(0.25f, i, -1) : v80.c(0.07f, -1, i);
    }

    public static o42 c(n42 n42Var) {
        n42Var.getClass();
        boolean z = n42Var.g;
        int i = n42Var.h;
        int ordinal = n42Var.f.ordinal();
        if (ordinal == 0) {
            return new o42(-1, -1381655);
        }
        if (ordinal == 1) {
            return new o42(-13553359, -15461356);
        }
        if (ordinal == 2) {
            return z ? new o42(-1811939328, -1291845632) : new o42(352321535, 184549375);
        }
        if (ordinal == 3) {
            return z ? new o42(v80.c(0.28f, -14803426, i), v80.c(0.2f, -15592942, i)) : new o42(v80.c(0.3f, i, -9539986), v80.c(0.3f, i, -14145496));
        }
        g24.c();
        return null;
    }
}
