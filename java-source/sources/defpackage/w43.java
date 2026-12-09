package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class w43 {
    public static final Object b = new Object();
    public static w43 c;
    public va0 a;

    public static w43 c() {
        w43 w43Var;
        synchronized (b) {
            o35.z("MlKitContext has not been initialized", c != null);
            w43Var = c;
            o35.t(w43Var);
        }
        return w43Var;
    }

    public final Object a(Class cls) {
        o35.z("MlKitContext has been deleted", c == this);
        o35.t(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
