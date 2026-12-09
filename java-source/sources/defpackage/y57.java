package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.google.firebase.components.ComponentRegistrar;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y57 implements pa0, g23, cc4, qh0, q15, aa3, mp, ra0, vd4, s65, hv5, q06 {
    public static y57 p;
    public static final jp q;
    public static final y57 r;
    public final /* synthetic */ byte o;
    public static final y57 s = new y57((byte) 3);
    public static final vy3 t = new vy3(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
    public static final y57 u = new y57((byte) 5);
    public static final y57 v = new y57((byte) 6);
    public static final y57 w = new y57((byte) 7);
    public static final y57 x = new y57((byte) 8);
    public static final hc4 y = new hc4(null, null, null, null, null);
    public static final y57 z = new y57((byte) 9);
    public static final /* synthetic */ y57 A = new y57((byte) 11);
    public static final /* synthetic */ y57 B = new y57((byte) 12);
    public static final /* synthetic */ y57 C = new y57((byte) 26);
    public static final /* synthetic */ y57 D = new y57((byte) 27);
    public static final /* synthetic */ y57 E = new y57((byte) 28);
    public static final /* synthetic */ y57 F = new y57((byte) 29);

    static {
        byte b = 2;
        q = new jp(b);
        r = new y57(b);
    }

    public y57(gw0 gw0Var) {
        this.o = (byte) 17;
    }

    public static qd4 t(av6 av6Var) {
        return new qd4(System.currentTimeMillis() + 3600000, new pd4(8), new nd4(true, false, false), 10.0d, 1.2d, 60, new od4(false));
    }

    public static ArrayList v(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = s31.o;
        }
        ArrayList t0 = v70.t0(list);
        ArrayList arrayList = new ArrayList();
        int size = t0.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = t0.get(i3);
            i3++;
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(w70.s(arrayList, 10));
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            zt ztVar = new zt();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                kp.t("Null processName");
                return null;
            }
            ztVar.a = str2;
            ztVar.b = runningAppProcessInfo.pid;
            byte b = (byte) (ztVar.e | 1);
            ztVar.c = runningAppProcessInfo.importance;
            ztVar.e = (byte) (b | 2);
            ztVar.d = x92.j(str2, str);
            ztVar.e = (byte) (ztVar.e | 4);
            arrayList2.add(ztVar.a());
        }
        return arrayList2;
    }

    public static synchronized void x() {
        synchronized (y57.class) {
            if (p == null) {
                p = new y57((byte) 0);
            }
        }
    }

    public static boolean y(int i, eh1 eh1Var, Object obj) {
        lr5 lr5Var = (lr5) eh1Var.e;
        int i2 = eh1Var.b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            eh1Var.s(0);
            ((ot5) obj).d(i3 << 3, Long.valueOf(lr5Var.q()));
            return true;
        }
        if (i4 == 1) {
            eh1Var.s(1);
            ((ot5) obj).d((i3 << 3) | 1, Long.valueOf(lr5Var.s()));
            return true;
        }
        if (i4 == 2) {
            ((ot5) obj).d((i3 << 3) | 2, eh1Var.A());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                g24.f("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i4 != 5) {
                g24.i();
                return false;
            }
            eh1Var.s(5);
            ((ot5) obj).d(5 | (i3 << 3), Integer.valueOf(lr5Var.t()));
            return true;
        }
        ot5 a = ot5.a();
        int i5 = i3 << 3;
        int i6 = i + 1;
        if (i6 >= 100) {
            g24.f("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (eh1Var.z() != Integer.MAX_VALUE && y(i6, eh1Var, a)) {
        }
        if ((i5 | 4) != eh1Var.b) {
            g24.f("Protocol message end-group tag did not match expected tag.");
            return false;
        }
        if (a.e) {
            a.e = false;
        }
        ((ot5) obj).d(i5 | 3, a);
        return true;
    }

    public static final ot5 z(Object obj) {
        ds5 ds5Var = (ds5) obj;
        ot5 ot5Var = ds5Var.zzc;
        if (ot5Var != ot5.f) {
            return ot5Var;
        }
        ot5 a = ot5.a();
        ds5Var.zzc = a;
        return a;
    }

    @Override // defpackage.q15
    public Object apply(Object obj) {
        switch (this.o) {
        }
        return (byte[]) obj;
    }

    @Override // defpackage.hv5
    public /* synthetic */ String c(String str, String str2) {
        return null;
    }

    @Override // defpackage.ra0
    public List e(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (z90 z90Var : componentRegistrar.getComponents()) {
            String str = z90Var.a;
            if (str != null) {
                qa0 qa0Var = new qa0(str, z90Var, (byte) 0);
                Set set = z90Var.b;
                Set set2 = z90Var.c;
                byte b = z90Var.d;
                boolean z2 = z90Var.e;
                z90Var = new z90(str, set, set2, b, z2 ? 1 : 0, qa0Var, z90Var.g);
            }
            arrayList.add(z90Var);
        }
        return arrayList;
    }

    @Override // defpackage.cc4
    public Object f() {
        return y;
    }

    @Override // defpackage.g23
    public h23 g(t23 t23Var, int i) {
        return new r23(t23Var, i);
    }

    @Override // defpackage.g23
    public void h(h23 h23Var, f23 f23Var, Object obj) {
    }

    @Override // defpackage.mp
    public void i(tu0 tu0Var, int i, int[] iArr, pk2 pk2Var, int[] iArr2) {
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < length) {
            int i5 = iArr[i2];
            iArr2[i3] = i4;
            i4 += i5;
            i2++;
            i3++;
        }
    }

    @Override // defpackage.vd4
    public qd4 j(av6 av6Var, JSONObject jSONObject) {
        return t(av6Var);
    }

    @Override // defpackage.s65
    public int k() {
        return 0;
    }

    @Override // defpackage.cc4
    public void l(Object obj, l45 l45Var) {
        byte[] bytes = hc2.d.b(hc4.Companion.serializer(), (hc4) obj).getBytes(c60.a);
        bytes.getClass();
        l45Var.o.write(bytes);
    }

    @Override // defpackage.g23
    public f23 m(h23 h23Var, Object obj, int i, f23 f23Var) {
        r23 r23Var = (r23) h23Var;
        q23 q23Var = (q23) f23Var;
        return q23Var == null ? new q23(r23Var.u, obj, i) : new p23(r23Var.u, obj, i, q23Var);
    }

    @Override // defpackage.s65
    public int o() {
        return 0;
    }

    @Override // defpackage.q65
    public lg p(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        return j < 0 ? lgVar : lgVar2;
    }

    @Override // defpackage.pa0
    public Object r(sh shVar) {
        Object g = shVar.g(new jx3(j45.class, Executor.class));
        g.getClass();
        return e44.F((Executor) g);
    }

    @Override // defpackage.cc4
    public Object s(FileInputStream fileInputStream) {
        try {
            hc2 hc2Var = hc2.d;
            String str = new String(pp6.b(fileInputStream), c60.a);
            av6 av6Var = hc2Var.b;
            return (hc4) hc2Var.a(hc4.Companion.serializer(), str);
        } catch (Exception e) {
            throw new fi0("Cannot parse session configs", e);
        }
    }

    public String toString() {
        switch (this.o) {
            case 14:
                return "AbsoluteArrangement#Left";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.g23
    public f23 u(h23 h23Var, f23 f23Var, f23 f23Var2) {
        r23 r23Var = (r23) h23Var;
        q23 q23Var = (q23) f23Var;
        q23 q23Var2 = (q23) f23Var2;
        T t2 = q23Var.get();
        if (t2 == 0) {
            return null;
        }
        int i = q23Var.a;
        return q23Var2 == null ? new q23(r23Var.u, t2, i) : new p23(r23Var.u, t2, i, q23Var2);
    }

    public pj0 w(Context context) {
        Object obj;
        String processName;
        context.getClass();
        int myPid = Process.myPid();
        ArrayList v2 = v(context);
        int size = v2.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = v2.get(i);
            i++;
            if (((au) ((pj0) obj)).b == myPid) {
                break;
            }
        }
        pj0 pj0Var = (pj0) obj;
        if (pj0Var != null) {
            return pj0Var;
        }
        if (Build.VERSION.SDK_INT > 33) {
            processName = Process.myProcessName();
            processName.getClass();
        } else {
            processName = Application.getProcessName();
            if (processName == null) {
                processName = "";
            }
        }
        zt ztVar = new zt();
        ztVar.a = processName;
        ztVar.b = myPid;
        byte b = (byte) (ztVar.e | 1);
        ztVar.c = 0;
        ztVar.d = false;
        ztVar.e = (byte) (((byte) (b | 2)) | 4);
        return ztVar.a();
    }

    @Override // defpackage.q06
    public Object zza() {
        switch (this.o) {
            case 28:
                return new Boolean(((Boolean) pu5.a.get()).booleanValue());
            default:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(6, "45784434", false).get()).booleanValue());
        }
    }

    public /* synthetic */ y57(byte b) {
        this.o = b;
    }

    @Override // defpackage.q65
    public lg n(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        return lgVar3;
    }
}
