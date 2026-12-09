package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class a23 {
    public static final z13 a;
    public static final z13 b;

    static {
        rw3 rw3Var = rw3.c;
        z13 z13Var = null;
        try {
            z13Var = (z13) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = z13Var;
        b = new z13();
    }
}
