package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l17 extends r17 {
    public volatile long s;
    public final long t;

    public l17(String str, pt1 pt1Var, long j) {
        super(str, pt1Var);
        this.t = j;
    }

    @Override // defpackage.r17
    public final /* synthetic */ Object a() {
        return Long.valueOf(this.t);
    }

    @Override // defpackage.r17
    public final /* synthetic */ Object b(String str) {
        return Long.valueOf(Long.parseLong(str));
    }

    @Override // defpackage.r17
    public final /* synthetic */ Object c(Object obj) {
        return (Long) obj;
    }

    @Override // defpackage.r17
    public final /* synthetic */ Object d() {
        return Long.valueOf(this.s);
    }

    @Override // defpackage.r17
    public final /* synthetic */ void e(Object obj) {
        this.s = ((Long) obj).longValue();
    }
}
