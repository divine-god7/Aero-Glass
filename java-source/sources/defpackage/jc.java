package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class jc implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ rc p;

    public /* synthetic */ jc(rc rcVar, byte b) {
        this.o = b;
        this.p = rcVar;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        byte b2 = 1;
        t45 t45Var = t45.a;
        rc rcVar = this.p;
        switch (b) {
            case u42.s /* 0 */:
                zf1 zf1Var = (zf1) obj;
                View view = rcVar.a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    zf1Var.a();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new u9(zf1Var, (byte) 1));
                    }
                }
                return t45Var;
            case 1:
                ActionMode actionMode = rcVar.h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ActionMode actionMode2 = rcVar.h;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                return t45Var;
            default:
                rcVar.e.e();
                return new va(rcVar, b2);
        }
    }
}
