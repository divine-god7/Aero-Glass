package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class rp1 implements bg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ int q;
    public final /* synthetic */ hn4 r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ rp1(kx3 kx3Var, boolean z, ar3 ar3Var, int i, hn4 hn4Var) {
        this.s = kx3Var;
        this.p = z;
        this.t = ar3Var;
        this.q = i;
        this.r = hn4Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        hn4 hn4Var = this.r;
        Object obj2 = this.t;
        int i = this.q;
        Object obj3 = this.s;
        boolean z = this.p;
        switch (b) {
            case u42.s /* 0 */:
                kx3 kx3Var = (kx3) obj3;
                ar3 ar3Var = (ar3) obj2;
                zq3 zq3Var = (zq3) obj;
                zq3Var.getClass();
                int W = b33.W((zq3Var.b() * dq1.d(hn4Var)) - kx3Var.b);
                if (!z) {
                    zq3.i(zq3Var, ar3Var, (kx3Var.c - W) - i, 0);
                    break;
                } else {
                    zq3.i(zq3Var, ar3Var, 0, W);
                    break;
                }
            default:
                tl3 tl3Var = (tl3) obj3;
                ai0 ai0Var = (ai0) obj2;
                float floatValue = ((Float) obj).floatValue();
                if (z) {
                    floatValue = -floatValue;
                }
                float floatValue2 = ((Number) hn4Var.getValue()).floatValue();
                float d = r47.d(0.0f, floatValue);
                int i2 = tl3Var.k().b;
                if (i2 < 1) {
                    i2 = 1;
                }
                float f = (d / i2) + floatValue2;
                if (floatValue > 1000.0f || f > 0.5f) {
                    i--;
                }
                kp0.M(ai0Var, null, new py1((Object) tl3Var, i, (ne0) null, (byte) 2), 3);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ rp1(boolean z, tl3 tl3Var, int i, ai0 ai0Var, hn4 hn4Var) {
        this.p = z;
        this.s = tl3Var;
        this.q = i;
        this.t = ai0Var;
        this.r = hn4Var;
    }
}
