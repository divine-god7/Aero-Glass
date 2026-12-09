package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class dq extends m53 {
    public final float a;

    public dq(float f) {
        this.a = f;
        if (f > 0.0f) {
            return;
        }
        f72.a("aspectRatio " + f + " must be > 0");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        dq dqVar = obj instanceof dq ? (dq) obj : null;
        if (dqVar == null || this.a != dqVar.a) {
            return false;
        }
        ((dq) obj).getClass();
        return true;
    }

    @Override // defpackage.m53
    public final f53 h() {
        fq fqVar = new fq();
        fqVar.C = this.a;
        return fqVar;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (Float.hashCode(this.a) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ((fq) f53Var).C = this.a;
    }
}
