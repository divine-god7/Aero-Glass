package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t84 implements a84 {
    public final /* synthetic */ x84 a;
    public final /* synthetic */ v84 b;

    public t84(x84 x84Var, v84 v84Var) {
        this.a = x84Var;
        this.b = v84Var;
    }

    @Override // defpackage.a84
    public final float a(float f) {
        float abs = Math.abs(f);
        x84 x84Var = this.a;
        if (abs != 0.0f && !((Boolean) x84Var.h.a()).booleanValue()) {
            throw new y91("The fling animation was cancelled", (byte) 0);
        }
        return x84Var.e(x84Var.h(this.b.a(2, x84Var.f(x84Var.i(f)))));
    }
}
