package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class id implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ jd o;

    public id(jd jdVar) {
        this.o = jdVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.o.r.removeCallbacks(this);
        this.o.J();
        jd jdVar = this.o;
        synchronized (jdVar.s) {
            if (jdVar.x) {
                jdVar.x = false;
                ArrayList arrayList = jdVar.u;
                jdVar.u = jdVar.v;
                jdVar.v = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o.J();
        jd jdVar = this.o;
        synchronized (jdVar.s) {
            if (jdVar.u.isEmpty()) {
                jdVar.q.removeFrameCallback(this);
                jdVar.x = false;
            }
        }
    }
}
