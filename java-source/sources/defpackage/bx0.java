package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bx0 extends f53 implements g01 {
    public fi C;

    @Override // defpackage.f53
    public final void W0() {
        this.C.getClass();
    }

    @Override // defpackage.f53
    public final void X0() {
        fi fiVar = this.C;
        fiVar.g();
        fiVar.c = null;
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        ArrayList arrayList = (ArrayList) this.C.h;
        if (arrayList.size() <= 0) {
            il2Var.a();
        } else {
            ge.q(arrayList.get(0));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bx0) && x92.j(this.C, ((bx0) obj).C);
    }

    public final int hashCode() {
        return this.C.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.C + ")";
    }
}
