package defpackage;

import android.os.SystemClock;
import android.window.OnBackInvokedDispatcher;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class r4 implements zq2 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ r4(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    @Override // defpackage.zq2
    public final void l(br2 br2Var, qq2 qq2Var) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        byte b = this.o;
        Object obj = this.q;
        Object obj2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                dz3 dz3Var = (dz3) obj2;
                qm3 qm3Var = (qm3) obj;
                if (qq2Var == qq2.ON_RESUME && dz3Var.o > 0) {
                    if (SystemClock.uptimeMillis() - dz3Var.o < 3000) {
                        qm3Var.i(qm3Var.h() + 1);
                    }
                    dz3Var.o = 0L;
                    break;
                }
                break;
            case 1:
                fd3 fd3Var = (fd3) obj2;
                la0 la0Var = (la0) obj;
                if (qq2Var == qq2.ON_CREATE) {
                    onBackInvokedDispatcher = la0Var.getOnBackInvokedDispatcher();
                    onBackInvokedDispatcher.getClass();
                    fd3Var.a().c.c(new zc3(onBackInvokedDispatcher, 0), 1);
                    fd3Var.a().c.c(new zc3(onBackInvokedDispatcher, 1000000), 0);
                    break;
                }
                break;
            default:
                hy4 hy4Var = (hy4) obj2;
                mo1 mo1Var = (mo1) obj;
                int i = il1.a[qq2Var.ordinal()];
                if (i == 1) {
                    hy4Var.a(mo1Var);
                    break;
                } else if (i == 2) {
                    hy4Var.b();
                    break;
                }
                break;
        }
    }
}
