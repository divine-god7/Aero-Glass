package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class zl6 {
    public static final void a(int i, ih1 ih1Var) {
        ih1 ih1Var2;
        ih1Var.e0(-2108794264);
        if (ih1Var.U(i & 1, i != 0)) {
            Context context = (Context) ih1Var.j(e7.b);
            boolean f = ih1Var.f(context);
            Object P = ih1Var.P();
            if (f || P == yb0.a) {
                Drawable loadIcon = context.getApplicationInfo().loadIcon(context.getPackageManager());
                loadIcon.getClass();
                P = new z8(su6.a(loadIcon, 432, 432));
                ih1Var.m0(P);
            }
            ih1Var2 = ih1Var;
            o35.e((z8) P, th4.k(d53.a, 120.0f), null, 0.0f, null, ih1Var2, 432, 248);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new sk4(i, (byte) 4);
        }
    }

    public static final void b(boolean z, si1 si1Var, zf1 zf1Var, zf1 zf1Var2, ih1 ih1Var, int i) {
        zf1Var.getClass();
        zf1Var2.getClass();
        ih1Var.e0(-682277812);
        int i2 = (ih1Var.g(z) ? 4 : 2) | i | (ih1Var.f(si1Var) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128) | (ih1Var.h(zf1Var2) ? 2048 : 1024);
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            if (z) {
                ih1Var.d0(1461022825);
                n63.a(false, zf1Var2, ih1Var, (i2 >> 6) & 112, 1);
            } else {
                ih1Var.d0(-1952904810);
            }
            ih1Var.q(false);
            b33.f(z, null, false, d7.I(-342414188, new e12(zf1Var, si1Var, zf1Var2, (byte) 3), ih1Var), ih1Var, (i2 & 14) | 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new e24(z, si1Var, zf1Var, zf1Var2, i, (byte) 1);
        }
    }

    public static final void c(r63 r63Var, b40 b40Var, w00 w00Var, float f, mf4 mf4Var, yt4 yt4Var, ux5 ux5Var) {
        b40Var.o();
        ArrayList arrayList = r63Var.h;
        if (arrayList.size() <= 1) {
            d(r63Var, b40Var, w00Var, f, mf4Var, yt4Var, ux5Var);
        } else if (w00Var instanceof ck4) {
            d(r63Var, b40Var, w00Var, f, mf4Var, yt4Var, ux5Var);
        } else {
            if (!(w00Var instanceof kf4)) {
                g24.c();
                return;
            }
            int size = arrayList.size();
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (int i = 0; i < size; i++) {
                ca caVar = ((hm3) arrayList.get(i)).a;
                f3 += caVar.f;
                f2 = Math.max(f2, caVar.c());
            }
            Shader b = ((kf4) w00Var).b((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L));
            Matrix matrix = new Matrix();
            b.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ca caVar2 = ((hm3) arrayList.get(i2)).a;
                caVar2.f(b40Var, new x00(b), f, mf4Var, yt4Var, ux5Var);
                b40Var.h(0.0f, caVar2.f);
                matrix.setTranslate(0.0f, -caVar2.f);
                b.setLocalMatrix(matrix);
            }
        }
        b40Var.l();
    }

    public static final void d(r63 r63Var, b40 b40Var, w00 w00Var, float f, mf4 mf4Var, yt4 yt4Var, ux5 ux5Var) {
        ArrayList arrayList = r63Var.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hm3 hm3Var = (hm3) arrayList.get(i);
            hm3Var.a.f(b40Var, w00Var, f, mf4Var, yt4Var, ux5Var);
            b40Var.h(0.0f, hm3Var.a.f);
        }
    }
}
