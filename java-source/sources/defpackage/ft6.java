package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ft6 {
    public static og4 a;

    public static final void a() {
        try {
            og4 og4Var = a;
            if (og4Var == null) {
                n81 b = n81.b();
                b.a();
                og4Var = (og4) ((in0) ((a91) b.d.a(a91.class))).o.get();
                og4Var.getClass();
                a = og4Var;
            }
            if (og4Var == null) {
                x92.g0("sharedSessionRepository");
                throw null;
            }
            if (og4Var.i) {
                if (og4Var != null) {
                    og4Var.a();
                } else {
                    x92.g0("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
