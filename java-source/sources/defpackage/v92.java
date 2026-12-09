package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v92 {
    public static final v92 o;
    public static final v92 p;
    public static final /* synthetic */ v92[] q;

    static {
        v92 v92Var = new v92("Width", 0);
        o = v92Var;
        v92 v92Var2 = new v92("Height", 1);
        p = v92Var2;
        q = new v92[]{v92Var, v92Var2};
    }

    public static v92 valueOf(String str) {
        return (v92) Enum.valueOf(v92.class, str);
    }

    public static v92[] values() {
        return (v92[]) q.clone();
    }
}
