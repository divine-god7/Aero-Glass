package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m40 implements t65 {
    public Object o;
    public Object p;
    public Object q;
    public Object r;

    public m40(m40 m40Var, lx5 lx5Var) {
        this.o = new HashMap();
        this.r = new HashMap();
        this.p = m40Var;
        this.q = lx5Var;
    }

    public void b(qs3 qs3Var, boolean z) {
        et3 et3Var = (et3) this.r;
        List list = qs3Var.a;
        List list2 = list;
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            if (((xs3) list.get(i)).l()) {
                h(qs3Var);
                return;
            }
        }
        ok2 ok2Var = (ok2) this.p;
        if (ok2Var == null) {
            kp.w("layoutCoordinates not set");
            return;
        }
        py5.a(qs3Var, ok2Var.U(0L), new ow1(this, et3Var, (byte) 27), false);
        if (((dt3) this.q) == dt3.p) {
            if (z) {
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((xs3) list.get(i2)).a();
                }
            }
            h77 h77Var = qs3Var.b;
            if (h77Var != null) {
                h77Var.b = !et3Var.c;
            }
        }
    }

    public void c() {
        et3 et3Var = (et3) this.r;
        if (((dt3) this.q) == dt3.p) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            obtain.setSource(0);
            ((td) et3Var.h()).k(obtain);
            obtain.recycle();
            this.q = dt3.o;
            et3Var.c = false;
            this.o = null;
        }
    }

    @Override // defpackage.q65
    public long d(lg lgVar, lg lgVar2, lg lgVar3) {
        int b = lgVar.b();
        long j = 0;
        for (int i = 0; i < b; i++) {
            j = Math.max(j, ((mg) this.p).get(i).b(lgVar.a(i), lgVar2.a(i), lgVar3.a(i)));
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0118 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(defpackage.qs3 r12, defpackage.rs3 r13) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m40.e(qs3, rs3):void");
    }

    public void f() {
        Handler handler = (Handler) this.p;
        pc pcVar = (pc) this.r;
        handler.removeCallbacks(pcVar);
        if (((Boolean) ((je) this.q).a()).booleanValue()) {
            handler.postDelayed(pcVar, 10000L);
        }
    }

    public void g(ok2 ok2Var) {
        this.p = ok2Var;
    }

    public void h(qs3 qs3Var) {
        if (((dt3) this.q) == dt3.p) {
            ok2 ok2Var = (ok2) this.p;
            if (ok2Var == null) {
                kp.w("layoutCoordinates not set");
                return;
            }
            py5.a(qs3Var, ok2Var.U(0L), new iz1((et3) this.r, (byte) 24), true);
        }
        this.q = dt3.q;
    }

    public iw5 i(m40 m40Var, gr6... gr6VarArr) {
        iw5 iw5Var = iw5.f;
        for (gr6 gr6Var : gr6VarArr) {
            iw5Var = rr6.c(gr6Var);
            je6.k((m40) this.o);
            if ((iw5Var instanceof mw5) || (iw5Var instanceof gw5)) {
                iw5Var = ((lx5) this.p).d(m40Var, iw5Var);
            }
        }
        return iw5Var;
    }

    public iw5 j(iw5 iw5Var) {
        return ((lx5) this.q).d(this, iw5Var);
    }

    public iw5 l(yq5 yq5Var) {
        iw5 iw5Var = iw5.f;
        Iterator q = yq5Var.q();
        while (q.hasNext()) {
            iw5Var = ((lx5) this.q).d(this, yq5Var.s(((Integer) q.next()).intValue()));
            if (iw5Var instanceof hs5) {
                break;
            }
        }
        return iw5Var;
    }

    public m40 m() {
        return new m40(this, (lx5) this.q);
    }

    @Override // defpackage.q65
    public lg n(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        lg lgVar4 = (lg) this.o;
        if (lgVar4 == null) {
            lgVar4 = lgVar3.c();
            this.o = lgVar4;
        }
        int b = lgVar4.b();
        int i = 0;
        while (true) {
            lg lgVar5 = (lg) this.o;
            if (i >= b) {
                if (lgVar5 != null) {
                    return lgVar5;
                }
                x92.g0("velocityVector");
                throw null;
            }
            if (lgVar5 == null) {
                x92.g0("velocityVector");
                throw null;
            }
            long j2 = j;
            lgVar5.e(((mg) this.p).get(i).d(lgVar.a(i), lgVar2.a(i), lgVar3.a(i), j2), i);
            i++;
            j = j2;
        }
    }

    @Override // defpackage.q65
    public lg p(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        lg lgVar4 = (lg) this.q;
        if (lgVar4 == null) {
            lgVar4 = lgVar.c();
            this.q = lgVar4;
        }
        int b = lgVar4.b();
        int i = 0;
        while (true) {
            lg lgVar5 = (lg) this.q;
            if (i >= b) {
                if (lgVar5 != null) {
                    return lgVar5;
                }
                x92.g0("valueVector");
                throw null;
            }
            if (lgVar5 == null) {
                x92.g0("valueVector");
                throw null;
            }
            long j2 = j;
            lgVar5.e(((mg) this.p).get(i).c(lgVar.a(i), lgVar2.a(i), lgVar3.a(i), j2), i);
            i++;
            j = j2;
        }
    }

    @Override // defpackage.q65
    public lg q(lg lgVar, lg lgVar2, lg lgVar3) {
        lg lgVar4 = (lg) this.r;
        if (lgVar4 == null) {
            lgVar4 = lgVar3.c();
            this.r = lgVar4;
        }
        int b = lgVar4.b();
        int i = 0;
        while (true) {
            lg lgVar5 = (lg) this.r;
            if (i >= b) {
                if (lgVar5 != null) {
                    return lgVar5;
                }
                x92.g0("endVelocityVector");
                throw null;
            }
            if (lgVar5 == null) {
                x92.g0("endVelocityVector");
                throw null;
            }
            lgVar5.e(((mg) this.p).get(i).e(lgVar.a(i), lgVar2.a(i), lgVar3.a(i)), i);
            i++;
        }
    }

    public boolean r(String str) {
        if (((HashMap) this.o).containsKey(str)) {
            return true;
        }
        m40 m40Var = (m40) this.p;
        if (m40Var != null) {
            return m40Var.r(str);
        }
        return false;
    }

    public void s(String str, iw5 iw5Var) {
        m40 m40Var;
        HashMap hashMap = (HashMap) this.o;
        if (!hashMap.containsKey(str) && (m40Var = (m40) this.p) != null && m40Var.r(str)) {
            m40Var.s(str, iw5Var);
        } else {
            if (((HashMap) this.r).containsKey(str)) {
                return;
            }
            if (iw5Var == null) {
                hashMap.remove(str);
            } else {
                hashMap.put(str, iw5Var);
            }
        }
    }

    public void t(String str, iw5 iw5Var) {
        if (((HashMap) this.r).containsKey(str)) {
            return;
        }
        HashMap hashMap = (HashMap) this.o;
        if (iw5Var == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, iw5Var);
        }
    }

    public iw5 u(String str) {
        HashMap hashMap = (HashMap) this.o;
        if (hashMap.containsKey(str)) {
            return (iw5) hashMap.get(str);
        }
        m40 m40Var = (m40) this.p;
        if (m40Var != null) {
            return m40Var.u(str);
        }
        throw new IllegalArgumentException(str + " is not defined");
    }

    public m40(URL url, ss ssVar, String str, String str2) {
        this.p = url;
        this.q = ssVar;
        this.r = str;
        this.o = str2;
    }

    public m40(mg mgVar) {
        this.p = mgVar;
    }

    public m40(aa1 aa1Var) {
        this(new qs1(aa1Var));
    }
}
