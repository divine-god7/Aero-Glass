package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kf2 {
    public static final kf2 o;
    public static final kf2 p;
    public static final kf2 q;
    public static final kf2 r;
    public static final /* synthetic */ kf2[] s;
    public static final /* synthetic */ x41 t;

    static {
        kf2 kf2Var = new kf2("FEATURES", 0);
        o = kf2Var;
        kf2 kf2Var2 = new kf2("WALLPAPER_STUDIO", 1);
        p = kf2Var2;
        kf2 kf2Var3 = new kf2("CUSTOMIZE", 2);
        q = kf2Var3;
        kf2 kf2Var4 = new kf2("TIPS", 3);
        r = kf2Var4;
        kf2[] kf2VarArr = {kf2Var, kf2Var2, kf2Var3, kf2Var4};
        s = kf2VarArr;
        t = new x41(kf2VarArr);
    }

    public static x41 a() {
        return t;
    }

    public static kf2 valueOf(String str) {
        return (kf2) Enum.valueOf(kf2.class, str);
    }

    public static kf2[] values() {
        return (kf2[]) s.clone();
    }
}
