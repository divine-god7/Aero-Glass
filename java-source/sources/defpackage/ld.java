package defpackage;

import android.view.Choreographer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ld implements Choreographer.FrameCallback {
    public final /* synthetic */ x30 o;
    public final /* synthetic */ bg1 p;

    public ld(x30 x30Var, md mdVar, bg1 bg1Var) {
        this.o = x30Var;
        this.p = bg1Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object k24Var;
        try {
            k24Var = this.p.k(Long.valueOf(j));
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        this.o.h(k24Var);
    }
}
