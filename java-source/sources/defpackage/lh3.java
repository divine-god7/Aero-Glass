package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lh3 extends ci3 {
    public static final lh3 c = new lh3(0, 3, 1);

    @Override // defpackage.ci3
    public final void a(r70 r70Var, xo xoVar, fi4 fi4Var, wz3 wz3Var, di3 di3Var) {
        c23 b;
        ci4 ci4Var = (ci4) r70Var.c(1);
        dh1 dh1Var = (dh1) r70Var.c(0);
        q91 q91Var = (q91) r70Var.c(2);
        fi4 i = ci4Var.i();
        if (di3Var != null) {
            try {
                b = as5.b(di3Var, fi4Var);
            } catch (Throwable th) {
                i.e(false);
                throw th;
            }
        } else {
            b = null;
        }
        if (!q91Var.h.l0()) {
            cc0.a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        q91Var.g.k0(xoVar, i, wz3Var, b);
        i.e(true);
        fi4Var.d();
        dh1Var.getClass();
        fi4Var.z(ci4Var, ci4Var.b(dh1Var));
        fi4Var.j();
    }
}
