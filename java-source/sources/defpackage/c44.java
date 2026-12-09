package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class c44 {
    public me0 a;
    public rh0 b;
    public Executor c;
    public i15 d;
    public f33 e;
    public ka2 f;
    public final sk g;
    public final ThreadLocal h;
    public final LinkedHashMap i;
    public boolean j;

    public c44() {
        new i6(0, this, c44.class, "onClosed", "onClosed()V", 0, (byte) 2);
        sk skVar = new sk();
        skVar.o = new AtomicInteger(0);
        skVar.p = new AtomicBoolean(false);
        skVar.q = new AtomicBoolean(false);
        this.g = skVar;
        this.h = new ThreadLocal();
        this.i = new LinkedHashMap();
        this.j = true;
    }

    public List a(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(v23.Y(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(o35.L((o60) entry.getKey()), entry.getValue());
        }
        return s31.o;
    }

    public abstract ka2 b();

    public g44 c() {
        throw new qb3(0);
    }

    public final ka2 d() {
        ka2 ka2Var = this.f;
        if (ka2Var != null) {
            return ka2Var;
        }
        x92.g0("internalTracker");
        throw null;
    }

    public Set e() {
        return v70.Q0(new ArrayList(w70.s(x31.o, 10)));
    }

    public LinkedHashMap f() {
        int Y = v23.Y(w70.s(x31.o, 10));
        if (Y < 16) {
            Y = 16;
        }
        return new LinkedHashMap(Y);
    }

    public final boolean g() {
        f33 f33Var = this.e;
        if (f33Var != null) {
            return ((hq4) f33Var.g) != null;
        }
        x92.g0("connectionManager");
        throw null;
    }

    public final boolean h() {
        if (i()) {
            f33 f33Var = this.e;
            if (f33Var == null) {
                x92.g0("connectionManager");
                throw null;
            }
            hq4 hq4Var = (hq4) f33Var.g;
            if (hq4Var == null) {
                kp.w("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
                return false;
            }
            if (hq4Var.C().n()) {
                return true;
            }
        }
        return false;
    }

    public final boolean i() {
        f33 f33Var = this.e;
        if (f33Var == null) {
            x92.g0("connectionManager");
            throw null;
        }
        kf1 kf1Var = (kf1) f33Var.h;
        if (kf1Var != null) {
            return kf1Var.isOpen();
        }
        return false;
    }

    public final Object j(boolean z, pg1 pg1Var, pe0 pe0Var) {
        x92.f0(this);
        f33 f33Var = this.e;
        if (f33Var != null) {
            return ((zc0) f33Var.f).m(z, pg1Var, pe0Var);
        }
        x92.g0("connectionManager");
        throw null;
    }
}
