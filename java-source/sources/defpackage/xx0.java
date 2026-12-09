package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xx0 implements ax3 {
    public static final Object c = new Object();
    public volatile ax3 a;
    public volatile Object b;

    public static ax3 a(ax3 ax3Var) {
        if (ax3Var instanceof xx0) {
            return ax3Var;
        }
        xx0 xx0Var = new xx0();
        xx0Var.b = c;
        xx0Var.a = ax3Var;
        return xx0Var;
    }

    @Override // defpackage.cx3
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == obj3) {
                obj = this.a.get();
                Object obj4 = this.b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }
}
