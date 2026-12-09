package defpackage;

import android.content.Context;
import android.content.pm.ResolveInfo;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gf3 implements bg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ long q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ gf3(long j, List list, boolean z, w83 w83Var, w83 w83Var2) {
        this.q = j;
        this.r = list;
        this.p = z;
        this.s = w83Var;
        this.t = w83Var2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        dm3 dm3Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        long j = this.q;
        Object obj2 = this.t;
        boolean z = this.p;
        Object obj3 = this.s;
        Object obj4 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                List list = (List) obj4;
                w83 w83Var = (w83) obj3;
                w83 w83Var2 = (w83) obj2;
                long longValue = (((Long) obj).longValue() - j) / 1000000;
                jp jpVar = rf3.a;
                list.getClass();
                long j2 = longValue - 3000;
                long j3 = 0;
                cm4 cm4Var = cm4.o;
                if (j2 < 0) {
                    dm3Var = new dm3(cm4Var, "");
                } else {
                    List<String> list2 = list;
                    long j4 = 0;
                    for (String str : list2) {
                        if (!z) {
                            j3 = str.length() * 90;
                        }
                        j4 += j3 + 3100;
                        j3 = 0;
                    }
                    long j5 = j2 % j4;
                    Iterator it = list2.iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            int i2 = i + 1;
                            String str2 = (String) it.next();
                            cm4 cm4Var2 = (cm4) cm4.q.get(i);
                            long length = z ? 0L : str2.length() * 90;
                            if (j5 < length) {
                                dm3Var = new dm3(cm4Var2, ko4.Q((int) ((j5 / 90) + 1), str2));
                            } else if (j5 < length + 2600) {
                                dm3Var = new dm3(cm4Var2, str2);
                            } else {
                                long j6 = length + 3100;
                                if (j5 < j6) {
                                    dm3Var = new dm3(cm4Var2, "");
                                } else {
                                    j5 -= j6;
                                    i = i2;
                                }
                            }
                        } else {
                            dm3Var = new dm3(cm4Var, "");
                        }
                    }
                }
                cm4 cm4Var3 = (cm4) dm3Var.o;
                String str3 = (String) dm3Var.p;
                w83Var.setValue(cm4Var3);
                w83Var2.setValue(str3);
                break;
            default:
                y46.b.l((Context) obj4, (ResolveInfo) obj3, Boolean.valueOf(z), (String) obj2, new aw4(j));
                ((ut4) obj).close();
                break;
        }
        return t45Var;
    }

    public /* synthetic */ gf3(Context context, ResolveInfo resolveInfo, boolean z, String str, long j) {
        this.r = context;
        this.s = resolveInfo;
        this.p = z;
        this.t = str;
        this.q = j;
    }
}
