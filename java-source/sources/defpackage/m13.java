package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class m13 implements e43 {
    public e43[] a;

    @Override // defpackage.e43
    public final vx3 a(Class cls) {
        for (e43 e43Var : this.a) {
            if (e43Var.b(cls)) {
                return e43Var.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // defpackage.e43
    public final boolean b(Class cls) {
        for (e43 e43Var : this.a) {
            if (e43Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
