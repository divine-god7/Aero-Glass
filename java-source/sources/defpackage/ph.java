package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ph {
    public static final c53 o;
    public static final ph p;
    public static final ph q;
    public static final ph r;
    public static final ph s;
    public static final ph t;
    public static final ph u;
    public static final ph v;
    public static final ph w;
    public static final ph x;
    public static final /* synthetic */ ph[] y;
    public static final /* synthetic */ x41 z;

    static {
        ph phVar = new ph("GAME", 0);
        p = phVar;
        ph phVar2 = new ph("AUDIO", 1);
        q = phVar2;
        ph phVar3 = new ph("VIDEO", 2);
        r = phVar3;
        ph phVar4 = new ph("IMAGE", 3);
        s = phVar4;
        ph phVar5 = new ph("SOCIAL", 4);
        t = phVar5;
        ph phVar6 = new ph("NEWS", 5);
        u = phVar6;
        ph phVar7 = new ph("MAPS", 6);
        v = phVar7;
        ph phVar8 = new ph("PRODUCTIVITY", 7);
        w = phVar8;
        ph phVar9 = new ph("ACCESSIBILITY", 8);
        x = phVar9;
        ph[] phVarArr = {phVar, phVar2, phVar3, phVar4, phVar5, phVar6, phVar7, phVar8, phVar9};
        y = phVarArr;
        z = new x41(phVarArr);
        o = new c53((byte) 11);
    }

    public static ph valueOf(String str) {
        return (ph) Enum.valueOf(ph.class, str);
    }

    public static ph[] values() {
        return (ph[]) y.clone();
    }
}
