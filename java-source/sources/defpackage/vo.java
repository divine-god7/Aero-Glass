package defpackage;

import com.siddastic.launcher.LauncherApplication;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vo implements qh1 {
    public volatile on0 o;
    public final Object p = new Object();
    public final m04 q;

    public vo(m04 m04Var) {
        this.q = m04Var;
    }

    @Override // defpackage.qh1
    public final Object d() {
        if (this.o == null) {
            synchronized (this.p) {
                try {
                    if (this.o == null) {
                        this.o = new on0(new u7((LauncherApplication) this.q.p, false));
                    }
                } finally {
                }
            }
        }
        return this.o;
    }
}
