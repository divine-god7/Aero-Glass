package defpackage;

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y93 extends v83 {
    public final v83 o;
    public boolean p;

    public y93(long j, cj4 cj4Var, bg1 bg1Var, bg1 bg1Var2, v83 v83Var) {
        super(j, cj4Var, bg1Var, bg1Var2);
        this.o = v83Var;
        v83Var.k();
    }

    @Override // defpackage.v83, defpackage.xi4
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // defpackage.v83
    public final b33 w() {
        y93 y93Var;
        v83 v83Var = this.o;
        if (v83Var.m || v83Var.c) {
            return new yi4(this);
        }
        r83 r83Var = this.h;
        long j = this.b;
        HashMap m = r83Var != null ? ej4.m(v83Var.g(), this, this.o.d()) : null;
        Object obj = ej4.c;
        synchronized (obj) {
            try {
                ej4.v(this);
                if (r83Var == null || r83Var.d == 0) {
                    y93Var = this;
                    y93Var.a();
                } else {
                    y93Var = this;
                    b33 z = y93Var.z(this.o.g(), r83Var, m, this.o.d());
                    if (!z.equals(zi4.g)) {
                        return z;
                    }
                    r83 x = y93Var.o.x();
                    if (x != null) {
                        x.j(r83Var);
                    } else {
                        y93Var.o.B(r83Var);
                        y93Var.h = null;
                    }
                }
                if (x92.q(y93Var.o.g(), j) < 0) {
                    y93Var.o.v();
                }
                v83 v83Var2 = y93Var.o;
                v83Var2.r(v83Var2.d().d(j).b(y93Var.j));
                y93Var.o.A(j);
                v83 v83Var3 = y93Var.o;
                int i = y93Var.d;
                y93Var.d = -1;
                if (i >= 0) {
                    int[] iArr = v83Var3.k;
                    iArr.getClass();
                    int length = iArr.length;
                    int[] copyOf = Arrays.copyOf(iArr, length + 1);
                    copyOf[length] = i;
                    v83Var3.k = copyOf;
                } else {
                    v83Var3.getClass();
                }
                v83 v83Var4 = y93Var.o;
                cj4 cj4Var = y93Var.j;
                v83Var4.getClass();
                synchronized (obj) {
                    v83Var4.j = v83Var4.j.f(cj4Var);
                    v83 v83Var5 = y93Var.o;
                    int[] iArr2 = y93Var.k;
                    v83Var5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = v83Var5.k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] copyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, copyOf2, length2, length3);
                            iArr2 = copyOf2;
                        }
                        v83Var5.k = iArr2;
                    }
                }
                y93Var.m = true;
                if (!y93Var.p) {
                    y93Var.p = true;
                    y93Var.o.l();
                }
                return zi4.g;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
