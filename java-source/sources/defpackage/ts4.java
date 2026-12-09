package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class ts4 extends m53 {
    public final String a;

    public ts4(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ts4)) {
            return false;
        }
        return this.a.equals(((ts4) obj).a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        us4 us4Var = new us4();
        us4Var.C = this.a;
        return us4Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ((us4) f53Var).C = this.a;
    }
}
