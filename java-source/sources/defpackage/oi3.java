package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class oi3 extends n63 {
    public final vy3 h;

    public oi3(vy3 vy3Var) {
        this.h = vy3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oi3) {
            return this.h.equals(((oi3) obj).h);
        }
        return false;
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    @Override // defpackage.n63
    public final vy3 v() {
        return this.h;
    }
}
