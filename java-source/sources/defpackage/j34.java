package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j34 extends h0 {
    public int q;
    public int r;
    public final /* synthetic */ k34 s;

    public j34(k34 k34Var) {
        this.s = k34Var;
        this.q = k34Var.r;
        this.r = k34Var.q;
    }

    @Override // defpackage.h0
    public final void a() {
        int i = this.q;
        if (i == 0) {
            this.o = (byte) 2;
            return;
        }
        k34 k34Var = this.s;
        Object[] objArr = k34Var.o;
        int i2 = this.r;
        this.p = objArr[i2];
        this.o = (byte) 1;
        this.r = (i2 + 1) % k34Var.p;
        this.q = i - 1;
    }
}
