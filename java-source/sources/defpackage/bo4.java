package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bo4 {
    public final hc2 a;
    public final pl5 b;
    public final fo4 c;
    public int d;

    public bo4(hc2 hc2Var, pl5 pl5Var, fo4 fo4Var, yb4 yb4Var) {
        yb4Var.getClass();
        this.a = hc2Var;
        this.b = pl5Var;
        this.c = fo4Var;
        this.d = -1;
    }

    public final bo4 a(yb4 yb4Var) {
        yb4Var.getClass();
        hc2 hc2Var = this.a;
        pl5 c = wo6.c(hc2Var, yb4Var);
        fo4 fo4Var = this.c;
        a9 a9Var = (a9) fo4Var.q;
        int i = a9Var.b + 1;
        a9Var.b = i;
        Object[] objArr = (Object[]) a9Var.c;
        if (i == objArr.length) {
            int i2 = i * 2;
            a9Var.c = Arrays.copyOf(objArr, i2);
            a9Var.d = Arrays.copyOf((int[]) a9Var.d, i2);
        }
        ((Object[]) a9Var.c)[i] = yb4Var;
        fo4Var.g(c.o);
        if (fo4Var.n() != 4) {
            int ordinal = c.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new bo4(hc2Var, c, fo4Var, yb4Var) : this.b == c ? this : new bo4(hc2Var, c, fo4Var, yb4Var);
        }
        fo4.l(fo4Var, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(yb4 yb4Var) {
        byte b;
        byte b2;
        boolean z;
        fo4 fo4Var = this.c;
        a9 a9Var = (a9) fo4Var.q;
        String str = (String) fo4Var.s;
        yb4Var.getClass();
        pl5 pl5Var = this.b;
        int ordinal = pl5Var.ordinal();
        Throwable th = null;
        char c = ':';
        boolean z2 = false;
        byte b3 = 1;
        int i = -1;
        if (ordinal == 0) {
            boolean q = fo4Var.q();
            while (true) {
                if (fo4Var.b()) {
                    String e = fo4Var.e();
                    fo4Var.g(c);
                    yb4Var.getClass();
                    e.getClass();
                    hc2 hc2Var = this.a;
                    u26.b(hc2Var, yb4Var);
                    Throwable th2 = th;
                    int a = yb4Var.a(e);
                    if (a != -3) {
                        b = b3;
                    } else {
                        pv0 pv0Var = hc2Var.c;
                        b = b3;
                        ti1 ti1Var = new ti1(yb4Var, hc2Var, (byte) 18);
                        ConcurrentHashMap concurrentHashMap = pv0Var.a;
                        Map map = (Map) concurrentHashMap.get(yb4Var);
                        av1 av1Var = u26.a;
                        Object obj = map != null ? map.get(av1Var) : th2;
                        if (obj == null) {
                            obj = th2;
                        }
                        if (obj == null) {
                            obj = ti1Var.a();
                            Object obj2 = concurrentHashMap.get(yb4Var);
                            if (obj2 == null) {
                                obj2 = new ConcurrentHashMap(2);
                                concurrentHashMap.put(yb4Var, obj2);
                            }
                            ((Map) obj2).put(av1Var, obj);
                        }
                        Integer num = (Integer) ((Map) obj).get(e);
                        a = num != null ? num.intValue() : -3;
                    }
                    if (a != -3) {
                        i = a;
                        break;
                    }
                    if (!u26.a(hc2Var, yb4Var)) {
                        int i2 = a9Var.b;
                        int[] iArr = (int[]) a9Var.d;
                        if (iArr[i2] == -2) {
                            iArr[i2] = -1;
                            i2--;
                            a9Var.b = i2;
                        }
                        if (i2 != -1) {
                            a9Var.b = i2 - 1;
                        }
                        String obj3 = str.subSequence(0, fo4Var.p).toString();
                        obj3.getClass();
                        int lastIndexOf = obj3.lastIndexOf(e, obj3.length() - 1);
                        throw new nc2("Encountered an unknown key '" + e + "' at offset " + lastIndexOf + " at path: " + a9Var.i() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) n17.c(str, lastIndexOf)));
                    }
                    ArrayList arrayList = new ArrayList();
                    byte n = fo4Var.n();
                    byte b4 = 6;
                    if (n == 8 || n == 6) {
                        while (true) {
                            byte n2 = fo4Var.n();
                            b2 = b;
                            if (n2 == b2) {
                                fo4Var.e();
                            } else {
                                if (n2 == 8 || n2 == b4) {
                                    z = false;
                                    arrayList.add(Byte.valueOf(n2));
                                } else {
                                    if (n2 == 9) {
                                        if (((Number) v70.C0(arrayList)).byteValue() != 8) {
                                            throw n17.a("found ] instead of } at path: " + a9Var, str, fo4Var.p);
                                        }
                                        a80.m0(arrayList);
                                    } else if (n2 == 7) {
                                        if (((Number) v70.C0(arrayList)).byteValue() != 6) {
                                            throw n17.a("found } instead of ] at path: " + a9Var, str, fo4Var.p);
                                        }
                                        a80.m0(arrayList);
                                    } else if (n2 == 10) {
                                        fo4.l(fo4Var, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, 6);
                                        throw th2;
                                    }
                                    b4 = 6;
                                    z = false;
                                }
                                fo4Var.f();
                                if (arrayList.size() == 0) {
                                    break;
                                }
                            }
                            b = b2;
                        }
                    } else {
                        fo4Var.j();
                        b2 = b;
                        z = false;
                    }
                    q = fo4Var.q();
                    b3 = b2;
                    th = th2;
                    c = ':';
                } else {
                    Throwable th3 = th;
                    if (q) {
                        n17.b(fo4Var, "object");
                        throw th3;
                    }
                }
            }
        } else if (ordinal != 2) {
            boolean q2 = fo4Var.q();
            if (fo4Var.b()) {
                int i3 = this.d;
                if (i3 != -1 && !q2) {
                    fo4.l(fo4Var, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i3 + 1;
                this.d = i;
            } else if (q2) {
                n17.b(fo4Var, "array");
                throw null;
            }
        } else {
            int i4 = this.d;
            boolean z3 = i4 % 2 != 0;
            if (!z3) {
                fo4Var.g(':');
            } else if (i4 != -1) {
                z2 = fo4Var.q();
            }
            if (fo4Var.b()) {
                if (z3) {
                    int i5 = this.d;
                    int i6 = fo4Var.p;
                    if (i5 == -1) {
                        if (z2) {
                            fo4.l(fo4Var, "Unexpected leading comma", i6, 4);
                            throw null;
                        }
                    } else if (!z2) {
                        fo4.l(fo4Var, "Expected comma after the key-value pair", i6, 4);
                        throw null;
                    }
                }
                i = this.d + 1;
                this.d = i;
            } else if (z2) {
                n17.b(fo4Var, "object");
                throw null;
            }
        }
        if (pl5Var != pl5.s) {
            ((int[]) a9Var.d)[a9Var.b] = i;
        }
        return i;
    }

    public final int c() {
        fo4 fo4Var = this.c;
        long h = fo4Var.h();
        int i = (int) h;
        if (h == i) {
            return i;
        }
        fo4.l(fo4Var, "Failed to parse int for input '" + h + '\'', 0, 6);
        throw null;
    }

    public final int d(yb4 yb4Var, int i) {
        yb4Var.getClass();
        return c();
    }

    public final long e() {
        return this.c.h();
    }

    public final long f(yb4 yb4Var, int i) {
        yb4Var.getClass();
        return e();
    }

    public final boolean g() {
        boolean z;
        fo4 fo4Var = this.c;
        int o = fo4Var.o(fo4Var.p());
        String str = (String) fo4Var.s;
        int length = str.length() - o;
        if (length >= 4 && o != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(o + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || uj6.a(str.charAt(o + 4)) != 0) {
                    fo4Var.p = o + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object h(yb4 yb4Var, int i, bd2 bd2Var, Object obj) {
        yb4Var.getClass();
        bd2Var.getClass();
        if (bd2Var.c().h() || g()) {
            return j(bd2Var);
        }
        return null;
    }

    public final Object i(yb4 yb4Var, int i, bd2 bd2Var, Object obj) {
        a9 a9Var = (a9) this.c.q;
        yb4Var.getClass();
        bd2Var.getClass();
        boolean z = this.b == pl5.s && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) a9Var.d;
            int i2 = a9Var.b;
            if (iArr[i2] == -2) {
                ((Object[]) a9Var.c)[i2] = y57.u;
            }
        }
        Object j = j(bd2Var);
        if (z) {
            int[] iArr2 = (int[]) a9Var.d;
            int i3 = a9Var.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                a9Var.b = i4;
                Object[] objArr = (Object[]) a9Var.c;
                if (i4 == objArr.length) {
                    int i5 = i4 * 2;
                    a9Var.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) a9Var.d, i5);
                    a9Var.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) a9Var.c;
            int i6 = a9Var.b;
            objArr2[i6] = j;
            iArr2[i6] = -2;
        }
        return j;
    }

    public final Object j(bd2 bd2Var) {
        bd2Var.getClass();
        try {
            return bd2Var.b(this);
        } catch (v43 e) {
            String message = e.getMessage();
            message.getClass();
            if (ko4.t(message, "at path", false)) {
                throw e;
            }
            throw new v43(e.o, e.getMessage() + " at path: " + ((a9) this.c.q).i(), e);
        }
    }

    public final String k() {
        return this.c.i();
    }

    public final String l(yb4 yb4Var, int i) {
        yb4Var.getClass();
        return k();
    }

    public final void m(yb4 yb4Var) {
        yb4Var.getClass();
        if (yb4Var.d() == 0 && u26.a(this.a, yb4Var)) {
            while (b(yb4Var) != -1) {
            }
        }
        fo4 fo4Var = this.c;
        if (fo4Var.q()) {
            n17.b(fo4Var, "");
            throw null;
        }
        fo4Var.g(this.b.p);
        a9 a9Var = (a9) fo4Var.q;
        int i = a9Var.b;
        int[] iArr = (int[]) a9Var.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            a9Var.b = i;
        }
        if (i != -1) {
            a9Var.b = i - 1;
        }
    }
}
