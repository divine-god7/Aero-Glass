package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gq0 implements zq2 {
    public final eq0 o;
    public final zq2 p;

    public gq0(eq0 eq0Var, zq2 zq2Var) {
        this.o = eq0Var;
        this.p = zq2Var;
    }

    @Override // defpackage.zq2
    public final void l(br2 br2Var, qq2 qq2Var) {
        int i = fq0.a[qq2Var.ordinal()];
        eq0 eq0Var = this.o;
        switch (i) {
            case 1:
            case su3.LONG_FIELD_NUMBER /* 4 */:
            case 6:
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                eq0Var.f(br2Var);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                eq0Var.k(br2Var);
                break;
            case 5:
                eq0Var.e(br2Var);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                kp.q("ON_ANY must not been send by anybody");
                return;
            default:
                kp.r();
                return;
        }
        zq2 zq2Var = this.p;
        if (zq2Var != null) {
            zq2Var.l(br2Var, qq2Var);
        }
    }
}
