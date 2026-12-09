package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class yp {
    public static final int a;

    static {
        Object k24Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            k24Var = property != null ? so4.r(property) : null;
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        Integer num = (Integer) (k24Var instanceof k24 ? null : k24Var);
        a = num != null ? num.intValue() : 2097152;
    }
}
