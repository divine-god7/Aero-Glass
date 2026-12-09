package defpackage;

import android.view.inputmethod.BaseInputConnection;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class cp4 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ cp4(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ul2 a = ((gp4) obj).a();
                gl2 gl2Var = a.o;
                if (a.B != ((y83) gl2Var.o()).o.q) {
                    q83 q83Var = a.t;
                    Object[] objArr = q83Var.c;
                    long[] jArr = q83Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j = jArr[i];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i2 = 8 - ((~(i - length)) >>> 31);
                                for (int i3 = 0; i3 < i2; i3++) {
                                    if ((255 & j) < 128) {
                                        ((ml2) objArr[(i << 3) + i3]).d = true;
                                    }
                                    j >>= 8;
                                }
                                if (i2 != 8) {
                                }
                            }
                            if (i != length) {
                                i++;
                            }
                        }
                    }
                    if (gl2Var.v != null) {
                        if (!gl2Var.U.e) {
                            gl2.U(gl2Var, false, 7);
                        }
                    } else if (!gl2Var.q()) {
                        gl2.W(gl2Var, false, 7);
                    }
                }
                return t45Var;
            case 1:
                return Float.valueOf(((y00) ((cv4) obj)).p);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new BaseInputConnection(((iv4) obj).a, false);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                hw4 hw4Var = (hw4) obj;
                hw4Var.M = null;
                b33.M(hw4Var);
                x92.E(hw4Var);
                o35.P(hw4Var);
                return Boolean.TRUE;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((o65) obj).h.setValue(t45Var);
                return t45Var;
            case 5:
                la5 la5Var = (la5) obj;
                la5Var.l.j(la5Var.l(la5Var.h.A()));
                kn4 kn4Var = la5Var.j;
                fb5 k = la5Var.k(la5Var.a.A());
                kn4Var.getClass();
                kn4Var.k(null, k);
                return t45Var;
            default:
                return Integer.valueOf(((nm4) obj).b.size());
        }
    }
}
