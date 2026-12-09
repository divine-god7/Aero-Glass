package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c96 {
    public static final c96 c = new c96(100);
    public static final v52 d;
    public final EnumMap a;
    public final int b;

    static {
        v52 v52Var;
        int i = v52.q;
        er6.a(4, "initialCapacity");
        Object[] objArr = new Object[4];
        z86[] values = z86.values();
        int length = values.length;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (i2 < length) {
            String str = values[i2].o;
            int c2 = x52.c(objArr.length, i3 + 1);
            if (c2 > objArr.length || z) {
                objArr = Arrays.copyOf(objArr, c2);
                z = false;
            }
            objArr[i3] = str;
            i2++;
            i3++;
        }
        if (i3 == 0) {
            v52Var = qz3.x;
        } else if (i3 != 1) {
            v52Var = v52.o(i3, objArr);
            v52Var.size();
        } else {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            v52Var = new qh4(obj);
        }
        d = v52Var;
    }

    public c96(int i) {
        EnumMap enumMap = new EnumMap(z86.class);
        this.a = enumMap;
        z86 z86Var = z86.p;
        t86 t86Var = t86.p;
        enumMap.put((EnumMap) z86Var, (z86) t86Var);
        enumMap.put((EnumMap) z86.q, (z86) t86Var);
        this.b = i;
    }

    public static String a(int i) {
        return i != -30 ? i != -20 ? i != -10 ? i != 0 ? i != 30 ? i != 90 ? i != 100 ? "OTHER" : "UNKNOWN" : "REMOTE_CONFIG" : "1P_INIT" : "1P_API" : "MANIFEST" : "API" : "TCF";
    }

    public static c96 b(int i, Bundle bundle) {
        if (bundle == null) {
            return new c96(i);
        }
        EnumMap enumMap = new EnumMap(z86.class);
        for (z86 z86Var : w86.STORAGE.o) {
            enumMap.put((EnumMap) z86Var, (z86) d(bundle.getString(z86Var.o)));
        }
        return new c96(enumMap, i);
    }

    public static c96 c(int i, String str) {
        EnumMap enumMap = new EnumMap(z86.class);
        z86[] z86VarArr = w86.STORAGE.o;
        for (int i2 = 0; i2 < z86VarArr.length; i2++) {
            String str2 = str == null ? "" : str;
            z86 z86Var = z86VarArr[i2];
            int i3 = i2 + 2;
            if (i3 < str2.length()) {
                enumMap.put((EnumMap) z86Var, (z86) e(str2.charAt(i3)));
            } else {
                enumMap.put((EnumMap) z86Var, (z86) t86.p);
            }
        }
        return new c96(enumMap, i);
    }

    public static t86 d(String str) {
        t86 t86Var = t86.p;
        return str == null ? t86Var : str.equals("granted") ? t86.s : str.equals("denied") ? t86.r : t86Var;
    }

    public static t86 e(char c2) {
        return c2 != '+' ? c2 != '0' ? c2 != '1' ? t86.p : t86.s : t86.r : t86.q;
    }

    public static char h(t86 t86Var) {
        if (t86Var == null) {
            return '-';
        }
        int ordinal = t86Var.ordinal();
        if (ordinal == 1) {
            return '+';
        }
        if (ordinal != 2) {
            return ordinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static boolean l(int i, int i2) {
        int i3 = -30;
        if (i == -20) {
            if (i2 == -30) {
                return true;
            }
            i = -20;
        }
        if (i != -30) {
            i3 = i;
        } else if (i2 == -20) {
            return true;
        }
        return i3 == i2 || i < i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c96) {
            c96 c96Var = (c96) obj;
            z86[] z86VarArr = w86.STORAGE.o;
            int length = z86VarArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    z86 z86Var = z86VarArr[i];
                    if (this.a.get(z86Var) != c96Var.a.get(z86Var)) {
                        break;
                    }
                    i++;
                } else if (this.b == c96Var.b) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String f() {
        int ordinal;
        StringBuilder sb = new StringBuilder("G1");
        for (z86 z86Var : w86.STORAGE.o) {
            t86 t86Var = (t86) this.a.get(z86Var);
            char c2 = '-';
            if (t86Var != null && (ordinal = t86Var.ordinal()) != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        c2 = '0';
                    } else if (ordinal != 3) {
                    }
                }
                c2 = '1';
            }
            sb.append(c2);
        }
        return sb.toString();
    }

    public final String g() {
        StringBuilder sb = new StringBuilder("G1");
        for (z86 z86Var : w86.STORAGE.o) {
            sb.append(h((t86) this.a.get(z86Var)));
        }
        return sb.toString();
    }

    public final int hashCode() {
        Iterator it = this.a.values().iterator();
        int i = this.b * 17;
        while (it.hasNext()) {
            i = (i * 31) + ((t86) it.next()).hashCode();
        }
        return i;
    }

    public final boolean i(z86 z86Var) {
        return ((t86) this.a.get(z86Var)) != t86.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.c96 j(defpackage.c96 r9) {
        /*
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<z86> r1 = defpackage.z86.class
            r0.<init>(r1)
            w86 r1 = defpackage.w86.STORAGE
            z86[] r1 = r1.o
            int r2 = r1.length
            r3 = 0
        Ld:
            if (r3 >= r2) goto L48
            r4 = r1[r3]
            java.util.EnumMap r5 = r8.a
            java.lang.Object r5 = r5.get(r4)
            t86 r5 = (defpackage.t86) r5
            java.util.EnumMap r6 = r9.a
            java.lang.Object r6 = r6.get(r4)
            t86 r6 = (defpackage.t86) r6
            if (r5 != 0) goto L24
            goto L31
        L24:
            if (r6 == 0) goto L40
            t86 r7 = defpackage.t86.p
            if (r5 != r7) goto L2b
            goto L31
        L2b:
            if (r6 == r7) goto L40
            t86 r7 = defpackage.t86.q
            if (r5 != r7) goto L33
        L31:
            r5 = r6
            goto L40
        L33:
            if (r6 == r7) goto L40
            t86 r7 = defpackage.t86.r
            if (r5 == r7) goto L3f
            if (r6 != r7) goto L3c
            goto L3f
        L3c:
            t86 r5 = defpackage.t86.s
            goto L40
        L3f:
            r5 = r7
        L40:
            if (r5 == 0) goto L45
            r0.put(r4, r5)
        L45:
            int r3 = r3 + 1
            goto Ld
        L48:
            c96 r8 = new c96
            r9 = 100
            r8.<init>(r0, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c96.j(c96):c96");
    }

    public final c96 k(c96 c96Var) {
        EnumMap enumMap = new EnumMap(z86.class);
        for (z86 z86Var : w86.STORAGE.o) {
            t86 t86Var = (t86) this.a.get(z86Var);
            if (t86Var == t86.p) {
                t86Var = (t86) c96Var.a.get(z86Var);
            }
            if (t86Var != null) {
                enumMap.put((EnumMap) z86Var, (z86) t86Var);
            }
        }
        return new c96(enumMap, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(a(this.b));
        for (z86 z86Var : w86.STORAGE.o) {
            sb.append(',');
            sb.append(z86Var.o);
            sb.append('=');
            t86 t86Var = (t86) this.a.get(z86Var);
            if (t86Var == null) {
                t86Var = t86.p;
            }
            sb.append(t86Var);
        }
        return sb.toString();
    }

    public c96(EnumMap enumMap, int i) {
        EnumMap enumMap2 = new EnumMap(z86.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
        this.b = i;
    }
}
