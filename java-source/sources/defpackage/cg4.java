package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class cg4 extends m1 {
    public long a;
    public x30 b;

    @Override // defpackage.m1
    public final boolean a(l1 l1Var) {
        bg4 bg4Var = (bg4) l1Var;
        if (this.a >= 0) {
            return false;
        }
        long j = bg4Var.w;
        if (j < bg4Var.x) {
            bg4Var.x = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.m1
    public final ne0[] b(l1 l1Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((bg4) l1Var).w(j);
    }
}
