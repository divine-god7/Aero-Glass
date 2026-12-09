package defpackage;

import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class mg6 {
    public static final c84 a = new c84(19);

    public static final int a(b95 b95Var) {
        b95Var.getClass();
        int ordinal = b95Var.ordinal();
        if (ordinal == 0) {
            return 3;
        }
        if (ordinal == 1) {
            return 2;
        }
        if (ordinal == 2) {
            return 5;
        }
        if (ordinal == 3) {
            return 4;
        }
        g24.c();
        return 0;
    }

    public static final boolean b(int i, int i2, int i3, int i4) {
        return i2 > 0 && i4 > 0 && i > 0 && i3 > 0 && Math.abs((((float) i) / ((float) i2)) - (((float) i3) / ((float) i4))) >= (1.0f / ((float) Math.min(i2, i4))) - 1.0E-4f;
    }

    public static final List c(boolean z, boolean z2, boolean z3, Set set) {
        set.getClass();
        b95 b95Var = b95.o;
        if (z) {
            return w70.Q(b95Var);
        }
        ws2 x = w70.x();
        x.add(b95Var);
        b95 b95Var2 = b95.p;
        boolean z4 = z2 && set.contains(b95Var2);
        if (z4) {
            x.add(b95Var2);
        }
        if (z4 && z3) {
            b95 b95Var3 = b95.q;
            if (set.contains(b95Var3)) {
                x.add(b95Var3);
            }
        }
        b95 b95Var4 = b95.r;
        if (set.contains(b95Var4)) {
            x.add(b95Var4);
        }
        return w70.q(x);
    }
}
