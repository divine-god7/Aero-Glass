package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cm4 {
    public static final cm4 o;
    public static final /* synthetic */ cm4[] p;
    public static final /* synthetic */ x41 q;

    static {
        cm4 cm4Var = new cm4("SUM", 0);
        o = cm4Var;
        cm4[] cm4VarArr = {cm4Var, new cm4("CURRENCY", 1), new cm4("SHORTCUT", 2), new cm4("CONTACT", 3)};
        p = cm4VarArr;
        q = new x41(cm4VarArr);
    }

    public static cm4 valueOf(String str) {
        return (cm4) Enum.valueOf(cm4.class, str);
    }

    public static cm4[] values() {
        return (cm4[]) p.clone();
    }
}
