package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ri4 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;
    public final /* synthetic */ bz3 q;
    public final /* synthetic */ a84 r;
    public final /* synthetic */ bg1 s;

    public /* synthetic */ ri4(float f, bz3 bz3Var, a84 a84Var, bg1 bg1Var, byte b) {
        this.o = b;
        this.p = f;
        this.q = bz3Var;
        this.r = a84Var;
        this.s = bg1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float f;
        byte b = this.o;
        t45 t45Var = t45.a;
        bg1 bg1Var = this.s;
        a84 a84Var = this.r;
        bz3 bz3Var = this.q;
        float f2 = this.p;
        eg egVar = (eg) obj;
        switch (b) {
            case u42.s /* 0 */:
                float abs = Math.abs(((Number) egVar.e.getValue()).floatValue());
                float abs2 = Math.abs(f2);
                tm3 tm3Var = egVar.e;
                if (abs < abs2) {
                    w70.g(egVar, a84Var, bg1Var, ((Number) tm3Var.getValue()).floatValue() - bz3Var.o);
                    bz3Var.o = ((Number) tm3Var.getValue()).floatValue();
                    break;
                } else {
                    float r = w70.r(((Number) tm3Var.getValue()).floatValue(), f2);
                    w70.g(egVar, a84Var, bg1Var, r - bz3Var.o);
                    egVar.a();
                    bz3Var.o = r;
                    break;
                }
            default:
                float r2 = w70.r(((Number) egVar.e.getValue()).floatValue(), f2);
                float f3 = r2 - bz3Var.o;
                try {
                    f = a84Var.a(f3);
                } catch (CancellationException unused) {
                    egVar.a();
                    f = 0.0f;
                }
                bg1Var.k(Float.valueOf(f));
                if (Math.abs(f3 - f) > 0.5f || r2 != ((Number) egVar.e.getValue()).floatValue()) {
                    egVar.a();
                }
                bz3Var.o += f;
                break;
        }
        return t45Var;
    }
}
