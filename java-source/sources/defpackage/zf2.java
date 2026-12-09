package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zf2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ long u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf2(w83 w83Var, long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 6;
        this.t = w83Var;
        this.u = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((zf2) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 1:
                ((zf2) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((zf2) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((zf2) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((zf2) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 5:
                ((zf2) r((ne0) obj2, (v84) obj)).t(t45Var);
                break;
            default:
                ((zf2) r((ne0) obj2, (ai0) obj)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                zf2 zf2Var = new zf2(this.u, ne0Var, (byte) 0);
                zf2Var.t = obj;
                return zf2Var;
            case 1:
                zf2 zf2Var2 = new zf2(this.u, ne0Var, (byte) 1);
                zf2Var2.t = obj;
                return zf2Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                zf2 zf2Var3 = new zf2(this.u, ne0Var, (byte) 2);
                zf2Var3.t = obj;
                return zf2Var3;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                zf2 zf2Var4 = new zf2(this.u, ne0Var, (byte) 3);
                zf2Var4.t = obj;
                return zf2Var4;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                zf2 zf2Var5 = new zf2(this.u, ne0Var, (byte) 4);
                zf2Var5.t = obj;
                return zf2Var5;
            case 5:
                zf2 zf2Var6 = new zf2(this.u, ne0Var, (byte) 5);
                zf2Var6.t = obj;
                return zf2Var6;
            default:
                return new zf2((w83) this.t, this.u, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        long j = this.u;
        switch (b) {
            case u42.s /* 0 */:
                m83 m83Var = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var = gk2.g;
                m83Var.e(gk2.C, new Long(j));
                break;
            case 1:
                m83 m83Var2 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var2 = gk2.g;
                if (x92.j(m83Var2.c(gk2.v), Boolean.TRUE)) {
                    iu3 iu3Var3 = gk2.A;
                    Long l = (Long) m83Var2.c(iu3Var3);
                    if ((l != null ? l.longValue() : 0L) == 0) {
                        m83Var2.e(iu3Var3, new Long(j));
                    }
                    iu3 iu3Var4 = gk2.B;
                    Integer num = (Integer) m83Var2.c(iu3Var4);
                    m83Var2.e(iu3Var4, new Integer((num != null ? num.intValue() : 0) + 1));
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                m83 m83Var3 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var5 = gk2.g;
                m83Var3.e(gk2.M0, new Long(j));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                m83 m83Var4 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var6 = gk2.g;
                m83Var4.e(gk2.q, new Long(j));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                m83 m83Var5 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var7 = gk2.g;
                m83Var5.e(gk2.j, new Long(j));
                break;
            case 5:
                u42.R(obj);
                x84 x84Var = ((v84) this.t).a;
                x84Var.d(x84Var.k, j, 1);
                break;
            default:
                w83 w83Var = (w83) this.t;
                u42.R(obj);
                if (((dv3) w83Var.getValue()) != null) {
                    w83Var.setValue(null);
                }
                w83Var.setValue(new dv3(j));
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zf2(long j, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = j;
    }
}
