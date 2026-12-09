package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fy4 {
    public static final fy4 o;
    public static final fy4 p;
    public static final fy4 q;
    public static final fy4 r;
    public static final fy4 s;
    public static final fy4 t;
    public static final /* synthetic */ fy4[] u;

    static {
        fy4 fy4Var = new fy4("PREVIOUS_PAGE", 0);
        o = fy4Var;
        fy4 fy4Var2 = new fy4("NEXT_PAGE", 1);
        p = fy4Var2;
        fy4 fy4Var3 = new fy4("TO_DOCK", 2);
        q = fy4Var3;
        fy4 fy4Var4 = new fy4("OUT_OF_DOCK", 3);
        r = fy4Var4;
        fy4 fy4Var5 = new fy4("FOLDER_WITH_PREVIOUS", 4);
        s = fy4Var5;
        fy4 fy4Var6 = new fy4("REMOVE", 5);
        t = fy4Var6;
        u = new fy4[]{fy4Var, fy4Var2, fy4Var3, fy4Var4, fy4Var5, fy4Var6};
    }

    public static fy4 valueOf(String str) {
        return (fy4) Enum.valueOf(fy4.class, str);
    }

    public static fy4[] values() {
        return (fy4[]) u.clone();
    }
}
