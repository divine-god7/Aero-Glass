package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i17 extends r17 {
    public volatile double s;

    @Override // defpackage.r17
    public final /* synthetic */ Object b(String str) {
        return Double.valueOf(Double.parseDouble(str));
    }

    @Override // defpackage.r17
    public final /* synthetic */ Object c(Object obj) {
        return (Double) obj;
    }

    @Override // defpackage.r17
    public final /* synthetic */ Object d() {
        return Double.valueOf(this.s);
    }

    @Override // defpackage.r17
    public final /* synthetic */ void e(Object obj) {
        this.s = ((Double) obj).doubleValue();
    }
}
