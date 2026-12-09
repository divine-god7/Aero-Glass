package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vr0 implements g21 {
    public final int a;
    public final int b;

    public vr0(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        i72.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // defpackage.g21
    public final void a(j21 j21Var) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 < this.a) {
                int i4 = i3 + 1;
                int i5 = j21Var.b;
                if (i5 <= i4) {
                    i3 = i5;
                    break;
                } else {
                    i3 = (Character.isHighSurrogate(j21Var.b((i5 - i4) + (-1))) && Character.isLowSurrogate(j21Var.b(j21Var.b - i4))) ? i3 + 2 : i4;
                    i2++;
                }
            } else {
                break;
            }
        }
        int i6 = 0;
        while (true) {
            if (i >= this.b) {
                break;
            }
            int i7 = i6 + 1;
            int i8 = j21Var.c;
            uh uhVar = j21Var.a;
            if (i8 + i7 >= uhVar.e()) {
                i6 = uhVar.e() - j21Var.c;
                break;
            } else {
                i6 = (Character.isHighSurrogate(j21Var.b((j21Var.c + i7) + (-1))) && Character.isLowSurrogate(j21Var.b(j21Var.c + i7))) ? i6 + 2 : i7;
                i++;
            }
        }
        int i9 = j21Var.c;
        j21Var.a(i9, i6 + i9);
        int i10 = j21Var.b;
        j21Var.a(i10 - i3, i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vr0)) {
            return false;
        }
        vr0 vr0Var = (vr0) obj;
        return this.a == vr0Var.a && this.b == vr0Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return ru3.n("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=", this.a, ", lengthAfterCursor=", this.b, ")");
    }
}
