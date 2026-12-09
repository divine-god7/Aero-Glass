package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class i47 {
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void a(defpackage.si1 r73, java.lang.String r74, defpackage.lz2 r75, boolean r76, defpackage.zf1 r77, defpackage.zf1 r78, defpackage.g53 r79, boolean r80, defpackage.zf1 r81, defpackage.zf1 r82, defpackage.ab0 r83, defpackage.ih1 r84, int r85) {
        /*
            Method dump skipped, instructions count: 2097
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i47.a(si1, java.lang.String, lz2, boolean, zf1, zf1, g53, boolean, zf1, zf1, ab0, ih1, int):void");
    }

    public static final void b(lz2 lz2Var, String str, ai0 ai0Var, w83 w83Var, boolean z, re reVar, re reVar2, w83 w83Var2, re reVar3, float f, pm3 pm3Var, w83 w83Var3, float f2) {
        if (d(w83Var)) {
            return;
        }
        w83Var.setValue(Boolean.TRUE);
        if (x92.j(lz2Var.a(), str)) {
            lz2Var.b(null);
        }
        kp0.M(ai0Var, null, new ew2(f2, z, reVar, reVar2, w83Var2, reVar3, f, pm3Var, w83Var3, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(boolean r14, defpackage.re r15, defpackage.re r16, defpackage.w83 r17, defpackage.re r18, float r19, defpackage.pm3 r20, float r21, defpackage.pe0 r22) {
        /*
            r0 = r22
            boolean r1 = r0 instanceof defpackage.fw2
            if (r1 == 0) goto L15
            r1 = r0
            fw2 r1 = (defpackage.fw2) r1
            int r2 = r1.s
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.s = r2
            goto L1a
        L15:
            fw2 r1 = new fw2
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.r
            int r2 = r1.s
            r3 = 1
            if (r2 == 0) goto L2e
            if (r2 != r3) goto L27
            defpackage.u42.R(r0)
            goto L50
        L27:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r14)
            r14 = 0
            return r14
        L2e:
            defpackage.u42.R(r0)
            hw2 r4 = new hw2
            r13 = 0
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r10 = r19
            r12 = r20
            r11 = r21
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r1.s = r3
            java.lang.Object r14 = defpackage.n63.o(r4, r1)
            bi0 r15 = defpackage.bi0.o
            if (r14 != r15) goto L50
            return r15
        L50:
            t45 r14 = defpackage.t45.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i47.c(boolean, re, re, w83, re, float, pm3, float, pe0):java.lang.Object");
    }

    public static final boolean d(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }

    public static final void e(lz2 lz2Var, String str, ai0 ai0Var, w83 w83Var, w83 w83Var2, boolean z, re reVar, float f) {
        if (d(w83Var)) {
            return;
        }
        if (x92.j(lz2Var.a(), str)) {
            lz2Var.b(null);
        }
        ((zf1) w83Var2.getValue()).a();
        kp0.M(ai0Var, null, new iw2(f, z, reVar, null), 3);
    }

    public static final Object f(re reVar, boolean z, float f, float f2, lz2 lz2Var, String str, float f3, float f4, pm3 pm3Var, ai0 ai0Var, w83 w83Var, boolean z2, re reVar2, re reVar3, w83 w83Var2, w83 w83Var3, w83 w83Var4, float f5, rq4 rq4Var) {
        float floatValue = ((Number) reVar.d()).floatValue();
        float d = r47.d(floatValue, f5);
        t45 t45Var = t45.a;
        if (floatValue < 0.0f && z && (floatValue < (-pm3Var.h()) * 0.5f || d < (-pm3Var.h()))) {
            b(lz2Var, str, ai0Var, w83Var, z2, reVar2, reVar3, w83Var2, reVar, f, pm3Var, w83Var3, f5);
            return t45Var;
        }
        if (floatValue > 0.0f && (floatValue > pm3Var.h() * 0.5f || d > pm3Var.h())) {
            e(lz2Var, str, ai0Var, w83Var, w83Var4, z2, reVar, f5);
            return t45Var;
        }
        bi0 bi0Var = bi0.o;
        if (floatValue < 0.0f && d < (-ru3.b(f2, f, 2.0f, f))) {
            lz2Var.b(str);
            Object g = g(z2, reVar, -f2, f5, rq4Var);
            if (g == bi0Var) {
                return g;
            }
        } else if (floatValue <= 0.0f || d <= ru3.b(f4, f3, 2.0f, f3)) {
            if (x92.j(lz2Var.a(), str)) {
                lz2Var.b(null);
            }
            Object g2 = g(z2, reVar, 0.0f, f5, rq4Var);
            if (g2 == bi0Var) {
                return g2;
            }
        } else {
            lz2Var.b(str);
            Object g3 = g(z2, reVar, f4, f5, rq4Var);
            if (g3 == bi0Var) {
                return g3;
            }
        }
        return t45Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object g(boolean r9, defpackage.re r10, float r11, float r12, defpackage.pe0 r13) {
        /*
            boolean r0 = r13 instanceof defpackage.jw2
            if (r0 == 0) goto L14
            r0 = r13
            jw2 r0 = (defpackage.jw2) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.s = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            jw2 r0 = new jw2
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.r
            int r0 = r6.s
            t45 r8 = defpackage.t45.a
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L37
            if (r0 == r2) goto L33
            if (r0 != r1) goto L2c
            defpackage.u42.R(r13)
            return r8
        L2c:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r9)
            r9 = 0
            return r9
        L33:
            defpackage.u42.R(r13)
            return r8
        L37:
            defpackage.u42.R(r13)
            bi0 r13 = defpackage.bi0.o
            if (r9 == 0) goto L4c
            java.lang.Float r9 = new java.lang.Float
            r9.<init>(r11)
            r6.s = r2
            java.lang.Object r9 = r10.e(r6, r9)
            if (r9 != r13) goto L67
            goto L66
        L4c:
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r11)
            lm4 r3 = defpackage.to.b()
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r12)
            r6.s = r1
            r5 = 0
            r7 = 8
            r1 = r10
            java.lang.Object r9 = defpackage.re.a(r1, r2, r3, r4, r5, r6, r7)
            if (r9 != r13) goto L67
        L66:
            return r13
        L67:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i47.g(boolean, re, float, float, pe0):java.lang.Object");
    }

    public static final void h(final si1 si1Var, final String str, final boolean z, final float f, final zf1 zf1Var, final zf1 zf1Var2, ih1 ih1Var, final int i) {
        int i2;
        ih1Var.e0(718383080);
        int i3 = i & 6;
        b00 b00Var = b00.a;
        if (i3 == 0) {
            i2 = (ih1Var.f(b00Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.f(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var.c(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= ih1Var.h(zf1Var2) ? 1048576 : 524288;
        }
        if (ih1Var.U(i2 & 1, (599187 & i2) != 599186)) {
            float D = ((tu0) ih1Var.j(qc0.h)).D(f);
            g53 b = b00Var.b(d53.a);
            int i4 = 458752 & i2;
            boolean z2 = (i4 == 131072) | ((i2 & 7168) == 2048);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (z2 || P == obj) {
                P = new sb(zf1Var, z, r15);
                ih1Var.m0(P);
            }
            g53 z3 = u42.z(b, (qg1) P);
            boolean c = (i4 == 131072) | ih1Var.c(D);
            Object P2 = ih1Var.P();
            byte b2 = 3;
            if (c || P2 == obj) {
                P2 = new wt0(zf1Var, D, b2);
                ih1Var.m0(P2);
            }
            g53 C = n63.C(z3, (bg1) P2);
            int i5 = 3670016 & i2;
            boolean z4 = i5 == 1048576;
            Object P3 = ih1Var.P();
            if (z4 || P3 == obj) {
                P3 = new al(zf1Var2, (byte) 24);
                ih1Var.m0(P3);
            }
            g53 b3 = va4.b(C, false, (bg1) P3);
            r15 = i5 != 1048576 ? (byte) 0 : (byte) 1;
            Object P4 = ih1Var.P();
            if (r15 != 0 || P4 == obj) {
                P4 = new om(zf1Var2, (byte) 13);
                ih1Var.m0(P4);
            }
            d7.b(si1Var, tq4.a(b3, zf1Var2, (PointerInputEventHandler) P4), new vn1(bz2.y), null, g70.t, null, null, new b80(b80.d), d7.I(281590565, new op4(str, b2), ih1Var), ih1Var, ((i2 >> 3) & 14) | 113270784, 104);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: sv2
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    i47.h(si1.this, str, z, f, zf1Var, zf1Var2, (ih1) obj2, e44.Z(i | 1));
                    return t45.a;
                }
            };
        }
    }
}
