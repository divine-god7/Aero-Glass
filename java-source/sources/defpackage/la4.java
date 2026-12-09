package defpackage;

import android.view.MotionEvent;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class la4 {
    public static final g24 a = t57.y;

    public static final boolean a(qs3 qs3Var) {
        MotionEvent a2;
        List list = qs3Var.a;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (((xs3) list.get(i)).i == 2) {
                i++;
            } else {
                MotionEvent a3 = qs3Var.a();
                if ((a3 == null || !a3.isFromSource(8194)) && ((a2 = qs3Var.a()) == null || !a2.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }
}
