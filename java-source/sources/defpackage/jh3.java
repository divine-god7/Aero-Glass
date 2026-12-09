package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class jh3 extends ci3 {
    public static final jh3 d;
    public static final jh3 e;
    public static final jh3 f;
    public static final jh3 g;
    public final /* synthetic */ byte c;

    static {
        int i = 1;
        d = new jh3(i, 2, (byte) 0);
        int i2 = 1;
        e = new jh3(i2, i2, (byte) 1);
        f = new jh3(i, 2, (byte) 2);
        int i3 = 1;
        g = new jh3(i3, i3, (byte) 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jh3(int i, int i2, byte b) {
        super(i, i2);
        this.c = b;
    }

    @Override // defpackage.ci3
    public final void a(r70 r70Var, xo xoVar, fi4 fi4Var, wz3 wz3Var, di3 di3Var) {
        switch (this.c) {
            case u42.s /* 0 */:
                Object a = ((zf1) r70Var.c(0)).a();
                dh1 dh1Var = (dh1) r70Var.c(1);
                int b = r70Var.b(0);
                dh1Var.getClass();
                fi4Var.W(fi4Var.c(dh1Var), a);
                xoVar.f(b, a);
                xoVar.c(a);
                break;
            case 1:
                dh1 dh1Var2 = (dh1) r70Var.c(0);
                int b2 = r70Var.b(0);
                xoVar.m();
                dh1Var2.getClass();
                xoVar.b(b2, fi4Var.D(fi4Var.c(dh1Var2)));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Object c = r70Var.c(0);
                dh1 dh1Var3 = (dh1) r70Var.c(1);
                int b3 = r70Var.b(0);
                if (c instanceof nh1) {
                    nh1 nh1Var = (nh1) c;
                    wz3Var.e.b(nh1Var);
                    wz3Var.d.a(nh1Var);
                }
                Object L = fi4Var.L(fi4Var.c(dh1Var3), b3, c);
                if (!(L instanceof nh1)) {
                    if (L instanceof ey3) {
                        ((ey3) L).c();
                        break;
                    }
                } else {
                    wz3Var.e((nh1) L);
                    break;
                }
                break;
            default:
                Object c2 = r70Var.c(0);
                int b4 = r70Var.b(0);
                if (c2 instanceof nh1) {
                    nh1 nh1Var2 = (nh1) c2;
                    wz3Var.e.b(nh1Var2);
                    wz3Var.d.a(nh1Var2);
                }
                Object L2 = fi4Var.L(fi4Var.t, b4, c2);
                if (!(L2 instanceof nh1)) {
                    if (L2 instanceof ey3) {
                        ((ey3) L2).c();
                        break;
                    }
                } else {
                    wz3Var.e((nh1) L2);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ci3
    public dh1 b(r70 r70Var) {
        switch (this.c) {
            case u42.s /* 0 */:
                return (dh1) r70Var.c(1);
            case 1:
                return (dh1) r70Var.c(0);
            default:
                return super.b(r70Var);
        }
    }
}
