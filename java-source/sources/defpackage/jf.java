package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class jf<S> extends m53 {
    public final v15 a;
    public final w83 b;
    public final mf c;

    public jf(v15 v15Var, w83 w83Var, mf mfVar) {
        this.a = v15Var;
        this.b = w83Var;
        this.c = mfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jf)) {
            return false;
        }
        jf jfVar = (jf) obj;
        return x92.j(jfVar.a, this.a) && jfVar.b.equals(this.b);
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new lf(this.a, this.b, this.c);
    }

    public final int hashCode() {
        int hashCode = this.c.hashCode() * 31;
        v15 v15Var = this.a;
        return this.b.hashCode() + ((hashCode + (v15Var != null ? v15Var.hashCode() : 0)) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        lf lfVar = (lf) f53Var;
        lfVar.D = this.a;
        lfVar.E = this.b;
        lfVar.F = this.c;
    }
}
