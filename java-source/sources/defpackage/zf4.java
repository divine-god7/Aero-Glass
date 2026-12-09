package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zf4 implements gx0 {
    public final bg4 o;
    public final long p;
    public final Object q;
    public final x30 r;

    public zf4(bg4 bg4Var, long j, Object obj, x30 x30Var) {
        this.o = bg4Var;
        this.p = j;
        this.q = obj;
        this.r = x30Var;
    }

    @Override // defpackage.gx0
    public final void a() {
        bg4 bg4Var = this.o;
        synchronized (bg4Var) {
            if (this.p >= bg4Var.p()) {
                Object[] objArr = bg4Var.v;
                objArr.getClass();
                long j = this.p;
                if (objArr[((int) j) & (objArr.length - 1)] == this) {
                    x92.b0(objArr, j, x92.j);
                    bg4Var.j();
                }
            }
        }
    }
}
