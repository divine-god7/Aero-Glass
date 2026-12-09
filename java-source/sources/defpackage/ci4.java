package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ci4 implements hc0, Iterable, uc2 {
    public int p;
    public int r;
    public int s;
    public boolean u;
    public int v;
    public HashMap x;
    public s73 y;
    public int[] o = new int[0];
    public Object[] q = new Object[0];
    public final Object t = new Object();
    public ArrayList w = new ArrayList();

    public static final void f(fi4 fi4Var, int i) {
        while (fi4Var.v >= 0 && fi4Var.u <= i) {
            fi4Var.N();
            fi4Var.i();
        }
    }

    public final int b(dh1 dh1Var) {
        if (this.u) {
            cc0.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!dh1Var.a()) {
            cu3.a("Anchor refers to a group that was removed");
        }
        return dh1Var.a;
    }

    public final void d() {
        this.x = new HashMap();
    }

    public final q83 e(xo xoVar, h83 h83Var) {
        int i;
        Object[] objArr = h83Var.a;
        int i2 = h83Var.b;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            if (j(x92.k(((k63) objArr[i3]).a()))) {
                i3++;
            } else {
                h83 h83Var2 = new h83();
                Object[] objArr2 = h83Var.a;
                int i4 = h83Var.b;
                for (int i5 = 0; i5 < i4; i5++) {
                    Object obj = objArr2[i5];
                    if (j(x92.k(((k63) obj).a()))) {
                        h83Var2.a(obj);
                    }
                }
                h83Var = h83Var2;
            }
        }
        h83 b = ew6.b(h83Var, new fa4((Object) this, (byte) 2));
        if (b.i()) {
            q83 q83Var = u64.b;
            q83Var.getClass();
            return q83Var;
        }
        long[] jArr = u64.a;
        q83 q83Var2 = new q83();
        fi4 i6 = i();
        try {
            Object[] objArr3 = b.a;
            int i7 = b.b;
            for (int i8 = 0; i8 < i7; i8++) {
                k63 k63Var = (k63) objArr3[i8];
                int c = i6.c(x92.k(k63Var.a()));
                int F = i6.F(i6.b, c);
                f(i6, F);
                f(i6, F);
                while (true) {
                    i = i6.t;
                    if (i == F || i == i6.u) {
                        break;
                    }
                    if (F < i6.t(i) + i) {
                        i6.Q();
                    } else {
                        i6.M();
                    }
                }
                if (i != F) {
                    cc0.a("Unexpected slot table structure");
                }
                i6.Q();
                i6.a(c - i6.t);
                q83Var2.m(k63Var, cc0.c(k63Var.b(), k63Var, i6, xoVar));
            }
            f(i6, Integer.MAX_VALUE);
            i6.e(true);
            return q83Var2;
        } catch (Throwable th) {
            i6.e(false);
            throw th;
        }
    }

    public final bi4 h() {
        if (this.u) {
            kp.w("Cannot read while a writer is pending");
            return null;
        }
        this.s++;
        return new bi4(this);
    }

    public final fi4 i() {
        if (this.u) {
            cc0.a("Cannot start a writer when another writer is pending");
        }
        if (this.s > 0) {
            cc0.a("Cannot start a writer when a reader is pending");
        }
        this.u = true;
        this.v++;
        return new fi4(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new hu1(this, 0, this.p);
    }

    public final boolean j(dh1 dh1Var) {
        int c;
        return dh1Var.a() && (c = ei4.c(this.w, dh1Var.a, this.p)) >= 0 && x92.j(this.w.get(c), dh1Var);
    }

    public final kh1 l(int i) {
        int i2;
        ArrayList arrayList;
        int c;
        HashMap hashMap = this.x;
        if (hashMap != null) {
            if (this.u) {
                cc0.a("use active SlotWriter to crate an anchor for location instead");
            }
            dh1 dh1Var = (i < 0 || i >= (i2 = this.p) || (c = ei4.c((arrayList = this.w), i, i2)) < 0) ? null : (dh1) arrayList.get(c);
            if (dh1Var != null) {
                return (kh1) hashMap.get(dh1Var);
            }
        }
        return null;
    }
}
