package defpackage;

import com.siddastic.launcher.lock.LockScreenActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class dl implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ hn4 p;

    public /* synthetic */ dl(hn4 hn4Var, byte b) {
        this.o = b;
        this.p = hn4Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        hn4 hn4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.c(1.0f - ((Number) hn4Var.getValue()).floatValue());
                break;
            case 1:
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                t24Var2.c(((Number) hn4Var.getValue()).floatValue());
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((tu0) obj).getClass();
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((tu0) obj).getClass();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                h01.Q(h01Var, b80.b(((Number) hn4Var.getValue()).floatValue(), b80.b), 0L, 0L, 0.0f, null, 0, 126);
                break;
            case 5:
                t24 t24Var3 = (t24) obj;
                int i = LockScreenActivity.z0;
                t24Var3.getClass();
                t24Var3.c(((Number) hn4Var.getValue()).floatValue());
                break;
            case 6:
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                h01.Q(h01Var2, b80.b(((Number) hn4Var.getValue()).floatValue(), b80.b), 0L, 0L, 0.0f, null, 0, 126);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                t24 t24Var4 = (t24) obj;
                t24Var4.getClass();
                t24Var4.c(((Number) hn4Var.getValue()).floatValue());
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                m20 m20Var = (m20) obj;
                m20Var.getClass();
                break;
            case 9:
                t24 t24Var5 = (t24) obj;
                t24Var5.getClass();
                t24Var5.c(((Number) hn4Var.getValue()).floatValue());
                break;
            case 10:
                t24 t24Var6 = (t24) obj;
                t24Var6.getClass();
                t24Var6.p(((Number) hn4Var.getValue()).floatValue());
                t24Var6.q(((Number) hn4Var.getValue()).floatValue());
                break;
            case 11:
                il2 il2Var = (il2) obj;
                il2Var.getClass();
                il2Var.a();
                if (((Number) hn4Var.getValue()).floatValue() > 0.0f) {
                    h01.Q(il2Var, b80.b(((Number) hn4Var.getValue()).floatValue(), b80.b), 0L, 0L, 0.0f, null, 0, 126);
                    break;
                }
                break;
            case w17.c /* 12 */:
                t24 t24Var7 = (t24) obj;
                t24Var7.getClass();
                t24Var7.p(((Number) hn4Var.getValue()).floatValue());
                t24Var7.q(((Number) hn4Var.getValue()).floatValue());
                break;
            default:
                t24 t24Var8 = (t24) obj;
                t24Var8.getClass();
                t24Var8.p(((Number) hn4Var.getValue()).floatValue());
                t24Var8.q(((Number) hn4Var.getValue()).floatValue());
                t24Var8.F(ok4.a(0.5f, 1.0f));
                break;
        }
        return t45Var;
    }
}
