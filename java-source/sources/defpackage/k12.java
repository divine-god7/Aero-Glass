package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k12 {
    public static final k12 o;
    public static final k12 p;
    public static final k12 q;
    public static final /* synthetic */ k12[] r;

    static {
        k12 k12Var = new k12("BANNERS", 0);
        o = k12Var;
        k12 k12Var2 = new k12("WORKSPACE", 1);
        p = k12Var2;
        k12 k12Var3 = new k12("TIPS", 2);
        q = k12Var3;
        r = new k12[]{k12Var, k12Var2, k12Var3};
    }

    public static k12 valueOf(String str) {
        return (k12) Enum.valueOf(k12.class, str);
    }

    public static k12[] values() {
        return (k12[]) r.clone();
    }
}
