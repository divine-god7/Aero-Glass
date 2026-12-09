package defpackage;

import android.content.Context;
import android.os.UserManager;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xp0 implements bv1, cv1 {
    public final zl2 a;
    public final Context b;
    public final zw3 c;
    public final Set d;
    public final Executor e;

    public xp0(Context context, String str, Set set, zw3 zw3Var, Executor executor) {
        this.a = new zl2(new vp0(context, str));
        this.d = set;
        this.e = executor;
        this.c = zw3Var;
        this.b = context;
    }

    public final t67 a() {
        if (!((UserManager) this.b.getSystemService(UserManager.class)).isUserUnlocked()) {
            return dh6.h("");
        }
        return dh6.f(this.e, new wp0(this, (byte) 0));
    }

    public final void b() {
        if (this.d.size() <= 0) {
            dh6.h(null);
        } else if (!((UserManager) this.b.getSystemService(UserManager.class)).isUserUnlocked()) {
            dh6.h(null);
        } else {
            dh6.f(this.e, new wp0(this, (byte) 1));
        }
    }
}
