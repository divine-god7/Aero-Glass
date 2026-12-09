package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fn4 implements sg4 {
    public final long o;
    public final long p;

    public fn4(long j, long j2) {
        this.o = j;
        this.p = j2;
        if (j < 0) {
            k64.b("stopTimeout(", j, " ms) cannot be negative");
            throw null;
        }
        if (j2 >= 0) {
            return;
        }
        k64.b("replayExpiration(", j2, " ms) cannot be negative");
        throw null;
    }

    @Override // defpackage.sg4
    public final ha1 c(up4 up4Var) {
        en4 en4Var = new en4(this, null);
        int i = fb1.a;
        return w70.z(new ta1(new e50(en4Var, up4Var, p31.o, -2, b10.o), new cy1(2, null, (byte) 13), (byte) 1));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fn4)) {
            return false;
        }
        fn4 fn4Var = (fn4) obj;
        return this.o == fn4Var.o && this.p == fn4Var.p;
    }

    public final int hashCode() {
        return Long.hashCode(this.p) + (Long.hashCode(this.o) * 31);
    }

    public final String toString() {
        ws2 ws2Var = new ws2(2);
        long j = this.o;
        if (j > 0) {
            ws2Var.add("stopTimeout=" + j + "ms");
        }
        long j2 = this.p;
        if (j2 < Long.MAX_VALUE) {
            ws2Var.add("replayExpiration=" + j2 + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + v70.A0(w70.q(ws2Var), null, null, null, null, 63) + ')';
    }
}
