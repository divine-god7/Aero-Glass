package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yw3 {
    public final ww3 a;
    public final boolean b;
    public final lj4 c;
    public final bg1 d;
    public final boolean e;
    public final Object f;
    public boolean g = true;

    public yw3(ww3 ww3Var, Object obj, boolean z, lj4 lj4Var, bg1 bg1Var, boolean z2) {
        this.a = ww3Var;
        this.b = z;
        this.c = lj4Var;
        this.d = bg1Var;
        this.e = z2;
        this.f = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        Object obj = this.f;
        if (obj != null) {
            return obj;
        }
        cc0.b("Unexpected form of a provided value");
        kp.o();
        return null;
    }
}
