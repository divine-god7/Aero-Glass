package defpackage;

import defpackage.e0;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t53 extends e0.f implements Runnable {
    public final Runnable s;

    public t53(Runnable runnable) {
        runnable.getClass();
        this.s = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.s.run();
        } catch (Throwable th) {
            v(th);
            throw th;
        }
    }

    @Override // defpackage.e0
    public final String t() {
        return "task=[" + this.s + "]";
    }
}
