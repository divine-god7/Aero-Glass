package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class uy5 {
    public static final ab0 a = new ab0(244708183, false, new db0(17));
    public static final ab0 b = new ab0(1005966224, false, new fb0(0));

    public static String a(int i, int i2, String str) {
        if (i < 0) {
            return tf6.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return tf6.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        kp.q(ru3.j(i2, "negative size: "));
        return null;
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        kp.k();
    }

    public static void c(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        kp.q(tf6.a(str, obj));
    }

    public static void d(int i, int i2) {
        String a2;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                a2 = tf6.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    kp.q(ru3.j(i2, "negative size: "));
                    return;
                }
                a2 = tf6.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(a2);
        }
    }

    public static void e(bt2 bt2Var, String str, Object obj) {
        if (bt2Var != null) {
            return;
        }
        kp.t(tf6.a(str, obj));
    }

    public static void f(int i, int i2) {
        if (i < 0 || i > i2) {
            kp.m(a(i, i2, "index"));
        }
    }

    public static void g(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? a(i, i3, "start index") : (i2 < 0 || i2 > i3) ? a(i2, i3, "end index") : tf6.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void h(String str, boolean z) {
        if (z) {
            return;
        }
        kp.w(str);
    }
}
