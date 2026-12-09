package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rs3 {
    public static final rs3 o;
    public static final rs3 p;
    public static final rs3 q;
    public static final /* synthetic */ rs3[] r;

    static {
        rs3 rs3Var = new rs3("Initial", 0);
        o = rs3Var;
        rs3 rs3Var2 = new rs3("Main", 1);
        p = rs3Var2;
        rs3 rs3Var3 = new rs3("Final", 2);
        q = rs3Var3;
        r = new rs3[]{rs3Var, rs3Var2, rs3Var3};
    }

    public static rs3 valueOf(String str) {
        return (rs3) Enum.valueOf(rs3.class, str);
    }

    public static rs3[] values() {
        return (rs3[]) r.clone();
    }
}
