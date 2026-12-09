package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class d74 extends b0 implements ci0 {
    public final ne0 s;

    public d74(ne0 ne0Var, rh0 rh0Var) {
        super(rh0Var, true);
        this.s = ne0Var;
    }

    @Override // defpackage.fc2
    public void A(Object obj) {
        e44.R(n63.E(this.s), ux5.B(obj));
    }

    @Override // defpackage.fc2
    public void C(Object obj) {
        this.s.h(ux5.B(obj));
    }

    @Override // defpackage.fc2
    public final boolean W() {
        return true;
    }

    @Override // defpackage.ci0
    public final ci0 d() {
        ne0 ne0Var = this.s;
        if (ne0Var instanceof ci0) {
            return (ci0) ne0Var;
        }
        return null;
    }

    public void m0() {
    }
}
