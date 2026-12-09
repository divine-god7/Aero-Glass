package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.AndroidRuntimeException;
import android.view.View;
import com.siddastic.launcher.overlay.OverlayService;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lb implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ lb(xu1 xu1Var, hn4 hn4Var, boolean z, ha haVar) {
        this.o = (byte) 2;
        this.p = xu1Var;
        this.r = hn4Var;
        this.q = z;
        this.s = haVar;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        sx0 sx0Var;
        UserHandle userForSerialNumber;
        Object k24Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        boolean z = this.q;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                z8 z8Var = (z8) obj3;
                jy jyVar = (jy) obj2;
                il2 il2Var = (il2) obj;
                il2Var.a();
                d40 d40Var = il2Var.o;
                if (((Boolean) ((zf1) obj4).a()).booleanValue()) {
                    if (z) {
                        long o0 = d40Var.o0();
                        sk skVar = d40Var.p;
                        long t = skVar.t();
                        skVar.i().o();
                        try {
                            ((m04) skVar.o).q(-1.0f, 1.0f, o0);
                            h01.W(il2Var, z8Var, 0.0f, jyVar, 46);
                        } finally {
                            ru3.w(skVar, t);
                        }
                    } else {
                        h01.W(il2Var, z8Var, 0.0f, jyVar, 46);
                    }
                }
                return t45Var;
            case 1:
                vy3 vy3Var = (vy3) obj3;
                w83 w83Var = (w83) obj2;
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                float floatValue = ((Number) ((zf1) obj4).a()).floatValue();
                t24Var.c(b33.x(floatValue, 0.0f, 1.0f));
                if (!z) {
                    vy3 vy3Var2 = (vy3) w83Var.getValue();
                    if (vy3Var2.c - vy3Var2.a > 0.0f) {
                        float f = vy3Var.c - vy3Var.a;
                        if (f > 0.0f) {
                            vy3 vy3Var3 = (vy3) w83Var.getValue();
                            float b2 = x47.b(f / (vy3Var3.c - vy3Var3.a), 1.0f, floatValue);
                            t24Var.p(b2);
                            t24Var.q(b2);
                            float f2 = 1.0f - floatValue;
                            t24Var.I((Float.intBitsToFloat((int) (vy3Var.c() >> 32)) - Float.intBitsToFloat((int) (((vy3) w83Var.getValue()).c() >> 32))) * f2);
                            t24Var.K((Float.intBitsToFloat((int) (vy3Var.c() & 4294967295L)) - Float.intBitsToFloat((int) (((vy3) w83Var.getValue()).c() & 4294967295L))) * f2);
                        }
                    }
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                xu1 xu1Var = (xu1) obj4;
                m20 m20Var = (m20) obj;
                m20Var.getClass();
                float f3 = hm0.g0;
                return m20Var.a(new ch0((hn4) obj3, xu1Var, this.q, (ha) obj2, new to4(m20Var.b() * f3, 0.0f, 1, 0, 26), new to4(((m20Var.b() * f3) * (hm0.t(xu1Var) + 1)) / 2.0f, 0.0f, 0, 0, 30)));
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Context context = (Context) obj4;
                View view = (View) obj3;
                vy3 vy3Var4 = (vy3) obj2;
                ra2 ra2Var = (ra2) obj;
                ra2Var.getClass();
                UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
                if (userManager == null) {
                    return t45Var;
                }
                Object obj5 = null;
                if (ra2Var instanceof na2) {
                    sx0Var = ((na2) ra2Var).a;
                } else if (ra2Var instanceof qa2) {
                    sx0Var = ((qa2) ra2Var).a;
                } else {
                    if (!(ra2Var instanceof pa2)) {
                        if (ra2Var instanceof oa2) {
                            return t45Var;
                        }
                        g24.c();
                        return null;
                    }
                    sx0Var = new sx0(((pa2) ra2Var).a, userManager.getSerialNumberForUser(Process.myUserHandle()));
                }
                LauncherApps launcherApps = (LauncherApps) context.getSystemService(LauncherApps.class);
                if (launcherApps == null || (userForSerialNumber = userManager.getUserForSerialNumber(sx0Var.b)) == null) {
                    return t45Var;
                }
                try {
                    try {
                        List<LauncherActivityInfo> activityList = launcherApps.getActivityList(sx0Var.a, userForSerialNumber);
                        activityList.getClass();
                        k24Var = (LauncherActivityInfo) v70.w0(activityList);
                    } catch (Throwable th) {
                        k24Var = new k24(th);
                    }
                    if (!(k24Var instanceof k24)) {
                        obj5 = k24Var;
                    }
                    LauncherActivityInfo launcherActivityInfo = (LauncherActivityInfo) obj5;
                    if (launcherActivityInfo == null) {
                        return t45Var;
                    }
                    launcherApps.startMainActivity(launcherActivityInfo.getComponentName(), userForSerialNumber, kp0.X(vy3Var4), kp0.N(view, vy3Var4, z));
                    return t45Var;
                } catch (ActivityNotFoundException | AndroidRuntimeException | IllegalStateException | SecurityException unused) {
                    return t45Var;
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                bj3 bj3Var = (bj3) obj4;
                OverlayService overlayService = (OverlayService) obj3;
                w83 w83Var2 = (w83) obj2;
                aj3 aj3Var = OverlayService.R;
                ((ex0) obj).getClass();
                if (z) {
                    bj3Var.a = false;
                }
                return new ej3(z, bj3Var, overlayService, w83Var2);
            case 5:
                String str = (String) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                if (z) {
                    str3 = str + ", " + str2;
                }
                eb4.d(hb4Var, str3);
                return t45Var;
            default:
                bg1 bg1Var = (bg1) obj4;
                y4 y4Var = (y4) obj3;
                w83 w83Var3 = (w83) obj2;
                vy3 vy3Var5 = (vy3) obj;
                vy3Var5.getClass();
                if (z) {
                    bg1Var.k(h21.q);
                }
                Map singletonMap = Collections.singletonMap("action", "open");
                singletonMap.getClass();
                y4Var.a(new c5("edit_menu", singletonMap));
                w83Var3.setValue(vy3Var5);
                return t45Var;
        }
    }

    public /* synthetic */ lb(zf1 zf1Var, boolean z, Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = zf1Var;
        this.q = z;
        this.r = obj;
        this.s = obj2;
    }

    public /* synthetic */ lb(byte b, Object obj, Object obj2, Object obj3, boolean z) {
        this.o = b;
        this.q = z;
        this.p = obj;
        this.r = obj2;
        this.s = obj3;
    }

    public /* synthetic */ lb(Context context, View view, vy3 vy3Var, boolean z) {
        this.o = (byte) 3;
        this.p = context;
        this.r = view;
        this.s = vy3Var;
        this.q = z;
    }
}
