package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class n37 {
    public static final void a(int i, int i2) {
        if (i < 0 || i >= i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
        }
    }

    public static final void b(int i, int i2) {
        if (i < 0 || i > i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
        }
    }

    public static final void c(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder s = ru3.s("fromIndex: ", i, ", toIndex: ", i2, ", size: ");
            s.append(i3);
            throw new IndexOutOfBoundsException(s.toString());
        }
        if (i <= i2) {
            return;
        }
        kp.q(ru3.i(i, i2, "fromIndex: ", " > toIndex: "));
    }
}
