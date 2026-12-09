package defpackage;

import com.siddastic.launcher.core.data.record.ScreenRecordService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class g74 extends ah1 implements zf1 {
    public final /* synthetic */ byte v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g74(Object obj, byte b) {
        super(0, obj, jk5.class, "hideApp", "hideApp()V", 0);
        this.v = b;
        switch (b) {
            case su3.LONG_FIELD_NUMBER /* 4 */:
                super(0, obj, jk5.class, "cancelAppEdit", "cancelAppEdit()V", 0);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.v;
        ne0 ne0Var = null;
        t45 t45Var = t45.a;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ScreenRecordService screenRecordService = (ScreenRecordService) obj;
                int i = ScreenRecordService.t;
                screenRecordService.stopForeground(1);
                screenRecordService.stopSelf();
                break;
            case 1:
                ((hm4) obj).X();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((jk5) obj).X();
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                jk5 jk5Var = (jk5) obj;
                kn4 kn4Var = jk5Var.l;
                Object value = kn4Var.getValue();
                oj ojVar = value instanceof oj ? (oj) value : null;
                if (ojVar != null) {
                    bk bkVar = ojVar.a;
                    kn4Var.j(null);
                    kp0.M(x92.D(jk5Var), null, new pj4((Object) jk5Var, (Object) bkVar, ne0Var, (byte) 12), 3);
                    break;
                }
                break;
            default:
                ((jk5) obj).l.j(null);
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g74(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.v = b;
    }
}
