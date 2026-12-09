package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ww4 {
    public static final ww4 o;
    public static final ww4 p;
    public static final ww4 q;
    public static final /* synthetic */ ww4[] r;

    static {
        ww4 ww4Var = new ww4("SYSTEM", 0);
        o = ww4Var;
        ww4 ww4Var2 = new ww4("LIGHT", 1);
        p = ww4Var2;
        ww4 ww4Var3 = new ww4("DARK", 2);
        q = ww4Var3;
        r = new ww4[]{ww4Var, ww4Var2, ww4Var3};
    }

    public static ww4 valueOf(String str) {
        return (ww4) Enum.valueOf(ww4.class, str);
    }

    public static ww4[] values() {
        return (ww4[]) r.clone();
    }
}
