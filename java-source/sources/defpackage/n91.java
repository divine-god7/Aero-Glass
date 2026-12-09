package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n91 implements de5 {
    @Override // defpackage.de5
    public final int a(tu0 tu0Var) {
        return tu0Var.d0(24.0f);
    }

    @Override // defpackage.de5
    public final int b(tu0 tu0Var) {
        return tu0Var.d0(24.0f);
    }

    @Override // defpackage.de5
    public final int c(tu0 tu0Var, pk2 pk2Var) {
        return tu0Var.d0(16.0f);
    }

    @Override // defpackage.de5
    public final int d(tu0 tu0Var, pk2 pk2Var) {
        return tu0Var.d0(16.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n91) && ey0.b(16.0f, 16.0f) && ey0.b(24.0f, 24.0f) && ey0.b(16.0f, 16.0f) && ey0.b(24.0f, 24.0f);
    }

    public final int hashCode() {
        return Float.hashCode(24.0f) + ge.c(16.0f, ge.c(24.0f, Float.hashCode(16.0f) * 31, 31), 31);
    }

    public final String toString() {
        String c = ey0.c(16.0f);
        String c2 = ey0.c(24.0f);
        return ge.j(ru3.t("Insets(left=", c, ", top=", c2, ", right="), ey0.c(16.0f), ", bottom=", ey0.c(24.0f), ")");
    }
}
