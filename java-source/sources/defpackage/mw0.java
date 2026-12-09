package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mw0 {
    public static final mw0 o;
    public static final mw0 p;
    public static final mw0 q;
    public static final /* synthetic */ mw0[] r;

    static {
        mw0 mw0Var = new mw0("Vertical", 0);
        o = mw0Var;
        mw0 mw0Var2 = new mw0("Horizontal", 1);
        p = mw0Var2;
        mw0 mw0Var3 = new mw0("Both", 2);
        q = mw0Var3;
        r = new mw0[]{mw0Var, mw0Var2, mw0Var3};
    }

    public static mw0 valueOf(String str) {
        return (mw0) Enum.valueOf(mw0.class, str);
    }

    public static mw0[] values() {
        return (mw0[]) r.clone();
    }
}
