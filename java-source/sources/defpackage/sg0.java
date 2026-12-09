package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sg0 {
    public static final sg0 o;
    public static final /* synthetic */ sg0[] p;
    public static final /* synthetic */ x41 q;

    static {
        sg0 sg0Var = new sg0("FAVORITES", 0);
        o = sg0Var;
        sg0[] sg0VarArr = {sg0Var, new sg0("MUSIC", 1), new sg0("CONNECTIVITY", 2)};
        p = sg0VarArr;
        q = new x41(sg0VarArr);
    }

    public static sg0 valueOf(String str) {
        return (sg0) Enum.valueOf(sg0.class, str);
    }

    public static sg0[] values() {
        return (sg0[]) p.clone();
    }
}
