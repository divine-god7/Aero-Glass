package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qc4 {
    public final xc4 a;
    public final wo b;

    public qc4(xc4 xc4Var, wo woVar) {
        this.a = xc4Var;
        this.b = woVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qc4)) {
            return false;
        }
        qc4 qc4Var = (qc4) obj;
        return this.a.equals(qc4Var.a) && this.b.equals(qc4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (k51.p.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + k51.p + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
