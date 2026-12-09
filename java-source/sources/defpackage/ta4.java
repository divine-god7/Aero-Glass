package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ta4 implements hb4, Iterable, uc2 {
    public final q83 o;
    public u23 p;
    public boolean q;
    public boolean r;

    public ta4() {
        long[] jArr = u64.a;
        this.o = new q83();
    }

    @Override // defpackage.hb4
    public final void b(gb4 gb4Var, Object obj) {
        boolean z = obj instanceof r1;
        q83 q83Var = this.o;
        if (z && q83Var.c(gb4Var)) {
            Object g = q83Var.g(gb4Var);
            g.getClass();
            r1 r1Var = (r1) g;
            r1 r1Var2 = (r1) obj;
            String str = r1Var2.a;
            if (str == null) {
                str = r1Var.a;
            }
            lg1 lg1Var = r1Var2.b;
            if (lg1Var == null) {
                lg1Var = r1Var.b;
            }
            q83Var.m(gb4Var, new r1(str, lg1Var));
        } else {
            q83Var.m(gb4Var, obj);
        }
        gb4Var.getClass();
    }

    public final ta4 d() {
        ta4 ta4Var = new ta4();
        ta4Var.q = this.q;
        ta4Var.r = this.r;
        q83 q83Var = this.o;
        Object[] objArr = q83Var.b;
        Object[] objArr2 = q83Var.c;
        long[] jArr = q83Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            ta4Var.o.m(objArr[i4], objArr2[i4]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return ta4Var;
    }

    public final Object e(gb4 gb4Var) {
        Object g = this.o.g(gb4Var);
        if (g != null) {
            return g;
        }
        throw new IllegalStateException("Key not present: " + gb4Var + " - consider getOrElse or getOrNull");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ta4)) {
            return false;
        }
        ta4 ta4Var = (ta4) obj;
        return this.o.equals(ta4Var.o) && this.q == ta4Var.q && this.r == ta4Var.r;
    }

    public final void f(ta4 ta4Var) {
        q83 q83Var = ta4Var.o;
        Object[] objArr = q83Var.b;
        Object[] objArr2 = q83Var.c;
        long[] jArr = q83Var.a;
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
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        gb4 gb4Var = (gb4) obj;
                        q83 q83Var2 = this.o;
                        Object g = q83Var2.g(gb4Var);
                        gb4Var.getClass();
                        Object f = gb4Var.b.f(g, obj2);
                        if (f != null) {
                            q83Var2.m(gb4Var, f);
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

    public final int hashCode() {
        return Boolean.hashCode(this.r) + yk2.c(this.o.hashCode() * 31, 31, this.q);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        u23 u23Var = this.p;
        if (u23Var == null) {
            u23Var = new u23(this.o);
            this.p = u23Var;
        }
        return ((v41) u23Var.entrySet()).iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.q) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.r) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        q83 q83Var = this.o;
        Object[] objArr = q83Var.b;
        Object[] objArr2 = q83Var.c;
        long[] jArr = q83Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            sb.append(str);
                            sb.append(((gb4) obj).a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return p17.a(this) + "{ " + ((Object) sb) + " }";
    }
}
