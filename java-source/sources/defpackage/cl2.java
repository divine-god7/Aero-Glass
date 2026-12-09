package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class cl2 {
    public static final cl2 o;
    public static final cl2 p;
    public static final cl2 q;
    public static final cl2 r;
    public static final cl2 s;
    public static final /* synthetic */ cl2[] t;

    static {
        cl2 cl2Var = new cl2("Measuring", 0);
        o = cl2Var;
        cl2 cl2Var2 = new cl2("LookaheadMeasuring", 1);
        p = cl2Var2;
        cl2 cl2Var3 = new cl2("LayingOut", 2);
        q = cl2Var3;
        cl2 cl2Var4 = new cl2("LookaheadLayingOut", 3);
        r = cl2Var4;
        cl2 cl2Var5 = new cl2("Idle", 4);
        s = cl2Var5;
        t = new cl2[]{cl2Var, cl2Var2, cl2Var3, cl2Var4, cl2Var5};
    }

    public static cl2 valueOf(String str) {
        return (cl2) Enum.valueOf(cl2.class, str);
    }

    public static cl2[] values() {
        return (cl2[]) t.clone();
    }
}
