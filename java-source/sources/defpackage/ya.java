package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ya implements bg1 {
    public final /* synthetic */ byte o;
    public Object p;

    public /* synthetic */ ya(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                zq3.k((zq3) obj, (ar3) this.p, 0, 0);
                break;
            case 1:
                ok2 ok2Var = (ok2) obj;
                ok2Var.getClass();
                w83 w83Var = (w83) this.p;
                vy3 p = w70.p(ok2Var, true);
                float[] fArr = qm.a;
                w83Var.setValue(p);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((y30) this.p).cancel();
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.d(hb4Var, (String) this.p);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                break;
            case 5:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                et3 et3Var = (et3) this.p;
                if (et3Var != null) {
                    et3Var.c = booleanValue;
                    break;
                }
                break;
            case 6:
                Throwable th = (Throwable) obj;
                wq4 wq4Var = (wq4) this.p;
                x30 x30Var = wq4Var.q;
                if (x30Var != null) {
                    x30Var.p(th);
                }
                wq4Var.q = null;
                break;
            default:
                float[] fArr2 = ((c33) obj).a;
                ok2 ok2Var2 = (ok2) this.p;
                if (ok2Var2.e0()) {
                    w70.B(ok2Var2).M(ok2Var2, fArr2);
                    break;
                }
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ya() {
        this.o = (byte) 5;
    }
}
