package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lu1 {
    public static final lu1 o;
    public static final lu1 p;
    public static final lu1 q;
    public static final /* synthetic */ lu1[] r;

    static {
        lu1 lu1Var = new lu1("Cursor", 0);
        o = lu1Var;
        lu1 lu1Var2 = new lu1("SelectionStart", 1);
        p = lu1Var2;
        lu1 lu1Var3 = new lu1("SelectionEnd", 2);
        q = lu1Var3;
        r = new lu1[]{lu1Var, lu1Var2, lu1Var3};
    }

    public static lu1 valueOf(String str) {
        return (lu1) Enum.valueOf(lu1.class, str);
    }

    public static lu1[] values() {
        return (lu1[]) r.clone();
    }
}
