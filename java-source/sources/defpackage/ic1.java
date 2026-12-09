package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ic1 {
    public final mc1 a;
    public final n6 b;
    public final r83 c;
    public final r83 d;
    public boolean e;

    public ic1(mc1 mc1Var, n6 n6Var) {
        this.a = mc1Var;
        this.b = n6Var;
        r83 r83Var = v64.a;
        this.c = new r83();
        this.d = new r83();
    }

    public final void a() {
        if (this.e) {
            return;
        }
        je jeVar = new je(this);
        h83 h83Var = this.b.E0;
        if (!h83Var.e(jeVar)) {
            h83Var.a(jeVar);
        }
        this.e = true;
    }
}
