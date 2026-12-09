package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jb {
    public final Context a;
    public final ry3 b;
    public final c23 c;
    public final y4 d;
    public final ai0 e;
    public final th0 f;
    public final kn4 g;
    public final ay3 h;
    public hb i;

    public jb(Context context, ry3 ry3Var, c23 c23Var, y4 y4Var, ai0 ai0Var, th0 th0Var) {
        y4Var.getClass();
        ai0Var.getClass();
        this.a = context;
        this.b = ry3Var;
        this.c = c23Var;
        this.d = y4Var;
        this.e = ai0Var;
        this.f = th0Var;
        kn4 f = o35.f(Boolean.FALSE);
        this.g = f;
        this.h = or4.e(f);
    }

    public final void a(sy3 sy3Var) {
        jb jbVar;
        Throwable th;
        synchronized (this) {
            try {
                hb hbVar = this.i;
                if (hbVar != null) {
                    ne0 ne0Var = null;
                    hb hbVar2 = !hbVar.g ? hbVar : null;
                    if (hbVar2 != null) {
                        hbVar2.g = true;
                        zm4 zm4Var = hbVar2.d;
                        if (zm4Var != null) {
                            try {
                                zm4Var.e(null);
                            } catch (Throwable th2) {
                                th = th2;
                                jbVar = this;
                                throw th;
                            }
                        }
                        kp0.M(this.e, this.f, new ib(this, hbVar2, sy3Var, ne0Var, (byte) 0), 2);
                    }
                }
            } catch (Throwable th3) {
                jbVar = this;
                th = th3;
            }
        }
    }
}
