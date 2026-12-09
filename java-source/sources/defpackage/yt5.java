package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yt5 implements xg1 {
    public static final /* synthetic */ yt5 b = new yt5(0);
    public static final /* synthetic */ yt5 c = new yt5(1);
    public static final /* synthetic */ yt5 d = new yt5(2);
    public static final /* synthetic */ yt5 e = new yt5(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ yt5(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.xg1
    public final Object apply(Object obj) {
        switch (this.a) {
            case u42.s /* 0 */:
                Context context = (Context) obj;
                String str = zt5.b;
                if (str == null) {
                    synchronized (zt5.class) {
                        try {
                            str = zt5.b;
                            if (str == null) {
                                str = gw6.b(context, "com.google.android.gms.measurement");
                                zt5.b = str;
                            }
                        } finally {
                        }
                    }
                }
                return str;
            case 1:
                pv0 pv0Var = e37.h;
                return "";
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                fy6 fy6Var = (fy6) obj;
                f57 A = g57.A();
                if (fy6Var == null) {
                    return (g57) A.e();
                }
                for (ly6 ly6Var : fy6Var.x()) {
                    h57 z = j57.z();
                    String t = ly6Var.t();
                    z.c();
                    ((j57) z.p).A(t);
                    int H = ly6Var.H();
                    int i = H - 1;
                    if (H == 0) {
                        throw null;
                    }
                    if (i == 0) {
                        long u = ly6Var.u();
                        z.c();
                        ((j57) z.p).B(u);
                    } else if (i == 1) {
                        boolean v = ly6Var.v();
                        z.c();
                        ((j57) z.p).C(v);
                    } else if (i == 2) {
                        double w = ly6Var.w();
                        z.c();
                        ((j57) z.p).D(w);
                    } else if (i == 3) {
                        String x = ly6Var.x();
                        z.c();
                        ((j57) z.p).E(x);
                    } else {
                        if (i != 4) {
                            kp.w("No known flag type");
                            return null;
                        }
                        ir5 y = ly6Var.y();
                        z.c();
                        ((j57) z.p).F(y);
                    }
                    j57 j57Var = (j57) z.e();
                    A.c();
                    ((g57) A.p).G(j57Var);
                }
                String w2 = fy6Var.w();
                A.c();
                ((g57) A.p).E(w2);
                String t2 = fy6Var.t();
                A.c();
                ((g57) A.p).C(t2);
                long y2 = fy6Var.y();
                A.c();
                ((g57) A.p).F(y2);
                if (fy6Var.u()) {
                    ir5 v2 = fy6Var.v();
                    A.c();
                    ((g57) A.p).D(v2);
                }
                return (g57) A.e();
            default:
                py6 py6Var = (py6) obj;
                if (py6Var.o != 29514) {
                    throw py6Var;
                }
                p07 w3 = r07.w();
                f07 I = h07.I();
                long currentTimeMillis = System.currentTimeMillis();
                I.c();
                ((h07) I.p).K(currentTimeMillis);
                w3.c();
                ((r07) w3.p).x((h07) I.e());
                return (r07) w3.e();
        }
    }
}
