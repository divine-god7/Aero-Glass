package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class uq1 {
    public static final uq1 A;
    public static final uq1 B;
    public static final uq1 C;
    public static final uq1 D;
    public static final uq1 E;
    public static final uq1 F;
    public static final uq1 G;
    public static final uq1 H;
    public static final uq1 I;
    public static final uq1 J;
    public static final /* synthetic */ uq1[] K;
    public static final /* synthetic */ x41 L;
    public static final uq1 s;
    public static final uq1 t;
    public static final uq1 u;
    public static final uq1 v;
    public static final uq1 w;
    public static final uq1 x;
    public static final uq1 y;
    public static final uq1 z;
    public final jk4 o;
    public final jk4 p;
    public final jk4 q;
    public final boolean r;

    static {
        uq1 uq1Var = new uq1("CLOCK", 0, new jk4(4, 2), new jk4(2, 2), new jk4(4, 2), true);
        s = uq1Var;
        uq1 uq1Var2 = new uq1("CALENDAR", 1, new jk4(2, 2), new jk4(2, 2), new jk4(4, 2), false);
        t = uq1Var2;
        uq1 uq1Var3 = new uq1("BATTERY", 2, new jk4(2, 2), new jk4(2, 2), new jk4(4, 2), false);
        u = uq1Var3;
        uq1 uq1Var4 = new uq1("ANALOG_CLOCK", 3, new jk4(2, 2), new jk4(2, 2), new jk4(2, 2), true);
        v = uq1Var4;
        uq1 uq1Var5 = new uq1("WORLD_CLOCK", 4, new jk4(4, 2), new jk4(4, 2), new jk4(4, 2), false);
        w = uq1Var5;
        uq1 uq1Var6 = new uq1("ALARM", 5, new jk4(2, 2), new jk4(2, 2), new jk4(2, 2), false);
        x = uq1Var6;
        uq1 uq1Var7 = new uq1("MONTH", 6, new jk4(2, 2), new jk4(2, 2), new jk4(2, 2), false);
        y = uq1Var7;
        uq1 uq1Var8 = new uq1("NOTES", 7, new jk4(2, 2), new jk4(2, 2), new jk4(4, 4), true);
        z = uq1Var8;
        uq1 uq1Var9 = new uq1("COUNTDOWN", 8, new jk4(2, 2), new jk4(2, 2), new jk4(2, 2), true);
        A = uq1Var9;
        uq1 uq1Var10 = new uq1("PHOTOS", 9, new jk4(2, 2), new jk4(2, 2), new jk4(4, 4), true);
        B = uq1Var10;
        uq1 uq1Var11 = new uq1("NOW_PLAYING", 10, new jk4(4, 1), new jk4(2, 1), new jk4(4, 2), false);
        C = uq1Var11;
        uq1 uq1Var12 = new uq1("UP_NEXT", 11, new jk4(2, 2), new jk4(2, 2), new jk4(4, 2), false);
        D = uq1Var12;
        uq1 uq1Var13 = new uq1("CONTACTS", 12, new jk4(2, 2), new jk4(2, 2), new jk4(4, 2), false);
        E = uq1Var13;
        uq1 uq1Var14 = new uq1("SUGGESTIONS", 13, new jk4(4, 2), new jk4(4, 1), new jk4(4, 2), false);
        F = uq1Var14;
        uq1 uq1Var15 = new uq1("WEATHER", 14, new jk4(2, 2), new jk4(2, 2), new jk4(4, 4), true);
        G = uq1Var15;
        uq1 uq1Var16 = new uq1("REMINDERS", 15, new jk4(2, 2), new jk4(2, 2), new jk4(4, 4), true);
        H = uq1Var16;
        uq1 uq1Var17 = new uq1("SHORTCUTS", 16, new jk4(4, 2), new jk4(2, 2), new jk4(4, 4), true);
        I = uq1Var17;
        uq1 uq1Var18 = new uq1("SCREEN_TIME", 17, new jk4(2, 2), new jk4(2, 2), new jk4(4, 2), false);
        J = uq1Var18;
        uq1[] uq1VarArr = {uq1Var, uq1Var2, uq1Var3, uq1Var4, uq1Var5, uq1Var6, uq1Var7, uq1Var8, uq1Var9, uq1Var10, uq1Var11, uq1Var12, uq1Var13, uq1Var14, uq1Var15, uq1Var16, uq1Var17, uq1Var18};
        K = uq1VarArr;
        L = new x41(uq1VarArr);
    }

    public uq1(String str, int i, jk4 jk4Var, jk4 jk4Var2, jk4 jk4Var3, boolean z2) {
        this.o = jk4Var;
        this.p = jk4Var2;
        this.q = jk4Var3;
        this.r = z2;
    }

    public static uq1 valueOf(String str) {
        return (uq1) Enum.valueOf(uq1.class, str);
    }

    public static uq1[] values() {
        return (uq1[]) K.clone();
    }
}
