package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class cz5 implements q06 {
    public final /* synthetic */ byte o;
    public static final /* synthetic */ cz5 p = new cz5(0);
    public static final /* synthetic */ cz5 q = new cz5(1);
    public static final /* synthetic */ cz5 r = new cz5(2);
    public static final /* synthetic */ cz5 s = new cz5(3);
    public static final /* synthetic */ cz5 t = new cz5(4);
    public static final /* synthetic */ cz5 u = new cz5(5);
    public static final /* synthetic */ cz5 v = new cz5(6);
    public static final /* synthetic */ cz5 w = new cz5(7);
    public static final /* synthetic */ cz5 x = new cz5(8);
    public static final /* synthetic */ cz5 y = new cz5(9);
    public static final /* synthetic */ cz5 z = new cz5(10);
    public static final /* synthetic */ cz5 A = new cz5(11);
    public static final /* synthetic */ cz5 B = new cz5(12);
    public static final /* synthetic */ cz5 C = new cz5(13);
    public static final /* synthetic */ cz5 D = new cz5(14);
    public static final /* synthetic */ cz5 E = new cz5(15);
    public static final /* synthetic */ cz5 F = new cz5(16);
    public static final /* synthetic */ cz5 G = new cz5(17);
    public static final /* synthetic */ cz5 H = new cz5(18);
    public static final /* synthetic */ cz5 I = new cz5(19);
    public static final /* synthetic */ cz5 J = new cz5(20);
    public static final /* synthetic */ cz5 K = new cz5(21);
    public static final /* synthetic */ cz5 L = new cz5(22);
    public static final /* synthetic */ cz5 M = new cz5(23);
    public static final /* synthetic */ cz5 N = new cz5(24);
    public static final /* synthetic */ cz5 O = new cz5(25);
    public static final /* synthetic */ cz5 P = new cz5(26);
    public static final /* synthetic */ cz5 Q = new cz5(27);
    public static final /* synthetic */ cz5 R = new cz5(28);
    public static final /* synthetic */ cz5 S = new cz5(29);

    public /* synthetic */ cz5(byte b) {
        this.o = b;
    }

    @Override // defpackage.q06
    public final Object zza() {
        switch (this.o) {
            case u42.s /* 0 */:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(2, "45817640", false).get()).booleanValue());
            case 1:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(11, "45770412", true).get()).booleanValue());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(18, "45770415", true).get()).booleanValue());
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(8, "45767976", true).get()).booleanValue());
            case su3.LONG_FIELD_NUMBER /* 4 */:
                List list = xc6.a;
                lv5.p.get();
                return (Boolean) mv5.a.b(4, "measurement.rb.attribution.service", true).get();
            case 5:
                List list2 = xc6.a;
                return (Boolean) ov5.a.get();
            case 6:
                List list3 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(74, 1000L, "measurement.upload.max_error_events_per_day").get()).longValue());
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                List list4 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(20, 100000L, "measurement.store.max_stored_events_per_app").get()).longValue());
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                List list5 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(47, "45787041", "de.aboutyou.mobile.app:100,de.zalando.prive:100,it.gruppobper.ams.android.bper:100").get();
            case 9:
                List list6 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(57, 7200000L, "measurement.sgtm.upload.retry_max_wait").get();
            case 10:
                List list7 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(52, 5000L, "measurement.sgtm.upload.max_queued_batches").get()).longValue());
            case 11:
                List list8 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(55, 5000L, "measurement.sgtm.upload.min_delay_after_startup").get();
            case w17.c /* 12 */:
                List list9 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(45, 3600000L, "45811200").get();
            case 13:
                List list10 = xc6.a;
                return (Boolean) uv5.a.b(1, "45847121", false).get();
            case 14:
                List list11 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(8, "measurement.config.url_scheme", "https").get();
            case ho4.e /* 15 */:
                List list12 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(32, 10000L, "measurement.upload.realtime_upload_interval").get();
            case 16:
                List list13 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(58, 86400000L, "measurement.upload.stale_data_deletion_interval").get();
            case 17:
                List list14 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(82, 1800000L, "measurement.upload.retry_time").get();
            case 18:
                List list15 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(17, 4L, "measurement.lifetimevalue.max_currency_tracked").get()).longValue());
            case 19:
                List list16 = xc6.a;
                jv5.p.get();
                return (Boolean) kv5.a.b(0, "measurement.test.boolean_flag", false).get();
            case 20:
                List list17 = xc6.a;
                jv5.p.get();
                return (Long) kv5.a.c(1, -1L, "measurement.test.cached_long_flag").get();
            case 21:
                List list18 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(23, 27L, "measurement.upload.max_item_scoped_custom_parameters").get()).longValue());
            case 22:
                List list19 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(67, 7200000L, "measurement.redaction.app_instance_id.ttl").get();
            case 23:
                List list20 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(18, 1L, "measurement.dma_consent.max_daily_dcu_realtime_events").get()).longValue());
            case 24:
                List list21 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(13, 3600000L, "measurement.session.engagement_interval").get();
            case 25:
                List list22 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(64, "measurement.rb.attribution.query_parameters_to_remove", "").get();
            case 26:
                List list23 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(60, 90L, "measurement.rb.attribution.client.min_time_after_boot_seconds").get()).longValue());
            case 27:
                List list24 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(29, 3000L, "measurement.rb.attribution.notify_app_delay_millis").get()).longValue());
            case 28:
                List list25 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(75, 1000L, "measurement.upload.max_events_per_bundle").get()).longValue());
            default:
                List list26 = xc6.a;
                return (Boolean) ju5.b.get();
        }
    }
}
