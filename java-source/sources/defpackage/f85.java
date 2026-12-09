package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public interface f85 {
    default c85 a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default c85 b(Class cls, p73 p73Var) {
        return a(cls);
    }

    default c85 c(o60 o60Var, p73 p73Var) {
        return b(o35.L(o60Var), p73Var);
    }
}
