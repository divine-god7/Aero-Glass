package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class na3 {
    public static final ma3 a;
    public static final ma3 b;

    static {
        rw3 rw3Var = rw3.c;
        ma3 ma3Var = null;
        try {
            ma3Var = (ma3) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ma3Var;
        b = new ma3();
    }
}
