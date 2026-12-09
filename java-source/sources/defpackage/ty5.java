package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ty5 implements q06 {
    public final /* synthetic */ byte o;
    public static final /* synthetic */ ty5 p = new ty5(0);
    public static final /* synthetic */ ty5 q = new ty5(1);
    public static final /* synthetic */ ty5 r = new ty5(2);
    public static final /* synthetic */ ty5 s = new ty5(3);
    public static final /* synthetic */ ty5 t = new ty5(4);
    public static final /* synthetic */ ty5 u = new ty5(5);
    public static final /* synthetic */ ty5 v = new ty5(6);
    public static final /* synthetic */ ty5 w = new ty5(7);
    public static final /* synthetic */ ty5 x = new ty5(8);
    public static final /* synthetic */ ty5 y = new ty5(9);
    public static final /* synthetic */ ty5 z = new ty5(10);
    public static final /* synthetic */ ty5 A = new ty5(11);
    public static final /* synthetic */ ty5 B = new ty5(12);
    public static final /* synthetic */ ty5 C = new ty5(13);
    public static final /* synthetic */ ty5 D = new ty5(14);
    public static final /* synthetic */ ty5 E = new ty5(15);
    public static final /* synthetic */ ty5 F = new ty5(16);
    public static final /* synthetic */ ty5 G = new ty5(17);
    public static final /* synthetic */ ty5 H = new ty5(18);
    public static final /* synthetic */ ty5 I = new ty5(19);
    public static final /* synthetic */ ty5 J = new ty5(20);
    public static final /* synthetic */ ty5 K = new ty5(21);
    public static final /* synthetic */ ty5 L = new ty5(22);
    public static final /* synthetic */ ty5 M = new ty5(23);
    public static final /* synthetic */ ty5 N = new ty5(24);
    public static final /* synthetic */ ty5 O = new ty5(25);
    public static final /* synthetic */ ty5 P = new ty5(26);
    public static final /* synthetic */ ty5 Q = new ty5(27);
    public static final /* synthetic */ ty5 R = new ty5(28);
    public static final /* synthetic */ ty5 S = new ty5(29);

    public /* synthetic */ ty5(byte b) {
        this.o = b;
    }

    @Override // defpackage.q06
    public final Object zza() {
        switch (this.o) {
            case u42.s /* 0 */:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(4, "45816274", false).get()).booleanValue());
            case 1:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(7, "45835040", false).get()).booleanValue());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(16, "45770413", true).get()).booleanValue());
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(19, "45770416", true).get()).booleanValue());
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new Boolean(((Boolean) zu5.a.get()).booleanValue());
            case 5:
                List list = xc6.a;
                lv5.p.get();
                return (Boolean) mv5.a.b(6, "measurement.rb.attribution.uuid_generation", true).get();
            case 6:
                List list2 = xc6.a;
                lv5.p.get();
                return (Boolean) mv5.a.b(1, "measurement.rb.attribution.service.trigger_uris_high_priority", true).get();
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                List list3 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(77, 50000L, "measurement.upload.max_public_events_per_day").get()).longValue());
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                List list4 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(83, "measurement.upload.url", "https://app-measurement.com/a").get();
            case 9:
                List list5 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(49, "measurement.sgtm.upload.backoff_http_codes", "404,429,503,504").get();
            case 10:
                List list6 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(40, 120000L, "measurement.sgtm.batch.retry_interval").get();
            case 11:
                List list7 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(51, 5L, "measurement.sgtm.upload.batches_retrieval_limit").get()).longValue());
            case w17.c /* 12 */:
                List list8 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(5, 86400000L, "measurement.config.cache_time").get();
            case 13:
                List list9 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(44, "45811201", "de.aboutyou.mobile.app,de.zalando.prive,it.gruppobper.ams.android.bper,com.measurement.testapp,com.ingka.ikea.app,net.skyscanner.android.main,pl.com.rossmann.centauros").get();
            case 14:
                List list10 = xc6.a;
                return (Boolean) uv5.a.b(5, "45849586", true).get();
            case ho4.e /* 15 */:
                List list11 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(68, 43200000L, "measurement.upload.backoff_period").get();
            case 16:
                List list12 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(9, 1000L, "measurement.upload.debug_upload_interval").get();
            case 17:
                List list13 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(33, 604800000L, "measurement.upload.refresh_blacklisted_config_interval").get();
            case 18:
                List list14 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(81, 6L, "measurement.upload.retry_count").get()).longValue());
            case 19:
                List list15 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(22, 200L, "measurement.audience.filter_result_max_count").get()).longValue());
            case 20:
                List list16 = xc6.a;
                jv5.p.get();
                return (String) kv5.a.e(5, "measurement.test.string_flag", "---").get();
            case 21:
                List list17 = xc6.a;
                jv5.p.get();
                return Integer.valueOf((int) ((Long) kv5.a.c(3, -2L, "measurement.test.int_flag").get()).longValue());
            case 22:
                List list18 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(19, 500L, "measurement.upload.max_event_parameter_value_length").get()).longValue());
            case 23:
                List list19 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(80, 65536L, "measurement.upload.max_batch_size").get()).longValue());
            case 24:
                List list20 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(65, "measurement.rb.attribution.uri_scheme", "https").get();
            case 25:
                List list21 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(31, "measurement.rb.attribution.app_allowlist", "").get();
            case 26:
                List list22 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(71, 65536L, "measurement.upload.max_bundle_size").get()).longValue());
            case 27:
                List list23 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(24, 1000L, "measurement.rb.max_trigger_registrations_per_day").get()).longValue());
            case 28:
                List list24 = xc6.a;
                cu5.p.get();
                return (Boolean) du5.a.b(10, "measurement.config.default_flag_values", true).get();
            default:
                List list25 = xc6.a;
                return (Boolean) xu5.a.get();
        }
    }
}
