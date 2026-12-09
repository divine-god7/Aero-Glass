package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v93 extends or4 {
    public final o93 l;

    public v93(o93 o93Var) {
        o93Var.getClass();
        this.l = o93Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && v93.class == obj.getClass() && x92.j(this.l, ((v93) obj).l);
    }

    public final int hashCode() {
        return this.l.hashCode() - 31;
    }

    public final String toString() {
        return "InProgress(latestEvent=" + this.l + ", direction=-1)";
    }
}
