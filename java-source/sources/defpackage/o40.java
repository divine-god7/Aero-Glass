package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o40 implements e25 {
    public final k44 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final d70 e;
    public final d70 f;

    public o40(Context context, d70 d70Var, d70 d70Var2) {
        mc2 mc2Var = new mc2();
        oq oqVar = oq.a;
        mc2Var.a(zx.class, oqVar);
        mc2Var.a(ss.class, oqVar);
        vq vqVar = vq.a;
        mc2Var.a(yz2.class, vqVar);
        mc2Var.a(av.class, vqVar);
        pq pqVar = pq.a;
        mc2Var.a(y60.class, pqVar);
        mc2Var.a(ts.class, pqVar);
        nq nqVar = nq.a;
        mc2Var.a(q5.class, nqVar);
        mc2Var.a(qs.class, nqVar);
        uq uqVar = uq.a;
        mc2Var.a(vz2.class, uqVar);
        mc2Var.a(zu.class, uqVar);
        qq qqVar = qq.a;
        mc2Var.a(x90.class, qqVar);
        mc2Var.a(us.class, qqVar);
        tq tqVar = tq.a;
        mc2Var.a(c61.class, tqVar);
        mc2Var.a(su.class, tqVar);
        sq sqVar = sq.a;
        mc2Var.a(b61.class, sqVar);
        mc2Var.a(ru.class, sqVar);
        wq wqVar = wq.a;
        mc2Var.a(ka3.class, wqVar);
        mc2Var.a(cv.class, wqVar);
        rq rqVar = rq.a;
        mc2Var.a(v51.class, rqVar);
        mc2Var.a(qu.class, rqVar);
        mc2Var.r = true;
        this.a = new k44(mc2Var);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(j20.c);
        this.e = d70Var2;
        this.f = d70Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(nt4.c("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a5, code lost:
    
        if (((defpackage.ia3) defpackage.ia3.o.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ou a(defpackage.ou r8) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o40.a(ou):ou");
    }
}
