package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class ps3 implements yb4, q20 {
    public final String a;
    public final vh1 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final yl2 i;
    public final yl2 j;
    public final yl2 k;

    /* JADX WARN: Multi-variable type inference failed */
    public ps3(String str, vh1 vh1Var, int i) {
        this.a = str;
        this.b = vh1Var;
        this.c = i;
        String[] strArr = new String[i];
        final byte b = 0;
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.g = new boolean[i3];
        this.h = t31.o;
        zf1 zf1Var = new zf1(this) { // from class: os3
            public final /* synthetic */ ps3 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b2 = b;
                ps3 ps3Var = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        return ps3Var.b.a();
                    default:
                        yb4[] yb4VarArr = (yb4[]) ps3Var.j.getValue();
                        yb4VarArr.getClass();
                        int hashCode = (ps3Var.b().hashCode() * 31) + Arrays.hashCode(yb4VarArr);
                        int d = ps3Var.d();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (d > 0) {
                                int i6 = d - 1;
                                int i7 = i4 * 31;
                                String b3 = ps3Var.j(ps3Var.d() - d).b();
                                if (b3 != null) {
                                    i5 = b3.hashCode();
                                }
                                i4 = i7 + i5;
                                d = i6;
                            } else {
                                int d2 = ps3Var.d();
                                int i8 = 1;
                                while (true) {
                                    if (!(d2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = d2 - 1;
                                    int i10 = i8 * 31;
                                    j46 c = ps3Var.j(ps3Var.d() - d2).c();
                                    i8 = i10 + (c != null ? c.hashCode() : 0);
                                    d2 = i9;
                                }
                            }
                        }
                }
            }
        };
        kp2 kp2Var = kp2.o;
        this.i = e44.K(kp2Var, zf1Var);
        this.j = e44.K(kp2Var, new sr3(this));
        final byte b2 = 1;
        this.k = e44.K(kp2Var, new zf1(this) { // from class: os3
            public final /* synthetic */ ps3 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b2;
                ps3 ps3Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        return ps3Var.b.a();
                    default:
                        yb4[] yb4VarArr = (yb4[]) ps3Var.j.getValue();
                        yb4VarArr.getClass();
                        int hashCode = (ps3Var.b().hashCode() * 31) + Arrays.hashCode(yb4VarArr);
                        int d = ps3Var.d();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (d > 0) {
                                int i6 = d - 1;
                                int i7 = i4 * 31;
                                String b3 = ps3Var.j(ps3Var.d() - d).b();
                                if (b3 != null) {
                                    i5 = b3.hashCode();
                                }
                                i4 = i7 + i5;
                                d = i6;
                            } else {
                                int d2 = ps3Var.d();
                                int i8 = 1;
                                while (true) {
                                    if (!(d2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = d2 - 1;
                                    int i10 = i8 * 31;
                                    j46 c = ps3Var.j(ps3Var.d() - d2).c();
                                    i8 = i10 + (c != null ? c.hashCode() : 0);
                                    d2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // defpackage.yb4
    public final int a(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.yb4
    public final String b() {
        return this.a;
    }

    @Override // defpackage.yb4
    public final j46 c() {
        return uo4.b;
    }

    @Override // defpackage.yb4
    public final int d() {
        return this.c;
    }

    @Override // defpackage.yb4
    public final String e(int i) {
        return this.e[i];
    }

    public boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof ps3) {
            yb4 yb4Var = (yb4) obj;
            if (this.a.equals(yb4Var.b()) && Arrays.equals((yb4[]) this.j.getValue(), (yb4[]) ((ps3) obj).j.getValue())) {
                int d = yb4Var.d();
                byte b = this.c;
                if (b == d) {
                    for (0; i < b; i + 1) {
                        i = (x92.j(j(i).b(), yb4Var.j(i).b()) && x92.j(j(i).c(), yb4Var.j(i).c())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.q20
    public final Set g() {
        return this.h.keySet();
    }

    @Override // defpackage.yb4
    public final List getAnnotations() {
        return s31.o;
    }

    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // defpackage.yb4
    public final List i(int i) {
        List list = this.f[i];
        return list == null ? s31.o : list;
    }

    @Override // defpackage.yb4
    public final yb4 j(int i) {
        return ((bd2[]) this.i.getValue())[i].c();
    }

    public final void k(String str, boolean z) {
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                hashMap.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = hashMap;
        }
    }

    public final String toString() {
        return v70.A0(b33.g0(0, d()), ", ", b() + '(', ")", new iz1(this, (byte) 23), 24);
    }
}
