package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class nb4 {
    public static final m04 b;
    public static final m04 c;
    public static final m04 d;
    public static final m04 e;
    public static final int a = w55.i(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");
    public static final int f = w55.i(16, 12, "kotlinx.coroutines.semaphore.segmentSize");

    static {
        byte b2 = 23;
        b = new m04("PERMIT", b2);
        c = new m04("TAKEN", b2);
        d = new m04("BROKEN", b2);
        e = new m04("CANCELLED", b2);
    }
}
