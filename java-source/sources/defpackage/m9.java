package defpackage;

import android.os.Build;
import android.view.View;
import com.siddastic.launcher.HomeActivity;
import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m9 implements ia1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ m9(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(float r9, defpackage.ne0 r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.p
            bv2 r0 = (defpackage.bv2) r0
            re r1 = r0.a
            boolean r2 = r10 instanceof defpackage.hv2
            if (r2 == 0) goto L1a
            r2 = r10
            hv2 r2 = (defpackage.hv2) r2
            int r3 = r2.t
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1a
            int r3 = r3 - r4
            r2.t = r3
        L18:
            r6 = r2
            goto L20
        L1a:
            hv2 r2 = new hv2
            r2.<init>(r8, r10)
            goto L18
        L20:
            java.lang.Object r8 = r6.r
            int r10 = r6.t
            r2 = 1
            if (r10 == 0) goto L34
            if (r10 != r2) goto L2d
            defpackage.u42.R(r8)
            goto L74
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r8)
            r8 = 0
            return r8
        L34:
            defpackage.u42.R(r8)
            boolean r8 = r0.k
            if (r8 != 0) goto L74
            tm3 r8 = r1.d
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L74
            boolean r8 = r0.b()
            if (r8 != 0) goto L74
            java.lang.Object r8 = r1.d()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 <= 0) goto L74
            r8 = r2
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r9)
            lm4 r3 = defpackage.mv2.a
            r6.t = r8
            r4 = 0
            r5 = 0
            r7 = 12
            java.lang.Object r8 = defpackage.re.a(r1, r2, r3, r4, r5, r6, r7)
            bi0 r9 = defpackage.bi0.o
            if (r8 != r9) goto L74
            return r9
        L74:
            t45 r8 = defpackage.t45.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m9.a(float, ne0):java.lang.Object");
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        Object value;
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                q72 q72Var = (q72) obj2;
                if (Build.VERSION.SDK_INT >= 34) {
                    q72Var.i().startStylusHandwriting((View) q72Var.p);
                }
                return t45Var;
            case 1:
                ((s10) obj2).b.d("Depth effect: " + ((String) obj), null);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((ez3) obj2).o = obj;
                throw new a(this);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                HomeActivity homeActivity = (HomeActivity) obj2;
                homeActivity.I0 = 0L;
                homeActivity.u().a(new c5("launcher_entry_open"));
                qm3 qm3Var = homeActivity.F0;
                qm3Var.i(qm3Var.h() + 1);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Boolean) obj).getClass();
                int i = v75.a;
                ((View) obj2).requestApplyInsets();
                return t45Var;
            case 5:
                return a(((Number) obj).floatValue(), ne0Var);
            case 6:
                ((w53) obj2).q.i(((Number) obj).floatValue());
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((OverlayService) obj2).z.j((xf2) obj);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                kc4 kc4Var = (kc4) obj;
                og4 og4Var = (og4) obj2;
                kc4Var.getClass();
                og4Var.h = kc4Var;
                if (og4Var.j) {
                    og4Var.j = false;
                    og4Var.b();
                }
                Object e = og4Var.e(kc4Var.a.a, lg4.o, ne0Var);
                return e == bi0.o ? e : t45Var;
            case 9:
                ((yv3) obj2).setValue(obj);
                return t45Var;
            case 10:
                float floatValue = ((Number) obj).floatValue();
                y84 y84Var = (y84) obj2;
                if (y84Var != null) {
                    y84Var.a.i(floatValue);
                }
                return t45Var;
            default:
                String str = (String) obj;
                kn4 kn4Var = ((dx4) obj2).f;
                do {
                    value = kn4Var.getValue();
                } while (!kn4Var.i(value, rx4.a((rx4) value, null, false, false, null, str, null, null, 111)));
                return t45Var;
        }
    }
}
