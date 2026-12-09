package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class z03 {
    public static final z03 o;
    public static final z03 p;
    public static final z03 q;
    public static final /* synthetic */ z03[] r;

    static {
        z03 z03Var = new z03("IsPlacedInLookahead", 0);
        o = z03Var;
        z03 z03Var2 = new z03("IsPlacedInApproach", 1);
        p = z03Var2;
        z03 z03Var3 = new z03("IsNotPlaced", 2);
        q = z03Var3;
        r = new z03[]{z03Var, z03Var2, z03Var3};
    }

    public static z03 valueOf(String str) {
        return (z03) Enum.valueOf(z03.class, str);
    }

    public static z03[] values() {
        return (z03[]) r.clone();
    }
}
