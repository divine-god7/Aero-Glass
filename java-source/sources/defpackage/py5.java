package defpackage;

import android.view.MotionEvent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class py5 {
    public static final ab0 a = new ab0(-770274334, false, new ce(23));
    public static final ab0 b = new ab0(-2092097707, false, new ce(24));
    public static final ab0 c = new ab0(905764670, false, new ce(25));
    public static final ab0 d = new ab0(-283751173, false, new ce(26));

    public static final void a(qs3 qs3Var, long j, bg1 bg1Var, boolean z) {
        MotionEvent a2 = qs3Var.a();
        if (a2 == null) {
            kp.q("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = a2.getAction();
        if (z) {
            a2.setAction(3);
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        a2.offsetLocation(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
        bg1Var.k(a2);
        a2.offsetLocation(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        a2.setAction(action);
    }
}
