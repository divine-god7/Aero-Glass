package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class so implements n62 {
    public final long a;

    public so(long j) {
        this.a = j;
    }

    @Override // defpackage.n62
    public final fr0 a(u73 u73Var) {
        u73Var.getClass();
        return new hv1(u73Var, this.a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof so)) {
            return false;
        }
        long j = ((so) obj).a;
        int i = b80.m;
        return g45.a(j, this.a);
    }

    public final int hashCode() {
        int i = b80.m;
        return Long.hashCode(this.a);
    }
}
