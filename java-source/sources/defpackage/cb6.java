package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cb6 implements y11, q06, oe0, n47 {
    public static final /* synthetic */ cb6 p = new cb6(1);
    public static final /* synthetic */ cb6 q = new cb6(2);
    public static final /* synthetic */ cb6 r = new cb6(3);
    public final /* synthetic */ byte o;

    public /* synthetic */ cb6(byte b) {
        this.o = b;
    }

    @Override // defpackage.y11
    public x11 a(Context context, String str, w11 w11Var) {
        int a;
        int i = -1;
        switch (this.o) {
            case u42.s /* 0 */:
                x11 x11Var = new x11();
                int a2 = w11Var.a(context, str, true);
                x11Var.b = a2;
                if (a2 != 0) {
                    x11Var.c = 1;
                } else {
                    int b = w11Var.b(context, str);
                    x11Var.a = b;
                    if (b != 0) {
                        x11Var.c = -1;
                    }
                }
                return x11Var;
            default:
                x11 x11Var2 = new x11();
                int b2 = w11Var.b(context, str);
                x11Var2.a = b2;
                int i2 = 0;
                if (b2 != 0) {
                    a = w11Var.a(context, str, false);
                    x11Var2.b = a;
                } else {
                    a = w11Var.a(context, str, true);
                    x11Var2.b = a;
                }
                int i3 = x11Var2.a;
                if (i3 != 0) {
                    i2 = i3;
                } else if (a == 0) {
                    i = 0;
                    x11Var2.c = i;
                    return x11Var2;
                }
                if (i2 < a) {
                    i = 1;
                }
                x11Var2.c = i;
                return x11Var2;
        }
    }

    @Override // defpackage.oe0
    public Object g(t67 t67Var) {
        ds5 e;
        qr6 qr6Var = (qr6) t67Var.h();
        cy6 z = fy6.z();
        String str = qr6Var.o;
        z.c();
        ((fy6) z.p).A(str);
        String str2 = qr6Var.q;
        z.c();
        ((fy6) z.p).C(str2);
        boolean z2 = qr6Var.t;
        z.c();
        ((fy6) z.p).F(z2);
        long j = qr6Var.u;
        z.c();
        ((fy6) z.p).G(j);
        byte[] bArr = qr6Var.p;
        if (bArr != null) {
            hr5 l = ir5.l(bArr, 0, bArr.length);
            z.c();
            ((fy6) z.p).B(l);
        }
        for (jr6 jr6Var : qr6Var.r) {
            for (ls6 ls6Var : jr6Var.p) {
                int i = ls6Var.u;
                String str3 = ls6Var.o;
                if (i == 1) {
                    iy6 z3 = ly6.z();
                    z3.h(str3);
                    if (i != 1) {
                        kp.q("Not a long type");
                        return null;
                    }
                    long j2 = ls6Var.p;
                    z3.c();
                    ((ly6) z3.p).C(j2);
                    e = z3.e();
                } else if (i == 2) {
                    iy6 z4 = ly6.z();
                    z4.h(str3);
                    if (i != 2) {
                        kp.q("Not a boolean type");
                        return null;
                    }
                    boolean z5 = ls6Var.q;
                    z4.c();
                    ((ly6) z4.p).D(z5);
                    e = z4.e();
                } else if (i == 3) {
                    iy6 z6 = ly6.z();
                    z6.h(str3);
                    if (i != 3) {
                        kp.q("Not a double type");
                        return null;
                    }
                    double d = ls6Var.r;
                    z6.c();
                    ((ly6) z6.p).E(d);
                    e = z6.e();
                } else if (i == 4) {
                    iy6 z7 = ly6.z();
                    z7.h(str3);
                    if (i != 4) {
                        kp.q("Not a String type");
                        return null;
                    }
                    String str4 = ls6Var.s;
                    o35.t(str4);
                    z7.c();
                    ((ly6) z7.p).F(str4);
                    e = z7.e();
                } else {
                    if (i != 5) {
                        kp.q(ge.h(i, "Unrecognized flag type: ", new StringBuilder(String.valueOf(i).length() + 24)));
                        return null;
                    }
                    iy6 z8 = ly6.z();
                    z8.h(str3);
                    if (i != 5) {
                        kp.q("Not a bytes type");
                        return null;
                    }
                    byte[] bArr2 = ls6Var.t;
                    o35.t(bArr2);
                    hr5 l2 = ir5.l(bArr2, 0, bArr2.length);
                    z8.c();
                    ((ly6) z8.p).G(l2);
                    e = z8.e();
                }
                z.c();
                ((fy6) z.p).D((ly6) e);
            }
            String[] strArr = jr6Var.q;
            if (strArr != null) {
                for (String str5 : strArr) {
                    z.c();
                    ((fy6) z.p).E(str5);
                }
            }
        }
        return (fy6) z.e();
    }

    @Override // defpackage.q06
    public Object zza() {
        switch (this.o) {
            case 1:
                List list = xc6.a;
                return (Boolean) vu5.b.get();
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new Boolean(((Boolean) bv5.a.get()).booleanValue());
            default:
                return new Boolean(((Boolean) yv5.a.get()).booleanValue());
        }
    }
}
