package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Trace;
import android.view.View;
import com.google.firebase.FirebaseCommonRegistrar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qa0 implements pa0, ar0, yc3, fr4, z52 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ qa0(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    @Override // defpackage.z52
    public ImageDecoder.Source a() {
        ImageDecoder.Source createSource = ImageDecoder.createSource((ContentResolver) this.p, (Uri) this.q);
        createSource.getClass();
        return createSource;
    }

    @Override // defpackage.yc3
    public ff5 b(View view, ff5 ff5Var) {
        View view2 = (View) this.p;
        ic icVar = (ic) this.q;
        view.getClass();
        return wn4.i(view2, icVar, ff5Var);
    }

    @Override // defpackage.fr4
    public Object c() {
        byte b = this.o;
        Object obj = this.q;
        yu yuVar = (yu) this.p;
        switch (b) {
            case 5:
                ArrayList arrayList = (ArrayList) obj;
                h54 h54Var = (h54) yuVar.c;
                h54Var.getClass();
                if (arrayList.iterator().hasNext()) {
                    h54Var.b().compileStatement("DELETE FROM events WHERE _id in ".concat(h54.q(arrayList))).execute();
                    break;
                }
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((h54) yuVar.i).k(((Integer) r2.getValue()).intValue(), wz2.u, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // defpackage.ar0
    public void d(zw3 zw3Var) {
        ar0 ar0Var = (ar0) this.p;
        ar0 ar0Var2 = (ar0) this.q;
        ar0Var.d(zw3Var);
        ar0Var2.d(zw3Var);
    }

    public rc3 e(y57 y57Var) {
        uv4 uv4Var = (uv4) this.p;
        qg qgVar = (qg) this.q;
        qv4 qv4Var = (qv4) uv4Var.a.getValue();
        if (qv4Var == null) {
            return new rc3(0, 0, new sr3((byte) 16));
        }
        qg c = uv4.c(qgVar, qv4Var);
        byte b = 15;
        if (c == null) {
            return new rc3(0, 0, new sr3(b));
        }
        x82 c0 = w70.c0(qv4Var.j(c.b, c.c).f());
        return new rc3(c0.c - c0.a, c0.d - c0.b, new vf3(c0, b));
    }

    @Override // defpackage.pa0
    public Object r(sh shVar) {
        byte b = this.o;
        Object obj = this.q;
        String str = (String) this.p;
        switch (b) {
            case u42.s /* 0 */:
                z90 z90Var = (z90) obj;
                try {
                    Trace.beginSection(str);
                    return z90Var.f.r(shVar);
                } finally {
                    Trace.endSection();
                }
            default:
                Context context = (Context) shVar.a(Context.class);
                byte b2 = ((jp) obj).o;
                String str2 = "";
                switch (b2) {
                    case 18:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            str2 = String.valueOf(applicationInfo.targetSdkVersion);
                            break;
                        }
                        break;
                    case 19:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            str2 = String.valueOf(applicationInfo2.minSdkVersion);
                            break;
                        }
                        break;
                    case 20:
                        if (!context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                                if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                                    if (context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                                        str2 = "embedded";
                                        break;
                                    }
                                } else {
                                    str2 = "auto";
                                    break;
                                }
                            } else {
                                str2 = "watch";
                                break;
                            }
                        } else {
                            str2 = "tv";
                            break;
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            str2 = FirebaseCommonRegistrar.a(installerPackageName);
                            break;
                        }
                        break;
                }
                return new xu(str, str2);
        }
    }
}
