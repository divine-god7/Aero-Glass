package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class pi3 extends n63 {
    public final m44 h;
    public final ha i;

    public pi3(m44 m44Var) {
        ha haVar;
        this.h = m44Var;
        if (b33.O(m44Var)) {
            haVar = null;
        } else {
            haVar = ka.a();
            ha.c(haVar, m44Var);
        }
        this.i = haVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pi3) {
            return this.h.equals(((pi3) obj).h);
        }
        return false;
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    @Override // defpackage.n63
    public final vy3 v() {
        m44 m44Var = this.h;
        return new vy3(m44Var.a, m44Var.b, m44Var.c, m44Var.d);
    }
}
