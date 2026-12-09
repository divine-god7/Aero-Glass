package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fq5 implements rr5 {
    public static final Object q = new Object();
    public volatile rr5 o;
    public volatile Object p;

    public static rr5 a(rr5 rr5Var) {
        if (rr5Var instanceof fq5) {
            return rr5Var;
        }
        fq5 fq5Var = new fq5();
        fq5Var.p = q;
        fq5Var.o = rr5Var;
        return fq5Var;
    }

    @Override // defpackage.rr5
    public final Object zza() {
        Object obj;
        Object obj2 = this.p;
        Object obj3 = q;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.p;
                if (obj == obj3) {
                    obj = this.o.zza();
                    Object obj4 = this.p;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.p = obj;
                    this.o = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
