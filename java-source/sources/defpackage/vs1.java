package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vs1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ vs1(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        long j;
        switch (this.o) {
            case u42.s /* 0 */:
                cj4 cj4Var = (cj4) obj;
                synchronized (ej4.c) {
                    j = ej4.e;
                    ej4.e = 1 + j;
                }
                return new zx3(j, cj4Var, (bg1) this.p);
            default:
                x30 x30Var = (x30) this.p;
                t45 t45Var = t45.a;
                x30Var.h(t45Var);
                return t45Var;
        }
    }
}
