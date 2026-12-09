package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class rx0 implements mp {
    public static final rx0 p = new rx0(0);
    public final /* synthetic */ byte o;

    public /* synthetic */ rx0(byte b) {
        this.o = b;
    }

    @Override // defpackage.mp
    public final void i(tu0 tu0Var, int i, int[] iArr, pk2 pk2Var, int[] iArr2) {
        byte b = this.o;
        pk2 pk2Var2 = pk2.o;
        int i2 = 0;
        switch (b) {
            case u42.s /* 0 */:
                tu0Var.getClass();
                pk2Var.getClass();
                float f = i;
                float max = f / Math.max(iArr.length, 4);
                float B = ru3.B(max, iArr.length, f, 2.0f);
                int length = iArr.length;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = i3 + 1;
                    iArr2[i3] = b33.W(((max - iArr[i2]) / 2.0f) + ((pk2Var == pk2Var2 ? i3 : (iArr.length - 1) - i3) * max) + B);
                    i2++;
                    i3 = i4;
                }
                break;
            default:
                if (pk2Var != pk2Var2) {
                    int length2 = iArr.length;
                    int i5 = 0;
                    while (i2 < length2) {
                        i5 += iArr[i2];
                        i2++;
                    }
                    int i6 = i - i5;
                    int length3 = iArr.length;
                    while (true) {
                        length3--;
                        if (-1 >= length3) {
                            break;
                        } else {
                            int i7 = iArr[length3];
                            iArr2[length3] = i6;
                            i6 += i7;
                        }
                    }
                } else {
                    int length4 = iArr.length;
                    int i8 = 0;
                    int i9 = 0;
                    while (i2 < length4) {
                        int i10 = iArr[i2];
                        iArr2[i8] = i9;
                        i9 += i10;
                        i2++;
                        i8++;
                    }
                    break;
                }
        }
    }

    public String toString() {
        switch (this.o) {
            case 1:
                return "Arrangement#Start";
            default:
                return super.toString();
        }
    }
}
