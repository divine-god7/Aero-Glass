package defpackage;

import android.view.View;
import android.view.Window;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class da0 implements zq2 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ da0(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.zq2
    public final void l(br2 br2Var, qq2 qq2Var) {
        Window window;
        View peekDecorView;
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                la0 la0Var = (la0) obj;
                if (qq2Var == qq2.ON_STOP && (window = la0Var.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                    peekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                la0 la0Var2 = (la0) obj;
                if (qq2Var == qq2.ON_DESTROY) {
                    la0Var2.p.b = null;
                    if (!la0Var2.isChangingConfigurations()) {
                        LinkedHashMap linkedHashMap = la0Var2.g().b;
                        Map c0 = v23.c0(linkedHashMap);
                        linkedHashMap.clear();
                        Iterator it = c0.values().iterator();
                        while (it.hasNext()) {
                            ((c85) it.next()).U();
                        }
                    }
                    ha0 ha0Var = la0Var2.t;
                    la0 la0Var3 = ha0Var.r;
                    la0Var3.getWindow().getDecorView().removeCallbacks(ha0Var);
                    la0Var3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(ha0Var);
                    break;
                }
                break;
            default:
                h64 h64Var = (h64) obj;
                if (qq2Var != qq2.ON_START) {
                    if (qq2Var == qq2.ON_STOP) {
                        h64Var.h = false;
                        break;
                    }
                } else {
                    h64Var.h = true;
                    break;
                }
                break;
        }
    }
}
