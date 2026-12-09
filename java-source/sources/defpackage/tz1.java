package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class tz1 implements bg1 {
    public final /* synthetic */ zf1 o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ float q;
    public final /* synthetic */ byte r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tz1(zf1 zf1Var, boolean z, float f, int i) {
        this.o = zf1Var;
        this.p = z;
        this.q = f;
        this.r = i;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        t24 t24Var = (t24) obj;
        t24Var.getClass();
        float floatValue = ((Number) this.o.a()).floatValue();
        t45 t45Var = t45.a;
        if (floatValue > 0.0f) {
            float f = this.p ? 1.0f - (0.16000003f * floatValue) : (this.q * floatValue) + 1.0f;
            t24Var.p(f);
            t24Var.q(f);
            float b = t24Var.H.b() * 24.0f * (((float) Math.ceil(b33.x((floatValue - 0.12f) / 0.88f, 0.0f, 1.0f) * 6.0f)) / 6.0f);
            if (Build.VERSION.SDK_INT >= 31 && b > 0.0f) {
                t24Var.j(new qy(b, b, this.r));
            }
        }
        return t45Var;
    }
}
