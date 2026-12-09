package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ac0 {
    public final ih1 a;
    public s40 b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final c92 d = new c92();
    public boolean e = true;
    public final ArrayList h = new ArrayList();
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public ac0(ih1 ih1Var, s40 s40Var) {
        this.a = ih1Var;
        this.b = s40Var;
    }

    public final void a() {
        c();
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            this.g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        int i = this.g;
        if (i > 0) {
            ei3 ei3Var = this.b.t;
            ei3Var.m0(ai3.c);
            ei3Var.i[ei3Var.j - ei3Var.g[ei3Var.h - 1].a] = i;
            this.g = 0;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return;
        }
        s40 s40Var = this.b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = arrayList.get(i2);
        }
        s40Var.getClass();
        if (size != 0) {
            ei3 ei3Var2 = s40Var.t;
            ei3Var2.m0(ch3.c);
            x92.c0(ei3Var2, 0, objArr);
        }
        arrayList.clear();
    }

    public final void c() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            if (i2 >= 0) {
                b();
                ei3 ei3Var = this.b.t;
                ei3Var.m0(sh3.c);
                int i3 = ei3Var.j - ei3Var.g[ei3Var.h - 1].a;
                int[] iArr = ei3Var.i;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.i = -1;
            } else {
                int i4 = this.k;
                int i5 = this.j;
                b();
                ei3 ei3Var2 = this.b.t;
                ei3Var2.m0(nh3.c);
                int i6 = ei3Var2.j - ei3Var2.g[ei3Var2.h - 1].a;
                int[] iArr2 = ei3Var2.i;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void d(boolean z) {
        bi4 bi4Var = this.a.G;
        int i = z ? bi4Var.i : bi4Var.g;
        int i2 = i - this.f;
        if (i2 < 0) {
            cc0.a("Tried to seek backward");
        }
        if (i2 > 0) {
            ei3 ei3Var = this.b.t;
            ei3Var.m0(vg3.c);
            ei3Var.i[ei3Var.j - ei3Var.g[ei3Var.h - 1].a] = i2;
            this.f = i;
        }
    }

    public final void e() {
        bi4 bi4Var = this.a.G;
        if (bi4Var.c > 0) {
            int i = bi4Var.i;
            c92 c92Var = this.d;
            if (c92Var.c(-2) != i) {
                if (!this.c && this.e) {
                    d(false);
                    this.b.t.m0(ih3.c);
                    this.c = true;
                }
                if (i > 0) {
                    dh1 a = bi4Var.a(i);
                    c92Var.e(i);
                    d(false);
                    ei3 ei3Var = this.b.t;
                    ei3Var.m0(hh3.c);
                    x92.c0(ei3Var, 0, a);
                    this.c = true;
                }
            }
        }
    }

    public final void f(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                cc0.a("Invalid remove index " + i);
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            c();
            this.i = i;
            this.l = i2;
        }
    }
}
