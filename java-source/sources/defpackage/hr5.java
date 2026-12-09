package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hr5 extends gr5 {
    public final byte[] q;

    public hr5(byte[] bArr) {
        bArr.getClass();
        this.q = bArr;
    }

    @Override // defpackage.ir5
    public final byte b(int i) {
        return this.q[i];
    }

    @Override // defpackage.ir5
    public final int d() {
        return this.q.length;
    }

    @Override // defpackage.ir5
    public final gr5 e(int i, int i2) {
        byte[] bArr = this.q;
        int q = ir5.q(0, i2, bArr.length);
        return q == 0 ? ir5.p : new fr5(bArr, 0, q);
    }

    @Override // defpackage.ir5
    public final void f(int i, byte[] bArr) {
        System.arraycopy(this.q, 0, bArr, 0, i);
    }

    @Override // defpackage.ir5
    public final void h(ur5 ur5Var) {
        byte[] bArr = this.q;
        ur5Var.m(bArr, 0, bArr.length);
    }

    @Override // defpackage.ir5
    public final boolean i(ir5 ir5Var) {
        boolean z = ir5Var instanceof hr5;
        byte[] bArr = this.q;
        if (z) {
            return Arrays.equals(bArr, ((hr5) ir5Var).q);
        }
        boolean z2 = ir5Var instanceof fr5;
        if (!z2) {
            return ir5Var.i(this);
        }
        fr5 fr5Var = (fr5) ir5Var;
        int i = fr5Var.s;
        int length = bArr.length;
        if (length > i) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb.append("Length too large: ");
            sb.append(length);
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length <= i) {
            return z ? ir5.r(bArr, 0, ((hr5) ir5Var).q, 0, length) : z2 ? ir5.r(bArr, 0, fr5Var.q, fr5Var.r, length) : ir5Var.e(0, length).equals(e(0, length));
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 27 + String.valueOf(i).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(length);
        sb2.append(", ");
        sb2.append(i);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // defpackage.ir5
    public final int j(int i, int i2) {
        return ms5.a(i, this.q, 0, i2);
    }
}
