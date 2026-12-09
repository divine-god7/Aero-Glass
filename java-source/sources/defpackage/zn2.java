package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zn2 {
    public final Object a;
    public final bo2 b;
    public int d;
    public zn2 e;
    public boolean f;
    public int c = -1;
    public final tm3 g = ux5.x(null);

    public zn2(Object obj, bo2 bo2Var) {
        this.a = obj;
        this.b = bo2Var;
    }

    public final zn2 a() {
        if (this.f) {
            k72.c("Pin should not be called on an already disposed item ");
        }
        if (this.d == 0) {
            this.b.o.add(this);
            zn2 zn2Var = (zn2) this.g.getValue();
            if (zn2Var != null) {
                zn2Var.a();
            } else {
                zn2Var = null;
            }
            this.e = zn2Var;
        }
        this.d++;
        return this;
    }

    public final void b() {
        if (this.f) {
            return;
        }
        if (this.d <= 0) {
            k72.c("Release should only be called once");
        }
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            this.b.o.remove(this);
            zn2 zn2Var = this.e;
            if (zn2Var != null) {
                zn2Var.b();
            }
            this.e = null;
        }
    }
}
