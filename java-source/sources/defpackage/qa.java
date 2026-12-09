package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qa implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ xt3 p;

    public /* synthetic */ qa(xt3 xt3Var, byte b) {
        this.o = b;
        this.p = xt3Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        xt3 xt3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                xt3Var.m22setPopupContentSizefhxjrPA((b92) obj);
                xt3Var.p();
                break;
            case 1:
                ok2 l = ((ok2) obj).l();
                l.getClass();
                xt3Var.o(l);
                break;
            default:
                zf1 zf1Var = (zf1) obj;
                Handler handler = xt3Var.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = xt3Var.getHandler();
                    if (handler2 != null) {
                        handler2.post(new u9(zf1Var, (byte) 5));
                        break;
                    }
                } else {
                    zf1Var.a();
                    break;
                }
                break;
        }
        return t45Var;
    }
}
