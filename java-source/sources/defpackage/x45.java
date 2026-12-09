package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x45 {
    public static w45 a(Object obj) {
        uh1 uh1Var = (uh1) obj;
        w45 w45Var = uh1Var.unknownFields;
        if (w45Var != w45.f) {
            return w45Var;
        }
        w45 w45Var2 = new w45(0, new int[8], new Object[8], true);
        uh1Var.unknownFields = w45Var2;
        return w45Var2;
    }

    public static boolean b(int i, r70 r70Var, Object obj) {
        int i2 = r70Var.a;
        q70 q70Var = (q70) r70Var.d;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            r70Var.y(0);
            ((w45) obj).c(i3 << 3, Long.valueOf(q70Var.s()));
            return true;
        }
        if (i4 == 1) {
            r70Var.y(1);
            ((w45) obj).c((i3 << 3) | 1, Long.valueOf(q70Var.p()));
            return true;
        }
        if (i4 == 2) {
            ((w45) obj).c((i3 << 3) | 2, r70Var.g());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw fa2.b();
            }
            r70Var.y(5);
            ((w45) obj).c(5 | (i3 << 3), Integer.valueOf(q70Var.o()));
            return true;
        }
        w45 w45Var = new w45(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new fa2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (r70Var.a() != Integer.MAX_VALUE && b(i7, r70Var, w45Var)) {
        }
        if (i6 != r70Var.a) {
            throw new fa2("Protocol message end-group tag did not match expected tag.");
        }
        if (w45Var.e) {
            w45Var.e = false;
        }
        ((w45) obj).c(i5 | 3, w45Var);
        return true;
    }
}
