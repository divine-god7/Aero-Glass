package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class rd3 extends m53 {
    public final bg1 a;

    public rd3(bg1 bg1Var) {
        this.a = bg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rd3) {
            return this.a == ((rd3) obj).a;
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        sd3 sd3Var = new sd3();
        sd3Var.C = this.a;
        sd3Var.D = -9223372034707292160L;
        return sd3Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        sd3 sd3Var = (sd3) f53Var;
        sd3Var.C = this.a;
        sd3Var.D = -9223372034707292160L;
    }
}
