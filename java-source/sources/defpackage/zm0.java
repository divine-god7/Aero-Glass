package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zm0 {
    public final jx3 a;
    public final boolean b;

    public zm0(jx3 jx3Var, boolean z) {
        this.a = jx3Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zm0) {
            zm0 zm0Var = (zm0) obj;
            if (zm0Var.a.equals(this.a) && zm0Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.b).hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }
}
