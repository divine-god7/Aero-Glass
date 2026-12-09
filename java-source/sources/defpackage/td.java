package defpackage;

import android.view.MotionEvent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class td implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y75 p;

    public /* synthetic */ td(y75 y75Var, byte b) {
        this.o = b;
        this.p = y75Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        boolean dispatchTouchEvent;
        byte b = this.o;
        t45 t45Var = t45.a;
        y75 y75Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                y75Var.E = (bg1) obj;
                return t45Var;
            case 1:
                wj3 wj3Var = (wj3) obj;
                n6 n6Var = wj3Var instanceof n6 ? (n6) wj3Var : null;
                if (n6Var != null) {
                    n6Var.getAndroidViewsHandler$ui().removeViewInLayout(y75Var);
                    o35.k(n6Var.getAndroidViewsHandler$ui().getLayoutNodeToHolder()).remove(n6Var.getAndroidViewsHandler$ui().getHolderToLayoutNode().remove(y75Var));
                    y75Var.setImportantForAccessibility(0);
                }
                y75Var.removeAllViewsInLayout();
                return t45Var;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                switch (motionEvent.getActionMasked()) {
                    case u42.s /* 0 */:
                    case 1:
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    case su3.LONG_FIELD_NUMBER /* 4 */:
                    case 5:
                    case 6:
                        dispatchTouchEvent = y75Var.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        dispatchTouchEvent = y75Var.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(dispatchTouchEvent);
        }
    }
}
