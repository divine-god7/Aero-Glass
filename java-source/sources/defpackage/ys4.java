package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ys4 extends m53 {
    public final rg a;
    public final iw4 b;
    public final od1 c;
    public final bg1 d;
    public final int e;
    public final boolean f;
    public final int g;
    public final int h;
    public final List i;
    public final bg1 j;
    public final ps k;
    public final bg1 l;

    public ys4(rg rgVar, iw4 iw4Var, od1 od1Var, bg1 bg1Var, int i, boolean z, int i2, int i3, List list, bg1 bg1Var2, ps psVar, bg1 bg1Var3) {
        this.a = rgVar;
        this.b = iw4Var;
        this.c = od1Var;
        this.d = bg1Var;
        this.e = i;
        this.f = z;
        this.g = i2;
        this.h = i3;
        this.i = list;
        this.j = bg1Var2;
        this.k = psVar;
        this.l = bg1Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ys4)) {
            return false;
        }
        ys4 ys4Var = (ys4) obj;
        return x92.j(this.a, ys4Var.a) && x92.j(this.b, ys4Var.b) && x92.j(this.i, ys4Var.i) && x92.j(this.c, ys4Var.c) && this.d == ys4Var.d && this.l == ys4Var.l && this.e == ys4Var.e && this.f == ys4Var.f && this.g == ys4Var.g && this.h == ys4Var.h && this.j == ys4Var.j;
    }

    @Override // defpackage.m53
    public final f53 h() {
        bt4 bt4Var = new bt4();
        bt4Var.C = this.a;
        bt4Var.D = this.b;
        bt4Var.E = this.c;
        bt4Var.F = this.d;
        bt4Var.G = this.e;
        bt4Var.H = this.f;
        bt4Var.I = this.g;
        bt4Var.J = this.h;
        bt4Var.K = this.i;
        bt4Var.L = this.j;
        bt4Var.M = this.k;
        bt4Var.N = this.l;
        return bt4Var;
    }

    public final int hashCode() {
        int hashCode = (this.c.hashCode() + yk2.d(this.b, this.a.hashCode() * 31, 31)) * 31;
        bg1 bg1Var = this.d;
        int c = (((yk2.c(ru3.c(this.e, (hashCode + (bg1Var != null ? bg1Var.hashCode() : 0)) * 31, 31), 31, this.f) + this.g) * 31) + this.h) * 31;
        List list = this.i;
        int hashCode2 = (c + (list != null ? list.hashCode() : 0)) * 31;
        bg1 bg1Var2 = this.j;
        int hashCode3 = (hashCode2 + (bg1Var2 != null ? bg1Var2.hashCode() : 0)) * 29791;
        bg1 bg1Var3 = this.l;
        return hashCode3 + (bg1Var3 != null ? bg1Var3.hashCode() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    @Override // defpackage.m53
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(defpackage.f53 r15) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys4.i(f53):void");
    }
}
