package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class a76 implements Runnable {
    public final long o;
    public final long p;
    public final boolean q;
    public final /* synthetic */ a86 r;

    public a76(a86 a86Var, boolean z) {
        Objects.requireNonNull(a86Var);
        this.r = a86Var;
        this.o = System.currentTimeMillis();
        this.p = SystemClock.elapsedRealtime();
        this.q = z;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        a86 a86Var = this.r;
        if (a86Var.e) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            a86Var.b(e, false, this.q);
            b();
        }
    }

    public void b() {
    }
}
