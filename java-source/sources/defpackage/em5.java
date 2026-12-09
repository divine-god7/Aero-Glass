package defpackage;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class em5 implements kt1, lt1 {
    public final bh e;
    public final kh f;
    public final c23 g;
    public final int j;
    public final qm5 k;
    public boolean l;
    public final /* synthetic */ mt1 p;
    public final LinkedList d = new LinkedList();
    public final HashSet h = new HashSet();
    public final HashMap i = new HashMap();
    public final ArrayList m = new ArrayList();
    public ed0 n = null;
    public int o = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public em5(mt1 mt1Var, ht1 ht1Var) {
        this.p = mt1Var;
        Looper looper = mt1Var.m.getLooper();
        ki0 a = ht1Var.a();
        sh shVar = new sh((zp) a.p, (String) a.q, (String) a.r);
        bh c = ((zl5) ht1Var.c.p).c(ht1Var.a, looper, shVar, ht1Var.d, this, this);
        String str = ht1Var.b;
        if (str != null && (c instanceof ix)) {
            ((ix) c).G = str;
        }
        if (str != null && (c instanceof kb3)) {
            ge.q(c);
            throw null;
        }
        this.e = c;
        this.f = ht1Var.e;
        this.g = new c23((byte) 25);
        this.j = ht1Var.g;
        if (!c.j()) {
            this.k = null;
            return;
        }
        Context context = mt1Var.e;
        jn5 jn5Var = mt1Var.m;
        ki0 a2 = ht1Var.a();
        this.k = new qm5(context, jn5Var, new sh((zp) a2.p, (String) a2.q, (String) a2.r));
    }

    @Override // defpackage.kt1
    public final void a(int i) {
        Looper myLooper = Looper.myLooper();
        jn5 jn5Var = this.p.m;
        if (myLooper == jn5Var.getLooper()) {
            j(i);
        } else {
            jn5Var.post(new n30(this, i, (byte) 1));
        }
    }

    @Override // defpackage.lt1
    public final void b(ed0 ed0Var) {
        p(ed0Var, null);
    }

    @Override // defpackage.kt1
    public final void c() {
        Looper myLooper = Looper.myLooper();
        jn5 jn5Var = this.p.m;
        if (myLooper == jn5Var.getLooper()) {
            i();
        } else {
            jn5Var.post(new dw0((Object) this, (byte) 2));
        }
    }

    public final j61 d(j61[] j61VarArr) {
        if (j61VarArr == null || j61VarArr.length == 0) {
            return null;
        }
        j61[] f = this.e.f();
        if (f == null) {
            f = new j61[0];
        }
        xp xpVar = new xp(f.length);
        for (j61 j61Var : f) {
            xpVar.put(j61Var.o, Long.valueOf(j61Var.b()));
        }
        for (j61 j61Var2 : j61VarArr) {
            Long l = (Long) xpVar.get(j61Var2.o);
            if (l == null || l.longValue() < j61Var2.b()) {
                return j61Var2;
            }
        }
        return null;
    }

    public final void e(ed0 ed0Var) {
        HashSet hashSet = this.h;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else if (it.next() != null) {
            kp.x();
        } else {
            if (ft2.a(ed0Var, ed0.t)) {
                this.e.g();
            }
            throw null;
        }
    }

    public final void f(Status status) {
        o35.p(this.p.m);
        g(status, null, false);
    }

    public final void g(Status status, Exception exc, boolean z) {
        o35.p(this.p.m);
        if ((status == null) == (exc == null)) {
            kp.q("Status XOR exception should be null");
            return;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            km5 km5Var = (km5) it.next();
            if (!z || km5Var.a == 2) {
                if (status != null) {
                    km5Var.c(status);
                } else {
                    km5Var.d(exc);
                }
                it.remove();
            }
        }
    }

    public final void h() {
        LinkedList linkedList = this.d;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            km5 km5Var = (km5) arrayList.get(i);
            if (!this.e.isConnected()) {
                return;
            }
            if (l(km5Var)) {
                linkedList.remove(km5Var);
            }
        }
    }

    public final void i() {
        bh bhVar = this.e;
        mt1 mt1Var = this.p;
        o35.p(mt1Var.m);
        this.n = null;
        e(ed0.t);
        jn5 jn5Var = mt1Var.m;
        if (this.l) {
            kh khVar = this.f;
            jn5Var.removeMessages(11, khVar);
            jn5Var.removeMessages(9, khVar);
            this.l = false;
        }
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            om5 om5Var = (om5) it.next();
            if (d((j61[]) om5Var.a.c) != null) {
                it.remove();
            } else {
                try {
                    ij3 ij3Var = om5Var.a;
                    new t67();
                    au6 au6Var = (au6) ((jz3) ij3Var.d).b;
                    au6Var.getClass();
                    zu6 zu6Var = (zu6) ((cv6) bhVar).s();
                    ot6 ot6Var = new ot6((ju6) au6Var.p, (w73) au6Var.r);
                    String str = (String) au6Var.q;
                    Parcel I = zu6Var.I();
                    I.writeString(str);
                    gz5.c(I, ot6Var);
                    zu6Var.K(I, 28);
                } catch (DeadObjectException unused) {
                    a(3);
                    bhVar.c("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        h();
        k();
    }

    public final void j(int i) {
        mt1 mt1Var = this.p;
        jn5 jn5Var = mt1Var.m;
        o35.p(mt1Var.m);
        this.n = null;
        this.l = true;
        String i2 = this.e.i();
        c23 c23Var = this.g;
        c23Var.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (i2 != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(i2);
        }
        c23Var.H(true, new Status(20, sb.toString(), null, null));
        kh khVar = this.f;
        jn5Var.sendMessageDelayed(Message.obtain(jn5Var, 9, khVar), 5000L);
        jn5Var.sendMessageDelayed(Message.obtain(jn5Var, 11, khVar), 120000L);
        ((SparseIntArray) mt1Var.g.o).clear();
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((om5) it.next()).getClass();
        }
    }

    public final void k() {
        mt1 mt1Var = this.p;
        jn5 jn5Var = mt1Var.m;
        kh khVar = this.f;
        jn5Var.removeMessages(12, khVar);
        jn5Var.sendMessageDelayed(jn5Var.obtainMessage(12, khVar), mt1Var.a);
    }

    public final boolean l(km5 km5Var) {
        if (km5Var == null) {
            c23 c23Var = this.g;
            bh bhVar = this.e;
            km5Var.f(c23Var, bhVar.j());
            try {
                km5Var.e(this);
                return true;
            } catch (DeadObjectException unused) {
                a(1);
                bhVar.c("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        j61 d = d(km5Var.b(this));
        if (d == null) {
            c23 c23Var2 = this.g;
            bh bhVar2 = this.e;
            km5Var.f(c23Var2, bhVar2.j());
            try {
                km5Var.e(this);
                return true;
            } catch (DeadObjectException unused2) {
                a(1);
                bhVar2.c("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        Log.w("GoogleApiManager", this.e.getClass().getName() + " could not execute call because it requires feature (" + d.o + ", " + d.b() + ").");
        if (!this.p.n || !km5Var.a(this)) {
            km5Var.d(new k55(d));
            return true;
        }
        fm5 fm5Var = new fm5(this.f, d);
        int indexOf = this.m.indexOf(fm5Var);
        ArrayList arrayList = this.m;
        if (indexOf >= 0) {
            fm5 fm5Var2 = (fm5) arrayList.get(indexOf);
            this.p.m.removeMessages(15, fm5Var2);
            jn5 jn5Var = this.p.m;
            jn5Var.sendMessageDelayed(Message.obtain(jn5Var, 15, fm5Var2), 5000L);
            return false;
        }
        arrayList.add(fm5Var);
        jn5 jn5Var2 = this.p.m;
        jn5Var2.sendMessageDelayed(Message.obtain(jn5Var2, 15, fm5Var), 5000L);
        jn5 jn5Var3 = this.p.m;
        jn5Var3.sendMessageDelayed(Message.obtain(jn5Var3, 16, fm5Var), 120000L);
        ed0 ed0Var = new ed0(2, null, null);
        if (m(ed0Var)) {
            return false;
        }
        this.p.b(ed0Var, this.j);
        return false;
    }

    public final boolean m(ed0 ed0Var) {
        synchronized (mt1.q) {
        }
        return false;
    }

    public final void n() {
        mt1 mt1Var = this.p;
        o35.p(mt1Var.m);
        bh bhVar = this.e;
        if (bhVar.isConnected() || bhVar.e()) {
            return;
        }
        try {
            qs1 qs1Var = mt1Var.g;
            Context context = mt1Var.e;
            SparseIntArray sparseIntArray = (SparseIntArray) qs1Var.o;
            o35.t(context);
            int d = bhVar.d();
            int i = ((SparseIntArray) qs1Var.o).get(d, -1);
            if (i == -1) {
                i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= sparseIntArray.size()) {
                        i = -1;
                        break;
                    }
                    int keyAt = sparseIntArray.keyAt(i2);
                    if (keyAt > d && sparseIntArray.get(keyAt) == 0) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i == -1) {
                    i = it1.d.b(context, d);
                }
                sparseIntArray.put(d, i);
            }
            if (i != 0) {
                ed0 ed0Var = new ed0(i, null, null);
                Log.w("GoogleApiManager", "The service for " + bhVar.getClass().getName() + " is not available: " + ed0Var.toString());
                p(ed0Var, null);
                return;
            }
            gm5 gm5Var = new gm5(mt1Var, bhVar, this.f);
            if (bhVar.j()) {
                qm5 qm5Var = this.k;
                o35.t(qm5Var);
                Handler handler = qm5Var.f;
                sh shVar = qm5Var.i;
                dh4 dh4Var = qm5Var.j;
                if (dh4Var != null) {
                    dh4Var.n();
                }
                shVar.f = Integer.valueOf(System.identityHashCode(qm5Var));
                qm5Var.j = (dh4) qm5Var.g.c(qm5Var.e, handler.getLooper(), shVar, (eh4) shVar.e, qm5Var, qm5Var);
                qm5Var.k = gm5Var;
                Set set = qm5Var.h;
                if (set == null || set.isEmpty()) {
                    handler.post(new dw0((Object) qm5Var, (byte) 4));
                } else {
                    dh4 dh4Var2 = qm5Var.j;
                    dh4Var2.getClass();
                    dh4Var2.h(new tz5(dh4Var2));
                }
            }
            try {
                bhVar.h(gm5Var);
            } catch (SecurityException e) {
                p(new ed0(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            p(new ed0(10, null, null), e2);
        }
    }

    public final void o(km5 km5Var) {
        o35.p(this.p.m);
        boolean isConnected = this.e.isConnected();
        LinkedList linkedList = this.d;
        if (isConnected) {
            if (l(km5Var)) {
                k();
                return;
            } else {
                linkedList.add(km5Var);
                return;
            }
        }
        linkedList.add(km5Var);
        ed0 ed0Var = this.n;
        if (ed0Var == null || ed0Var.p == 0 || ed0Var.q == null) {
            n();
        } else {
            p(ed0Var, null);
        }
    }

    public final void p(ed0 ed0Var, RuntimeException runtimeException) {
        dh4 dh4Var;
        o35.p(this.p.m);
        qm5 qm5Var = this.k;
        if (qm5Var != null && (dh4Var = qm5Var.j) != null) {
            dh4Var.n();
        }
        o35.p(this.p.m);
        this.n = null;
        ((SparseIntArray) this.p.g.o).clear();
        e(ed0Var);
        if ((this.e instanceof gn5) && ed0Var.p != 24) {
            mt1 mt1Var = this.p;
            mt1Var.b = true;
            jn5 jn5Var = mt1Var.m;
            jn5Var.sendMessageDelayed(jn5Var.obtainMessage(19), 300000L);
        }
        if (ed0Var.p == 4) {
            f(mt1.p);
            return;
        }
        if (this.d.isEmpty()) {
            this.n = ed0Var;
            return;
        }
        mt1 mt1Var2 = this.p;
        if (runtimeException != null) {
            o35.p(mt1Var2.m);
            g(null, runtimeException, false);
            return;
        }
        boolean z = mt1Var2.n;
        kh khVar = this.f;
        if (!z) {
            f(mt1.c(khVar, ed0Var));
            return;
        }
        g(mt1.c(khVar, ed0Var), null, true);
        if (this.d.isEmpty() || m(ed0Var) || this.p.b(ed0Var, this.j)) {
            return;
        }
        if (ed0Var.p == 18) {
            this.l = true;
        }
        if (!this.l) {
            f(mt1.c(this.f, ed0Var));
            return;
        }
        mt1 mt1Var3 = this.p;
        kh khVar2 = this.f;
        jn5 jn5Var2 = mt1Var3.m;
        jn5Var2.sendMessageDelayed(Message.obtain(jn5Var2, 9, khVar2), 5000L);
    }

    public final void q(ed0 ed0Var) {
        o35.p(this.p.m);
        bh bhVar = this.e;
        bhVar.c("onSignInFailed for " + bhVar.getClass().getName() + " with " + String.valueOf(ed0Var));
        p(ed0Var, null);
    }

    public final void r() {
        o35.p(this.p.m);
        Status status = mt1.o;
        f(status);
        this.g.H(false, status);
        for (ct2 ct2Var : (ct2[]) this.i.keySet().toArray(new ct2[0])) {
            o(new wm5(ct2Var, new ms4()));
        }
        e(new ed0(4, null, null));
        bh bhVar = this.e;
        if (bhVar.isConnected()) {
            bhVar.b(new tz5(this, (byte) 17));
        }
    }
}
