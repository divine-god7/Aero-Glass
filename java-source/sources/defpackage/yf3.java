package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yf3 {
    public static final yf3 p;
    public static final yf3 q;
    public static final yf3 r;
    public static final yf3 s;
    public static final yf3 t;
    public static final yf3 u;
    public static final yf3 v;
    public static final yf3 w;
    public static final yf3 x;
    public static final /* synthetic */ yf3[] y;
    public static final /* synthetic */ x41 z;
    public final te4 o;

    static {
        yf3 yf3Var = new yf3("DROP", 0, te4.p);
        p = yf3Var;
        yf3 yf3Var2 = new yf3("LANGUAGE", 1, te4.q);
        q = yf3Var2;
        yf3 yf3Var3 = new yf3("WALLPAPER", 2, te4.r);
        r = yf3Var3;
        yf3 yf3Var4 = new yf3("WAKE", 3, te4.s);
        s = yf3Var4;
        yf3 yf3Var5 = new yf3("GESTURE", 4, te4.t);
        t = yf3Var5;
        yf3 yf3Var6 = new yf3("SPOTLIGHT", 5, te4.u);
        u = yf3Var6;
        yf3 yf3Var7 = new yf3("HOME", 6, te4.v);
        v = yf3Var7;
        yf3 yf3Var8 = new yf3("IGNITION", 7, te4.w);
        w = yf3Var8;
        yf3 yf3Var9 = new yf3("WELCOME", 8, te4.x);
        x = yf3Var9;
        yf3[] yf3VarArr = {yf3Var, yf3Var2, yf3Var3, yf3Var4, yf3Var5, yf3Var6, yf3Var7, yf3Var8, yf3Var9};
        y = yf3VarArr;
        z = new x41(yf3VarArr);
    }

    public yf3(String str, int i, te4 te4Var) {
        this.o = te4Var;
    }

    public static yf3 valueOf(String str) {
        return (yf3) Enum.valueOf(yf3.class, str);
    }

    public static yf3[] values() {
        return (yf3[]) y.clone();
    }
}
