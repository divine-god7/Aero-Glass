package defpackage;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class fa implements rg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ fa(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.o;
        Object obj5 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ga gaVar = (ga) obj5;
                a45 b2 = ((qd1) gaVar.e).b((pd1) obj, (qe1) obj2, ((me1) obj3).a, ((ne1) obj4).a);
                if (b2 instanceof z35) {
                    Object obj6 = ((z35) b2).o;
                    obj6.getClass();
                    return (Typeface) obj6;
                }
                ki0 ki0Var = new ki0(b2, gaVar.j);
                gaVar.j = ki0Var;
                return ki0Var.p();
            case 1:
                SQLiteCursorDriver sQLiteCursorDriver = (SQLiteCursorDriver) obj2;
                String str = (String) obj3;
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                sQLiteQuery.getClass();
                qf1 qf1Var = new qf1(sQLiteQuery);
                mq4 mq4Var = (mq4) ((n13) obj5).o;
                int length = mq4Var.r.length;
                for (int i = 1; i < length; i++) {
                    int i2 = mq4Var.r[i];
                    if (i2 == 1) {
                        qf1Var.c(i, mq4Var.s[i]);
                    } else if (i2 == 2) {
                        qf1Var.i(mq4Var.t[i], i);
                    } else if (i2 == 3) {
                        String str2 = mq4Var.u[i];
                        str2.getClass();
                        qf1Var.h(i, str2);
                    } else if (i2 == 4) {
                        byte[] bArr = mq4Var.v[i];
                        bArr.getClass();
                        qf1Var.z(i, bArr);
                    } else if (i2 == 5) {
                        qf1Var.a(i);
                    }
                }
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            default:
                ab0 ab0Var = (ab0) obj5;
                yf yfVar = (yf) obj;
                ih1 ih1Var = (ih1) obj3;
                int intValue = ((Integer) obj4).intValue();
                yfVar.getClass();
                ((t45) obj2).getClass();
                if ((intValue & 6) == 0) {
                    intValue |= (intValue & 8) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 4 : 2;
                }
                if (ih1Var.U(intValue & 1, (intValue & 131) != 130)) {
                    ab0Var.e(yfVar, ih1Var, Integer.valueOf(intValue & 14));
                } else {
                    ih1Var.X();
                }
                return t45.a;
        }
    }
}
