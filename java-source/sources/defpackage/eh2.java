package defpackage;

import android.content.res.Resources;
import com.siddastic.launcher.overlay.OverlayService;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class eh2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ int t;
    public /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eh2(Object obj, int i, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
        this.t = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((eh2) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case 1:
                ((eh2) r((ne0) obj2, (a84) obj)).t(t45Var);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((eh2) r((ne0) obj2, (a84) obj)).t(t45Var);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((eh2) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            default:
                return ((eh2) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                eh2 eh2Var = new eh2(this.t, ne0Var);
                eh2Var.u = obj;
                return eh2Var;
            case 1:
                return new eh2((ym2) this.u, this.t, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new eh2((bp2) this.u, this.t, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new eh2((OverlayService) this.u, this.t, ne0Var, (byte) 3);
            default:
                return new eh2((Resources) this.u, this.t, ne0Var, (byte) 4);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        int i = this.t;
        switch (b) {
            case u42.s /* 0 */:
                m83 m83Var = (m83) this.u;
                u42.R(obj);
                iu3 iu3Var = gk2.g;
                m83Var.e(gk2.q0, new Integer(b33.y(i, 4, 5)));
                return t45Var;
            case 1:
                u42.R(obj);
                ym2 ym2Var = (ym2) this.u;
                sm2 sm2Var = ym2Var.d;
                if (sm2Var.b.h() != i || sm2Var.c.h() != 0) {
                    fi fiVar = ym2Var.m;
                    fiVar.g();
                    fiVar.c = null;
                    cq0 cq0Var = ym2Var.a;
                }
                sm2Var.a(i, 0);
                sm2Var.e = null;
                gl2 gl2Var = ym2Var.j;
                if (gl2Var != null) {
                    gl2Var.k();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u42.R(obj);
                ((bp2) this.u).k(i);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                u42.R(obj);
                hj3 hj3Var = ((OverlayService) this.u).O;
                if (hj3Var != null) {
                    hj3Var.a(i);
                }
                return t45Var;
            default:
                u42.R(obj);
                InputStream openRawResource = ((Resources) this.u).openRawResource(i);
                openRawResource.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openRawResource, c60.a), 8192);
                try {
                    String d = jm4.d(bufferedReader);
                    bufferedReader.close();
                    return d;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh2(int i, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 0;
        this.t = i;
    }
}
