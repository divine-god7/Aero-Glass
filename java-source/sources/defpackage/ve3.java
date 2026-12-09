package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ve3 implements bg1 {
    public final /* synthetic */ float o;
    public final /* synthetic */ boolean p;

    public /* synthetic */ ve3(float f, boolean z) {
        this.o = f;
        this.p = z;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        t24 t24Var = (t24) obj;
        t24Var.getClass();
        float f = this.o;
        t24Var.c(f);
        float b = this.p ? 0.0f : (1.0f - f) * t24Var.H.b() * rf3.x0;
        t24Var.j((Build.VERSION.SDK_INT < 31 || b <= 0.01f) ? null : new qy(b, b, 3));
        return t45.a;
    }
}
