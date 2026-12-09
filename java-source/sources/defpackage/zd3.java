package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.siddastic.launcher.overlay.OverlayService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zd3 implements bg1 {
    public final /* synthetic */ byte o;

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        j31 j31Var = null;
        j31Var = null;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.b(hb4Var);
                return t45Var;
            case 1:
                hb4 hb4Var2 = (hb4) obj;
                hb4Var2.getClass();
                eb4.b(hb4Var2);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                hb4 hb4Var3 = (hb4) obj;
                hb4Var3.getClass();
                eb4.b(hb4Var3);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((gf) obj).getClass();
                return new ce0(o41.c(or4.m0(700, 0, null, 6), 2), o41.d(or4.m0(250, 0, null, 6), 2));
            case su3.LONG_FIELD_NUMBER /* 4 */:
                hb4 hb4Var4 = (hb4) obj;
                hb4Var4.getClass();
                eb4.b(hb4Var4);
                eb4.g(hb4Var4);
                return t45Var;
            case 5:
                ((hb4) obj).getClass();
                return t45Var;
            case 6:
                ((hb4) obj).getClass();
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                hb4 hb4Var5 = (hb4) obj;
                hb4Var5.getClass();
                eb4.b(hb4Var5);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                hb4 hb4Var6 = (hb4) obj;
                hb4Var6.getClass();
                eb4.b(hb4Var6);
                return t45Var;
            case 9:
                ((gf) obj).getClass();
                return new ce0(o41.c(or4.m0(700, 0, null, 6), 2), o41.d(or4.m0(250, 0, null, 6), 2));
            case 10:
                Long l = (Long) obj;
                l.longValue();
                return l;
            case 11:
                hb4 hb4Var7 = (hb4) obj;
                hb4Var7.getClass();
                eb4.b(hb4Var7);
                return t45Var;
            case w17.c /* 12 */:
                List list = (List) obj;
                list.getClass();
                List list2 = list;
                ArrayList arrayList = new ArrayList(w70.s(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(yf3.valueOf((String) it.next()));
                }
                return o35.Y(arrayList);
            case 13:
                aj3 aj3Var = OverlayService.R;
                ((vy3) obj).getClass();
                return t45Var;
            case 14:
                ((hb4) obj).getClass();
                return t45Var;
            case ho4.e /* 15 */:
                return t45Var;
            case 16:
                return t45Var;
            case 17:
                return t45Var;
            case 18:
                throw ge.g(obj);
            case 19:
                xt3 xt3Var = (xt3) obj;
                if (xt3Var.isAttachedToWindow()) {
                    xt3Var.p();
                }
                return t45Var;
            case 20:
                Context context = (Context) obj;
                List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain"), 0);
                ArrayList arrayList2 = new ArrayList(queryIntentActivities.size());
                int size = queryIntentActivities.size();
                for (int i = 0; i < size; i++) {
                    ResolveInfo resolveInfo = queryIntentActivities.get(i);
                    ResolveInfo resolveInfo2 = resolveInfo;
                    if (!context.getPackageName().equals(resolveInfo2.activityInfo.packageName)) {
                        ActivityInfo activityInfo = resolveInfo2.activityInfo;
                        if (activityInfo.exported) {
                            String str = activityInfo.permission;
                            if (str != null && context.checkSelfPermission(str) != 0) {
                            }
                        }
                    }
                    arrayList2.add(resolveInfo);
                }
                return arrayList2;
            case 21:
                b04 b04Var = (b04) obj;
                b04Var.getClass();
                return nt4.c(b04Var.b ? "x " : "- ", b04Var.a);
            case 22:
                String str2 = (String) obj;
                str2.getClass();
                iz3 iz3Var = f14.a;
                String obj2 = ko4.S(str2).toString();
                iz3Var.getClass();
                obj2.getClass();
                Matcher matcher = iz3Var.o.matcher(obj2);
                matcher.getClass();
                x23 b2 = n16.b(matcher, obj2);
                if (b2 == null) {
                    return null;
                }
                String str3 = (String) ((w23) b2.a()).get(1);
                String str4 = (String) ((w23) b2.a()).get(2);
                if (ko4.C(str4)) {
                    return null;
                }
                List list3 = f14.b;
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    return null;
                }
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    if (((iz3) it2.next()).a(str3)) {
                        return ru3.o(str3, " = ", str4);
                    }
                }
                return null;
            case 23:
                obj.getClass();
                List list4 = (List) obj;
                Object obj3 = list4.get(0);
                Boolean bool = obj3 != null ? (Boolean) obj3 : null;
                bool.getClass();
                boolean booleanValue = bool.booleanValue();
                Object obj4 = list4.get(1);
                boolean j = x92.j(obj4, Boolean.FALSE);
                f44 f44Var = a66.b;
                if (!j && obj4 != null) {
                    j31Var = (j31) ((bg1) f44Var.q).k(obj4);
                }
                j31Var.getClass();
                return new mr3(j31Var.a, booleanValue);
            case 24:
                obj.getClass();
                return new j31(((Integer) obj).intValue());
            case 25:
                obj.getClass();
                return new tr2(((Integer) obj).intValue());
            case 26:
                obj.getClass();
                List list5 = (List) obj;
                Object obj5 = list5.get(0);
                xv4 xv4Var = (x92.j(obj5, Boolean.FALSE) || obj5 == null) ? null : (xv4) ((bg1) a66.e.q).k(obj5);
                xv4Var.getClass();
                int i2 = xv4Var.a;
                Object obj6 = list5.get(1);
                Boolean bool2 = obj6 != null ? (Boolean) obj6 : null;
                bool2.getClass();
                return new yv4(i2, bool2.booleanValue());
            case 27:
                obj.getClass();
                return new xv4(((Integer) obj).intValue());
            case 28:
                return Integer.valueOf(((r74) obj).b);
            default:
                x82 x82Var = ((r74) obj).c;
                return Integer.valueOf(x82Var.d - x82Var.b);
        }
    }

    public /* synthetic */ zd3(byte b) {
        this.o = b;
    }
}
