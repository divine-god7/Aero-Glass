package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class be3 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ym4 p;

    public /* synthetic */ be3(ym4 ym4Var, byte b) {
        this.o = b;
        this.p = ym4Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        qy qyVar;
        byte b = this.o;
        t45 t45Var = t45.a;
        ym4 ym4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                float floatValue = ((Number) ym4Var.l.d()).floatValue();
                if (Build.VERSION.SDK_INT < 31 || floatValue <= 0.01f) {
                    qyVar = null;
                } else {
                    float f = rf3.q0;
                    qyVar = new qy(t24Var.H.b() * f * floatValue, t24Var.H.b() * f * floatValue, 0);
                }
                t24Var.j(qyVar);
                break;
            case 1:
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                float floatValue2 = ((Number) ym4Var.f.d()).floatValue();
                t24Var2.c(floatValue2);
                float f2 = ((1.0f - floatValue2) * 0.02f) + 1.0f;
                t24Var2.p(f2);
                t24Var2.q(f2);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ok2 ok2Var = (ok2) obj;
                ok2Var.getClass();
                ru3.v(w70.B(ok2Var).N(ok2Var, true).c(), ym4Var.m);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                t24 t24Var3 = (t24) obj;
                t24Var3.getClass();
                float d = ym4Var.d();
                t24Var3.c(d);
                float f3 = ((1.0f - d) * 0.02f) + 1.0f;
                t24Var3.p(f3);
                t24Var3.q(f3);
                break;
            default:
                il2 il2Var = (il2) obj;
                il2Var.getClass();
                float floatValue3 = (((Number) ym4Var.k.d()).floatValue() * 0.4f) + 0.08f;
                Float valueOf = Float.valueOf(0.0f);
                long j = b80.d;
                h01.s0(il2Var, o63.t(new dm3[]{new dm3(valueOf, new b80(b80.b(floatValue3, j))), new dm3(Float.valueOf(1.0f), new b80(b80.b(floatValue3 * 0.25f, j)))}, 0L, 0.0f, 14), 0.0f, 0L, 0.0f, 126);
                il2Var.a();
                break;
        }
        return t45Var;
    }
}
