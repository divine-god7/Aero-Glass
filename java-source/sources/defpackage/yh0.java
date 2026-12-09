package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yh0 {
    public static final yh0 o;
    public static final yh0 p;
    public static final yh0 q;
    public static final yh0 r;
    public static final yh0 s;
    public static final /* synthetic */ yh0[] t;

    static {
        yh0 yh0Var = new yh0("CPU_ACQUIRED", 0);
        o = yh0Var;
        yh0 yh0Var2 = new yh0("BLOCKING", 1);
        p = yh0Var2;
        yh0 yh0Var3 = new yh0("PARKING", 2);
        q = yh0Var3;
        yh0 yh0Var4 = new yh0("DORMANT", 3);
        r = yh0Var4;
        yh0 yh0Var5 = new yh0("TERMINATED", 4);
        s = yh0Var5;
        t = new yh0[]{yh0Var, yh0Var2, yh0Var3, yh0Var4, yh0Var5};
    }

    public static yh0 valueOf(String str) {
        return (yh0) Enum.valueOf(yh0.class, str);
    }

    public static yh0[] values() {
        return (yh0[]) t.clone();
    }
}
