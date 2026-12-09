package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w85 {
    public static final w85 o;
    public static final w85 p;
    public static final w85 q;
    public static final w85 r;
    public static final /* synthetic */ w85[] s;

    static {
        w85 w85Var = new w85("BUTTON", 0);
        o = w85Var;
        w85 w85Var2 = new w85("OUTSIDE", 1);
        p = w85Var2;
        w85 w85Var3 = new w85("BACK", 2);
        q = w85Var3;
        w85 w85Var4 = new w85("AWAY", 3);
        r = w85Var4;
        s = new w85[]{w85Var, w85Var2, w85Var3, w85Var4};
    }

    public static w85 valueOf(String str) {
        return (w85) Enum.valueOf(w85.class, str);
    }

    public static w85[] values() {
        return (w85[]) s.clone();
    }
}
