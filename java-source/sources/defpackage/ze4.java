package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ze4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 1;
    public /* synthetic */ long t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze4(long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((ze4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                long j = ((qc3) obj).a;
                ze4 ze4Var = new ze4(2, (ne0) obj2);
                ze4Var.t = j;
                return ze4Var.t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new ze4(this.t, ne0Var);
            default:
                ze4 ze4Var = new ze4(2, ne0Var);
                ze4Var.t = ((qc3) obj).a;
                return ze4Var;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                u42.R(obj);
                long j = this.t;
                return new u24((int) (j >> 32), (int) (j & 4294967295L));
            default:
                long j2 = this.t;
                u42.R(obj);
                return Boolean.valueOf((9223372034707292159L & j2) != 9205357640488583168L);
        }
    }

    public /* synthetic */ ze4(int i, ne0 ne0Var) {
        super(i, ne0Var);
    }
}
