package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class jk1 extends o83 implements zc2, ad2 {
    public final /* synthetic */ byte v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jk1(Object obj, Class cls, String str, String str2, int i, byte b) {
        super(obj, cls, str, str2, i);
        this.v = b;
    }

    @Override // defpackage.zf1
    public final Object a() {
        return get();
    }

    @Override // defpackage.j30
    public final tc2 d() {
        fz3.a.getClass();
        return this;
    }

    @Override // defpackage.zc2
    public final Object get() {
        byte b = this.v;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return Float.valueOf(((al1) obj).g.h());
            case 1:
                return Float.valueOf(((al1) obj).p.h());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return Float.valueOf(((al1) obj).h.h());
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return Float.valueOf(((al1) obj).i.h());
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return Float.valueOf(((al1) obj).j.h());
            case 5:
                return Float.valueOf(((al1) obj).t.h());
            case 6:
                return Float.valueOf(((al1) obj).a.h());
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return Float.valueOf(((al1) obj).f.h());
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return Float.valueOf(((al1) obj).k.h());
            case 9:
                return Float.valueOf(((al1) obj).l.h());
            case 10:
                return Float.valueOf(((al1) obj).m.h());
            case 11:
                return Float.valueOf(((al1) obj).c.h());
            case w17.c /* 12 */:
                return Float.valueOf(((al1) obj).d.h());
            case 13:
                return Float.valueOf(((al1) obj).o.h());
            default:
                return Float.valueOf(((al1) obj).e.h());
        }
    }
}
