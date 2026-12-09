package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zw {
    public static final zw o;
    public static final zw p;
    public static final zw q;
    public static final /* synthetic */ zw[] r;

    static {
        zw zwVar = new zw("SHOWN", 0);
        o = zwVar;
        zw zwVar2 = new zw("HIDDEN", 1);
        p = zwVar2;
        zw zwVar3 = new zw("UNKNOWN", 2);
        q = zwVar3;
        r = new zw[]{zwVar, zwVar2, zwVar3};
    }

    public static zw valueOf(String str) {
        return (zw) Enum.valueOf(zw.class, str);
    }

    public static zw[] values() {
        return (zw[]) r.clone();
    }
}
