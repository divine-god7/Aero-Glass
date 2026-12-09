package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class vy5 implements q06 {
    public final /* synthetic */ byte o;
    public static final /* synthetic */ vy5 p = new vy5(0);
    public static final /* synthetic */ vy5 q = new vy5(1);
    public static final /* synthetic */ vy5 r = new vy5(2);
    public static final /* synthetic */ vy5 s = new vy5(3);
    public static final /* synthetic */ vy5 t = new vy5(4);
    public static final /* synthetic */ vy5 u = new vy5(5);
    public static final /* synthetic */ vy5 v = new vy5(6);
    public static final /* synthetic */ vy5 w = new vy5(7);
    public static final /* synthetic */ vy5 x = new vy5(8);
    public static final /* synthetic */ vy5 y = new vy5(9);
    public static final /* synthetic */ vy5 z = new vy5(10);
    public static final /* synthetic */ vy5 A = new vy5(11);
    public static final /* synthetic */ vy5 B = new vy5(12);
    public static final /* synthetic */ vy5 C = new vy5(13);
    public static final /* synthetic */ vy5 D = new vy5(14);
    public static final /* synthetic */ vy5 E = new vy5(15);
    public static final /* synthetic */ vy5 F = new vy5(16);
    public static final /* synthetic */ vy5 G = new vy5(17);
    public static final /* synthetic */ vy5 H = new vy5(18);
    public static final /* synthetic */ vy5 I = new vy5(19);
    public static final /* synthetic */ vy5 J = new vy5(20);
    public static final /* synthetic */ vy5 K = new vy5(21);
    public static final /* synthetic */ vy5 L = new vy5(22);
    public static final /* synthetic */ vy5 M = new vy5(23);
    public static final /* synthetic */ vy5 N = new vy5(24);
    public static final /* synthetic */ vy5 O = new vy5(25);
    public static final /* synthetic */ vy5 P = new vy5(26);
    public static final /* synthetic */ vy5 Q = new vy5(27);
    public static final /* synthetic */ vy5 R = new vy5(28);
    public static final /* synthetic */ vy5 S = new vy5(29);

    public /* synthetic */ vy5(byte b) {
        this.o = b;
    }

    @Override // defpackage.q06
    public final Object zza() {
        switch (this.o) {
            case u42.s /* 0 */:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(5, "45817380", false).get()).booleanValue());
            case 1:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(0, "45834224", false).get()).booleanValue());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(17, "45770773", true).get()).booleanValue());
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(12, "45770443", true).get()).booleanValue());
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new Boolean(((Boolean) zu5.b.get()).booleanValue());
            case 5:
                List list = xc6.a;
                lv5.p.get();
                return (Boolean) mv5.a.b(5, "measurement.rb.attribution.enable_trigger_redaction", true).get();
            case 6:
                List list2 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(4, "measurement.gbraid_campaign.campaign_params_triggering_info_update", "gclid,gbraid,gad_campaignid").get();
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                List list3 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(73, 10000L, "measurement.upload.max_conversions_per_day").get()).longValue());
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                List list4 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(16, "measurement.sgtm.google_signal.url", "https://app-measurement.com/s/d").get();
            case 9:
                List list5 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(28, 86400000L, "measurement.monitoring.sample_period_millis").get();
            case 10:
                List list6 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(42, 7200000L, "measurement.sgtm.batch.retry_max_wait").get();
            case 11:
                List list7 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(43, 20000L, "45786130").get();
            case w17.c /* 12 */:
                List list8 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(54, 1000L, "measurement.sgtm.upload.min_delay_after_broadcast").get();
            case 13:
                List list9 = xc6.a;
                return (Boolean) uv5.a.b(3, "45829796", false).get();
            case 14:
                List list10 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(46, 300000L, "45782767").get();
            case ho4.e /* 15 */:
                List list11 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(84, 3600000L, "measurement.upload.window_interval").get();
            case 16:
                List list12 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(27, 500L, "measurement.upload.minimum_delay").get();
            case 17:
                List list13 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(69, 15000L, "measurement.upload.initial_upload_delay_time").get();
            case 18:
                List list14 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(78, 518400000L, "measurement.upload.max_queue_time").get();
            case 19:
                List list15 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(35, 5000L, "measurement.service_client.idle_disconnect_millis").get();
            case 20:
                List list16 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(72, 100L, "measurement.upload.max_bundles").get()).longValue());
            case 21:
                List list17 = xc6.a;
                jv5.p.get();
                mz6 mz6Var = kv5.a;
                AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) mz6Var.p;
                r17 r17Var = (r17) atomicReferenceArray.get(2);
                if (r17Var == null) {
                    i17 i17Var = new i17("measurement.test.double_flag", (pt1) ((qh6) mz6Var.q).p);
                    while (true) {
                        if (atomicReferenceArray.compareAndSet(2, null, i17Var)) {
                            r17Var = i17Var;
                        } else if (atomicReferenceArray.get(2) != null) {
                            r17Var = (r17) atomicReferenceArray.get(2);
                            r17Var.getClass();
                        }
                    }
                }
                return (Double) r17Var.get();
            case 22:
                List list18 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(3, 100L, "measurement.max_bundles_per_iteration").get()).longValue());
            case 23:
                List list19 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(25, 7L, "measurement.rb.attribution.client.min_ad_services_version").get()).longValue());
            case 24:
                List list20 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(61, "measurement.rb.attribution.uri_authority", "google-analytics.com").get();
            case 25:
                List list21 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(85, "measurement.rb.attribution.user_properties", "_npa,npa|_fot,fot").get();
            case 26:
                List list22 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(62, 864000000L, "measurement.rb.attribution.max_queue_time").get();
            case 27:
                List list23 = xc6.a;
                cu5.p.get();
                return (Boolean) du5.a.b(2, "measurement.config.bundle_for_all_apps_on_backgrounded", true).get();
            case 28:
                List list24 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(11, 3600000L, "45769094").get();
            default:
                List list25 = xc6.a;
                return (Boolean) xu5.c.get();
        }
    }
}
