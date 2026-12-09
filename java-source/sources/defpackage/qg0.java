package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qg0 extends c85 {
    public final dc b;
    public final x33 c;
    public final gk2 d;
    public final jb e;
    public final io3 f;
    public final Context g;
    public final kn4 h;
    public final ay3 i;

    public qg0(dc dcVar, x33 x33Var, gk2 gk2Var, jb jbVar, io3 io3Var, Context context) {
        dcVar.getClass();
        x33Var.getClass();
        gk2Var.getClass();
        jbVar.getClass();
        io3Var.getClass();
        this.b = dcVar;
        this.c = x33Var;
        this.d = gk2Var;
        this.e = jbVar;
        this.f = io3Var;
        this.g = context;
        kn4 f = o35.f(io3Var.a.a());
        this.h = f;
        this.i = or4.d0(new ra1(new ha1[]{dcVar.p, x33Var.f(), new fd(gk2Var.b, (byte) 3), jbVar.h, f}, new pg0(null), (byte) 2), x92.D(this), new fn4(5000L, Long.MAX_VALUE), new kg0((tg0) dcVar.p.o.getValue(), (zb3) x33Var.f().getValue(), ((Boolean) jbVar.h.o.getValue()).booleanValue(), 24));
    }

    public static ArrayList X(String... strArr) {
        ArrayList G0 = v70.G0(aq.D0(strArr), "android.settings.SETTINGS");
        ArrayList arrayList = new ArrayList(w70.s(G0, 10));
        int size = G0.size();
        int i = 0;
        while (i < size) {
            Object obj = G0.get(i);
            i++;
            arrayList.add(new Intent((String) obj));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00df, code lost:
    
        if (r8.getRingerMode() == r2) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent Y(defpackage.re0 r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg0.Y(re0, java.lang.String):android.content.Intent");
    }

    public final gc Z() {
        this.h.j(this.f.a.a());
        dc dcVar = this.b;
        dcVar.a().post(new xb(dcVar, (byte) 0));
        return new gc(new yb(dcVar), this.c.d(), (byte) 1);
    }
}
