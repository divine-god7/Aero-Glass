package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class q07 {
    public static final void a(u32 u32Var, si1 si1Var, bg1 bg1Var, zf1 zf1Var, ih1 ih1Var, int i) {
        bg1Var.getClass();
        zf1Var.getClass();
        ih1Var.e0(1044702809);
        int i2 = (ih1Var.h(u32Var) ? 4 : 2) | i | (ih1Var.f(si1Var) ? 32 : 16) | (ih1Var.h(bg1Var) ? 256 : 128) | (ih1Var.h(zf1Var) ? 2048 : 1024);
        byte b = 0;
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            if (u32Var != null) {
                ih1Var.d0(-1062942665);
                n63.a(false, zf1Var, ih1Var, (i2 >> 6) & 112, 1);
            } else {
                ih1Var.d0(1408544585);
            }
            ih1Var.q(false);
            b33.e(u32Var, null, false, d7.I(6818865, new v32(bg1Var, si1Var, zf1Var, b), ih1Var), ih1Var, (i2 & 14) | 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new b(u32Var, si1Var, bg1Var, zf1Var, i, (byte) 15);
        }
    }

    public static final void b(String str, ih1 ih1Var, int i) {
        ih1Var.e0(-1208667298);
        int i2 = (ih1Var.f(str) ? 4 : 2) | i;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) ih1Var.j(e7.b);
            boolean f = ih1Var.f(context) | ((i2 & 14) == 4);
            Object P = ih1Var.P();
            if (f || P == yb0.a) {
                try {
                    Drawable applicationIcon = context.getPackageManager().getApplicationIcon(str);
                    applicationIcon.getClass();
                    P = new z8(su6.a(applicationIcon, 432, 432));
                } catch (PackageManager.NameNotFoundException unused) {
                    P = null;
                }
                ih1Var.m0(P);
            }
            z8 z8Var = (z8) P;
            d53 d53Var = d53.a;
            if (z8Var == null) {
                ih1Var.d0(1598708064);
                r32.a(uf2.a(), null, th4.k(d53Var, 72.0f), 0L, ih1Var, 432, 8);
                ih1Var.q(false);
            } else {
                ih1Var.d0(1598812782);
                o35.e(z8Var, th4.k(d53Var, 120.0f), null, 0.0f, null, ih1Var, 432, 248);
                ih1Var.q(false);
            }
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ir1(str, i, (byte) 5);
        }
    }
}
