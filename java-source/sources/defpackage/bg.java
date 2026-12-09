package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bg {
    public static final bg o;
    public static final bg p;
    public static final /* synthetic */ bg[] q;

    static {
        bg bgVar = new bg("BoundReached", 0);
        o = bgVar;
        bg bgVar2 = new bg("Finished", 1);
        p = bgVar2;
        q = new bg[]{bgVar, bgVar2};
    }

    public static bg valueOf(String str) {
        return (bg) Enum.valueOf(bg.class, str);
    }

    public static bg[] values() {
        return (bg[]) q.clone();
    }
}
