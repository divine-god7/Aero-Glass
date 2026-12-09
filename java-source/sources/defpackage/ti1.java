package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.AndroidRuntimeException;
import android.widget.RemoteViews;
import com.siddastic.launcher.lock.LockScreenActivity;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ti1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ ti1(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.os.Bundle, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r7v9, types: [android.app.PendingIntent] */
    @Override // defpackage.zf1
    public final Object a() {
        String[] names;
        ActivityOptions pendingIntentBackgroundActivityStartMode;
        ActivityOptions pendingIntentBackgroundActivityStartMode2;
        String key;
        byte b = this.o;
        boolean z = true;
        byte b2 = 0;
        ne0 ne0Var = null;
        t45 t45Var = t45.a;
        Object obj = this.q;
        Object obj2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((jk2) obj2).d.setValue((si1) obj);
                return t45Var;
            case 1:
                LocalDate localDate = (LocalDate) obj;
                localDate.getClass();
                ((bg1) obj2).k(localDate);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                double radians = Math.toRadians(((al1) obj).t.h());
                ((el1) obj2).a((Float.floatToRawIntBits((float) Math.cos(radians)) << 32) | (4294967295L & Float.floatToRawIntBits((float) Math.sin(radians))));
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((al1) obj2).q.setValue((mo1) obj);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                c43 c43Var = (c43) obj2;
                w83 w83Var = (w83) obj;
                bg1 bg1Var = c43Var.e;
                if (bg1Var != null) {
                    bg1Var.k((vy3) w83Var.getValue());
                } else {
                    c43Var.f.a();
                }
                return t45Var;
            case 5:
                ((vu1) obj2).a(26);
                ((zf1) obj).a();
                return t45Var;
            case 6:
                ((rj3) obj2).b();
                ((bg1) obj).k(Boolean.FALSE);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((w83) obj).setValue(((e70) obj2).name());
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((w83) obj).setValue(((cw0) obj2).name());
                return t45Var;
            case 9:
                Uri parse = Uri.parse(((i61) obj).b);
                parse.getClass();
                pl6.b((Context) obj2, new Intent("android.intent.action.VIEW", parse));
                return t45Var;
            case 10:
                qm3 qm3Var = (qm3) obj;
                qm3Var.i(qm3Var.h() + 1);
                ((zf1) obj2).a();
                return t45Var;
            case 11:
                ((qv1) obj2).d((f53) obj);
                return t45Var;
            case w17.c /* 12 */:
                try {
                    ((k13) obj2).X((String) obj);
                } catch (ActivityNotFoundException | AndroidRuntimeException | SecurityException unused) {
                }
                return t45Var;
            case 13:
                sy1 sy1Var = (sy1) obj2;
                return Float.valueOf(Math.min(sy1Var != null ? ((Number) sy1Var.b.d()).floatValue() : 1.0f, ((Number) ((re) obj).d()).floatValue()));
            case 14:
                ((y4) obj2).a(new c5("update_later"));
                ((ks3) obj).c();
                return t45Var;
            case ho4.e /* 15 */:
                i22.b((i22) obj2, (RemoteViews) obj);
                return t45Var;
            case 16:
                return Float.valueOf(((tu0) obj2).D(((ey0) ((zf1) obj).a()).o) / 2.0f);
            case 17:
                ((bg1) obj2).k((vy3) obj);
                return t45Var;
            case 18:
                yb4 yb4Var = (yb4) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                u26.b((hc2) obj, yb4Var);
                int d = yb4Var.d();
                for (int i = 0; i < d; i++) {
                    List i2 = yb4Var.i(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : i2) {
                        if (obj3 instanceof rc2) {
                            arrayList.add(obj3);
                        }
                    }
                    rc2 rc2Var = (rc2) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (rc2Var != null && (names = rc2Var.names()) != null) {
                        for (String str : names) {
                            String str2 = x92.j(yb4Var.c(), ac4.c) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new pc2("The suggested name '" + str + "' for " + str2 + ' ' + yb4Var.e(i) + " is already one of the names for " + str2 + ' ' + yb4Var.e(((Number) v23.X(linkedHashMap, str)).intValue()) + " in " + yb4Var);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? t31.o : linkedHashMap;
            case 19:
                ym2 ym2Var = (ym2) obj;
                gm2 gm2Var = (gm2) ((ov0) obj2).getValue();
                return new hm2(ym2Var, gm2Var, new v73((w82) ym2Var.d.f.getValue(), gm2Var));
            case 20:
                LockScreenActivity lockScreenActivity = (LockScreenActivity) obj2;
                cv2 cv2Var = (cv2) obj;
                int i3 = LockScreenActivity.z0;
                lockScreenActivity.z(hu2.u);
                try {
                    ?? r7 = cv2Var.h;
                    if (r7 != null) {
                        int i4 = Build.VERSION.SDK_INT;
                        if (i4 >= 36) {
                            pendingIntentBackgroundActivityStartMode2 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(4);
                            ne0Var = pendingIntentBackgroundActivityStartMode2.toBundle();
                        } else if (i4 >= 34) {
                            pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                            ?? bundle = pendingIntentBackgroundActivityStartMode.toBundle();
                            bundle.getClass();
                            ne0Var = bundle;
                        }
                        r7.send(lockScreenActivity, 0, null, null, null, null, ne0Var);
                    }
                } catch (PendingIntent.CanceledException unused2) {
                }
                return t45Var;
            case 21:
                ((bg1) obj2).k((ju2) obj);
                return t45Var;
            case 22:
                re reVar = (re) obj;
                if (((Number) ((re) obj2).d()).floatValue() == 0.0f && ((Number) reVar.d()).floatValue() == 0.0f) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 23:
                mw2 mw2Var = (mw2) obj2;
                w83 w83Var2 = (w83) obj;
                if (!((Boolean) w83Var2.getValue()).booleanValue()) {
                    w83Var2.setValue(Boolean.TRUE);
                    mw2Var.m.a();
                }
                return t45Var;
            case 24:
                kp0.M((ai0) obj2, null, new ty2((re) obj, ne0Var, b2), 3);
                return t45Var;
            case 25:
                ((ve4) obj2).a();
                ((zf1) obj).a();
                return t45Var;
            case 26:
                ((bg1) obj2).k((ef4) obj);
                return t45Var;
            case 27:
                ((bg1) obj2).k(ue4.r);
                ((zf1) obj).a();
                return t45Var;
            case 28:
                ye4 ye4Var = (ye4) obj2;
                s52 s52Var = (s52) obj;
                if (ye4Var != null) {
                    Iterator it = s52Var.iterator();
                    byte b3 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            b3 = -1;
                        } else if (((yf3) it.next()).compareTo(ye4Var.a) < 0) {
                            b3++;
                        }
                    }
                    if (b3 >= 0) {
                        b2 = b3;
                    }
                }
                return new qm3(b2);
            default:
                List list = (List) obj2;
                ye4 ye4Var2 = (ye4) obj;
                ef4 a = jf4.a(ye4Var2 != null ? ye4Var2.b : null, list);
                if (a == null || (key = a.getKey()) == null) {
                    key = ((ef4) v70.v0(list)).getKey();
                }
                return ux5.x(key);
        }
    }
}
