package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ui1 {
    public static final List a = w70.R(new ey0(6.0f), new ey0(12.0f), new ey0(24.0f));

    public static int a(float f) {
        List list = a;
        v82 v82Var = (v82) w70.F(list).iterator();
        if (!v82Var.q) {
            kp.u();
            return 0;
        }
        int nextInt = v82Var.nextInt();
        if (!v82Var.q) {
            return nextInt;
        }
        float abs = Math.abs(((ey0) list.get(nextInt)).o - f);
        do {
            int nextInt2 = v82Var.nextInt();
            float abs2 = Math.abs(((ey0) list.get(nextInt2)).o - f);
            if (Float.compare(abs, abs2) > 0) {
                nextInt = nextInt2;
                abs = abs2;
            }
        } while (v82Var.q);
        return nextInt;
    }
}
