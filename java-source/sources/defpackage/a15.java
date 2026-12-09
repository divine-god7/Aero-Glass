package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class a15 {
    public static final long a = zk6.c(0, 0, 0, 0);
    public static final /* synthetic */ int b = 0;

    public static final int a(long j, pk2 pk2Var) {
        if ((Long.MIN_VALUE & j) != 0 && pk2Var != pk2.o) {
            j >>= 30;
        }
        return ((int) j) & 32767;
    }

    public static final int b(long j, pk2 pk2Var) {
        if ((Long.MIN_VALUE & j) == 0 || pk2Var == pk2.o) {
            j >>= 30;
        }
        return ((int) j) & 32767;
    }

    public static final int c(long j) {
        return ((int) (j >> 45)) & 32767;
    }

    public static final int d(long j) {
        return ((int) (j >> 15)) & 32767;
    }
}
