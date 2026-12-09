package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ei3 extends b33 {
    public int h;
    public int j;
    public int l;
    public ci3[] g = new ci3[16];
    public int[] i = new int[16];
    public Object[] k = new Object[16];

    public final void j0() {
        this.h = 0;
        this.j = 0;
        Arrays.fill(this.k, 0, this.l, (Object) null);
        this.l = 0;
    }

    public final void k0(xo xoVar, fi4 fi4Var, wz3 wz3Var, di3 di3Var) {
        if (this.h != 0) {
            r70 r70Var = new r70(this);
            ei3 ei3Var = (ei3) r70Var.d;
            while (true) {
                ci3 ci3Var = ei3Var.g[r70Var.a];
                dh1 b = ci3Var.b(r70Var);
                xo xoVar2 = xoVar;
                fi4 fi4Var2 = fi4Var;
                wz3 wz3Var2 = wz3Var;
                di3 di3Var2 = di3Var;
                try {
                    ci3Var.a(r70Var, xoVar2, fi4Var2, wz3Var2, di3Var2);
                    int i = r70Var.a;
                    int i2 = ei3Var.h;
                    if (i < i2) {
                        ci3 ci3Var2 = ei3Var.g[i];
                        r70Var.b += ci3Var2.a;
                        r70Var.c += ci3Var2.b;
                        int i3 = i + 1;
                        r70Var.a = i3;
                        if (i3 >= i2) {
                            break;
                        }
                        xoVar = xoVar2;
                        fi4Var = fi4Var2;
                        wz3Var = wz3Var2;
                        di3Var = di3Var2;
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    as5.a(th, di3Var2, fi4Var2, b);
                    throw th;
                }
            }
        }
        j0();
    }

    public final boolean l0() {
        return this.h == 0;
    }

    public final void m0(ci3 ci3Var) {
        int i = this.h;
        ci3[] ci3VarArr = this.g;
        if (i == ci3VarArr.length) {
            ci3[] ci3VarArr2 = new ci3[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(ci3VarArr, 0, ci3VarArr2, 0, i);
            this.g = ci3VarArr2;
        }
        int i2 = this.j;
        int i3 = ci3Var.a;
        int i4 = ci3Var.b;
        int i5 = i2 + i3;
        int[] iArr = this.i;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = (length > 1024 ? 1024 : length) + length;
            if (i6 >= i5) {
                i5 = i6;
            }
            int[] iArr2 = new int[i5];
            aq.n0(iArr, iArr2, 0, 0, length);
            this.i = iArr2;
        }
        int i7 = this.l + i4;
        Object[] objArr = this.k;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArr2 = new Object[i7];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.k = objArr2;
        }
        ci3[] ci3VarArr3 = this.g;
        int i9 = this.h;
        this.h = i9 + 1;
        ci3VarArr3[i9] = ci3Var;
        this.j += ci3Var.a;
        this.l += i4;
    }
}
