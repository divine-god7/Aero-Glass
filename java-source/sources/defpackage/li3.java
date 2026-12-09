package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class li3 {
    public static final li3 o;
    public static final li3 p;
    public static final /* synthetic */ li3[] q;

    static {
        li3 li3Var = new li3("Vertical", 0);
        o = li3Var;
        li3 li3Var2 = new li3("Horizontal", 1);
        p = li3Var2;
        q = new li3[]{li3Var, li3Var2};
    }

    public static li3 valueOf(String str) {
        return (li3) Enum.valueOf(li3.class, str);
    }

    public static li3[] values() {
        return (li3[]) q.clone();
    }
}
