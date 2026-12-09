package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o73 {
    public static final /* synthetic */ o73[] o;
    public static final /* synthetic */ x41 p;

    static {
        o73[] o73VarArr = {new o73("BARS", 0), new o73("WAVE", 1), new o73("DOTS", 2), new o73("PULSE", 3), new o73("SPECTRUM", 4)};
        o = o73VarArr;
        p = new x41(o73VarArr);
    }

    public static o73 valueOf(String str) {
        return (o73) Enum.valueOf(o73.class, str);
    }

    public static o73[] values() {
        return (o73[]) o.clone();
    }
}
