package defpackage;

import android.app.Application;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class we6 implements Runnable {
    public final /* synthetic */ byte o = 0;
    public final int p;
    public final String q;
    public final Object r;
    public final Object s;
    public final Object t;
    public final Object u;

    public /* synthetic */ we6(String str, of6 of6Var, int i, IOException iOException, byte[] bArr, Map map) {
        this.r = of6Var;
        this.p = i;
        this.s = iOException;
        this.t = bArr;
        this.q = str;
        this.u = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.o) {
            case u42.s /* 0 */:
                gf6 gf6Var = (gf6) this.u;
                zg6 zg6Var = ((ui6) gf6Var.o).s;
                ui6.k(zg6Var);
                if (!zg6Var.p) {
                    Log.println(6, gf6Var.X(), "Persisted config not initialized. Not logging error/warn");
                    return;
                }
                if (gf6Var.q == 0) {
                    aw5 aw5Var = ((ui6) gf6Var.o).r;
                    if (aw5Var.s == null) {
                        synchronized (aw5Var) {
                            try {
                                if (aw5Var.s == null) {
                                    ui6 ui6Var = (ui6) aw5Var.o;
                                    ApplicationInfo applicationInfo = ui6Var.o.getApplicationInfo();
                                    String str = jz5.b;
                                    if (str == null) {
                                        str = Application.getProcessName();
                                        jz5.b = str;
                                    }
                                    if (applicationInfo != null) {
                                        String str2 = applicationInfo.processName;
                                        aw5Var.s = Boolean.valueOf(str2 != null && str2.equals(str));
                                    }
                                    if (aw5Var.s == null) {
                                        aw5Var.s = Boolean.TRUE;
                                        gf6 gf6Var2 = ui6Var.t;
                                        ui6.m(gf6Var2);
                                        gf6Var2.t.a("My process not in the list of running processes");
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    if (aw5Var.s.booleanValue()) {
                        gf6Var.q = 'C';
                    } else {
                        gf6Var.q = 'c';
                    }
                }
                long j = gf6Var.r;
                if (j < 0) {
                    ((ui6) gf6Var.o).r.X();
                    j = 192000;
                    gf6Var.r = 192000L;
                }
                int i = this.p;
                char c = gf6Var.q;
                String str3 = this.q;
                Object obj = this.r;
                Object obj2 = this.s;
                Object obj3 = this.t;
                char charAt = "01VDIWEA?".charAt(i);
                String Y = gf6.Y(true, str3, obj, obj2, obj3);
                StringBuilder sb = new StringBuilder(String.valueOf(charAt).length() + 1 + String.valueOf(c).length() + String.valueOf(j).length() + 1 + Y.length());
                sb.append('2');
                sb.append(charAt);
                sb.append(c);
                sb.append(j);
                sb.append(':');
                sb.append(Y);
                String sb2 = sb.toString();
                if (sb2.length() > 1024) {
                    sb2 = str3.substring(0, 1024);
                }
                c15 c15Var = zg6Var.s;
                if (c15Var != null) {
                    zg6 zg6Var2 = (zg6) c15Var.q;
                    zg6Var2.G();
                    if (((zg6) c15Var.q).W().getLong("health_monitor:start", 0L) == 0) {
                        c15Var.f();
                    }
                    long j2 = zg6Var2.W().getLong("health_monitor:count", 0L);
                    if (j2 <= 0) {
                        SharedPreferences.Editor edit = zg6Var2.W().edit();
                        edit.putString("health_monitor:value", sb2);
                        edit.putLong("health_monitor:count", 1L);
                        edit.apply();
                        return;
                    }
                    vy6 vy6Var = ((ui6) zg6Var2.o).w;
                    ui6.k(vy6Var);
                    long nextLong = vy6Var.V0().nextLong() & Long.MAX_VALUE;
                    long j3 = j2 + 1;
                    long j4 = Long.MAX_VALUE / j3;
                    SharedPreferences.Editor edit2 = zg6Var2.W().edit();
                    if (nextLong < j4) {
                        edit2.putString("health_monitor:value", sb2);
                    }
                    edit2.putLong("health_monitor:count", j3);
                    edit2.apply();
                    return;
                }
                return;
            default:
                ((of6) this.r).a(this.q, this.p, (Throwable) this.s, (byte[]) this.t, (Map) this.u);
                return;
        }
    }

    public we6(gf6 gf6Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.p = i;
        this.q = str;
        this.r = obj;
        this.s = obj2;
        this.t = obj3;
        this.u = gf6Var;
    }
}
