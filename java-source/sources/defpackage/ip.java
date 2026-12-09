package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ip extends ik4 {
    public static volatile ip c;
    public static final hp d = new hp((byte) 0);
    public final sq0 b = new sq0();

    public static ip e() {
        if (c != null) {
            return c;
        }
        synchronized (ip.class) {
            try {
                if (c == null) {
                    c = new ip();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }
}
