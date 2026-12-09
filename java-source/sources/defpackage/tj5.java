package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.provider.ContactsContract;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class tj5 {
    public static final lm4 a = or4.c0(0.0f, 0.0f, Float.valueOf(0.01f), 3);
    public static final float b = 600.0f;
    public static final float c = 52.0f;
    public static final float d = 700.0f;
    public static final float e = 20.0f;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final si1 si1Var, final zf1 zf1Var, final zf1 zf1Var2, final zf1 zf1Var3, final g53 g53Var, final ek3 ek3Var, final bg1 bg1Var, final int i, final int i2, final u61 u61Var, final boolean z, final Set set, final pg1 pg1Var, final bg1 bg1Var2, final bg1 bg1Var3, final qg1 qg1Var, bg1 bg1Var4, final boolean z2, final boolean z3, final zf1 zf1Var4, final zf1 zf1Var5, final zf1 zf1Var6, final bg1 bg1Var5, final bg1 bg1Var6, final boolean z4, final bg1 bg1Var7, final yy0 yy0Var, final boolean z5, final uk ukVar, final zf1 zf1Var7, final zf1 zf1Var8, final bg1 bg1Var8, final bg1 bg1Var9, final bg1 bg1Var10, final bg1 bg1Var11, final bg1 bg1Var12, final bg1 bg1Var13, final bg1 bg1Var14, final zf1 zf1Var9, final zf1 zf1Var10, final String str, final zf1 zf1Var11, final boolean z6, final bg1 bg1Var15, final zf1 zf1Var12, final boolean z7, final bg1 bg1Var16, final boolean z8, final bg1 bg1Var17, final dz2 dz2Var, final zf1 zf1Var13, final boolean z9, final zf1 zf1Var14, final boolean z10, final zf1 zf1Var15, final boolean z11, final zf1 zf1Var16, final boolean z12, final bg1 bg1Var18, final String str2, final boolean z13, final bg1 bg1Var19, final pg1 pg1Var2, final bg1 bg1Var20, final zf1 zf1Var17, final b80 b80Var, final zf1 zf1Var18, final eg0 eg0Var, final o01 o01Var, final zf1 zf1Var19, final zf1 zf1Var20, final zf1 zf1Var21, final bg1 bg1Var21, jk5 jk5Var, final qg0 qg0Var, final dx4 dx4Var, final zf1 zf1Var22, ih1 ih1Var, final int i3) {
        ih1 ih1Var2;
        final bg1 bg1Var22;
        final jk5 jk5Var2;
        Object obj;
        ih1 ih1Var3;
        jk5 jk5Var3;
        bg1 bg1Var23;
        int i4;
        jk5 jk5Var4;
        final w83 w83Var;
        final w83 w83Var2;
        w83 w83Var3;
        Object obj2;
        int i5;
        final b32 b32Var;
        zf1 zf1Var23;
        final w83 w83Var4;
        kd5 kd5Var;
        int i6;
        final String str3;
        y4 y4Var;
        w83 w83Var5;
        int i7;
        int i8;
        w83 w83Var6;
        Object obj3;
        uk ukVar2;
        jk5 jk5Var5;
        Object obj4;
        w83 w83Var7;
        jk5 jk5Var6;
        w83 w83Var8;
        w83 w83Var9;
        w83 w83Var10;
        w83 w83Var11;
        w83 w83Var12;
        final w83 w83Var13;
        String str4;
        final w83 w83Var14;
        w83 w83Var15;
        u61 u61Var2;
        final w83 w83Var16;
        w83 w83Var17;
        Object obj5;
        w83 w83Var18;
        final w83 w83Var19;
        ih1 ih1Var4;
        ne0 ne0Var;
        byte b2;
        w83 w83Var20;
        w83 w83Var21;
        boolean z14;
        zf1Var.getClass();
        zf1Var2.getClass();
        ih1Var.e0(259680243);
        int i9 = i3 | (ih1Var.f(si1Var) ? 4 : 2) | (ih1Var.h(zf1Var) ? 32 : 16) | (ih1Var.h(zf1Var3) ? 2048 : 1024) | (ih1Var.f(g53Var) ? 16384 : 8192) | (ih1Var.f(ek3Var) ? 131072 : 65536) | (ih1Var.h(bg1Var) ? 1048576 : 524288) | (ih1Var.d(i) ? 8388608 : 4194304) | (ih1Var.d(i2) ? 67108864 : 33554432) | (ih1Var.f(u61Var) ? 536870912 : 268435456);
        int i10 = 27648 | (ih1Var.g(z) ? (char) 4 : (char) 2) | (ih1Var.f(set) ? 32 : 16) | (ih1Var.h(pg1Var) ? 256 : 128) | 1572864 | (ih1Var.g(z2) ? 8388608 : 4194304) | (ih1Var.g(z3) ? 67108864 : 33554432) | (ih1Var.h(zf1Var4) ? 536870912 : 268435456);
        int i11 = 384 | (ih1Var.h(zf1Var5) ? (char) 4 : (char) 2) | (ih1Var.h(zf1Var6) ? 32 : 16) | (ih1Var.h(bg1Var6) ? 2048 : 1024) | (ih1Var.g(z4) ? 16384 : 8192) | (ih1Var.h(bg1Var7) ? 131072 : 65536) | (ih1Var.f(ukVar) ? 67108864 : 33554432);
        int i12 = 6 | (ih1Var.h(zf1Var8) ? ' ' : (char) 16) | (ih1Var.h(bg1Var8) ? 256 : 128) | (ih1Var.h(bg1Var9) ? 2048 : 1024) | (ih1Var.h(bg1Var10) ? 16384 : 8192) | (ih1Var.h(bg1Var11) ? 131072 : 65536) | (ih1Var.h(bg1Var12) ? 1048576 : 524288) | (ih1Var.h(bg1Var13) ? 8388608 : 4194304) | (ih1Var.h(bg1Var14) ? 67108864 : 33554432) | (ih1Var.h(zf1Var9) ? 536870912 : 268435456);
        int i13 = (ih1Var.h(zf1Var10) ? (char) 4 : (char) 2) | (ih1Var.f(str) ? ' ' : (char) 16) | (ih1Var.h(zf1Var11) ? 256 : 128) | (ih1Var.g(z6) ? 2048 : 1024) | (ih1Var.h(bg1Var15) ? 16384 : 8192) | (ih1Var.h(zf1Var12) ? 131072 : 65536) | (ih1Var.g(z7) ? 1048576 : 524288) | (ih1Var.h(bg1Var16) ? 8388608 : 4194304) | (ih1Var.g(z8) ? 67108864 : 33554432) | (ih1Var.h(bg1Var17) ? 536870912 : 268435456);
        int i14 = (ih1Var.d(dz2Var == null ? -1 : dz2Var.ordinal()) ? (char) 4 : (char) 2) | (ih1Var.h(zf1Var13) ? ' ' : (char) 16) | (ih1Var.g(z9) ? 256 : 128) | (ih1Var.h(zf1Var14) ? 2048 : 1024) | (ih1Var.g(z10) ? 16384 : 8192) | (ih1Var.h(zf1Var15) ? 131072 : 65536) | (ih1Var.g(z11) ? 1048576 : 524288) | (ih1Var.h(zf1Var16) ? 8388608 : 4194304) | (ih1Var.g(z12) ? 67108864 : 33554432) | (ih1Var.h(bg1Var18) ? (char) 0 : (char) 0);
        int i15 = 0 | (ih1Var.f(str2) ? (char) 4 : (char) 2) | (ih1Var.g(z13) ? 32 : 16) | (ih1Var.h(bg1Var19) ? 256 : 128) | (ih1Var.h(pg1Var2) ? (char) 2048 : (char) 1024) | (ih1Var.f(bg1Var20) ? (char) 16384 : (char) 8192) | (ih1Var.h(zf1Var17) ? 131072 : 65536) | (ih1Var.f(b80Var) ? 1048576 : 524288) | (ih1Var.h(zf1Var18) ? 8388608 : 4194304) | (ih1Var.f(eg0Var) ? (char) 0 : (char) 0);
        int i16 = 265216 | (ih1Var.h(zf1Var19) ? 4 : 2) | (ih1Var.h(zf1Var20) ? 32 : 16) | (ih1Var.h(zf1Var21) ? 256 : 128) | 8192 | (ih1Var.h(qg0Var) ? 131072 : 65536) | (ih1Var.f(dx4Var) ? 1048576 : 524288) | (ih1Var.h(zf1Var22) ? 8388608 : 4194304);
        if (ih1Var.U(i9 & 1, ((i9 & 306783379) == 306783378 && (i10 & 306783379) == 306783378 && (i11 & 306783379) == 306783378 && (i12 & 306783379) == 306783378 && (i13 & 306783379) == 306783378 && (i14 & 306783379) == 306783378 && (i15 & 306783379) == 306783378 && (i16 & 4793491) == 4793490) ? false : true)) {
            ih1Var.Z();
            int i17 = i3 & 1;
            byte b3 = 8;
            Object obj6 = yb0.a;
            if (i17 == 0 || ih1Var.B()) {
                Object P = ih1Var.P();
                if (P == obj6) {
                    P = new hc5(b3);
                    ih1Var.m0(P);
                }
                bg1 bg1Var24 = (bg1) P;
                i85 a2 = bu2.a(ih1Var);
                if (a2 == null) {
                    kp.w("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                obj = obj6;
                ih1Var3 = ih1Var;
                jk5Var3 = (jk5) tn4.k(fz3.a(jk5.class), a2, null, x92.Q(wn4.h(a2), ih1Var), wn4.g(a2), ih1Var);
                bg1Var23 = bg1Var24;
                i4 = i16 & (-57345);
            } else {
                ih1Var.X();
                i4 = i16 & (-57345);
                bg1Var23 = bg1Var4;
                jk5Var3 = jk5Var;
                ih1Var3 = ih1Var;
                obj = obj6;
            }
            ih1Var3.r();
            ww3 ww3Var = ps1.a;
            final ot2 ot2Var = (ot2) ih1Var3.j(ww3Var);
            w83 l = u42.l(jk5Var3.s, ih1Var3, 0, 7);
            final w83 l2 = u42.l(jk5Var3.u, ih1Var3, 0, 7);
            w83 l3 = u42.l(jk5Var3.v, ih1Var3, 0, 7);
            boolean f = ih1Var3.f(l3);
            Object P2 = ih1Var3.P();
            if (f || P2 == obj) {
                P2 = new pa4(l3, (byte) 5);
                ih1Var3.m0(P2);
            }
            zf1 zf1Var24 = (zf1) P2;
            int i18 = i4;
            final w83 l4 = u42.l(jk5Var3.n, ih1Var3, 0, 7);
            Object[] objArr = new Object[0];
            Object P3 = ih1Var3.P();
            if (P3 == obj) {
                P3 = new sr3((byte) 29);
                ih1Var3.m0(P3);
            }
            w83 w83Var22 = (w83) ux5.C(objArr, (zf1) P3, ih1Var3, 48);
            Object[] objArr2 = new Object[0];
            Object P4 = ih1Var3.P();
            if (P4 == obj) {
                final byte b4 = 0;
                P4 = new zf1() { // from class: xi5
                    @Override // defpackage.zf1
                    public final Object a() {
                        switch (b4) {
                            case u42.s /* 0 */:
                                return ux5.x(Boolean.FALSE);
                            case 1:
                                return ux5.x(wd4.o);
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.LONG_FIELD_NUMBER /* 4 */:
                                return ux5.x(Boolean.FALSE);
                            case 5:
                                return ux5.x(null);
                            default:
                                return ux5.x(Boolean.FALSE);
                        }
                    }
                };
                ih1Var3.m0(P4);
            }
            w83 w83Var23 = (w83) ux5.C(objArr2, (zf1) P4, ih1Var3, 48);
            ot2 ot2Var2 = (ot2) ih1Var3.j(ww3Var);
            Object obj7 = ot2Var2 != null ? ot2Var2.g : null;
            Object obj8 = (y4) ih1Var3.j(g5.a());
            boolean f2 = ih1Var3.f(w83Var23) | ih1Var3.h(obj7) | ih1Var3.h(obj8);
            Object P5 = ih1Var3.P();
            if (f2 || P5 == obj) {
                P5 = new cy2(obj7, obj8, w83Var23, (byte) 22);
                ih1Var3.m0(P5);
            }
            b33.g(obj7, null, (bg1) P5, ih1Var3, 0);
            Object[] objArr3 = new Object[0];
            Object P6 = ih1Var3.P();
            if (P6 == obj) {
                final byte b5 = 1;
                P6 = new zf1() { // from class: xi5
                    @Override // defpackage.zf1
                    public final Object a() {
                        switch (b5) {
                            case u42.s /* 0 */:
                                return ux5.x(Boolean.FALSE);
                            case 1:
                                return ux5.x(wd4.o);
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.LONG_FIELD_NUMBER /* 4 */:
                                return ux5.x(Boolean.FALSE);
                            case 5:
                                return ux5.x(null);
                            default:
                                return ux5.x(Boolean.FALSE);
                        }
                    }
                };
                ih1Var3.m0(P6);
            }
            final w83 w83Var24 = (w83) ux5.C(objArr3, (zf1) P6, ih1Var3, 48);
            Object P7 = ih1Var3.P();
            if (P7 == obj) {
                P7 = ux5.x(null);
                ih1Var3.m0(P7);
            }
            w83 w83Var25 = (w83) P7;
            w83 F = ux5.F(bg1Var2, ih1Var3);
            Boolean valueOf = Boolean.valueOf(((k61) w83Var25.getValue()) != null);
            boolean f3 = ih1Var3.f(F);
            Object P8 = ih1Var3.P();
            if (f3 || P8 == obj) {
                P8 = new am4(F, w83Var25, null, (byte) 1);
                ih1Var3.m0(P8);
            }
            kp0.n((pg1) P8, ih1Var3, valueOf);
            Object[] objArr4 = new Object[0];
            Object P9 = ih1Var3.P();
            if (P9 == obj) {
                final byte b6 = 2;
                P9 = new zf1() { // from class: xi5
                    @Override // defpackage.zf1
                    public final Object a() {
                        switch (b6) {
                            case u42.s /* 0 */:
                                return ux5.x(Boolean.FALSE);
                            case 1:
                                return ux5.x(wd4.o);
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.LONG_FIELD_NUMBER /* 4 */:
                                return ux5.x(Boolean.FALSE);
                            case 5:
                                return ux5.x(null);
                            default:
                                return ux5.x(Boolean.FALSE);
                        }
                    }
                };
                ih1Var3.m0(P9);
            }
            w83 w83Var26 = (w83) ux5.C(objArr4, (zf1) P9, ih1Var3, 48);
            Object[] objArr5 = new Object[0];
            Object P10 = ih1Var3.P();
            final byte b7 = 3;
            if (P10 == obj) {
                P10 = new zf1() { // from class: xi5
                    @Override // defpackage.zf1
                    public final Object a() {
                        switch (b7) {
                            case u42.s /* 0 */:
                                return ux5.x(Boolean.FALSE);
                            case 1:
                                return ux5.x(wd4.o);
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.LONG_FIELD_NUMBER /* 4 */:
                                return ux5.x(Boolean.FALSE);
                            case 5:
                                return ux5.x(null);
                            default:
                                return ux5.x(Boolean.FALSE);
                        }
                    }
                };
                ih1Var3.m0(P10);
            }
            w83 w83Var27 = (w83) ux5.C(objArr5, (zf1) P10, ih1Var3, 48);
            Object[] objArr6 = new Object[0];
            Object P11 = ih1Var3.P();
            if (P11 == obj) {
                final byte b8 = 4;
                P11 = new zf1() { // from class: xi5
                    @Override // defpackage.zf1
                    public final Object a() {
                        switch (b8) {
                            case u42.s /* 0 */:
                                return ux5.x(Boolean.FALSE);
                            case 1:
                                return ux5.x(wd4.o);
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.LONG_FIELD_NUMBER /* 4 */:
                                return ux5.x(Boolean.FALSE);
                            case 5:
                                return ux5.x(null);
                            default:
                                return ux5.x(Boolean.FALSE);
                        }
                    }
                };
                ih1Var3.m0(P11);
            }
            w83 w83Var28 = (w83) ux5.C(objArr6, (zf1) P11, ih1Var3, 48);
            Object[] objArr7 = new Object[0];
            Object P12 = ih1Var3.P();
            if (P12 == obj) {
                final byte b9 = 5;
                P12 = new zf1() { // from class: xi5
                    @Override // defpackage.zf1
                    public final Object a() {
                        switch (b9) {
                            case u42.s /* 0 */:
                                return ux5.x(Boolean.FALSE);
                            case 1:
                                return ux5.x(wd4.o);
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.LONG_FIELD_NUMBER /* 4 */:
                                return ux5.x(Boolean.FALSE);
                            case 5:
                                return ux5.x(null);
                            default:
                                return ux5.x(Boolean.FALSE);
                        }
                    }
                };
                ih1Var3.m0(P12);
            }
            final w83 w83Var29 = (w83) ux5.C(objArr7, (zf1) P12, ih1Var3, 48);
            Object P13 = ih1Var3.P();
            if (P13 == obj) {
                P13 = ux5.x(null);
                ih1Var3.m0(P13);
            }
            final w83 w83Var30 = (w83) P13;
            Object P14 = ih1Var3.P();
            if (P14 == obj) {
                P14 = ux5.x(Boolean.FALSE);
                ih1Var3.m0(P14);
            }
            w83 w83Var31 = (w83) P14;
            Object[] objArr8 = new Object[0];
            Object P15 = ih1Var3.P();
            if (P15 == obj) {
                final byte b10 = 6;
                P15 = new zf1() { // from class: xi5
                    @Override // defpackage.zf1
                    public final Object a() {
                        switch (b10) {
                            case u42.s /* 0 */:
                                return ux5.x(Boolean.FALSE);
                            case 1:
                                return ux5.x(wd4.o);
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                return ux5.x(Boolean.FALSE);
                            case su3.LONG_FIELD_NUMBER /* 4 */:
                                return ux5.x(Boolean.FALSE);
                            case 5:
                                return ux5.x(null);
                            default:
                                return ux5.x(Boolean.FALSE);
                        }
                    }
                };
                ih1Var3.m0(P15);
            }
            w83 w83Var32 = (w83) ux5.C(objArr8, (zf1) P15, ih1Var3, 48);
            boolean h = ih1Var3.h(jk5Var3) | ih1Var3.f(w83Var32) | ih1Var3.h(obj8);
            Object P16 = ih1Var3.P();
            if (h || P16 == obj) {
                jk5 jk5Var7 = jk5Var3;
                P16 = new ne((Object) jk5Var7, obj8, (Object) w83Var31, (Object) w83Var32, (byte) 19);
                jk5Var4 = jk5Var7;
                w83Var = w83Var31;
                w83Var2 = w83Var32;
                ih1Var3.m0(P16);
            } else {
                w83Var2 = w83Var32;
                jk5Var4 = jk5Var3;
                w83Var = w83Var31;
            }
            int i19 = i18 >> 12;
            b33.g(jk5Var4, null, (bg1) P16, ih1Var3, 8);
            Object P17 = ih1Var3.P();
            if (P17 == obj) {
                P17 = ux5.x(null);
                ih1Var3.m0(P17);
            }
            w83 w83Var33 = (w83) P17;
            Object P18 = ih1Var3.P();
            if (P18 == obj) {
                P18 = ux5.x(null);
                ih1Var3.m0(P18);
            }
            final w83 w83Var34 = (w83) P18;
            Object[] objArr9 = new Object[0];
            Object P19 = ih1Var3.P();
            if (P19 == obj) {
                P19 = new sr3((byte) 27);
                ih1Var3.m0(P19);
            }
            w83 w83Var35 = (w83) ux5.C(objArr9, (zf1) P19, ih1Var3, 48);
            Object[] objArr10 = new Object[0];
            Object P20 = ih1Var3.P();
            if (P20 == obj) {
                w83Var3 = w83Var25;
                P20 = new sr3((byte) 28);
                ih1Var3.m0(P20);
            } else {
                w83Var3 = w83Var25;
            }
            w83 w83Var36 = (w83) ux5.C(objArr10, (zf1) P20, ih1Var3, 48);
            Object P21 = ih1Var3.P();
            if (P21 == obj) {
                P21 = ux5.x(i21.p);
                ih1Var3.m0(P21);
            }
            final w83 w83Var37 = (w83) P21;
            Object P22 = ih1Var3.P();
            if (P22 == obj) {
                obj2 = null;
                P22 = ux5.x(null);
                ih1Var3.m0(P22);
            } else {
                obj2 = null;
            }
            final w83 w83Var38 = (w83) P22;
            Object P23 = ih1Var3.P();
            if (P23 == obj) {
                P23 = ux5.x(obj2);
                ih1Var3.m0(P23);
            }
            w83 w83Var39 = (w83) P23;
            Object P24 = ih1Var3.P();
            if (P24 == obj) {
                P24 = ux5.x(obj2);
                ih1Var3.m0(P24);
            }
            w83 w83Var40 = (w83) P24;
            Boolean valueOf2 = Boolean.valueOf(c(l).e);
            boolean f4 = ih1Var3.f(l) | ih1Var3.f(w83Var35);
            Object P25 = ih1Var3.P();
            if (f4 || P25 == obj) {
                i5 = i19;
                P25 = new am4(l, w83Var35, null, (byte) 2);
                ih1Var3.m0(P25);
            } else {
                i5 = i19;
            }
            kp0.n((pg1) P25, ih1Var3, valueOf2);
            final bg1 U = kp0.U(ih1Var3);
            final Context context = (Context) ih1Var3.j(e7.b);
            final vu1 vu1Var = (vu1) ih1Var3.j(qc0.l);
            b32 b32Var2 = (b32) ih1Var3.j(rj1.a);
            y4 y4Var2 = (y4) ih1Var3.j(g5.a());
            String d2 = ho4.d(2131755509, ih1Var3);
            final String d3 = ho4.d(2131755767, ih1Var3);
            String d4 = ho4.d(2131755447, ih1Var3);
            final String d5 = ho4.d(2131755448, ih1Var3);
            boolean f5 = ih1Var3.f(b32Var2) | ih1Var3.f(d2);
            Object P26 = ih1Var3.P();
            if (f5 || P26 == obj) {
                P26 = new ni5(b32Var2, d2, (byte) 1);
                ih1Var3.m0(P26);
            }
            kd5 b11 = zn6.b(jk5Var4, qg0Var, (bg1) P26, ih1Var3, 72 | (i5 & 112));
            Object F2 = ux5.F(zf1Var7, ih1Var3);
            boolean h2 = ((i11 & 234881024) == 67108864) | ih1Var3.h(jk5Var4) | ih1Var3.f(F2);
            Object P27 = ih1Var3.P();
            if (h2 || P27 == obj) {
                b32Var = b32Var2;
                zf1Var23 = zf1Var24;
                w83Var4 = l;
                kd5Var = b11;
                i6 = 234881024;
                str3 = d2;
                y4Var = y4Var2;
                w83Var5 = w83Var27;
                i7 = 0;
                i8 = 7;
                w83Var6 = w83Var28;
                obj3 = obj;
                ukVar2 = ukVar;
                Object ibVar = new ib(ukVar2, jk5Var4, F2, null, (byte) 13);
                jk5Var5 = jk5Var4;
                obj4 = null;
                ih1Var3.m0(ibVar);
                P27 = ibVar;
            } else {
                ukVar2 = ukVar;
                b32Var = b32Var2;
                jk5Var5 = jk5Var4;
                zf1Var23 = zf1Var24;
                w83Var4 = l;
                kd5Var = b11;
                i6 = 234881024;
                str3 = d2;
                y4Var = y4Var2;
                w83Var5 = w83Var27;
                i7 = 0;
                obj4 = null;
                i8 = 7;
                w83Var6 = w83Var28;
                obj3 = obj;
            }
            kp0.n((pg1) P27, ih1Var3, ukVar2);
            Object P28 = ih1Var3.P();
            if (P28 == obj3) {
                P28 = Integer.valueOf(i);
                ih1Var3.m0(P28);
            }
            int intValue = ((Number) P28).intValue();
            Object P29 = ih1Var3.P();
            if (P29 == obj3) {
                P29 = ru3.f(i7, ih1Var3);
            }
            final qm3 qm3Var = (qm3) P29;
            Object P30 = ih1Var3.P();
            if (P30 == obj3) {
                P30 = ru3.f(i7, ih1Var3);
            }
            final qm3 qm3Var2 = (qm3) P30;
            Integer valueOf3 = Integer.valueOf(i);
            int i20 = ((i9 & 29360128) == 8388608 ? 1 : i7) | (ih1Var3.f(l3) ? 1 : 0) | (ih1Var3.h(jk5Var5) ? 1 : 0) | (ih1Var3.f(w83Var35) ? 1 : 0) | (ih1Var3.f(w83Var36) ? 1 : 0) | (ih1Var3.f(w83Var22) ? 1 : 0) | (ih1Var3.f(w83Var26) ? 1 : 0) | (ih1Var3.f(w83Var5) ? 1 : 0);
            Object P31 = ih1Var3.P();
            if (i20 != 0 || P31 == obj3) {
                jk5 jk5Var8 = jk5Var5;
                w83 w83Var41 = w83Var5;
                P31 = new mj5(i, intValue, l3, jk5Var8, qm3Var, qm3Var2, w83Var33, w83Var35, w83Var36, w83Var39, w83Var22, w83Var26, w83Var41, w83Var3, null);
                w83Var7 = l3;
                jk5Var6 = jk5Var8;
                w83Var8 = w83Var35;
                w83Var9 = w83Var36;
                w83Var10 = w83Var39;
                w83Var11 = w83Var26;
                w83Var12 = w83Var41;
                w83Var13 = w83Var3;
                ih1Var3.m0(P31);
            } else {
                w83Var9 = w83Var36;
                jk5Var6 = jk5Var5;
                w83Var11 = w83Var26;
                w83Var12 = w83Var5;
                w83Var10 = w83Var39;
                w83Var13 = w83Var3;
                w83Var7 = l3;
                w83Var8 = w83Var35;
            }
            kp0.n((pg1) P31, ih1Var3, valueOf3);
            Object P32 = ih1Var3.P();
            if (P32 == obj3) {
                P32 = Integer.valueOf(i2);
                ih1Var3.m0(P32);
            }
            int intValue2 = ((Number) P32).intValue();
            Integer valueOf4 = Integer.valueOf(i2);
            int i21 = ((i9 & i6) == 67108864 ? 1 : i7) | (ih1Var3.h(jk5Var6) ? 1 : 0) | (ih1Var3.f(w83Var8) ? 1 : 0) | (ih1Var3.f(w83Var9) ? 1 : 0) | (ih1Var3.f(w83Var11) ? 1 : 0) | (ih1Var3.f(w83Var12) ? 1 : 0) | (ih1Var3.f(w83Var22) ? 1 : 0);
            Object P33 = ih1Var3.P();
            if (i21 != 0 || P33 == obj3) {
                P33 = new nj5(i2, intValue2, jk5Var6, w83Var33, w83Var8, w83Var9, w83Var10, w83Var11, w83Var12, w83Var22, null);
                str4 = d4;
                w83Var33 = w83Var33;
                w83Var14 = w83Var22;
                ih1Var3.m0(P33);
            } else {
                str4 = d4;
                w83Var14 = w83Var22;
            }
            kp0.n((pg1) P33, ih1Var3, valueOf4);
            boolean j = j(w83Var8);
            boolean f6 = ih1Var3.f(w83Var8);
            Object P34 = ih1Var3.P();
            if (f6 || P34 == obj3) {
                P34 = new n95(w83Var8, (byte) 15);
                ih1Var3.m0(P34);
            }
            n63.a(j, (zf1) P34, ih1Var3, i7, i7);
            boolean g = g(w83Var11);
            boolean f7 = ih1Var3.f(w83Var11);
            Object P35 = ih1Var3.P();
            if (f7 || P35 == obj3) {
                P35 = new n95(w83Var11, (byte) 16);
                ih1Var3.m0(P35);
            }
            n63.a(g, (zf1) P35, ih1Var3, i7, i7);
            boolean i22 = i(w83Var12);
            boolean f8 = ih1Var3.f(w83Var12);
            Object P36 = ih1Var3.P();
            if (f8 || P36 == obj3) {
                P36 = new n95(w83Var12, (byte) 17);
                ih1Var3.m0(P36);
            }
            n63.a(i22, (zf1) P36, ih1Var3, i7, i7);
            boolean booleanValue = ((Boolean) w83Var6.getValue()).booleanValue();
            w83 w83Var42 = w83Var6;
            boolean f9 = ih1Var3.f(w83Var42) | ih1Var3.f(w83Var11);
            Object obj9 = obj4;
            Object P37 = ih1Var3.P();
            if (f9 || P37 == obj3) {
                P37 = new pf0(w83Var42, w83Var11, (byte) 3);
                ih1Var3.m0(P37);
            }
            n63.a(booleanValue, (zf1) P37, ih1Var3, i7, i7);
            final w83 l5 = u42.l(jk5Var6.m, ih1Var3, i7, i8);
            boolean z15 = ((p12) w83Var40.getValue()) != null ? 1 : i7;
            Object P38 = ih1Var3.P();
            if (P38 == obj3) {
                w83Var15 = w83Var40;
                P38 = new n95(w83Var15, (byte) 18);
                ih1Var3.m0(P38);
            } else {
                w83Var15 = w83Var40;
            }
            n63.a(z15, (zf1) P38, ih1Var3, 48, i7);
            boolean z16 = (((ey4) l2.getValue()) == null && ((vy3) w83Var33.getValue()) == null && ((dm3) w83Var10.getValue()) == null && ((qj) l5.getValue()) == null) ? i7 : 1;
            boolean h3 = ih1Var3.h(y4Var) | ih1Var3.h(jk5Var6);
            Object P39 = ih1Var3.P();
            if (h3 || P39 == obj3) {
                P39 = new j5(y4Var, jk5Var6, w83Var33, w83Var10, (byte) 19);
                ih1Var3.m0(P39);
            }
            n63.a(z16, (zf1) P39, ih1Var3, i7, i7);
            ih1Var3.d0(744237939);
            x41 x41Var = ph.z;
            int Y = v23.Y(w70.s(x41Var, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(Y >= 16 ? Y : 16);
            i0 i0Var = new i0(x41Var);
            while (i0Var.hasNext()) {
                Object next = i0Var.next();
                linkedHashMap.put(next, ho4.d(ux5.L((ph) next), ih1Var3));
            }
            ih1Var3.q(false);
            String d6 = ho4.d(2131755433, ih1Var3);
            boolean f10 = ih1Var3.f(linkedHashMap) | ih1Var3.f(d6);
            Object P40 = ih1Var3.P();
            if (f10 || P40 == obj3) {
                P40 = new ld1(d6, linkedHashMap);
                ih1Var3.m0(P40);
            }
            final ld1 ld1Var = (ld1) P40;
            Object P41 = ih1Var3.P();
            if (P41 == obj3) {
                P41 = ux5.x(obj9);
                ih1Var3.m0(P41);
            }
            final w83 w83Var43 = (w83) P41;
            Object P42 = ih1Var3.P();
            if (P42 == obj3) {
                P42 = ux5.x(obj9);
                ih1Var3.m0(P42);
            }
            final w83 w83Var44 = (w83) P42;
            Object P43 = ih1Var3.P();
            if (P43 == obj3) {
                u61Var2 = u61Var;
                ih1Var3.m0(u61Var2);
                P43 = u61Var2;
            } else {
                u61Var2 = u61Var;
            }
            u61 u61Var3 = (u61) P43;
            boolean h4 = ((i9 & 1879048192) == 536870912) | ih1Var3.h(u61Var3) | ih1Var3.h(jk5Var6) | ih1Var3.f(w83Var8) | ih1Var3.f(w83Var9) | ih1Var3.f(w83Var11) | ih1Var3.f(w83Var12) | ih1Var3.h(y4Var) | ih1Var3.f(w83Var7);
            Object P44 = ih1Var3.P();
            if (h4 || P44 == obj3) {
                w83 w83Var45 = w83Var9;
                w83Var16 = w83Var15;
                w83Var17 = w83Var42;
                y4 y4Var3 = y4Var;
                obj5 = obj3;
                w83Var18 = w83Var8;
                w83Var19 = w83Var23;
                Object oj5Var = new oj5(u61Var2, u61Var3, jk5Var6, w83Var33, w83Var18, w83Var45, w83Var10, w83Var11, w83Var12, y4Var3, qg1Var, zf1Var2, w83Var7, w83Var43, w83Var13, null);
                ih1 ih1Var5 = ih1Var;
                w83Var9 = w83Var45;
                y4Var = y4Var3;
                ih1Var5.m0(oj5Var);
                P44 = oj5Var;
                ih1Var4 = ih1Var5;
            } else {
                w83Var16 = w83Var15;
                w83Var17 = w83Var42;
                obj5 = obj3;
                w83Var19 = w83Var23;
                w83Var18 = w83Var8;
                ih1Var4 = ih1Var3;
            }
            kp0.n((pg1) P44, ih1Var4, u61Var2);
            w83 F3 = ux5.F(bg1Var3, ih1Var4);
            Boolean valueOf5 = Boolean.valueOf(j(w83Var18));
            boolean f11 = ih1Var4.f(F3) | ih1Var4.f(w83Var18);
            Object P45 = ih1Var4.P();
            Object obj10 = obj5;
            if (f11 || P45 == obj10) {
                ne0Var = null;
                P45 = new am4(F3, w83Var18, ne0Var, (byte) 3);
                ih1Var4.m0(P45);
            } else {
                ne0Var = null;
            }
            kp0.n((pg1) P45, ih1Var4, valueOf5);
            boolean z17 = (!e(w83Var14) && ((k61) w83Var13.getValue()) == null && !g(w83Var11) && !i(w83Var12) && !((Boolean) w83Var17.getValue()).booleanValue() && ((vq1) w83Var30.getValue()) == null && !l(w83Var9) && d(w83Var7) == null && !j(w83Var18) && c(w83Var4).g == null && ((ey4) l2.getValue()) == null && ((vy3) w83Var33.getValue()) == null && ((dm3) w83Var10.getValue()) == null && ((qj) l5.getValue()) == null && ((p12) w83Var16.getValue()) == null) ? false : true;
            vy3 vy3Var = (vy3) w83Var43.getValue();
            if (!z || z17) {
                vy3Var = ne0Var;
            }
            final y4 y4Var4 = y4Var;
            w83 F4 = ux5.F(bg1Var6, ih1Var4);
            Boolean valueOf6 = Boolean.valueOf(vy3Var != 0);
            boolean f12 = ih1Var4.f(vy3Var) | ih1Var4.f(F4);
            Object P46 = ih1Var4.P();
            if (f12 || P46 == obj10) {
                b2 = 0;
                P46 = new pj5(vy3Var, F4, null, b2);
                ih1Var4.m0(P46);
            } else {
                b2 = 0;
            }
            kp0.n((pg1) P46, ih1Var4, valueOf6);
            vy3 vy3Var2 = (vy3) w83Var34.getValue();
            if (!z4 || !j(w83Var18) || c(w83Var4).e || ((vy3) w83Var33.getValue()) != null || c(w83Var4).g != null || d(w83Var7) != null || ((ey4) l2.getValue()) != null || ((dm3) w83Var10.getValue()) != null || l(w83Var9) || g(w83Var11) || e(w83Var14) || ((vq1) w83Var30.getValue()) != null || ((k61) w83Var13.getValue()) != null || i(w83Var12) || ((p12) w83Var16.getValue()) != null) {
                vy3Var2 = null;
            }
            w83 F5 = ux5.F(bg1Var7, ih1Var4);
            Boolean valueOf7 = Boolean.valueOf(vy3Var2 != null ? 1 : b2);
            boolean f13 = ih1Var4.f(vy3Var2) | ih1Var4.f(F5);
            Object P47 = ih1Var4.P();
            if (f13 || P47 == obj10) {
                w83Var20 = w83Var9;
                w83Var21 = w83Var18;
                z14 = true;
                P47 = new pj5(vy3Var2, F5, null, true ? 1 : 0);
                ih1Var4.m0(P47);
            } else {
                w83Var20 = w83Var9;
                w83Var21 = w83Var18;
                z14 = true;
            }
            kp0.n((pg1) P47, ih1Var4, valueOf7);
            w83 F6 = ux5.F(bg1Var21, ih1Var4);
            Boolean valueOf8 = Boolean.valueOf(z17);
            if (vy3Var == 0) {
                z14 = false;
            }
            Boolean valueOf9 = Boolean.valueOf(z14);
            boolean f14 = ih1Var4.f(F6) | ih1Var4.g(z17) | ih1Var4.f(vy3Var);
            final vy3 vy3Var3 = vy3Var2;
            Object P48 = ih1Var4.P();
            if (f14 || P48 == obj10) {
                P48 = new pj4(z17, vy3Var, F6, (ne0) null);
                ih1Var4.m0(P48);
            }
            kp0.o(valueOf8, valueOf9, (pg1) P48, ih1Var4);
            t11 t11Var = fl5.a;
            boolean h5 = ih1Var4.h(jk5Var6);
            Object P49 = ih1Var4.P();
            if (h5 || P49 == obj10) {
                P49 = new wc1(jk5Var6);
                ih1Var4.m0(P49);
            }
            yw3[] yw3VarArr = {t11Var.a((ah1) P49), bh4.d().a(kd5Var), ng3.a.a(zf1Var23)};
            final vy3 vy3Var4 = vy3Var;
            final w83 w83Var46 = w83Var12;
            final w83 w83Var47 = w83Var7;
            final bg1 bg1Var25 = bg1Var23;
            final w83 w83Var48 = w83Var33;
            final w83 w83Var49 = w83Var10;
            final w83 w83Var50 = w83Var20;
            final jk5 jk5Var9 = jk5Var6;
            final String str5 = str4;
            final w83 w83Var51 = w83Var21;
            final w83 w83Var52 = w83Var11;
            final w83 w83Var53 = w83Var17;
            ih1Var2 = ih1Var;
            b33.b(yw3VarArr, d7.I(-242901837, new pg1() { // from class: ti5
                @Override // defpackage.pg1
                public final Object f(Object obj11, Object obj12) {
                    ih1 ih1Var6 = (ih1) obj11;
                    int intValue3 = ((Integer) obj12).intValue();
                    if (ih1Var6.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                        g53 f15 = g53.this.f(th4.c);
                        g53 g53Var2 = d53.a;
                        boolean z18 = z5;
                        final yy0 yy0Var2 = yy0Var;
                        if (z18) {
                            g53Var2 = o35.a0(g53Var2, yy0Var2);
                        }
                        g53 f16 = f15.f(g53Var2);
                        final ek3 ek3Var2 = ek3Var;
                        final hn4 hn4Var = w83Var47;
                        final bg1 bg1Var26 = bg1Var25;
                        final jk5 jk5Var10 = jk5Var9;
                        final w83 w83Var54 = w83Var53;
                        final zf1 zf1Var25 = zf1Var8;
                        final si1 si1Var2 = si1Var;
                        final bg1 bg1Var27 = bg1Var6;
                        final bg1 bg1Var28 = bg1Var13;
                        final bg1 bg1Var29 = bg1Var12;
                        final boolean z19 = z;
                        final y4 y4Var5 = y4Var4;
                        final qg1 qg1Var2 = qg1Var;
                        final zf1 zf1Var26 = zf1Var2;
                        final ot2 ot2Var3 = ot2Var;
                        final Context context2 = context;
                        final w83 w83Var55 = w83Var19;
                        final bg1 bg1Var30 = U;
                        final b32 b32Var3 = b32Var;
                        final String str6 = str3;
                        final w83 w83Var56 = w83Var4;
                        final zf1 zf1Var27 = zf1Var19;
                        final w83 w83Var57 = w83Var51;
                        final zf1 zf1Var28 = zf1Var;
                        final bg1 bg1Var31 = bg1Var;
                        final zf1 zf1Var29 = zf1Var20;
                        final zf1 zf1Var30 = zf1Var21;
                        final ld1 ld1Var2 = ld1Var;
                        final vu1 vu1Var2 = vu1Var;
                        final w83 w83Var58 = w83Var50;
                        final bg1 bg1Var32 = bg1Var9;
                        final bg1 bg1Var33 = bg1Var10;
                        final bg1 bg1Var34 = bg1Var14;
                        final String str7 = str5;
                        final String str8 = d5;
                        final zf1 zf1Var31 = zf1Var18;
                        final o01 o01Var2 = o01Var;
                        final eg0 eg0Var2 = eg0Var;
                        final vy3 vy3Var5 = vy3Var3;
                        final vy3 vy3Var6 = vy3Var4;
                        final w83 w83Var59 = w83Var46;
                        final w83 w83Var60 = w83Var29;
                        final w83 w83Var61 = w83Var52;
                        final w83 w83Var62 = w83Var14;
                        final Set set2 = set;
                        final pg1 pg1Var3 = pg1Var;
                        final bg1 bg1Var35 = bg1Var5;
                        final hn4 hn4Var2 = l4;
                        final w83 w83Var63 = w83Var13;
                        final w83 w83Var64 = w83Var30;
                        final w83 w83Var65 = w83Var44;
                        final qm3 qm3Var3 = qm3Var2;
                        final w83 w83Var66 = w83Var43;
                        final w83 w83Var67 = w83Var48;
                        final w83 w83Var68 = w83Var37;
                        final w83 w83Var69 = w83Var49;
                        final w83 w83Var70 = w83Var38;
                        final qm3 qm3Var4 = qm3Var;
                        final w83 w83Var71 = l2;
                        final String str9 = d3;
                        final bg1 bg1Var36 = bg1Var8;
                        final bg1 bg1Var37 = bg1Var7;
                        final boolean z20 = z4;
                        final w83 w83Var72 = w83Var34;
                        final zf1 zf1Var32 = zf1Var3;
                        final hn4 hn4Var3 = l5;
                        final w83 w83Var73 = w83Var16;
                        final bg1 bg1Var38 = bg1Var11;
                        final b80 b80Var2 = b80Var;
                        final zf1 zf1Var33 = zf1Var9;
                        final zf1 zf1Var34 = zf1Var17;
                        final zf1 zf1Var35 = zf1Var10;
                        final String str10 = str;
                        final zf1 zf1Var36 = zf1Var11;
                        final boolean z21 = z6;
                        final bg1 bg1Var39 = bg1Var15;
                        final zf1 zf1Var37 = zf1Var12;
                        final boolean z22 = z7;
                        final bg1 bg1Var40 = bg1Var16;
                        final boolean z23 = z8;
                        final bg1 bg1Var41 = bg1Var17;
                        final dz2 dz2Var2 = dz2Var;
                        final zf1 zf1Var38 = zf1Var13;
                        final boolean z24 = z9;
                        final zf1 zf1Var39 = zf1Var14;
                        final boolean z25 = z10;
                        final zf1 zf1Var40 = zf1Var15;
                        final boolean z26 = z11;
                        final zf1 zf1Var41 = zf1Var16;
                        final boolean z27 = z12;
                        final bg1 bg1Var42 = bg1Var18;
                        final String str11 = str2;
                        final boolean z28 = z13;
                        final bg1 bg1Var43 = bg1Var19;
                        final pg1 pg1Var4 = pg1Var2;
                        final bg1 bg1Var44 = bg1Var20;
                        final boolean z29 = z2;
                        final boolean z30 = z3;
                        final zf1 zf1Var42 = zf1Var4;
                        final zf1 zf1Var43 = zf1Var5;
                        final zf1 zf1Var44 = zf1Var6;
                        final dx4 dx4Var2 = dx4Var;
                        final zf1 zf1Var45 = zf1Var22;
                        final w83 w83Var74 = w83Var2;
                        final w83 w83Var75 = w83Var;
                        final w83 w83Var76 = w83Var24;
                        ux5.a(f16, null, d7.I(702250633, new qg1() { // from class: vi5
                            /* JADX WARN: Removed duplicated region for block: B:324:0x0ae8  */
                            /* JADX WARN: Removed duplicated region for block: B:326:0x0af9  */
                            @Override // defpackage.qg1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object e(java.lang.Object r109, java.lang.Object r110, java.lang.Object r111) {
                                /*
                                    Method dump skipped, instructions count: 4414
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.vi5.e(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                            }
                        }, ih1Var6), ih1Var6, 3072, 6);
                    } else {
                        ih1Var6.X();
                    }
                    return t45.a;
                }
            }, ih1Var2), ih1Var2, 48);
            jk5Var2 = jk5Var9;
            bg1Var22 = bg1Var25;
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
            bg1Var22 = bg1Var4;
            jk5Var2 = jk5Var;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.e(new pg1(zf1Var, zf1Var2, zf1Var3, g53Var, ek3Var, bg1Var, i, i2, u61Var, z, set, pg1Var, bg1Var2, bg1Var3, qg1Var, bg1Var22, z2, z3, zf1Var4, zf1Var5, zf1Var6, bg1Var5, bg1Var6, z4, bg1Var7, yy0Var, z5, ukVar, zf1Var7, zf1Var8, bg1Var8, bg1Var9, bg1Var10, bg1Var11, bg1Var12, bg1Var13, bg1Var14, zf1Var9, zf1Var10, str, zf1Var11, z6, bg1Var15, zf1Var12, z7, bg1Var16, z8, bg1Var17, dz2Var, zf1Var13, z9, zf1Var14, z10, zf1Var15, z11, zf1Var16, z12, bg1Var18, str2, z13, bg1Var19, pg1Var2, bg1Var20, zf1Var17, b80Var, zf1Var18, eg0Var, o01Var, zf1Var19, zf1Var20, zf1Var21, bg1Var21, jk5Var2, qg0Var, dx4Var, zf1Var22, i3) { // from class: ui5
                public final /* synthetic */ pg1 A;
                public final /* synthetic */ zf1 A0;
                public final /* synthetic */ bg1 B;
                public final /* synthetic */ b80 B0;
                public final /* synthetic */ bg1 C;
                public final /* synthetic */ zf1 C0;
                public final /* synthetic */ qg1 D;
                public final /* synthetic */ eg0 D0;
                public final /* synthetic */ bg1 E;
                public final /* synthetic */ o01 E0;
                public final /* synthetic */ boolean F;
                public final /* synthetic */ zf1 F0;
                public final /* synthetic */ boolean G;
                public final /* synthetic */ zf1 G0;
                public final /* synthetic */ zf1 H;
                public final /* synthetic */ zf1 H0;
                public final /* synthetic */ zf1 I;
                public final /* synthetic */ bg1 I0;
                public final /* synthetic */ zf1 J;
                public final /* synthetic */ jk5 J0;
                public final /* synthetic */ bg1 K;
                public final /* synthetic */ qg0 K0;
                public final /* synthetic */ bg1 L;
                public final /* synthetic */ dx4 L0;
                public final /* synthetic */ boolean M;
                public final /* synthetic */ zf1 M0;
                public final /* synthetic */ bg1 N;
                public final /* synthetic */ yy0 O;
                public final /* synthetic */ boolean P;
                public final /* synthetic */ uk Q;
                public final /* synthetic */ zf1 R;
                public final /* synthetic */ zf1 S;
                public final /* synthetic */ bg1 T;
                public final /* synthetic */ bg1 U;
                public final /* synthetic */ bg1 V;
                public final /* synthetic */ bg1 W;
                public final /* synthetic */ bg1 X;
                public final /* synthetic */ bg1 Y;
                public final /* synthetic */ bg1 Z;
                public final /* synthetic */ zf1 a0;
                public final /* synthetic */ zf1 b0;
                public final /* synthetic */ String c0;
                public final /* synthetic */ zf1 d0;
                public final /* synthetic */ boolean e0;
                public final /* synthetic */ bg1 f0;
                public final /* synthetic */ zf1 g0;
                public final /* synthetic */ boolean h0;
                public final /* synthetic */ bg1 i0;
                public final /* synthetic */ boolean j0;
                public final /* synthetic */ bg1 k0;
                public final /* synthetic */ dz2 l0;
                public final /* synthetic */ zf1 m0;
                public final /* synthetic */ boolean n0;
                public final /* synthetic */ zf1 o0;
                public final /* synthetic */ zf1 p;
                public final /* synthetic */ boolean p0;
                public final /* synthetic */ zf1 q;
                public final /* synthetic */ zf1 q0;
                public final /* synthetic */ zf1 r;
                public final /* synthetic */ boolean r0;
                public final /* synthetic */ g53 s;
                public final /* synthetic */ zf1 s0;
                public final /* synthetic */ ek3 t;
                public final /* synthetic */ boolean t0;
                public final /* synthetic */ bg1 u;
                public final /* synthetic */ bg1 u0;
                public final /* synthetic */ int v;
                public final /* synthetic */ String v0;
                public final /* synthetic */ int w;
                public final /* synthetic */ boolean w0;
                public final /* synthetic */ u61 x;
                public final /* synthetic */ bg1 x0;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ pg1 y0;
                public final /* synthetic */ Set z;
                public final /* synthetic */ bg1 z0;

                @Override // defpackage.pg1
                public final Object f(Object obj11, Object obj12) {
                    ((Integer) obj12).getClass();
                    int Z = e44.Z(385);
                    tj5.a(si1.this, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.D0, this.E0, this.F0, this.G0, this.H0, this.I0, this.J0, this.K0, this.L0, this.M0, (ih1) obj11, Z);
                    return t45.a;
                }
            });
        }
    }

    public static final void b(y4 y4Var, w83 w83Var, i21 i21Var) {
        if (!((Boolean) w83Var.getValue()).booleanValue()) {
            y4Var.a(t57.s(i21Var));
        }
        w83Var.setValue(Boolean.TRUE);
    }

    public static final vj5 c(w83 w83Var) {
        return (vj5) w83Var.getValue();
    }

    public static final og3 d(hn4 hn4Var) {
        return (og3) hn4Var.getValue();
    }

    public static final boolean e(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }

    public static final void f(w83 w83Var, boolean z) {
        w83Var.setValue(Boolean.valueOf(z));
    }

    public static final boolean g(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }

    public static final void h(w83 w83Var, boolean z) {
        w83Var.setValue(Boolean.valueOf(z));
    }

    public static final boolean i(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }

    public static final boolean j(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }

    public static final void k(w83 w83Var) {
        w83Var.setValue(Boolean.FALSE);
    }

    public static final boolean l(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }

    public static final void m(boolean z, bg1 bg1Var, y4 y4Var, jk5 jk5Var, bg1 bg1Var2, ot2 ot2Var, Context context, bg1 bg1Var3, bg1 bg1Var4, qg1 qg1Var, zf1 zf1Var, hn4 hn4Var, w83 w83Var, w83 w83Var2, w83 w83Var3, w83 w83Var4, b32 b32Var, String str, p12 p12Var, vy3 vy3Var, tn tnVar) {
        me2 me2Var;
        in4 f;
        zb3 zb3Var;
        q72 q72Var;
        String x;
        c23 c23Var;
        in4 a2;
        if (z && w55.f(p12Var)) {
            bg1Var.k(x61.q);
        }
        boolean z2 = p12Var instanceof w61;
        if (z2) {
            p(y4Var, jk5Var, qg1Var, zf1Var, hn4Var, w83Var, w83Var2, ((w61) p12Var).c(), tnVar == tn.r ? v61.q : v61.p, vy3Var, 3072);
            return;
        }
        boolean z3 = p12Var instanceof md1;
        String str2 = null;
        if (z3) {
            y4Var.a(t57.n());
            kn4 kn4Var = jk5Var.r;
            ug3 ug3Var = new ug3(((md1) p12Var).a, vy3Var, false);
            kn4Var.getClass();
            kn4Var.k(null, ug3Var);
            return;
        }
        boolean z4 = p12Var instanceof vd5;
        if (z4) {
            if (((vd5) p12Var).f) {
                return;
            }
            bg1Var2.k(p12Var);
            return;
        }
        boolean z5 = p12Var instanceof vq1;
        if (!z5) {
            Rect X = kp0.X(vy3Var);
            Bundle bundle = (Bundle) bg1Var4.k(vy3Var);
            k5 k5Var = jk5Var.g;
            if (p12Var instanceof ao) {
                me2Var = k5Var.g(((ao) p12Var).b.a, X, bundle);
            } else if (p12Var instanceof zg4) {
                me2Var = k5Var.h(to6.a((zg4) p12Var), X, bundle);
            } else {
                if (!z3 && !z4 && !z5 && !(p12Var instanceof nm4) && !z2) {
                    kp.r();
                    return;
                }
                me2Var = me2.p;
            }
            if (me2Var == me2.o) {
                y4Var.a(t57.d(tnVar));
            }
            r(b32Var, str, me2Var);
            return;
        }
        vq1 vq1Var = (vq1) p12Var;
        uq1 uq1Var = vq1Var.b;
        if (uq1Var.r && uq1Var != uq1.s && uq1Var != uq1.v) {
            w83Var3.setValue(vq1Var);
            return;
        }
        if (uq1Var == uq1.C && ot2Var != null && (a2 = ot2Var.a.a()) != null && !((Boolean) a2.getValue()).booleanValue()) {
            pl6.c(context, jk5Var.d.g());
            return;
        }
        if (uq1Var == uq1.D && ot2Var != null && !ot2Var.b.a()) {
            bg1Var3.k("android.permission.READ_CALENDAR");
            return;
        }
        if (uq1Var == uq1.E && ot2Var != null && o35.y(ot2Var.c.a, "android.permission.READ_CONTACTS") != 0) {
            bg1Var3.k("android.permission.READ_CONTACTS");
            return;
        }
        if (uq1Var == uq1.u) {
            if (((ot2Var == null || (c23Var = ot2Var.h) == null) ? null : c23Var.x()) != null) {
                c23 c23Var2 = ot2Var.h;
                if (c23Var2 == null || (x = c23Var2.x()) == null) {
                    return;
                }
                bg1Var3.k(x);
                return;
            }
        }
        if (uq1Var != uq1.J || ot2Var == null || (q72Var = ot2Var.g) == null || q72Var.o()) {
            if (ot2Var != null && (f = ot2Var.a.f()) != null && (zb3Var = (zb3) f.getValue()) != null) {
                str2 = zb3Var.c;
            }
            s(context, uq1Var, str2);
            return;
        }
        w83Var4.setValue(Boolean.TRUE);
        y4Var.a(t57.x(ro3.w, 6));
        if (q72Var != null) {
            pl6.c(context, q72Var.b());
        }
    }

    public static final void n(y4 y4Var, w83 w83Var, i74 i74Var) {
        if (!((Boolean) w83Var.getValue()).booleanValue()) {
            y4Var.a(t57.z(e74.w, null, i74Var, 2));
        }
        w83Var.setValue(Boolean.TRUE);
    }

    public static final void o(y4 y4Var, jk5 jk5Var, qg1 qg1Var, zf1 zf1Var, hn4 hn4Var, w83 w83Var, w83 w83Var2, kf2 kf2Var, v61 v61Var, vy3 vy3Var, boolean z, bz4 bz4Var) {
        vy3 vy3Var2;
        String lowerCase = kf2Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        y4Var.a(t57.l(lowerCase, v61Var));
        jk5Var.r.j(null);
        int ordinal = kf2Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                if (qg1Var == null) {
                    zf1Var.a();
                    return;
                }
                if (((og3) hn4Var.getValue()) == null || (vy3Var2 = (vy3) w83Var.getValue()) == null) {
                    vy3Var2 = vy3Var;
                }
                qg1Var.e(vy3Var, vy3Var2, Boolean.valueOf(z));
                return;
            }
            if (ordinal != 2 && ordinal != 3) {
                kp.r();
                return;
            }
        }
        w83Var2.setValue(new k61(kf2Var, vy3Var, ((og3) hn4Var.getValue()) != null, z, null, bz4Var, 16));
    }

    public static /* synthetic */ void p(y4 y4Var, jk5 jk5Var, qg1 qg1Var, zf1 zf1Var, hn4 hn4Var, w83 w83Var, w83 w83Var2, kf2 kf2Var, v61 v61Var, vy3 vy3Var, int i) {
        o(y4Var, jk5Var, qg1Var, zf1Var, hn4Var, w83Var, w83Var2, kf2Var, v61Var, (i & 512) != 0 ? null : vy3Var, (i & 1024) != 0, null);
    }

    public static final void q(y4 y4Var, w83 w83Var, i74 i74Var) {
        if (!l(w83Var)) {
            y4Var.a(t57.z(e74.E, null, i74Var, 2));
        }
        w83Var.setValue(Boolean.TRUE);
    }

    public static final void r(b32 b32Var, String str, me2 me2Var) {
        if (me2Var == me2.o || me2Var == me2.r || b32Var == null) {
            return;
        }
        b32Var.a(str, true);
    }

    public static final void s(Context context, uq1 uq1Var, String str) {
        Intent intent;
        context.getClass();
        uq1Var.getClass();
        switch (uq1Var.ordinal()) {
            case u42.s /* 0 */:
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
            case su3.LONG_FIELD_NUMBER /* 4 */:
            case 5:
                intent = new Intent("android.intent.action.SHOW_ALARMS");
                break;
            case 1:
            case 6:
            case 11:
                Uri.Builder appendPath = CalendarContract.CONTENT_URI.buildUpon().appendPath("time");
                ContentUris.appendId(appendPath, System.currentTimeMillis());
                if (pl6.b(context, new Intent("android.intent.action.VIEW", appendPath.build())) != me2.o) {
                    intent = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_CALENDAR");
                    break;
                } else {
                    return;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                intent = new Intent("android.intent.action.POWER_USAGE_SUMMARY");
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
            case su3.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 13:
            case 14:
            case ho4.e /* 15 */:
            case 16:
            case 17:
                return;
            case 10:
                if (str == null || (intent = context.getPackageManager().getLaunchIntentForPackage(str)) == null) {
                    return;
                }
                break;
            case w17.c /* 12 */:
                intent = new Intent("android.intent.action.VIEW", ContactsContract.Contacts.CONTENT_URI);
                break;
            default:
                kp.r();
                return;
        }
        intent.getClass();
        pl6.b(context, intent);
    }
}
