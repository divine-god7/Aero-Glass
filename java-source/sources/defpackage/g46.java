package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class g46 {
    public static final u14 a(qv4 qv4Var, int i) {
        pv4 pv4Var = qv4Var.a;
        r63 r63Var = qv4Var.b;
        if (pv4Var.a.p.length() != 0) {
            int d = r63Var.d(i);
            if ((i != 0 && d == r63Var.d(i - 1)) || (i != pv4Var.a.p.length() && d == r63Var.d(i + 1))) {
                return qv4Var.a(i);
            }
        }
        return qv4Var.i(i);
    }
}
