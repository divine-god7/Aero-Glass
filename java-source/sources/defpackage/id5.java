package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class id5 {
    public static final id5 o;
    public static final id5 p;
    public static final id5 q;
    public static final /* synthetic */ id5[] r;

    static {
        id5 id5Var = new id5("NONE", 0);
        o = id5Var;
        id5 id5Var2 = new id5("OPTIONAL", 1);
        p = id5Var2;
        id5 id5Var3 = new id5("REQUIRED", 2);
        q = id5Var3;
        r = new id5[]{id5Var, id5Var2, id5Var3};
    }

    public static id5 valueOf(String str) {
        return (id5) Enum.valueOf(id5.class, str);
    }

    public static id5[] values() {
        return (id5[]) r.clone();
    }
}
