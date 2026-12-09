package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class j30 implements tc2, Serializable {
    public transient tc2 o;
    public final Object p;
    public final Class q;
    public final String r;
    public final String s;
    public final boolean t;

    public j30(Object obj, Class cls, String str, String str2, boolean z) {
        this.p = obj;
        this.q = cls;
        this.r = str;
        this.s = str2;
        this.t = z;
    }

    public tc2 d() {
        fz3.a.getClass();
        return this;
    }

    public final m60 g() {
        boolean z = this.t;
        Class cls = this.q;
        if (!z) {
            return fz3.a(cls);
        }
        fz3.a.getClass();
        return new ak3(cls);
    }
}
