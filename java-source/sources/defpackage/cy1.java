package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cy1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cy1(byte b) {
        super(2, null);
        this.s = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((cy1) r((ne0) obj2, (m91) obj)).t(t45Var);
            case 1:
                ((cy1) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((cy1) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((cy1) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((cy1) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case 5:
                ((cy1) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case 6:
                ((cy1) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((cy1) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((cy1) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case 9:
                ((cy1) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case 10:
                ((cy1) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case 11:
                ((cy1) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case w17.c /* 12 */:
                ((cy1) r((ne0) obj2, (String) obj)).t(t45Var);
                return t45Var;
            default:
                return ((cy1) r((ne0) obj2, (qg4) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                cy1 cy1Var = new cy1(2, ne0Var, (byte) 0);
                cy1Var.t = obj;
                return cy1Var;
            case 1:
                cy1 cy1Var2 = new cy1(2, ne0Var, (byte) 1);
                cy1Var2.t = obj;
                return cy1Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                cy1 cy1Var3 = new cy1(2, ne0Var, (byte) 2);
                cy1Var3.t = obj;
                return cy1Var3;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                cy1 cy1Var4 = new cy1(2, ne0Var, (byte) 3);
                cy1Var4.t = obj;
                return cy1Var4;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                cy1 cy1Var5 = new cy1(2, ne0Var, (byte) 4);
                cy1Var5.t = obj;
                return cy1Var5;
            case 5:
                cy1 cy1Var6 = new cy1(2, ne0Var, (byte) 5);
                cy1Var6.t = obj;
                return cy1Var6;
            case 6:
                cy1 cy1Var7 = new cy1(2, ne0Var, (byte) 6);
                cy1Var7.t = obj;
                return cy1Var7;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                cy1 cy1Var8 = new cy1(2, ne0Var, (byte) 7);
                cy1Var8.t = obj;
                return cy1Var8;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                cy1 cy1Var9 = new cy1(2, ne0Var, (byte) 8);
                cy1Var9.t = obj;
                return cy1Var9;
            case 9:
                cy1 cy1Var10 = new cy1(2, ne0Var, (byte) 9);
                cy1Var10.t = obj;
                return cy1Var10;
            case 10:
                cy1 cy1Var11 = new cy1(2, ne0Var, (byte) 10);
                cy1Var11.t = obj;
                return cy1Var11;
            case 11:
                cy1 cy1Var12 = new cy1(2, ne0Var, (byte) 11);
                cy1Var12.t = obj;
                return cy1Var12;
            case w17.c /* 12 */:
                cy1 cy1Var13 = new cy1(2, ne0Var, (byte) 12);
                cy1Var13.t = obj;
                return cy1Var13;
            default:
                cy1 cy1Var14 = new cy1(2, ne0Var, (byte) 13);
                cy1Var14.t = obj;
                return cy1Var14;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                m91 m91Var = (m91) this.t;
                u42.R(obj);
                return Boolean.valueOf(m91Var.a() != null);
            case 1:
                m83 m83Var = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var = gk2.g;
                Object c = m83Var.c(gk2.O0);
                Boolean bool = Boolean.TRUE;
                if (x92.j(c, bool) || x92.j(m83Var.c(gk2.T0), bool)) {
                    iu3 iu3Var2 = gk2.R0;
                    Integer num = (Integer) m83Var.c(iu3Var2);
                    m83Var.e(iu3Var2, new Integer((num != null ? num.intValue() : 0) + 1));
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                m83 m83Var2 = (m83) this.t;
                u42.R(obj);
                m83Var2.e(gk2.v, Boolean.FALSE);
                m83Var2.e(gk2.w, Boolean.TRUE);
                m83Var2.d(gk2.x);
                m83Var2.d(gk2.y);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                m83 m83Var3 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var3 = gk2.g;
                m83Var3.e(gk2.K0, Boolean.TRUE);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                m83 m83Var4 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var4 = gk2.g;
                m83Var4.e(gk2.G0, Boolean.TRUE);
                return t45Var;
            case 5:
                m83 m83Var5 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var5 = gk2.g;
                m83Var5.e(gk2.H0, Boolean.TRUE);
                return t45Var;
            case 6:
                m83 m83Var6 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var6 = gk2.g;
                m83Var6.e(gk2.x0, Boolean.TRUE);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                m83 m83Var7 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var7 = gk2.g;
                m83Var7.e(gk2.w0, Boolean.TRUE);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                m83 m83Var8 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var8 = gk2.g;
                m83Var8.e(gk2.v, Boolean.TRUE);
                m83Var8.e(gk2.w, Boolean.FALSE);
                return t45Var;
            case 9:
                m83 m83Var9 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var9 = gk2.g;
                m83Var9.e(gk2.g0, Boolean.TRUE);
                return t45Var;
            case 10:
                m83 m83Var10 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var10 = gk2.g;
                m83Var10.e(gk2.J0, Boolean.TRUE);
                return t45Var;
            case 11:
                m83 m83Var11 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var11 = gk2.g;
                m83Var11.e(gk2.F0, Boolean.TRUE);
                return t45Var;
            case w17.c /* 12 */:
                u42.R(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.t));
                return t45Var;
            default:
                qg4 qg4Var = (qg4) this.t;
                u42.R(obj);
                return Boolean.valueOf(qg4Var != qg4.o);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cy1(int i, ne0 ne0Var, byte b) {
        super(i, ne0Var);
        this.s = b;
    }
}
