package defpackage;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class la implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ la(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                n63.l(((oa) obj).q, null);
                return t45Var;
            case 1:
                o35.P((gb) obj);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                vb vbVar = (vb) obj;
                List list = vb.c;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    ub ubVar = (ub) obj2;
                    if (ubVar.e <= Build.VERSION.SDK_INT) {
                        List<ResolveInfo> queryIntentActivities = vbVar.a.getPackageManager().queryIntentActivities(new Intent(ubVar.b), 65536);
                        queryIntentActivities.getClass();
                        if (!queryIntentActivities.isEmpty()) {
                            arrayList.add(obj2);
                        }
                    }
                }
                return arrayList;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                dc dcVar = (dc) obj;
                return new cc(dcVar, dcVar.a());
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((ht4) obj).M0();
            case 5:
                return t45Var;
            case 6:
                ((yw) obj).C.getClass();
                throw new ClassCastException();
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return (rg) obj;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return (vy3) obj;
            case 9:
                return ((Iterable) obj).iterator();
            case 10:
                return ((c23) obj).a(":memory:");
            case 11:
                s13 s13Var = new s13();
                s13Var.put("action", "begin");
                ((y4) obj).a(new c5("control_edit", s13Var.b()));
                return t45Var;
            case w17.c /* 12 */:
                return ((vp2) obj).d();
            case 13:
                return new lu4((li3) obj, 0.0f);
            case 14:
                return new File(((tk0) obj).a.getFilesDir(), "currency-rates.json");
            case ho4.e /* 15 */:
                ((ut4) obj).close();
                return t45Var;
            case 16:
                return (n03) ((fv0) obj).f.a();
            case 17:
                ((e91) obj).a.await();
                return t45Var;
            case 18:
                ((zc1) obj).g1();
                return t45Var;
            case 19:
                return ((ih1) obj).n();
            case 20:
                return ux5.x(((vq1) obj).c);
            case 21:
                return Float.valueOf(((y84) obj).a.h());
            case 22:
                return Float.valueOf(ig6.h(((ai0) obj).j()));
            case 23:
                Object systemService = ((View) ((q72) obj).p).getContext().getSystemService("input_method");
                systemService.getClass();
                return (InputMethodManager) systemService;
            case 24:
                return Integer.valueOf(((pm2) ((ym2) obj).e.getValue()).m);
            case 25:
                return new BaseInputConnection(((wp2) obj).a, false);
            case 26:
                return e75.a.b(((gx2) obj).a);
            case 27:
                h53 h53Var = (h53) obj;
                h53Var.f = false;
                HashSet hashSet = new HashSet();
                h83 h83Var = h53Var.d;
                if (h83Var != null) {
                    Object[] objArr = h83Var.a;
                    int i = h83Var.b;
                    for (int i2 = 0; i2 < i; i2++) {
                        gl2 gl2Var = (gl2) objArr[i2];
                        h83 h83Var2 = h53Var.e;
                        if (h83Var2 == null) {
                            h83Var2 = new h83();
                            h53Var.e = h83Var2;
                        }
                        xw3 xw3Var = (xw3) h83Var2.g(i2);
                        f53 f53Var = gl2Var.T.f;
                        if (f53Var.B) {
                            h53.b(f53Var, xw3Var);
                        }
                    }
                    h83Var.d();
                    h83 h83Var3 = h53Var.e;
                    if (h83Var3 != null) {
                        h83Var3.d();
                    }
                }
                h83 h83Var4 = h53Var.b;
                if (h83Var4 != null) {
                    Object[] objArr2 = h83Var4.a;
                    int i3 = h83Var4.b;
                    for (int i4 = 0; i4 < i3; i4++) {
                        yw ywVar = (yw) objArr2[i4];
                        h83 h83Var5 = h53Var.c;
                        if (h83Var5 == null) {
                            h83Var5 = new h83();
                            h53Var.c = h83Var5;
                        }
                        xw3 xw3Var2 = (xw3) h83Var5.g(i4);
                        if (ywVar.B) {
                            h53.b(ywVar, xw3Var2);
                        }
                    }
                    h83Var4.d();
                    h83 h83Var6 = h53Var.c;
                    if (h83Var6 != null) {
                        h83Var6.d();
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((yw) it.next()).g1();
                }
                return t45Var;
            case 28:
                ((gx0) obj).a();
                return t45Var;
            default:
                return ux5.x(w70.Q(((ef4) obj).getKey()));
        }
    }
}
