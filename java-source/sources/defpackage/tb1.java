package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tb1 implements l63, r44 {
    public final mp a;
    public final pp b;
    public final float c;
    public final ok0 d;
    public final float e;
    public final rb1 f;

    public tb1(mp mpVar, pp ppVar, float f, ok0 ok0Var, float f2, rb1 rb1Var) {
        this.a = mpVar;
        this.b = ppVar;
        this.c = f;
        this.d = ok0Var;
        this.e = f2;
        this.f = rb1Var;
    }

    public static int k(List list, int i, int i2, int i3, rb1 rb1Var) {
        boolean z;
        boolean z2;
        long a = o82.a(0, 0);
        if (!list.isEmpty()) {
            int i4 = Integer.MAX_VALUE;
            xm0 xm0Var = new xm0(rb1Var, pd0.a(0, i, 0, Integer.MAX_VALUE), i2, i3);
            d33 d33Var = (d33) v70.x0(0, list);
            int j0 = d33Var != null ? d33Var.j0(i) : 0;
            int V = d33Var != null ? d33Var.V(j0) : 0;
            boolean z3 = true;
            if (list.size() > 1) {
                z = true;
            } else {
                z = true;
                z3 = false;
            }
            int i5 = 0;
            if (xm0Var.c(z3, 0, o82.a(i, Integer.MAX_VALUE), d33Var == null ? null : new o82(o82.a(V, j0)), 0, 0, 0, false, false).b) {
                rb1Var.getClass();
                a = a;
            } else {
                int size = list.size();
                int i6 = i;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i9 >= size) {
                        break;
                    }
                    int i12 = i6 - V;
                    int i13 = i9 + 1;
                    int max = Math.max(i8, j0);
                    d33 d33Var2 = (d33) v70.x0(i13, list);
                    j0 = d33Var2 != null ? d33Var2.j0(i) : 0;
                    int V2 = d33Var2 != null ? d33Var2.V(j0) + i2 : 0;
                    if (i9 + 2 < list.size()) {
                        i9 = i13;
                        z2 = z;
                    } else {
                        i9 = i13;
                        z2 = false;
                    }
                    int i14 = i9 - i11;
                    int i15 = i7;
                    int i16 = V2;
                    ob1 c = xm0Var.c(z2, i14, o82.a(i12, i4), d33Var2 == null ? null : new o82(o82.a(V2, j0)), i15, i5, max, false, false);
                    if (c.a) {
                        int i17 = max + i3 + i5;
                        xm0Var.b(c, d33Var2 != null, i15, i17, i12, i14);
                        int i18 = i16 - i2;
                        i7 = i15 + 1;
                        if (c.b) {
                            i10 = i9;
                            i5 = i17;
                            break;
                        }
                        i6 = i;
                        i11 = i9;
                        V = i18;
                        i5 = i17;
                        i8 = 0;
                    } else {
                        V = i16;
                        i6 = i12;
                        i7 = i15;
                        i8 = max;
                    }
                    i10 = i9;
                    i4 = Integer.MAX_VALUE;
                    z = true;
                }
                a = o82.a(i5 - i3, i10);
            }
        }
        return (int) (a >> 32);
    }

    @Override // defpackage.l63
    public final int a(q92 q92Var, List list, int i) {
        List list2 = (List) v70.x0(1, list);
        d33 d33Var = list2 != null ? (d33) v70.w0(list2) : null;
        List list3 = (List) v70.x0(2, list);
        d33 d33Var2 = list3 != null ? (d33) v70.w0(list3) : null;
        long b = pd0.b(0, i, 0, 0, 13);
        rb1 rb1Var = this.f;
        rb1Var.a(d33Var, d33Var2, b);
        List list4 = (List) v70.w0(list);
        if (list4 == null) {
            list4 = s31.o;
        }
        return k(list4, i, q92Var.d0(this.c), q92Var.d0(this.e), rb1Var);
    }

    @Override // defpackage.l63
    public final int b(q92 q92Var, List list, int i) {
        List list2 = (List) v70.x0(1, list);
        d33 d33Var = list2 != null ? (d33) v70.w0(list2) : null;
        List list3 = (List) v70.x0(2, list);
        this.f.a(d33Var, list3 != null ? (d33) v70.w0(list3) : null, pd0.b(0, 0, 0, i, 7));
        List list4 = (List) v70.w0(list);
        if (list4 == null) {
            list4 = s31.o;
        }
        int d0 = q92Var.d0(this.c);
        int size = list4.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 < size) {
            int g0 = ((d33) list4.get(i2)).g0(i) + d0;
            int i6 = i2 + 1;
            if (i6 - i4 == Integer.MAX_VALUE || i6 == list4.size()) {
                i3 = Math.max(i3, (i5 + g0) - d0);
                i4 = i2;
                i5 = 0;
            } else {
                i5 += g0;
            }
            i2 = i6;
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03c4 A[LOOP:1: B:102:0x03c2->B:103:0x03c4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0287 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.l63
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.j33 c(defpackage.k33 r53, java.util.List r54, long r55) {
        /*
            Method dump skipped, instructions count: 1189
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb1.c(k33, java.util.List, long):j33");
    }

    @Override // defpackage.l63
    public final int d(q92 q92Var, List list, int i) {
        List list2 = (List) v70.x0(1, list);
        d33 d33Var = list2 != null ? (d33) v70.w0(list2) : null;
        List list3 = (List) v70.x0(2, list);
        d33 d33Var2 = list3 != null ? (d33) v70.w0(list3) : null;
        long b = pd0.b(0, i, 0, 0, 13);
        rb1 rb1Var = this.f;
        rb1Var.a(d33Var, d33Var2, b);
        List list4 = (List) v70.w0(list);
        if (list4 == null) {
            list4 = s31.o;
        }
        return k(list4, i, q92Var.d0(this.c), q92Var.d0(this.e), rb1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l63
    public final int e(q92 q92Var, List list, int i) {
        int i2;
        int[] iArr;
        rb1 rb1Var;
        int[] iArr2;
        o82 o82Var;
        List list2;
        long a;
        int i3;
        int i4;
        int i5;
        int i6 = i;
        int i7 = 1;
        List list3 = (List) v70.x0(1, list);
        d33 d33Var = list3 != null ? (d33) v70.w0(list3) : null;
        char c = 2;
        List list4 = (List) v70.x0(2, list);
        this.f.a(d33Var, list4 != null ? (d33) v70.w0(list4) : null, pd0.b(0, 0, 0, i6, 7));
        List list5 = (List) v70.w0(list);
        if (list5 == null) {
            list5 = s31.o;
        }
        int d0 = q92Var.d0(this.c);
        int d02 = q92Var.d0(this.e);
        long a2 = o82.a(0, 0);
        if (list5.isEmpty()) {
            return 0;
        }
        int size = list5.size();
        int[] iArr3 = new int[size];
        int size2 = list5.size();
        int[] iArr4 = new int[size2];
        List list6 = list5;
        int size3 = list6.size();
        int i8 = 0;
        while (i8 < size3) {
            d33 d33Var2 = (d33) list5.get(i8);
            char c2 = c;
            int V = d33Var2.V(i6);
            iArr3[i8] = V;
            iArr4[i8] = d33Var2.j0(V);
            i8++;
            c = c2;
        }
        int size4 = list5.size();
        rb1 rb1Var2 = this.f;
        if (Integer.MAX_VALUE < size4) {
            rb1Var2.getClass();
        }
        if (Integer.MAX_VALUE >= list5.size()) {
            rb1Var2.getClass();
        }
        int min = Math.min(Integer.MAX_VALUE, list5.size());
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += iArr3[i10];
        }
        int size5 = ((list5.size() - 1) * d0) + i9;
        if (size2 == 0) {
            kp.u();
            return 0;
        }
        int i11 = iArr4[0];
        int i12 = size2 - 1;
        if (1 <= i12) {
            int i13 = 1;
            i2 = 0;
            while (true) {
                int i14 = iArr4[i13];
                if (i11 < i14) {
                    i11 = i14;
                }
                if (i13 == i12) {
                    break;
                }
                i13++;
            }
        } else {
            i2 = 0;
        }
        if (size == 0) {
            kp.u();
            return 0;
        }
        int i15 = iArr3[i2];
        int i16 = size - 1;
        if (1 <= i16) {
            int i17 = 1;
            while (true) {
                int i18 = iArr3[i17];
                if (i15 < i18) {
                    i15 = i18;
                }
                if (i17 == i16) {
                    break;
                }
                i17++;
            }
        }
        int i19 = size5;
        while (i15 <= i19 && i11 != i6) {
            int i20 = (i15 + i19) / 2;
            if (list5.isEmpty()) {
                list2 = list5;
                iArr2 = iArr3;
                a = a2;
                iArr = iArr4;
                rb1Var = rb1Var2;
            } else {
                int i21 = i2;
                iArr = iArr4;
                rb1Var = rb1Var2;
                xm0 xm0Var = new xm0(rb1Var, pd0.a(i21, i20, i21, Integer.MAX_VALUE), d0, d02);
                d33 d33Var3 = (d33) v70.x0(i21, list5);
                int i22 = d33Var3 != null ? iArr[i21] : i21;
                int i23 = d33Var3 != null ? iArr3[i21] : 0;
                boolean z = list5.size() > i7 ? i7 : 0;
                long a3 = o82.a(i20, Integer.MAX_VALUE);
                if (d33Var3 == null) {
                    iArr2 = iArr3;
                    o82Var = null;
                } else {
                    iArr2 = iArr3;
                    o82Var = new o82(o82.a(i23, i22));
                }
                int i24 = 0;
                int i25 = 0;
                if (xm0Var.c(z, 0, a3, o82Var, 0, 0, 0, false, false).b) {
                    rb1Var.getClass();
                    list2 = list5;
                    a = a2;
                } else {
                    int size6 = list6.size();
                    int i26 = i20;
                    int i27 = i23;
                    int i28 = 0;
                    int i29 = 0;
                    int i30 = 0;
                    int i31 = i22;
                    int i32 = 0;
                    while (true) {
                        if (i30 >= size6) {
                            list2 = list5;
                            break;
                        }
                        int i33 = i26 - i27;
                        int i34 = size6;
                        int i35 = i30 + 1;
                        int max = Math.max(i28, i31);
                        d33 d33Var4 = (d33) v70.x0(i35, list5);
                        i31 = d33Var4 != null ? iArr[i35] : 0;
                        if (d33Var4 != null) {
                            i3 = i35;
                            i4 = iArr2[i35] + d0;
                        } else {
                            i3 = i35;
                            i4 = 0;
                        }
                        list2 = list5;
                        int i36 = i3 - i29;
                        ob1 c3 = xm0Var.c(i30 + 2 < list2.size(), i36, o82.a(i33, Integer.MAX_VALUE), d33Var4 == null ? null : new o82(o82.a(i4, i31)), i24, i25, max, false, false);
                        if (c3.a) {
                            int i37 = max + d02 + i25;
                            int i38 = i24;
                            xm0Var.b(c3, d33Var4 != null, i38, i37, i33, i36);
                            int i39 = i4 - d0;
                            i24 = i38 + 1;
                            if (c3.b) {
                                i25 = i37;
                                i32 = i3;
                                break;
                            }
                            i27 = i39;
                            i26 = i20;
                            i25 = i37;
                            i5 = i3;
                            i28 = 0;
                        } else {
                            i27 = i4;
                            i26 = i33;
                            i28 = max;
                            i5 = i29;
                        }
                        i29 = i5;
                        size6 = i34;
                        i30 = i3;
                        i32 = i30;
                        list5 = list2;
                    }
                    a = o82.a(i25 - d02, i32);
                }
            }
            i11 = (int) (a >> 32);
            int i40 = (int) (a & 4294967295L);
            i6 = i;
            if (i11 > i6 || i40 < min) {
                i15 = i20 + 1;
                if (i15 > i19) {
                    return i15;
                }
            } else {
                if (i11 >= i6) {
                    return i20;
                }
                i19 = i20 - 1;
            }
            size5 = i20;
            iArr3 = iArr2;
            rb1Var2 = rb1Var;
            iArr4 = iArr;
            list5 = list2;
            i7 = 1;
            i2 = 0;
        }
        return size5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tb1)) {
            return false;
        }
        tb1 tb1Var = (tb1) obj;
        return this.a.equals(tb1Var.a) && this.b.equals(tb1Var.b) && ey0.b(this.c, tb1Var.c) && this.d.equals(tb1Var.d) && ey0.b(this.e, tb1Var.e) && x92.j(this.f, tb1Var.f);
    }

    @Override // defpackage.r44
    public final void f(int i, int[] iArr, int[] iArr2, k33 k33Var) {
        this.a.i(k33Var, i, iArr, k33Var.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.r44
    public final long g(int i, int i2, int i3, boolean z) {
        u44 u44Var = t44.a;
        return !z ? pd0.a(i, i2, 0, i3) : e44.E(i, i2, 0, i3);
    }

    @Override // defpackage.r44
    public final int h(ar3 ar3Var) {
        return ar3Var.n0();
    }

    public final int hashCode() {
        return this.f.hashCode() + ru3.c(Integer.MAX_VALUE, ru3.c(Integer.MAX_VALUE, ge.c(this.e, ge.c(-1.0f, ge.c(this.c, (this.b.hashCode() + ((this.a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31), 31), 31), 31), 31);
    }

    @Override // defpackage.r44
    public final int i(ar3 ar3Var) {
        return ar3Var.q0();
    }

    @Override // defpackage.r44
    public final j33 j(final ar3[] ar3VarArr, k33 k33Var, final int[] iArr, int i, final int i2, final int[] iArr2, final int i3, final int i4, final int i5) {
        final pk2 pk2Var = pk2.o;
        return k33Var.z0(i, i2, t31.o, new bg1() { // from class: sb1
            @Override // defpackage.bg1
            public final Object k(Object obj) {
                zq3 zq3Var = (zq3) obj;
                int[] iArr3 = iArr2;
                int i6 = iArr3 != null ? iArr3[i3] : 0;
                int i7 = i4;
                for (int i8 = i7; i8 < i5; i8++) {
                    ar3 ar3Var = ar3VarArr[i8];
                    ar3Var.getClass();
                    ar3Var.k();
                    ok0 ok0Var = this.d;
                    zq3.i(zq3Var, ar3Var, iArr[i8 - i7], Math.round((1.0f - 1.0f) * ((i2 - ar3Var.n0()) / 2.0f)) + i6);
                }
                return t45.a;
            }
        });
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.a + ", verticalArrangement=" + this.b + ", mainAxisSpacing=" + ey0.c(this.c) + ", crossAxisAlignment=" + this.d + ", crossAxisArrangementSpacing=" + ey0.c(this.e) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.f + ")";
    }
}
