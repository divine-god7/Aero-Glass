package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ju2 {
    public static final ju2 o;
    public static final ju2 p;
    public static final ju2 q;
    public static final /* synthetic */ ju2[] r;

    static {
        ju2 ju2Var = new ju2("FLASHLIGHT", 0);
        o = ju2Var;
        ju2 ju2Var2 = new ju2("CAMERA", 1);
        p = ju2Var2;
        ju2 ju2Var3 = new ju2("NONE", 2);
        q = ju2Var3;
        r = new ju2[]{ju2Var, ju2Var2, ju2Var3};
    }

    public static ju2 valueOf(String str) {
        return (ju2) Enum.valueOf(ju2.class, str);
    }

    public static ju2[] values() {
        return (ju2[]) r.clone();
    }
}
