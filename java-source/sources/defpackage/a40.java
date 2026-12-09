package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class a40 implements ph0, qh0 {
    public static final o63 p = new o63((byte) 13);
    public static final a40 q = new a40(1);
    public static final a40 r = new a40(2);
    public final /* synthetic */ byte o;

    public /* synthetic */ a40(byte b) {
        this.o = b;
    }

    @Override // defpackage.ph0
    public final qh0 getKey() {
        switch (this.o) {
            case u42.s /* 0 */:
                return p;
            case 1:
                return q;
            default:
                return this;
        }
    }

    @Override // defpackage.rh0
    public final rh0 l(rh0 rh0Var) {
        switch (this.o) {
        }
        return w70.Z(this, rh0Var);
    }

    @Override // defpackage.rh0
    public final ph0 q(qh0 qh0Var) {
        switch (this.o) {
        }
        return w70.C(this, qh0Var);
    }

    @Override // defpackage.rh0
    public final Object t(pg1 pg1Var, Object obj) {
        switch (this.o) {
        }
        return pg1Var.f(obj, this);
    }

    @Override // defpackage.rh0
    public final rh0 x(qh0 qh0Var) {
        switch (this.o) {
        }
        return w70.V(this, qh0Var);
    }
}
