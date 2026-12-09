package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class a61 {
    public static final z51 a = new z51();
    public static final z51 b;

    static {
        rw3 rw3Var = rw3.c;
        z51 z51Var = null;
        try {
            z51Var = (z51) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = z51Var;
    }
}
