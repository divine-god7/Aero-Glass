package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class zs2 {
    public static final ys2 a;
    public static final ys2 b;

    static {
        rw3 rw3Var = rw3.c;
        ys2 ys2Var = null;
        try {
            ys2Var = (ys2) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ys2Var;
        b = new ys2();
    }
}
