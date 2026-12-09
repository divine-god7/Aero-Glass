package defpackage;

import com.google.android.gms.measurement.AppMeasurementReceiver;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xa6 implements q06 {
    public static final /* synthetic */ xa6 p = new xa6((byte) 0);
    public static final /* synthetic */ xa6 q = new xa6((byte) 1);
    public static final /* synthetic */ xa6 r = new xa6((byte) 2);
    public static final /* synthetic */ xa6 s = new xa6((byte) 3);
    public final /* synthetic */ byte o;

    public xa6(AppMeasurementReceiver appMeasurementReceiver) {
        this.o = (byte) 4;
    }

    @Override // defpackage.q06
    public Object zza() {
        switch (this.o) {
            case u42.s /* 0 */:
                List list = xc6.a;
                return (String) ju5.a.get();
            case 1:
                List list2 = xc6.a;
                return Integer.valueOf((int) ((Long) fu5.a.get()).longValue());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                List list3 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(76, 100000L, "measurement.upload.max_events_per_day").get()).longValue());
            default:
                return new Boolean(((Boolean) qv5.b.get()).booleanValue());
        }
    }

    public /* synthetic */ xa6(byte b) {
        this.o = b;
    }
}
