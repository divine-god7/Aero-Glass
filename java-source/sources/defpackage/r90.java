package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class r90 {
    public final Object a;
    public final t30 b;
    public final qg1 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ r90(Object obj, t30 t30Var, qg1 qg1Var, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : t30Var, (i & 4) != 0 ? null : qg1Var, (Object) null, (i & 16) != 0 ? null : th);
    }

    public static r90 a(r90 r90Var, t30 t30Var, Throwable th, int i) {
        Object obj = r90Var.a;
        if ((i & 2) != 0) {
            t30Var = r90Var.b;
        }
        t30 t30Var2 = t30Var;
        qg1 qg1Var = r90Var.c;
        Object obj2 = r90Var.d;
        if ((i & 16) != 0) {
            th = r90Var.e;
        }
        return new r90(obj, t30Var2, qg1Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r90)) {
            return false;
        }
        r90 r90Var = (r90) obj;
        return x92.j(this.a, r90Var.a) && x92.j(this.b, r90Var.b) && x92.j(this.c, r90Var.c) && x92.j(this.d, r90Var.d) && x92.j(this.e, r90Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        t30 t30Var = this.b;
        int hashCode2 = (hashCode + (t30Var == null ? 0 : t30Var.hashCode())) * 31;
        qg1 qg1Var = this.c;
        int hashCode3 = (hashCode2 + (qg1Var == null ? 0 : qg1Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public r90(Object obj, t30 t30Var, qg1 qg1Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = t30Var;
        this.c = qg1Var;
        this.d = obj2;
        this.e = th;
    }
}
