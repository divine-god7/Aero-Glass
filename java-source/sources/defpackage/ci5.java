package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ci5 implements ia1 {
    public final /* synthetic */ int o;
    public final /* synthetic */ qm3 p;

    public ci5(int i, qm3 qm3Var) {
        this.o = i;
        this.p = qm3Var;
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        int intValue = ((Number) obj).intValue();
        if (intValue < this.o) {
            lm4 lm4Var = li5.a;
            this.p.i(intValue);
        }
        return t45.a;
    }
}
