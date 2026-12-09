package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v05 {
    public static final v05 o;
    public static final v05 p;
    public static final /* synthetic */ v05[] q;

    static {
        v05 v05Var = new v05("On", 0);
        o = v05Var;
        v05 v05Var2 = new v05("Off", 1);
        p = v05Var2;
        q = new v05[]{v05Var, v05Var2, new v05("Indeterminate", 2)};
    }

    public static v05 valueOf(String str) {
        return (v05) Enum.valueOf(v05.class, str);
    }

    public static v05[] values() {
        return (v05[]) q.clone();
    }
}
