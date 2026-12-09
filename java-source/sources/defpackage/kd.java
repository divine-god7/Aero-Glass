package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kd implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ kd(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        long j;
        switch (this.o) {
            case u42.s /* 0 */:
                jd jdVar = (jd) this.p;
                ld ldVar = (ld) this.q;
                synchronized (jdVar.s) {
                    jdVar.u.remove(ldVar);
                }
                return t45.a;
            default:
                cj4 cj4Var = (cj4) obj;
                synchronized (ej4.c) {
                    j = ej4.e;
                    ej4.e = 1 + j;
                }
                return new v83(j, cj4Var, (bg1) this.p, (bg1) this.q);
        }
    }
}
