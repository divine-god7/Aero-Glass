package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zx0 implements dx3 {
    public static final Object c = new Object();
    public volatile dx3 a;
    public volatile Object b;

    public static dx3 a(dx3 dx3Var) {
        if (dx3Var instanceof zx0) {
            return dx3Var;
        }
        zx0 zx0Var = new zx0();
        zx0Var.b = c;
        zx0Var.a = dx3Var;
        return zx0Var;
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
