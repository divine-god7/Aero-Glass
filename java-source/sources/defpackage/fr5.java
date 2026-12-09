package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fr5 extends gr5 {
    public final byte[] q;
    public final int r;
    public final int s;

    public fr5(byte[] bArr, int i, int i2) {
        ir5.q(i, i + i2, bArr.length);
        this.q = bArr;
        this.r = i;
        this.s = i2;
    }

    @Override // defpackage.ir5
    public final byte b(int i) {
        return this.q[this.r + i];
    }

    @Override // defpackage.ir5
    public final int d() {
        return this.s;
    }

    @Override // defpackage.ir5
    public final gr5 e(int i, int i2) {
        int q = ir5.q(i, i2, this.s);
        if (q == 0) {
            return ir5.p;
        }
        return new fr5(this.q, this.r + i, q);
    }

    @Override // defpackage.ir5
    public final void f(int i, byte[] bArr) {
        System.arraycopy(this.q, this.r, bArr, 0, i);
    }

    @Override // defpackage.ir5
    public final void h(ur5 ur5Var) {
        ur5Var.m(this.q, this.r, this.s);
    }

    @Override // defpackage.ir5
    public final boolean i(ir5 ir5Var) {
        boolean z = ir5Var instanceof hr5;
        if (!z && !(ir5Var instanceof fr5)) {
            return ir5Var.i(this);
        }
        int d = ir5Var.d();
        int i = this.s;
        if (i > d) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 18 + String.valueOf(i).length());
            sb.append("Length too large: ");
            sb.append(i);
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i <= ir5Var.d()) {
            byte[] bArr = this.q;
            int i2 = this.r;
            if (z) {
                return ir5.r(bArr, i2, ((hr5) ir5Var).q, 0, i);
            }
            if (!(ir5Var instanceof fr5)) {
                return ir5Var.e(0, i).equals(e(i2, i + i2));
            }
            fr5 fr5Var = (fr5) ir5Var;
            return ir5.r(bArr, i2, fr5Var.q, fr5Var.r, i);
        }
        int d2 = ir5Var.d();
        StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 27 + String.valueOf(d2).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(d2);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // defpackage.ir5
    public final int j(int i, int i2) {
        return ms5.a(i, this.q, this.r, i2);
    }
}
