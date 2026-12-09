package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class kl1 {
    public static final t11 a = new t11(new oc0((byte) 13), (byte) 0);

    /* JADX WARN: Removed duplicated region for block: B:100:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final defpackage.mo1 r25, final defpackage.el1 r26, float r27, defpackage.wl1 r28, defpackage.jp1 r29, final defpackage.ab0 r30, defpackage.ih1 r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl1.a(mo1, el1, float, wl1, jp1, ab0, ih1, int, int):void");
    }

    public static final el1 b(final mo1 mo1Var, boolean z, boolean z2, ih1 ih1Var, int i, int i2) {
        final boolean z3 = (i2 & 2) != 0 ? false : z;
        boolean z4 = (i2 & 4) == 0;
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        final Context context = (Context) ih1Var.j(e7.b);
        final er2 h = ((br2) ih1Var.j(vt2.a)).h();
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (P == obj) {
            P = new el1();
            ih1Var.m0(P);
        }
        final el1 el1Var = (el1) P;
        Object P2 = ih1Var.P();
        Object obj2 = P2;
        if (P2 == obj) {
            or2 or2Var = new or2();
            or2Var.a = el1.b;
            ih1Var.m0(or2Var);
            obj2 = or2Var;
        }
        or2 or2Var2 = (or2) obj2;
        if (z3) {
            ih1Var.d0(-2099016031);
            ih1Var.q(false);
        } else {
            ih1Var.d0(-2099398509);
            if (z4) {
                ih1Var.d0(-2099383381);
                Object P3 = ih1Var.P();
                if (P3 == obj) {
                    P3 = new oc0((byte) 14);
                    ih1Var.m0(P3);
                }
                b33.c(el1Var, or2Var2, (zf1) P3, ih1Var, 454);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-2099258327);
                boolean h2 = ih1Var.h(or2Var2);
                Object P4 = ih1Var.P();
                if (h2 || P4 == obj) {
                    P4 = new hm(or2Var2, el1Var, null, (byte) 6);
                    ih1Var.m0(P4);
                }
                kp0.n((pg1) P4, ih1Var, el1Var);
                ih1Var.q(false);
            }
            if (z2) {
                ih1Var.d0(-483353375);
                b33.m(el1Var, or2Var2, mo1Var, ih1Var, 70);
            } else {
                ih1Var.d0(-2099021983);
            }
            ih1Var.q(false);
            ih1Var.q(false);
        }
        Object[] objArr = {context, h, mo1Var, Boolean.valueOf(z3)};
        boolean g = ih1Var.g(z3) | ih1Var.h(context) | ih1Var.d(mo1Var.ordinal()) | ih1Var.h(h);
        Object P5 = ih1Var.P();
        if (g || P5 == obj) {
            Object obj3 = new bg1() { // from class: fl1
                @Override // defpackage.bg1
                public final Object k(Object obj4) {
                    ((ex0) obj4).getClass();
                    if (!z3) {
                        return new jl1();
                    }
                    hy4 hy4Var = new hy4(context, el1Var);
                    r4 r4Var = new r4(hy4Var, mo1Var, (byte) 2);
                    er2 er2Var = h;
                    er2Var.a(r4Var);
                    return new af(er2Var, r4Var, hy4Var, (byte) 1);
                }
            };
            ih1Var.m0(obj3);
            P5 = obj3;
        }
        kp0.l(objArr, (bg1) P5, ih1Var);
        return el1Var;
    }
}
