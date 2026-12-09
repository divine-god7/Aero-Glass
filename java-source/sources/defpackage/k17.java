package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class k17 {
    public static final Object a(ra2 ra2Var) {
        if (ra2Var instanceof oa2) {
            return av1.q;
        }
        if (ra2Var instanceof na2) {
            na2 na2Var = (na2) ra2Var;
            return new h30(na2Var.a, na2Var.b != null);
        }
        if (ra2Var instanceof qa2) {
            return ((qa2) ra2Var).a;
        }
        if (ra2Var instanceof pa2) {
            pa2 pa2Var = (pa2) ra2Var;
            return new n73(pa2Var.e, pa2Var.a);
        }
        g24.c();
        return null;
    }

    public static final int b(ra2 ra2Var) {
        if (ra2Var instanceof oa2) {
            return 0;
        }
        if (ra2Var instanceof na2) {
            return 1;
        }
        if (ra2Var instanceof qa2) {
            return 2;
        }
        if (ra2Var instanceof pa2) {
            return 3;
        }
        g24.c();
        return 0;
    }
}
