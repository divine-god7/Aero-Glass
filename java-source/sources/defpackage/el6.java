package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class el6 {
    public static final int a(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final Object[] b(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        aq.p0(0, i, 6, objArr, objArr2);
        aq.m0(i + 2, i, objArr.length, objArr, objArr2);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final Object[] c(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        aq.p0(0, i, 6, objArr, objArr2);
        aq.m0(i, i + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }
}
