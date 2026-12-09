package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cy0 {
    public static final cy0 o;
    public static final cy0 p;
    public static final cy0 q;
    public static final cy0 r;
    public static final /* synthetic */ cy0[] s;

    static {
        cy0 cy0Var = new cy0("Up", 0);
        o = cy0Var;
        cy0 cy0Var2 = new cy0("Drag", 1);
        p = cy0Var2;
        cy0 cy0Var3 = new cy0("Timeout", 2);
        q = cy0Var3;
        cy0 cy0Var4 = new cy0("Cancel", 3);
        r = cy0Var4;
        s = new cy0[]{cy0Var, cy0Var2, cy0Var3, cy0Var4};
    }

    public static cy0 valueOf(String str) {
        return (cy0) Enum.valueOf(cy0.class, str);
    }

    public static cy0[] values() {
        return (cy0[]) s.clone();
    }
}
