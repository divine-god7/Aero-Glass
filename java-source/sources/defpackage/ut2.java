package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class ut2 implements zf1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ ut2(byte b) {
        this.o = b;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 1:
                return null;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                t11 t11Var = zt2.a;
                return g70.F;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return Boolean.FALSE;
            case 5:
                return b63.a;
            case 6:
                me0 c = n63.c(p31.o);
                n63.l(c, null);
                return c;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new zw1((byte) 29);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new kj3();
            case 9:
                return am6.a();
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case w17.c /* 12 */:
                return t45Var;
            case 13:
                return new n34();
            case 14:
                return new u54(new LinkedHashMap());
            case ho4.e /* 15 */:
            case 16:
            case 17:
                return null;
            case 18:
                return new sf4();
            case 19:
                return f45.a;
            case 20:
                return wq0.a();
            case 21:
                iw4 d = e45.d();
                iw4 e = e45.e();
                iw4 f = e45.f();
                iw4 g = e45.g();
                iw4 h = e45.h();
                iw4 i = e45.i();
                iw4 m = e45.m();
                iw4 n = e45.n();
                iw4 o = e45.o();
                iw4 a = e45.a();
                iw4 b2 = e45.b();
                iw4 c2 = e45.c();
                iw4 j = e45.j();
                iw4 k = e45.k();
                iw4 l = e45.l();
                return new c45(d, e, f, g, h, i, m, n, o, a, b2, c2, j, k, l, d, e, f, g, h, i, m, n, o, a, b2, c2, j, k, l);
            case 22:
                return t45Var;
            case 23:
                return null;
            case 24:
                return new qc3(9205357640488583168L);
            default:
                return null;
        }
    }
}
