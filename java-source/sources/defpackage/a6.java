package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class a6 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ n6 p;

    public /* synthetic */ a6(n6 n6Var, byte b) {
        this.o = b;
        this.p = n6Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        n6 n6Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                zf1 zf1Var = (zf1) obj;
                Handler handler = n6Var.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    zf1Var.a();
                } else {
                    Handler handler2 = n6Var.getHandler();
                    if (handler2 != null) {
                        handler2.post(new x5(zf1Var, (byte) 0));
                    }
                }
                return t45Var;
            case 1:
                ((mc1) n6Var.getFocusOwner()).g(((ac1) obj).d(), false);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return n6Var.getSavedStateRegistry();
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return Boolean.valueOf(n6Var.getScrollCaptureInProgress());
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return n6Var.getInputModeManager();
            case 5:
                return n6Var.getTextInputService();
            case 6:
                return n6Var.getSoftwareKeyboardController();
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return n6Var.getTextToolbar();
            default:
                return n6Var.getPointerIconService();
        }
    }
}
