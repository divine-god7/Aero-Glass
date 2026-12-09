package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class hv4 {
    public static final hv4 o;
    public static final hv4 p;
    public static final hv4 q;
    public static final hv4 r;
    public static final /* synthetic */ hv4[] s;

    static {
        hv4 hv4Var = new hv4("StartInput", 0);
        o = hv4Var;
        hv4 hv4Var2 = new hv4("StopInput", 1);
        p = hv4Var2;
        hv4 hv4Var3 = new hv4("ShowKeyboard", 2);
        q = hv4Var3;
        hv4 hv4Var4 = new hv4("HideKeyboard", 3);
        r = hv4Var4;
        s = new hv4[]{hv4Var, hv4Var2, hv4Var3, hv4Var4};
    }

    public static hv4 valueOf(String str) {
        return (hv4) Enum.valueOf(hv4.class, str);
    }

    public static hv4[] values() {
        return (hv4[]) s.clone();
    }
}
