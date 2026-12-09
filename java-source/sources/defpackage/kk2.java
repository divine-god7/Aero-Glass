package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kk2 {
    public static final kk2 a;

    static {
        kk2 kk2Var = new kk2();
        if (ey0.a(0.0f, 0.0f) < 0 || ey0.a(0.0f, 0.0f) < 0 || ey0.a(0.0f, 0.0f) < 0 || ey0.a(0.0f, 0.0f) < 0) {
            g72.a("Layer outsets must be non-negative");
        }
        a = kk2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kk2) && ey0.b(0.0f, 0.0f) && ey0.b(0.0f, 0.0f) && ey0.b(0.0f, 0.0f) && ey0.b(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + ge.c(0.0f, ge.c(0.0f, Float.hashCode(0.0f) * 31, 31), 31);
    }

    public final String toString() {
        String c = ey0.c(0.0f);
        String c2 = ey0.c(0.0f);
        return ge.j(ru3.t("LayerOutsets(left=", c, ", top=", c2, ", right="), ey0.c(0.0f), ", bottom=", ey0.c(0.0f), ")");
    }
}
