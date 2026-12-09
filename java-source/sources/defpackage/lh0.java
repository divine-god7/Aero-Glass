package defpackage;

import android.view.autofill.AutofillValue;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lh0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ mh0 p;

    public /* synthetic */ lh0(mh0 mh0Var, hb4 hb4Var) {
        this.o = (byte) 3;
        this.p = mh0Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        StringBuilder sb = null;
        boolean z = true;
        mh0 mh0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                tm3 tm3Var = mh0Var.G.t;
                Boolean bool = Boolean.TRUE;
                tm3Var.setValue(bool);
                mh0Var.G.s.setValue(bool);
                vp2 vp2Var = mh0Var.G;
                AutofillValue autofillValue = ((l8) ((e81) obj)).a;
                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                textValue.getClass();
                mh0.h1(vp2Var, (String) textValue, mh0Var.H);
                return bool;
            case 1:
                List list = (List) obj;
                if (mh0Var.G.d() != null) {
                    rv4 d = mh0Var.G.d();
                    d.getClass();
                    list.add(d.a);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                mh0.h1(mh0Var.G, ((rg) obj).p, mh0Var.H);
                return Boolean.TRUE;
            default:
                rg rgVar = (rg) obj;
                if (mh0Var.H) {
                    jv4 jv4Var = mh0Var.G.e;
                    if (jv4Var != null) {
                        List R = w70.R(new i81(), new k90(rgVar, 1));
                        vp2 vp2Var2 = mh0Var.G;
                        q72 q72Var = vp2Var2.d;
                        yg0 yg0Var = vp2Var2.v;
                        bv4 f = q72Var.f(R);
                        jv4Var.a(null, f);
                        yg0Var.k(f);
                    } else {
                        bv4 bv4Var = mh0Var.F;
                        String str = bv4Var.a.p;
                        long j = bv4Var.b;
                        int i = aw4.c;
                        int i2 = (int) (j >> 32);
                        int i3 = (int) (j & 4294967295L);
                        str.getClass();
                        rgVar.getClass();
                        if (i3 >= i2) {
                            sb = new StringBuilder();
                            sb.append((CharSequence) str, 0, i2);
                            sb.append((CharSequence) rgVar);
                            sb.append((CharSequence) str, i3, str.length());
                        } else {
                            kp.m(ru3.n("End index (", i3, ") is less than start index (", i2, ")."));
                        }
                        String obj2 = sb.toString();
                        int length = rgVar.p.length() + ((int) (mh0Var.F.b >> 32));
                        mh0Var.G.v.k(new bv4(4, im4.a(length, length), obj2));
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ lh0(mh0 mh0Var, byte b) {
        this.o = b;
        this.p = mh0Var;
    }
}
