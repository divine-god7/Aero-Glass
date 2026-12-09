package defpackage;

import android.R;
import android.content.Context;
import android.os.Build;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class o extends ah1 implements bg1 {
    public final /* synthetic */ byte v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.v = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        Object[] objArr;
        Object[] objArr2;
        int i;
        byte b = this.v;
        int i2 = 31;
        t45 t45Var = t45.a;
        Object obj2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                v vVar = (v) obj2;
                y73 y73Var = vVar.R;
                if (booleanValue) {
                    vVar.o1();
                } else {
                    ne0 ne0Var = null;
                    if (vVar.E != null) {
                        Object[] objArr3 = y73Var.c;
                        long[] jArr = y73Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            byte b2 = 0;
                            int i3 = 0;
                            while (true) {
                                long j = jArr[i3];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i4 = 8;
                                    int i5 = 8 - ((~(i3 - length)) >>> i2);
                                    int i6 = 0;
                                    while (i6 < i5) {
                                        if ((j & 255) < 128) {
                                            i = i4;
                                            objArr2 = objArr3;
                                            kp0.M(vVar.S0(), null, new t(vVar, (dv3) objArr3[(i3 << 3) + i6], ne0Var, b2), 3);
                                        } else {
                                            objArr2 = objArr3;
                                            i = i4;
                                        }
                                        j >>= i;
                                        i6++;
                                        i4 = i;
                                        objArr3 = objArr2;
                                    }
                                    objArr = objArr3;
                                    if (i5 != i4) {
                                    }
                                } else {
                                    objArr = objArr3;
                                }
                                if (i3 != length) {
                                    i3++;
                                    objArr3 = objArr;
                                    i2 = 31;
                                }
                            }
                        }
                        dv3 dv3Var = vVar.T;
                        if (dv3Var != null) {
                            kp0.M(vVar.S0(), null, new t(vVar, dv3Var, ne0Var, (byte) 1), 3);
                        }
                    }
                    y73Var.a();
                    vVar.T = null;
                    vVar.p1();
                }
                return t45Var;
            case 1:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                Context context = (Context) obj2;
                context.getClass();
                if (Build.VERSION.SDK_INT < 31) {
                    return booleanValue2 ? s42.e : s42.d;
                }
                return booleanValue2 ? new qw4(context.getColor(R.color.system_neutral1_800), context.getColor(R.color.system_accent1_100)) : new qw4(context.getColor(R.color.system_accent1_100), context.getColor(R.color.system_neutral2_700));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Set set = (Set) obj;
                set.getClass();
                ka2 ka2Var = (ka2) obj2;
                ReentrantLock reentrantLock = ka2Var.d;
                reentrantLock.lock();
                try {
                    List N0 = v70.N0(ka2Var.c.values());
                    reentrantLock.unlock();
                    Iterator it = N0.iterator();
                    while (it.hasNext()) {
                        ((pc3) it.next()).a(set);
                    }
                    return t45Var;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            default:
                zf1 zf1Var = (zf1) obj;
                x04 x04Var = (x04) obj2;
                az3 az3Var = new az3();
                x04Var.q.d(zf1Var, x04Var.r, new ic(az3Var, zf1Var, (byte) 13));
                if (az3Var.o) {
                    x04Var.d();
                }
                return t45Var;
        }
    }
}
