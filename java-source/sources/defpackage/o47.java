package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class o47 {
    public static final jz2 a(jz2 jz2Var, boolean z, boolean z2) {
        jz2Var.getClass();
        jz2 jz2Var2 = jz2.q;
        if (jz2Var.compareTo(jz2Var2) < 0 && z) {
            return jz2Var2;
        }
        jz2 jz2Var3 = jz2.r;
        return (jz2Var.compareTo(jz2Var3) >= 0 || !z2) ? jz2.o : jz2Var3;
    }

    public static final kz2 b(e75 e75Var, boolean z, boolean z2, boolean z3, boolean z4) {
        dz2 dz2Var = x92.j(e75Var, sl5.b) ? dz2.o : x92.j(e75Var, n85.b) ? dz2.p : dz2.q;
        if (!z && (!z3 || (e75Var == null && z4))) {
            dz2Var = null;
        }
        return new kz2(dz2Var, z2 || (z3 && e75Var == null));
    }
}
