package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r35 {
    public final tm3 a;
    public final rp b;

    public r35(String str) {
        str.getClass();
        int length = str.length();
        this.a = ux5.x(new bv4(4, im4.a(length, length), str));
        this.b = new rp();
    }

    public final void a(bv4 bv4Var, bg1 bg1Var) {
        bg1Var.getClass();
        rg rgVar = bv4Var.a;
        String str = rgVar.p;
        String str2 = rgVar.p;
        boolean j = x92.j(str, b().a.p);
        this.a.setValue(bv4Var);
        if (j) {
            return;
        }
        rp rpVar = this.b;
        rpVar.addLast(str2);
        if (rpVar.q > 64) {
            rpVar.removeFirst();
        }
        bg1Var.k(str2);
    }

    public final bv4 b() {
        return (bv4) this.a.getValue();
    }
}
