package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class hl3 implements rn2 {
    public final /* synthetic */ tl3 a;
    public final /* synthetic */ li3 b;
    public final /* synthetic */ ek3 c;
    public final /* synthetic */ float d;
    public final /* synthetic */ za6 e;
    public final /* synthetic */ zf1 f;
    public final /* synthetic */ zf1 g;
    public final /* synthetic */ gy h;
    public final /* synthetic */ fy i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ vi4 k;
    public final /* synthetic */ ai0 l;

    /* JADX WARN: Multi-variable type inference failed */
    public hl3(tl3 tl3Var, li3 li3Var, ek3 ek3Var, float f, za6 za6Var, zc2 zc2Var, zf1 zf1Var, gy gyVar, fy fyVar, int i, vi4 vi4Var, ai0 ai0Var) {
        this.a = tl3Var;
        this.b = li3Var;
        this.c = ek3Var;
        this.d = f;
        this.e = za6Var;
        this.f = zc2Var;
        this.g = zf1Var;
        this.h = gyVar;
        this.i = fyVar;
        this.j = i;
        this.k = vi4Var;
        this.l = ai0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v55 */
    @Override // defpackage.rn2
    public final j33 a(sn2 sn2Var, long j) {
        int d0;
        int d02;
        int i;
        int i2;
        li3 li3Var;
        int i3;
        li3 li3Var2;
        int i4;
        int i5;
        li3 li3Var3;
        int i6;
        gy gyVar;
        w83 w83Var;
        fy fyVar;
        tl3 tl3Var;
        int i7;
        int i8;
        int i9;
        int i10;
        long j2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        m33 m33Var;
        int i21;
        int i22;
        rp rpVar;
        int i23;
        int i24;
        ArrayList arrayList;
        int i25;
        int i26;
        int i27;
        List list;
        List list2;
        int i28;
        int i29;
        int i30;
        li3 li3Var4;
        hp4 hp4Var;
        rp rpVar2;
        int i31;
        int i32;
        ArrayList arrayList2;
        List list3;
        ArrayList arrayList3;
        ?? arrayList4;
        ?? arrayList5;
        List list4;
        int i33;
        vi4 vi4Var;
        int i34;
        int i35;
        int i36;
        ArrayList arrayList6;
        m33 m33Var2;
        il3 il3Var;
        sn2 sn2Var2;
        int[] iArr;
        int i37;
        int i38;
        li3 li3Var5;
        int i39;
        fy fyVar2;
        gy gyVar2;
        m33 m33Var3;
        long j3;
        ArrayList arrayList7;
        int i40;
        int i41;
        int i42;
        r73 r73Var;
        rp rpVar3;
        hl3 hl3Var = this;
        hp4 hp4Var2 = sn2Var.p;
        tl3 tl3Var2 = hl3Var.a;
        tl3Var2.B.getValue();
        li3 li3Var6 = hl3Var.b;
        li3 li3Var7 = li3.o;
        boolean z = li3Var6 == li3Var7;
        o35.x(j, z ? li3Var7 : li3.p);
        pk2 pk2Var = pk2.o;
        ek3 ek3Var = hl3Var.c;
        if (z) {
            d0 = hp4Var2.d0(ek3Var.a(hp4Var2.getLayoutDirection()));
        } else {
            pk2 layoutDirection = hp4Var2.getLayoutDirection();
            d0 = hp4Var2.d0(layoutDirection == pk2Var ? ek3Var.a(layoutDirection) : ek3Var.b(layoutDirection));
        }
        if (z) {
            d02 = hp4Var2.d0(ek3Var.b(hp4Var2.getLayoutDirection()));
        } else {
            pk2 layoutDirection2 = hp4Var2.getLayoutDirection();
            d02 = hp4Var2.d0(layoutDirection2 == pk2Var ? ek3Var.b(layoutDirection2) : ek3Var.a(layoutDirection2));
        }
        int d03 = hp4Var2.d0(ek3Var.d());
        int d04 = hp4Var2.d0(ek3Var.c()) + d03;
        int i43 = d0 + d02;
        int i44 = z ? d04 : i43;
        if (z) {
            d02 = d03;
        } else if (!z) {
            d02 = d0;
        }
        int i45 = i44 - d02;
        boolean z2 = z;
        long i46 = pd0.i(-i43, -d04, j);
        tl3Var2.n = sn2Var;
        int d05 = hp4Var2.d0(hl3Var.d);
        int g = z2 ? od0.g(j) - d04 : od0.h(j) - i43;
        long j4 = (d0 << 32) | (d03 & 4294967295L);
        hl3Var.e.getClass();
        int i47 = g < 0 ? 0 : g;
        int h = li3Var6 == li3Var7 ? od0.h(i46) : i47;
        if (li3Var6 != li3Var7) {
            i = g;
            i2 = od0.g(i46);
        } else {
            i = g;
            i2 = i47;
        }
        long j5 = j4;
        pd0.b(0, h, 0, i2, 5);
        fl3 fl3Var = (fl3) hl3Var.f.a();
        int i48 = i + d02 + i45;
        vi4 vi4Var2 = hl3Var.k;
        xi4 x = x92.x();
        Object obj = null;
        bg1 e = x != null ? x.e() : null;
        xi4 I = x92.I(x);
        hp4 hp4Var3 = hp4Var2;
        try {
            kl3 kl3Var = tl3Var2.d;
            int h2 = kl3Var.b.h();
            int t = d7.t(h2, fl3Var, kl3Var.e);
            if (h2 != t) {
                li3Var = li3Var7;
                kl3Var.b.i(t);
                kl3Var.f.b(h2);
            } else {
                li3Var = li3Var7;
            }
            kl3Var.b.h();
            float h3 = kl3Var.c.h();
            tl3Var2.l();
            int i49 = i47 + d05;
            int W = b33.W(vi4Var2.p(i48, i47, d02, i45) - (h3 * i49));
            x92.Z(x, I, e);
            r73 f = or4.f(fl3Var, tl3Var2.z, tl3Var2.v);
            s73 s73Var = s82.a;
            s73 s73Var2 = new s73();
            int intValue = ((Number) hl3Var.g.a()).intValue();
            w83 w83Var2 = tl3Var2.A;
            if (d02 < 0) {
                k72.a("negative beforeContentPadding");
            }
            if (i45 < 0) {
                k72.a("negative afterContentPadding");
            }
            int i50 = i49 < 0 ? 0 : i49;
            fl3 fl3Var2 = fl3Var;
            ?? r1 = hl3Var.j;
            if (r1 > intValue) {
                li3Var2 = li3Var;
                i3 = intValue;
            } else {
                li3 li3Var8 = li3Var;
                i3 = r1 == true ? 1 : 0;
                li3Var2 = li3Var8;
            }
            if (li3Var6 == li3Var2) {
                i4 = W;
                i5 = od0.h(i46);
            } else {
                i4 = W;
                i5 = i47;
            }
            if (li3Var6 != li3Var2) {
                li3Var3 = li3Var2;
                i6 = od0.g(i46);
            } else {
                li3Var3 = li3Var2;
                i6 = i47;
            }
            long b = pd0.b(0, i5, 0, i6, 5);
            t31 t31Var = t31.o;
            vi4 vi4Var3 = hl3Var.k;
            int i51 = i50;
            ai0 ai0Var = hl3Var.l;
            if (intValue <= 0) {
                il3Var = new il3(i47, d05, i45, li3Var6, -d02, i + i45, i3, vi4Var3, hp4Var3.z0(pd0.g(od0.j(i46) + i43, j), pd0.f(od0.i(i46) + d04, j), t31Var, new tf2((byte) 16)), ai0Var, sn2Var, b);
                sn2Var2 = sn2Var;
                tl3Var = tl3Var2;
            } else {
                int i52 = 0;
                tl3 tl3Var3 = tl3Var2;
                long j6 = b;
                int i53 = d05;
                int i54 = i45;
                int i55 = i3;
                while (t > 0 && i4 > 0) {
                    t--;
                    i4 -= i51;
                }
                int i56 = i4 * (-1);
                if (t >= intValue) {
                    t = intValue - 1;
                    i56 = 0;
                }
                int i57 = t;
                rp rpVar4 = new rp();
                int i58 = -d02;
                int i59 = i58 + (i53 < 0 ? i53 : 0);
                int i60 = i56 + i59;
                int i61 = 0;
                while (true) {
                    gyVar = hl3Var.h;
                    w83Var = w83Var2;
                    fyVar = hl3Var.i;
                    if (i60 >= 0 || i57 <= 0) {
                        break;
                    }
                    i57--;
                    int i62 = d02;
                    int i63 = i47;
                    r73 r73Var2 = f;
                    int i64 = intValue;
                    int i65 = i52;
                    long j7 = j5;
                    fl3 fl3Var3 = fl3Var2;
                    m33 u = d7.u(sn2Var, i57, j6, fl3Var3, j7, li3Var6, fyVar, gyVar, hp4Var3.getLayoutDirection(), i63, s73Var2);
                    i47 = i63;
                    rpVar4.add(i65, u);
                    i61 = Math.max(i61, u.i);
                    i60 += i51;
                    fl3Var2 = fl3Var3;
                    j5 = j7;
                    i54 = i54;
                    intValue = i64;
                    d02 = i62;
                    i53 = i53;
                    f = r73Var2;
                    w83Var2 = w83Var;
                    i55 = i55;
                    t31Var = t31Var;
                    tl3Var3 = tl3Var3;
                    i52 = i65;
                    hl3Var = this;
                }
                t31 t31Var2 = t31Var;
                int i66 = i53;
                tl3Var = tl3Var3;
                r73 r73Var3 = f;
                int i67 = intValue;
                int i68 = i55;
                li3 li3Var9 = li3Var6;
                fy fyVar3 = fyVar;
                gy gyVar3 = gyVar;
                int i69 = d02;
                int i70 = i52;
                long j8 = j5;
                fl3 fl3Var4 = fl3Var2;
                li3 li3Var10 = li3Var3;
                int i71 = i54;
                int i72 = i61;
                if (i60 < i59) {
                    i60 = i59;
                }
                int i73 = i60 - i59;
                int i74 = i + i71;
                int i75 = i74 < 0 ? i70 : i74;
                int i76 = -i73;
                int i77 = i70;
                int i78 = i72;
                int i79 = i57;
                while (i70 < rpVar4.q) {
                    if (i76 >= i75) {
                        rpVar4.d(i70);
                        i77 = 1;
                    } else {
                        i79++;
                        i76 += i51;
                        i70++;
                    }
                }
                int i80 = i76;
                int i81 = i67;
                int i82 = i73;
                int i83 = i71;
                int i84 = i79;
                ?? r16 = i77;
                rp rpVar5 = rpVar4;
                while (true) {
                    if (i84 >= i81) {
                        i7 = i80;
                        i8 = i81;
                        i9 = i83;
                        i10 = i78;
                        j2 = j6;
                        i11 = i;
                        break;
                    }
                    if (i80 >= i75 && i80 > 0 && !rpVar5.isEmpty()) {
                        i7 = i80;
                        i8 = i81;
                        i9 = i83;
                        i11 = i;
                        i10 = i78;
                        j2 = j6;
                        break;
                    }
                    int i85 = i75;
                    int i86 = i81;
                    int i87 = i83;
                    int i88 = i80;
                    int i89 = i;
                    int i90 = i78;
                    long j9 = j6;
                    int i91 = i84;
                    rp rpVar6 = rpVar5;
                    m33 u2 = d7.u(sn2Var, i91, j9, fl3Var4, j8, li3Var9, fyVar3, gyVar3, hp4Var3.getLayoutDirection(), i47, s73Var2);
                    int i92 = i86 - 1;
                    int i93 = i88 + (i91 == i92 ? i47 : i51);
                    if (i93 > i59 || i91 == i92) {
                        int max = Math.max(i90, u2.i);
                        rpVar3 = rpVar6;
                        rpVar3.addLast(u2);
                        i78 = max;
                    } else {
                        i82 -= i51;
                        i57 = i91 + 1;
                        i78 = i90;
                        rpVar3 = rpVar6;
                        r16 = 1;
                    }
                    i84 = i91 + 1;
                    rpVar5 = rpVar3;
                    i80 = i93;
                    j6 = j9;
                    i75 = i85;
                    i83 = i87;
                    i = i89;
                    i81 = i86;
                    r16 = r16;
                }
                if (i7 < i11) {
                    int i94 = i11 - i7;
                    int i95 = i7 + i94;
                    int i96 = i10;
                    int i97 = i82 - i94;
                    int i98 = i69;
                    while (i97 < i98 && i57 > 0) {
                        i57--;
                        m33 u3 = d7.u(sn2Var, i57, j2, fl3Var4, j8, li3Var9, fyVar3, gyVar3, hp4Var3.getLayoutDirection(), i47, s73Var2);
                        rpVar5.add(0, u3);
                        i96 = Math.max(i96, u3.i);
                        i97 += i51;
                        i98 = i98;
                        i84 = i84;
                    }
                    i12 = i84;
                    i13 = i98;
                    int i99 = i97;
                    int i100 = i96;
                    if (i99 < 0) {
                        i14 = i100;
                        i16 = i95 + i99;
                        i15 = 0;
                    } else {
                        i14 = i100;
                        i16 = i95;
                        i15 = i99;
                    }
                } else {
                    i12 = i84;
                    i13 = i69;
                    i14 = i10;
                    i15 = i82;
                    i16 = i7;
                }
                if (i15 < 0) {
                    k72.a("invalid currentFirstPageScrollOffset");
                }
                int i101 = -i15;
                m33 m33Var4 = (m33) rpVar5.first();
                int i102 = i16;
                int i103 = i66;
                if (i13 > 0 || i103 < 0) {
                    int i104 = i15;
                    int b2 = rpVar5.b();
                    m33 m33Var5 = m33Var4;
                    int i105 = i104;
                    i17 = i101;
                    int i106 = 0;
                    while (i106 < b2 && i105 != 0) {
                        i18 = i103;
                        int i107 = i51;
                        if (i107 > i105) {
                            i51 = i107;
                            break;
                        }
                        i51 = i107;
                        i19 = 1;
                        if (i106 == rpVar5.b() - 1) {
                            break;
                        }
                        i105 -= i51;
                        i106++;
                        m33Var5 = (m33) rpVar5.get(i106);
                        i103 = i18;
                    }
                    i18 = i103;
                    i19 = 1;
                    i20 = i105;
                    m33Var4 = m33Var5;
                } else {
                    i17 = i101;
                    i18 = i103;
                    i19 = 1;
                    i20 = i15;
                }
                int max2 = Math.max(0, i57 - i68);
                int i108 = i57 - 1;
                if (max2 <= i108) {
                    ArrayList arrayList8 = null;
                    rp rpVar7 = rpVar5;
                    while (true) {
                        if (arrayList8 == null) {
                            arrayList8 = new ArrayList();
                        }
                        i22 = i20;
                        arrayList = arrayList8;
                        m33Var = m33Var4;
                        i21 = i11;
                        rpVar = rpVar7;
                        i23 = i68;
                        i24 = max2;
                        arrayList.add(d7.u(sn2Var, i108, j2, fl3Var4, j8, li3Var9, fyVar3, gyVar3, hp4Var3.getLayoutDirection(), i47, s73Var2));
                        if (i108 == i24) {
                            break;
                        }
                        i108--;
                        max2 = i24;
                        i68 = i23;
                        m33Var4 = m33Var;
                        rpVar7 = rpVar;
                        i11 = i21;
                        arrayList8 = arrayList;
                        i20 = i22;
                    }
                } else {
                    m33Var = m33Var4;
                    i21 = i11;
                    i22 = i20;
                    rpVar = rpVar5;
                    i23 = i68;
                    i24 = max2;
                    arrayList = null;
                }
                r73 r73Var4 = r73Var3;
                int[] iArr2 = r73Var4.a;
                int i109 = r73Var4.b;
                ArrayList arrayList9 = arrayList;
                int i110 = 0;
                while (i110 < i109) {
                    int[] iArr3 = iArr2;
                    int i111 = iArr3[i110];
                    if (i111 < i24) {
                        if (arrayList9 == null) {
                            arrayList9 = new ArrayList();
                        }
                        i41 = i24;
                        ArrayList arrayList10 = arrayList9;
                        i42 = i110;
                        i40 = i109;
                        r73Var = r73Var4;
                        arrayList10.add(d7.u(sn2Var, i111, j2, fl3Var4, j8, li3Var9, fyVar3, gyVar3, hp4Var3.getLayoutDirection(), i47, s73Var2));
                        arrayList9 = arrayList10;
                    } else {
                        i40 = i109;
                        i41 = i24;
                        i42 = i110;
                        r73Var = r73Var4;
                    }
                    r73 r73Var5 = r73Var;
                    i110 = i42 + 1;
                    r73Var4 = r73Var5;
                    iArr2 = iArr3;
                    i24 = i41;
                    i109 = i40;
                }
                r73 r73Var6 = r73Var4;
                s31 s31Var = s31.o;
                List list5 = arrayList9 == null ? s31Var : arrayList9;
                List list6 = list5;
                int size = list6.size();
                int i112 = i14;
                int i113 = 0;
                while (i113 < size) {
                    i112 = Math.max(i112, ((m33) list5.get(i113)).i);
                    i113++;
                    list5 = list5;
                }
                List list7 = list5;
                int i114 = ((m33) rpVar.last()).a;
                int min = Math.min(i23, (i8 - i114) - 1) + i114;
                int i115 = i114 + 1;
                if (i115 <= min) {
                    ArrayList arrayList11 = null;
                    while (true) {
                        if (arrayList11 == null) {
                            arrayList11 = new ArrayList();
                        }
                        i25 = i112;
                        i26 = i23;
                        i27 = min;
                        arrayList7 = arrayList11;
                        int i116 = i115;
                        arrayList7.add(d7.u(sn2Var, i116, j2, fl3Var4, j8, li3Var9, fyVar3, gyVar3, hp4Var3.getLayoutDirection(), i47, s73Var2));
                        if (i116 == i27) {
                            break;
                        }
                        i115 = i116 + 1;
                        arrayList11 = arrayList7;
                        min = i27;
                        i112 = i25;
                        i23 = i26;
                    }
                    list = arrayList7;
                } else {
                    i25 = i112;
                    i26 = i23;
                    i27 = min;
                    list = null;
                }
                int[] iArr4 = r73Var6.a;
                int i117 = r73Var6.b;
                int i118 = 0;
                while (i118 < i117) {
                    int i119 = iArr4[i118];
                    int i120 = i118;
                    if (i27 + 1 <= i119) {
                        int i121 = i8;
                        if (i119 < i121) {
                            if (list == null) {
                                list = new ArrayList();
                            }
                            int i122 = i117;
                            List list8 = list;
                            i38 = i122;
                            iArr = iArr4;
                            i37 = i121;
                            m33 u4 = d7.u(sn2Var, i119, j2, fl3Var4, j8, li3Var9, fyVar3, gyVar3, hp4Var3.getLayoutDirection(), i47, s73Var2);
                            fy fyVar4 = fyVar3;
                            li3Var5 = li3Var9;
                            i39 = i74;
                            long j10 = j2;
                            fyVar2 = fyVar4;
                            gyVar2 = gyVar3;
                            m33Var3 = m33Var;
                            j3 = j10;
                            list8.add(u4);
                            list = list8;
                            i118 = i120 + 1;
                            i8 = i37;
                            i117 = i38;
                            iArr4 = iArr;
                            m33 m33Var6 = m33Var3;
                            gyVar3 = gyVar2;
                            li3 li3Var11 = li3Var5;
                            fyVar3 = fyVar2;
                            j2 = j3;
                            i74 = i39;
                            li3Var9 = li3Var11;
                            m33Var = m33Var6;
                        } else {
                            iArr = iArr4;
                            i37 = i121;
                            i38 = i117;
                        }
                    } else {
                        iArr = iArr4;
                        i37 = i8;
                        i38 = i117;
                    }
                    fy fyVar5 = fyVar3;
                    li3Var5 = li3Var9;
                    i39 = i74;
                    long j11 = j2;
                    fyVar2 = fyVar5;
                    gyVar2 = gyVar3;
                    m33Var3 = m33Var;
                    j3 = j11;
                    i118 = i120 + 1;
                    i8 = i37;
                    i117 = i38;
                    iArr4 = iArr;
                    m33 m33Var62 = m33Var3;
                    gyVar3 = gyVar2;
                    li3 li3Var112 = li3Var5;
                    fyVar3 = fyVar2;
                    j2 = j3;
                    i74 = i39;
                    li3Var9 = li3Var112;
                    m33Var = m33Var62;
                }
                int i123 = i8;
                li3 li3Var12 = li3Var9;
                int i124 = i74;
                m33 m33Var7 = m33Var;
                long j12 = j2;
                if (list == null) {
                    list = s31Var;
                }
                List list9 = list;
                int size2 = list9.size();
                int i125 = i25;
                for (int i126 = 0; i126 < size2; i126++) {
                    i125 = Math.max(i125, ((m33) list.get(i126)).i);
                }
                int i127 = (x92.j(m33Var7, rpVar.first()) && list7.isEmpty() && list.isEmpty()) ? i19 : 0;
                int g2 = pd0.g(li3Var12 == li3Var10 ? i125 : i102, i46);
                if (li3Var12 == li3Var10) {
                    i125 = i102;
                }
                int f2 = pd0.f(i125, i46);
                int i128 = li3Var12 == li3Var10 ? f2 : g2;
                int i129 = i21;
                int i130 = i102 < Math.min(i128, i129) ? i19 : 0;
                if (i130 == 0 || i17 == 0) {
                    list2 = list9;
                    i28 = i130;
                    i29 = i17;
                } else {
                    list2 = list9;
                    i28 = i130;
                    StringBuilder sb = new StringBuilder("non-zero pagesScrollOffset=");
                    i29 = i17;
                    sb.append(i29);
                    k72.c(sb.toString());
                }
                int i131 = i29;
                ArrayList arrayList12 = new ArrayList(list.size() + list7.size() + rpVar.b());
                if (i28 != 0) {
                    if (!list7.isEmpty() || !list.isEmpty()) {
                        k72.a("No extra pages");
                    }
                    int b3 = rpVar.b();
                    int i132 = i128;
                    int[] iArr5 = new int[b3];
                    for (int i133 = 0; i133 < b3; i133++) {
                        iArr5[i133] = i47;
                    }
                    int[] iArr6 = new int[b3];
                    i32 = i127;
                    int i134 = i18;
                    np e2 = vn0.e(hp4Var3.L0(i134));
                    if (li3Var12 == li3Var10) {
                        e2.k(sn2Var, i132, iArr5, iArr6);
                        li3Var4 = li3Var12;
                        i31 = i102;
                        i18 = i134;
                        arrayList2 = arrayList12;
                        i30 = i124;
                        hp4Var = hp4Var3;
                    } else {
                        li3Var4 = li3Var12;
                        i31 = i102;
                        i18 = i134;
                        arrayList2 = arrayList12;
                        i30 = i124;
                        hp4Var = hp4Var3;
                        e2.i(sn2Var, i132, iArr5, pk2Var, iArr6);
                    }
                    w82 v0 = aq.v0(iArr6);
                    int i135 = v0.p;
                    int i136 = v0.q;
                    if ((i136 > 0 && i135 >= 0) || (i136 < 0 && i135 <= 0)) {
                        int i137 = 0;
                        while (true) {
                            int i138 = iArr6[i137];
                            rpVar2 = rpVar;
                            int i139 = i136;
                            m33 m33Var8 = (m33) rpVar2.get(i137);
                            m33Var8.b(i138, g2, f2);
                            arrayList2.add(m33Var8);
                            if (i137 == i135) {
                                break;
                            }
                            i137 += i139;
                            rpVar = rpVar2;
                            i136 = i139;
                        }
                    } else {
                        rpVar2 = rpVar;
                    }
                    list3 = list7;
                } else {
                    i30 = i124;
                    li3Var4 = li3Var12;
                    hp4Var = hp4Var3;
                    rpVar2 = rpVar;
                    i31 = i102;
                    i32 = i127;
                    arrayList2 = arrayList12;
                    int size3 = list6.size();
                    int i140 = i131;
                    for (int i141 = 0; i141 < size3; i141++) {
                        m33 m33Var9 = (m33) list7.get(i141);
                        i140 -= i49;
                        m33Var9.b(i140, g2, f2);
                        arrayList2.add(m33Var9);
                    }
                    list3 = list7;
                    int b4 = rpVar2.b();
                    int i142 = i131;
                    for (int i143 = 0; i143 < b4; i143++) {
                        m33 m33Var10 = (m33) rpVar2.get(i143);
                        m33Var10.b(i142, g2, f2);
                        arrayList2.add(m33Var10);
                        i142 += i49;
                    }
                    int size4 = list2.size();
                    for (int i144 = 0; i144 < size4; i144++) {
                        m33 m33Var11 = (m33) list.get(i144);
                        m33Var11.b(i142, g2, f2);
                        arrayList2.add(m33Var11);
                        i142 += i49;
                    }
                }
                if (i32 != 0) {
                    arrayList3 = arrayList2;
                } else {
                    arrayList3 = new ArrayList(arrayList2.size());
                    int size5 = arrayList2.size();
                    int i145 = 0;
                    while (i145 < size5) {
                        Object obj2 = arrayList2.get(i145);
                        int i146 = size5;
                        m33 m33Var12 = (m33) obj2;
                        List list10 = list3;
                        rp rpVar8 = rpVar2;
                        if (m33Var12.a >= ((m33) rpVar2.first()).a && m33Var12.a <= ((m33) rpVar8.last()).a) {
                            arrayList3.add(obj2);
                        }
                        i145++;
                        size5 = i146;
                        rpVar2 = rpVar8;
                        list3 = list10;
                    }
                }
                rp rpVar9 = rpVar2;
                if (list3.isEmpty()) {
                    arrayList4 = s31Var;
                } else {
                    arrayList4 = new ArrayList(arrayList2.size());
                    int size6 = arrayList2.size();
                    int i147 = 0;
                    while (i147 < size6) {
                        Object obj3 = arrayList2.get(i147);
                        int i148 = size6;
                        if (((m33) obj3).a < ((m33) rpVar9.first()).a) {
                            arrayList4.add(obj3);
                        }
                        i147++;
                        size6 = i148;
                    }
                }
                if (list.isEmpty()) {
                    arrayList5 = s31Var;
                } else {
                    arrayList5 = new ArrayList(arrayList2.size());
                    int size7 = arrayList2.size();
                    int i149 = 0;
                    arrayList4 = arrayList4;
                    while (i149 < size7) {
                        Object obj4 = arrayList2.get(i149);
                        Object obj5 = arrayList4;
                        if (((m33) obj4).a > ((m33) rpVar9.last()).a) {
                            arrayList5.add(obj4);
                        }
                        i149++;
                        arrayList4 = obj5;
                    }
                }
                List list11 = arrayList4;
                if (arrayList3.isEmpty()) {
                    arrayList6 = arrayList3;
                    list4 = arrayList5;
                    m33Var2 = m33Var7;
                    i33 = f2;
                    vi4Var = vi4Var3;
                    i34 = i13;
                    i35 = i48;
                    i36 = i9;
                } else {
                    Object obj6 = arrayList3.get(0);
                    list4 = arrayList5;
                    i33 = f2;
                    vi4Var = vi4Var3;
                    i34 = i13;
                    i35 = i48;
                    i36 = i9;
                    float f3 = -Math.abs(((m33) obj6).k - vi4Var.p(i35, i47, i34, i36));
                    int size8 = arrayList3.size() - 1;
                    int i150 = i19;
                    if (i150 <= size8) {
                        Object obj7 = obj6;
                        float f4 = f3;
                        while (true) {
                            Object obj8 = arrayList3.get(i150);
                            arrayList6 = arrayList3;
                            m33Var2 = m33Var7;
                            float f5 = -Math.abs(((m33) obj8).k - vi4Var.p(i35, i47, i34, i36));
                            if (Float.compare(f4, f5) < 0) {
                                f4 = f5;
                                obj7 = obj8;
                            }
                            if (i150 == size8) {
                                break;
                            }
                            i150++;
                            arrayList3 = arrayList6;
                            m33Var7 = m33Var2;
                        }
                        obj = obj7;
                    } else {
                        arrayList6 = arrayList3;
                        m33Var2 = m33Var7;
                        obj = obj6;
                    }
                }
                m33 m33Var13 = (m33) obj;
                float x2 = i51 == 0 ? 0.0f : b33.x((vi4Var.p(i35, i47, i34, i36) - (m33Var13 != null ? m33Var13.k : 0)) / i51, -0.5f, 0.5f);
                j33 z0 = hp4Var.z0(pd0.g(g2 + i43, j), pd0.f(i33 + d04, j), t31Var2, new v4(w83Var, arrayList2, (byte) 11));
                boolean z3 = i12 < i123 || i31 > i129;
                ArrayList arrayList13 = arrayList6;
                hp4Var3 = hp4Var;
                int i151 = i30;
                il3Var = new il3(arrayList13, i47, i18, i36, li3Var4, i58, i151, i26, m33Var2, m33Var13, x2, i22, z3, vi4Var, z0, r16, list11, list4, ai0Var, sn2Var, j12);
                sn2Var2 = sn2Var;
            }
            tl3 tl3Var4 = tl3Var;
            tl3Var4.h(il3Var, hp4Var3.v(), false);
            xk3 xk3Var = tl3Var4.u;
            List list12 = il3Var.a;
            Trace.beginSection("compose:pager:cache_window:keepAroundItems");
            try {
                if (xk3Var.b() && !list12.isEmpty()) {
                    int i152 = ((m33) v70.v0(list12)).a;
                    int i153 = ((m33) v70.C0(list12)).a;
                    for (int i154 = xk3Var.h; i154 < i152; i154++) {
                        sn2Var2.a(i154);
                    }
                    int i155 = i153 + 1;
                    int i156 = xk3Var.i;
                    if (i155 <= i156) {
                        while (true) {
                            sn2Var2.a(i155);
                            if (i155 == i156) {
                                break;
                            }
                            i155++;
                        }
                    }
                }
                return il3Var;
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th) {
            x92.Z(x, I, e);
            throw th;
        }
    }
}
