package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xw extends q57 {
    public j53 b;

    public xw(j53 j53Var) {
        this.b = j53Var;
    }

    @Override // defpackage.q57
    public final boolean a(xw3 xw3Var) {
        ((k53) this.b).getClass();
        return xw3Var == kz5.a;
    }

    @Override // defpackage.q57
    public final Object b() {
        ((k53) this.b).getClass();
        if (ft2.a != kz5.a) {
            h72.b("Check failed.");
        }
        return ((k53) this.b).j.getValue();
    }

    public final void d(j53 j53Var) {
        this.b = j53Var;
    }
}
