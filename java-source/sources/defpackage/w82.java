package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class w82 extends u82 {
    public static final w82 r = new w82(1, 0, 1);

    @Override // defpackage.u82
    public final boolean equals(Object obj) {
        if (!(obj instanceof w82)) {
            return false;
        }
        if (isEmpty() && ((w82) obj).isEmpty()) {
            return true;
        }
        w82 w82Var = (w82) obj;
        return this.o == w82Var.o && this.p == w82Var.p;
    }

    @Override // defpackage.u82
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.o * 31) + this.p;
    }

    @Override // defpackage.u82
    public final boolean isEmpty() {
        return this.o > this.p;
    }

    @Override // defpackage.u82
    public final String toString() {
        return this.o + ".." + this.p;
    }
}
