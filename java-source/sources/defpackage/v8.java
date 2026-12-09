package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v8 implements rt1 {
    public final n6 a;
    public final Object b = new Object();
    public boolean c;
    public final t8 d;

    public v8(n6 n6Var) {
        this.a = n6Var;
        t8 t8Var = new t8();
        this.d = t8Var;
        if (n6Var.isAttachedToWindow()) {
            Context context = n6Var.getContext();
            if (!this.c) {
                context.getApplicationContext().registerComponentCallbacks(t8Var);
                this.c = true;
            }
        }
        n6Var.addOnAttachStateChangeListener(new u8(this, (byte) 0));
    }

    @Override // defpackage.rt1
    public final void a(tt1 tt1Var) {
        synchronized (this.b) {
            if (!tt1Var.s) {
                tt1Var.s = true;
                tt1Var.b();
            }
        }
    }

    @Override // defpackage.rt1
    public final tt1 b() {
        tt1 tt1Var;
        synchronized (this.b) {
            this.a.getUniqueDrawingId();
            tt1Var = new tt1(new xt1());
        }
        return tt1Var;
    }
}
