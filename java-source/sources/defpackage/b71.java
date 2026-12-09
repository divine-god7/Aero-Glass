package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class b71 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ b71(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return t45Var;
            case 1:
                fi0 fi0Var = (fi0) obj;
                fi0Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", fi0Var);
                return y57.y;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return t45Var;
            case 5:
                return t45Var;
            case 6:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.b(hb4Var);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return Integer.valueOf((-((Integer) obj).intValue()) * 2);
            case 9:
                return Integer.valueOf((-((Integer) obj).intValue()) * 2);
            case 10:
                hb4 hb4Var2 = (hb4) obj;
                hb4Var2.getClass();
                eb4.g(hb4Var2);
                return t45Var;
            case 11:
                hb4 hb4Var3 = (hb4) obj;
                hb4Var3.getClass();
                gb4 gb4Var = u42.l;
                ad2 ad2Var = fb4.a[0];
                hb4Var3.b(gb4Var, Boolean.TRUE);
                return t45Var;
            case w17.c /* 12 */:
                ((hb4) obj).getClass();
                return t45Var;
            case 13:
                hb4 hb4Var4 = (hb4) obj;
                hb4Var4.getClass();
                eb4.b(hb4Var4);
                return t45Var;
            case 14:
                hb4 hb4Var5 = (hb4) obj;
                hb4Var5.getClass();
                eb4.b(hb4Var5);
                return t45Var;
            case ho4.e /* 15 */:
                hb4 hb4Var6 = (hb4) obj;
                hb4Var6.getClass();
                eb4.b(hb4Var6);
                return t45Var;
            case 16:
                return t45Var;
            case 17:
                return t45Var;
            case 18:
                ((Long) obj).getClass();
                return t45Var;
            case 19:
                int intValue = ((Integer) obj).intValue();
                return Integer.valueOf((intValue / 20) + intValue);
            case 20:
                int intValue2 = ((Integer) obj).intValue();
                return Integer.valueOf((intValue2 / 20) + intValue2);
            case 21:
                ((hb4) obj).getClass();
                return t45Var;
            case 22:
                return String.valueOf(((Integer) obj).intValue() + 1);
            case 23:
                ((Boolean) obj).getClass();
                return t45Var;
            case 24:
                ((Boolean) obj).getClass();
                return t45Var;
            case 25:
                hb4 hb4Var7 = (hb4) obj;
                hb4Var7.getClass();
                eb4.b(hb4Var7);
                return t45Var;
            case 26:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                dq1.i(h01Var, false);
                return t45Var;
            case 27:
                il2 il2Var = (il2) obj;
                il2Var.getClass();
                il2Var.a();
                dq1.h(il2Var, false);
                return t45Var;
            case 28:
                return Float.valueOf(((Float) obj).floatValue() - 0.5f);
            default:
                return Boolean.valueOf(((Float) obj).floatValue() >= 8.5f);
        }
    }
}
