package defpackage;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class c81 extends m53 {
    public final mw0 a;
    public final float b;

    public c81(mw0 mw0Var, float f) {
        this.a = mw0Var;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c81)) {
            return false;
        }
        c81 c81Var = (c81) obj;
        return this.a == c81Var.a && this.b == c81Var.b;
    }

    @Override // defpackage.m53
    public final f53 h() {
        d81 d81Var = new d81();
        d81Var.C = this.a;
        d81Var.D = this.b;
        return d81Var;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        d81 d81Var = (d81) f53Var;
        d81Var.C = this.a;
        d81Var.D = this.b;
    }
}
