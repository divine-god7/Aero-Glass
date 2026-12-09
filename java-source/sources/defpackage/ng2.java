package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ng2 extends rq4 implements qg1 {
    public boolean s;
    public /* synthetic */ ia1 t;
    public /* synthetic */ Throwable u;

    public ng2() {
        super(3, null);
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        ng2 ng2Var = new ng2(3, (ne0) obj3);
        ng2Var.t = (ia1) obj;
        ng2Var.u = (Throwable) obj2;
        return ng2Var.t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        ia1 ia1Var = this.t;
        Throwable th = this.u;
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            if (!(th instanceof IOException)) {
                throw th;
            }
            m83 m83Var = new m83(true);
            this.t = null;
            this.u = null;
            this.s = true;
            Object m = ia1Var.m(m83Var, this);
            bi0 bi0Var = bi0.o;
            if (m == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
        }
        return t45.a;
    }
}
