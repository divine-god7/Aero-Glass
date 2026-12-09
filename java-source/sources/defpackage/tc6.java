package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tc6 {
    public final String a;
    public final q06 b;
    public final Object c;
    public volatile Object d = null;

    public /* synthetic */ tc6(String str, Object obj, q06 q06Var) {
        this.a = str;
        this.c = obj;
        this.b = q06Var;
    }

    public final Object a(Object obj) {
        if (obj != null) {
            return obj;
        }
        if (nr6.a != null) {
            if (!av6.u()) {
                try {
                    for (tc6 tc6Var : xc6.a) {
                        if (av6.u()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object obj2 = null;
                        try {
                            q06 q06Var = tc6Var.b;
                            if (q06Var != null) {
                                obj2 = q06Var.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        tc6Var.d = obj2;
                    }
                } catch (SecurityException unused2) {
                }
                q06 q06Var2 = this.b;
                if (q06Var2 == null) {
                    return this.c;
                }
                try {
                    return q06Var2.zza();
                } catch (IllegalStateException | SecurityException unused3) {
                    return this.c;
                }
            }
            Object obj3 = this.d;
            if (obj3 != null) {
                return obj3;
            }
        }
        return this.c;
    }
}
