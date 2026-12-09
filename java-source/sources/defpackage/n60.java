package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n60 {
    public static final n60 o;
    public static final /* synthetic */ n60[] p;

    /* JADX INFO: Fake field, exist only in values array */
    n60 EF0;

    static {
        n60 n60Var = new n60("NONE", 0);
        n60 n60Var2 = new n60("ALL_JSON_OBJECTS", 1);
        n60 n60Var3 = new n60("POLYMORPHIC", 2);
        o = n60Var3;
        p = new n60[]{n60Var, n60Var2, n60Var3};
    }

    public static n60 valueOf(String str) {
        return (n60) Enum.valueOf(n60.class, str);
    }

    public static n60[] values() {
        return (n60[]) p.clone();
    }
}
