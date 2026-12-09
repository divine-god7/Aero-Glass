package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qg4 {
    public static final qg4 o;
    public static final qg4 p;
    public static final qg4 q;
    public static final /* synthetic */ qg4[] r;

    static {
        qg4 qg4Var = new qg4("START", 0);
        o = qg4Var;
        qg4 qg4Var2 = new qg4("STOP", 1);
        p = qg4Var2;
        qg4 qg4Var3 = new qg4("STOP_AND_RESET_REPLAY_CACHE", 2);
        q = qg4Var3;
        r = new qg4[]{qg4Var, qg4Var2, qg4Var3};
    }

    public static qg4 valueOf(String str) {
        return (qg4) Enum.valueOf(qg4.class, str);
    }

    public static qg4[] values() {
        return (qg4[]) r.clone();
    }
}
