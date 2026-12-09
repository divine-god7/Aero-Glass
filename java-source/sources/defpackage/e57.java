package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class e57 {
    public static r43 a(r43 r43Var, pk2 pk2Var, iw4 iw4Var, tu0 tu0Var, od1 od1Var) {
        if (r43Var != null && pk2Var == r43Var.a && tn4.f(iw4Var, pk2Var).equals(r43Var.b) && tu0Var.b() == r43Var.c.o && od1Var == r43Var.d) {
            return r43Var;
        }
        r43 r43Var2 = r43.h;
        if (r43Var2 != null && pk2Var == r43Var2.a && tn4.f(iw4Var, pk2Var).equals(r43Var2.b) && tu0Var.b() == r43Var2.c.o && od1Var == r43Var2.d) {
            return r43Var2;
        }
        r43 r43Var3 = new r43(pk2Var, tn4.f(iw4Var, pk2Var), new wu0(tu0Var.b(), tu0Var.n()), od1Var);
        r43.h = r43Var3;
        return r43Var3;
    }
}
