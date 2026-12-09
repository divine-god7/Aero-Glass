package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gz2 {
    public static final gz2 o;
    public static final gz2 p;
    public static final /* synthetic */ gz2[] q;
    public static final /* synthetic */ x41 r;

    static {
        gz2 gz2Var = new gz2("LOCK", 0);
        o = gz2Var;
        gz2 gz2Var2 = new gz2("UNLOCK", 1);
        p = gz2Var2;
        gz2[] gz2VarArr = {gz2Var, gz2Var2};
        q = gz2VarArr;
        r = new x41(gz2VarArr);
    }

    public static gz2 valueOf(String str) {
        return (gz2) Enum.valueOf(gz2.class, str);
    }

    public static gz2[] values() {
        return (gz2[]) q.clone();
    }
}
