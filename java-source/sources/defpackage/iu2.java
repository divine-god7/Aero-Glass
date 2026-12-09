package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iu2 {
    public static final iu2 p;
    public static final /* synthetic */ iu2[] q;
    public static final /* synthetic */ x41 r;
    public final Long o;

    static {
        iu2 iu2Var = new iu2("WALLPAPER", 0, null);
        p = iu2Var;
        iu2[] iu2VarArr = {iu2Var, new iu2("WHITE", 1, 4294967295L), new iu2("BLUSH", 2, 4294960110L), new iu2("CYAN", 3, 4287555320L), new iu2("SKY", 4, 4289973755L), new iu2("LAVENDER", 5, 4292660475L), new iu2("ORCHID", 6, 4293170162L), new iu2("ROSE", 7, 4294418867L), new iu2("PEACH", 8, 4294951066L), new iu2("LEMON", 9, 4294831002L), new iu2("MINT", 10, 4289326532L)};
        q = iu2VarArr;
        r = new x41(iu2VarArr);
    }

    public iu2(String str, int i, Long l) {
        this.o = l;
    }

    public static iu2 valueOf(String str) {
        return (iu2) Enum.valueOf(iu2.class, str);
    }

    public static iu2[] values() {
        return (iu2[]) q.clone();
    }
}
