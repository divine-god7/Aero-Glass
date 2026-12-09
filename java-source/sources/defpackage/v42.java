package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v42 {
    public static final v42 o;
    public static final v42 p;
    public static final v42 q;
    public static final /* synthetic */ v42[] r;

    static {
        v42 v42Var = new v42("LIGHT", 0);
        o = v42Var;
        v42 v42Var2 = new v42("DARK", 1);
        p = v42Var2;
        v42 v42Var3 = new v42("AUTO", 2);
        q = v42Var3;
        r = new v42[]{v42Var, v42Var2, v42Var3};
    }

    public static v42 valueOf(String str) {
        return (v42) Enum.valueOf(v42.class, str);
    }

    public static v42[] values() {
        return (v42[]) r.clone();
    }
}
