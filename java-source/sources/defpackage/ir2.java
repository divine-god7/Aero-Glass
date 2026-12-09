package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ir2 extends c85 {
    public final s73 b;

    public ir2() {
        s73 s73Var = s82.a;
        this.b = new s73();
    }

    @Override // defpackage.c85
    public final void W() {
        s73 s73Var = this.b;
        int[] iArr = s73Var.b;
        Object[] objArr = s73Var.c;
        long[] jArr = s73Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        h83 h83Var = (h83) objArr[i4];
                        Object[] objArr2 = h83Var.a;
                        int i6 = h83Var.b;
                        for (int i7 = 0; i7 < i6; i7++) {
                            hr2 hr2Var = (hr2) objArr2[i7];
                            y30 y30Var = hr2Var.d;
                            if (y30Var != null) {
                                y30Var.cancel();
                            }
                            hr2Var.d = null;
                            l13 l13Var = (l13) hr2Var.a.p;
                            l13Var.p = true;
                            l13Var.o = false;
                            l13Var.a();
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
