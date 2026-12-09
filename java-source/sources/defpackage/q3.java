package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class q3 implements c3, pa0 {
    public final /* synthetic */ Object o;

    public /* synthetic */ q3(Object obj) {
        this.o = obj;
    }

    public void a() {
        pg1 pg1Var = (pg1) this.o;
        synchronized (ej4.c) {
            ej4.h = v70.E0(ej4.h, pg1Var);
        }
    }

    @Override // defpackage.c3
    public void b(Object obj) {
        ((bg1) ((w83) this.o).getValue()).k(obj);
    }

    @Override // defpackage.pa0
    public Object r(sh shVar) {
        return this.o;
    }
}
