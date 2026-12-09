package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qx0 {
    public static final qx0 p;
    public static final /* synthetic */ qx0[] q;
    public static final /* synthetic */ x41 r;
    public final float o;

    static {
        qx0 qx0Var = new qx0("DEFAULT", 0, 1.0f);
        p = qx0Var;
        qx0[] qx0VarArr = {qx0Var, new qx0("SMALL", 1, 0.8125f)};
        q = qx0VarArr;
        r = new x41(qx0VarArr);
    }

    public qx0(String str, int i, float f) {
        this.o = f;
    }

    public static qx0 valueOf(String str) {
        return (qx0) Enum.valueOf(qx0.class, str);
    }

    public static qx0[] values() {
        return (qx0[]) q.clone();
    }
}
