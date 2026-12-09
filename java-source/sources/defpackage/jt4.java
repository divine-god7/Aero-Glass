package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class jt4 extends m53 {
    public final mu4 a;

    public jt4(mu4 mu4Var) {
        this.a = mu4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jt4) {
            return this.a == ((jt4) obj).a;
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new lt4(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ((lt4) f53Var).E = this.a;
    }
}
