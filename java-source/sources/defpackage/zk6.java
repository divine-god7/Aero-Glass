package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class zk6 {
    public static z1 a() {
        z1 z1Var = z1.c;
        if (z1Var != null) {
            return z1Var;
        }
        z1 z1Var2 = new z1();
        z1.c = z1Var2;
        return z1Var2;
    }

    public static long b() {
        return a15.a;
    }

    public static long c(int i, int i2, int i3, int i4) {
        return ((i2 & 32767) << 15) | (i & 32767) | ((i3 & 32767) << 30) | ((i4 & 32767) << 45) | Long.MIN_VALUE;
    }
}
