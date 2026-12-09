package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class ax0 extends m53 {
    public final fi a;

    public ax0(fi fiVar) {
        this.a = fiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ax0) && x92.j(this.a, ((ax0) obj).a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        bx0 bx0Var = new bx0();
        bx0Var.C = this.a;
        return bx0Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        bx0 bx0Var = (bx0) f53Var;
        fi fiVar = bx0Var.C;
        fi fiVar2 = this.a;
        if (x92.j(fiVar, fiVar2) || !bx0Var.o.B) {
            return;
        }
        fi fiVar3 = bx0Var.C;
        fiVar3.g();
        fiVar3.c = null;
        fiVar2.getClass();
        bx0Var.C = fiVar2;
    }

    public final String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.a + ")";
    }
}
