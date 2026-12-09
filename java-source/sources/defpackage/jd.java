package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class jd extends th0 {
    public static final gr4 A = new gr4(new l3(7));
    public static final hd B = new hd();
    public final Choreographer q;
    public final Handler r;
    public boolean w;
    public boolean x;
    public final md z;
    public final Object s = new Object();
    public final rp t = new rp();
    public ArrayList u = new ArrayList();
    public ArrayList v = new ArrayList();
    public final id y = new id(this);

    public jd(Choreographer choreographer, Handler handler) {
        this.q = choreographer;
        this.r = handler;
        this.z = new md(choreographer, this);
    }

    @Override // defpackage.th0
    public final void F(rh0 rh0Var, Runnable runnable) {
        synchronized (this.s) {
            this.t.addLast(runnable);
            if (!this.w) {
                this.w = true;
                this.r.post(this.y);
                if (!this.x) {
                    this.x = true;
                    this.q.postFrameCallback(this.y);
                }
            }
        }
    }

    public final void J() {
        Runnable runnable;
        boolean z;
        do {
            synchronized (this.s) {
                rp rpVar = this.t;
                runnable = (Runnable) (rpVar.isEmpty() ? null : rpVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (this.s) {
                    rp rpVar2 = this.t;
                    runnable = (Runnable) (rpVar2.isEmpty() ? null : rpVar2.removeFirst());
                }
            }
            synchronized (this.s) {
                if (this.t.isEmpty()) {
                    z = false;
                    this.w = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }
}
