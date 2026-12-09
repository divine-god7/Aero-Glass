package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pu2 {
    public static final pu2 p;
    public static final /* synthetic */ pu2[] q;
    public static final /* synthetic */ x41 r;
    public final boolean o;

    static {
        pu2 pu2Var = new pu2(0, "INTER", true);
        p = pu2Var;
        pu2[] pu2VarArr = {pu2Var, new pu2(1, "ROUNDED", true), new pu2(2, "STENCIL", true), new pu2(3, "SERIF", true), new pu2(4, "SOFT_SERIF", true), new pu2(5, "RAIL", false), new pu2(6, "SANS", true), new pu2(7, "CONDENSED", true), new pu2(8, "MONO", true)};
        q = pu2VarArr;
        r = new x41(pu2VarArr);
    }

    public pu2(int i, String str, boolean z) {
        this.o = z;
    }

    public static pu2 valueOf(String str) {
        return (pu2) Enum.valueOf(pu2.class, str);
    }

    public static pu2[] values() {
        return (pu2[]) q.clone();
    }
}
