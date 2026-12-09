package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lv1 implements f85 {
    public static final g70 d = new g70((byte) 17);
    public final am2 a;
    public final f85 b;
    public final t3 c;

    public lv1(am2 am2Var, f85 f85Var, n13 n13Var) {
        this.a = am2Var;
        this.b = f85Var;
        this.c = new t3(n13Var, (byte) 1);
    }

    @Override // defpackage.f85
    public final c85 a(Class cls) {
        if (this.a.containsKey(cls)) {
            throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
        }
        return this.b.a(cls);
    }

    @Override // defpackage.f85
    public final c85 b(Class cls, p73 p73Var) {
        return this.a.containsKey(cls) ? this.c.b(cls, p73Var) : this.b.b(cls, p73Var);
    }
}
