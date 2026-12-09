package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class g73 {
    public final q83 a;

    public /* synthetic */ g73(q83 q83Var) {
        this.a = q83Var;
    }

    public static final void a(q83 q83Var, Object obj, Object obj2) {
        int f = q83Var.f(obj);
        boolean z = f < 0;
        Object obj3 = z ? null : q83Var.c[f];
        if (obj3 != null) {
            if (obj3 instanceof h83) {
                h83 h83Var = (h83) obj3;
                h83Var.a(obj2);
                obj2 = h83Var;
            } else {
                Object[] objArr = hc3.a;
                h83 h83Var2 = new h83(2);
                h83Var2.a(obj3);
                h83Var2.a(obj2);
                obj2 = h83Var2;
            }
        }
        if (!z) {
            q83Var.c[f] = obj2;
            return;
        }
        int i = ~f;
        q83Var.b[i] = obj;
        q83Var.c[i] = obj2;
    }

    public static final Object b(q83 q83Var, i63 i63Var) {
        Object g = q83Var.g(i63Var);
        if (g == null) {
            return null;
        }
        if (!(g instanceof h83)) {
            q83Var.k(i63Var);
            return g;
        }
        h83 h83Var = (h83) g;
        Object a = ew6.a(h83Var);
        a.getClass();
        if (h83Var.i()) {
            q83Var.k(i63Var);
        }
        if (h83Var.b == 1) {
            q83Var.m(i63Var, h83Var.f());
        }
        return a;
    }

    public static final void c(q83 q83Var, i63 i63Var, bg1 bg1Var) {
        Object g = q83Var.g(i63Var);
        if (g != null) {
            if (!(g instanceof h83)) {
                if (((Boolean) bg1Var.k(g)).booleanValue()) {
                    q83Var.k(i63Var);
                    return;
                }
                return;
            }
            h83 h83Var = (h83) g;
            int i = h83Var.b;
            Object[] objArr = h83Var.a;
            int i2 = 0;
            w82 g0 = b33.g0(0, i);
            int i3 = g0.o;
            int i4 = g0.p;
            if (i3 <= i4) {
                while (true) {
                    objArr[i3 - i2] = objArr[i3];
                    if (((Boolean) bg1Var.k(objArr[i3])).booleanValue()) {
                        i2++;
                    }
                    if (i3 == i4) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            aq.s0(i - i2, i, null, objArr);
            h83Var.b -= i2;
            if (h83Var.i()) {
                q83Var.k(i63Var);
            }
            if (h83Var.b == 1) {
                q83Var.m(i63Var, h83Var.f());
            }
        }
    }

    public static final h83 d(q83 q83Var) {
        if (q83Var.i()) {
            h83 h83Var = hc3.b;
            h83Var.getClass();
            return h83Var;
        }
        h83 h83Var2 = new h83();
        Object[] objArr = q83Var.c;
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
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof h83) {
                                h83Var2.b((h83) obj);
                            } else {
                                obj.getClass();
                                h83Var2.a(obj);
                            }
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
        return h83Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g73) {
            return this.a.equals(((g73) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.a + ")";
    }
}
