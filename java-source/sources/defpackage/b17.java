package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b17 extends r17 {
    public volatile boolean s;
    public final boolean t;

    public b17(String str, pt1 pt1Var, boolean z) {
        super(str, pt1Var);
        this.t = z;
    }

    @Override // defpackage.r17
    public final /* synthetic */ Object a() {
        return Boolean.valueOf(this.t);
    }

    @Override // defpackage.r17
    public final /* synthetic */ Object d() {
        return Boolean.valueOf(this.s);
    }

    @Override // defpackage.r17
    public final /* synthetic */ void e(Object obj) {
        this.s = ((Boolean) obj).booleanValue();
    }
}
