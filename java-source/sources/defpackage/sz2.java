package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sz2 {
    public static final sz2 o;
    public static final sz2 p;
    public static final /* synthetic */ sz2[] q;
    public static final /* synthetic */ x41 r;

    static {
        sz2 sz2Var = new sz2("BATTERY", 0);
        o = sz2Var;
        sz2 sz2Var2 = new sz2("ALARM", 1);
        p = sz2Var2;
        sz2[] sz2VarArr = {sz2Var, sz2Var2, new sz2("CALENDAR", 2), new sz2("NEXT_EVENT", 3)};
        q = sz2VarArr;
        r = new x41(sz2VarArr);
    }

    public static sz2 valueOf(String str) {
        return (sz2) Enum.valueOf(sz2.class, str);
    }

    public static sz2[] values() {
        return (sz2[]) q.clone();
    }
}
