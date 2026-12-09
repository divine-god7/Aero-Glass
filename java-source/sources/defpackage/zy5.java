package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zy5 implements q06, w11 {
    public final /* synthetic */ byte o;
    public static final /* synthetic */ zy5 p = new zy5(0);
    public static final /* synthetic */ zy5 q = new zy5(1);
    public static final /* synthetic */ zy5 r = new zy5(2);
    public static final /* synthetic */ zy5 s = new zy5(3);
    public static final /* synthetic */ zy5 t = new zy5(4);
    public static final /* synthetic */ zy5 u = new zy5(5);
    public static final /* synthetic */ zy5 v = new zy5(6);
    public static final /* synthetic */ zy5 w = new zy5(7);
    public static final /* synthetic */ zy5 x = new zy5(8);
    public static final /* synthetic */ zy5 y = new zy5(9);
    public static final /* synthetic */ zy5 z = new zy5(10);
    public static final /* synthetic */ zy5 A = new zy5(11);
    public static final /* synthetic */ zy5 B = new zy5(12);
    public static final /* synthetic */ zy5 C = new zy5(13);
    public static final /* synthetic */ zy5 D = new zy5(14);
    public static final /* synthetic */ zy5 E = new zy5(15);
    public static final /* synthetic */ zy5 F = new zy5(16);
    public static final /* synthetic */ zy5 G = new zy5(17);
    public static final /* synthetic */ zy5 H = new zy5(18);
    public static final /* synthetic */ zy5 I = new zy5(19);
    public static final /* synthetic */ zy5 J = new zy5(20);
    public static final /* synthetic */ zy5 K = new zy5(21);
    public static final /* synthetic */ zy5 L = new zy5(22);
    public static final /* synthetic */ zy5 M = new zy5(24);
    public static final /* synthetic */ zy5 N = new zy5(25);
    public static final /* synthetic */ zy5 O = new zy5(26);
    public static final /* synthetic */ zy5 P = new zy5(27);
    public static final /* synthetic */ zy5 Q = new zy5(28);
    public static final /* synthetic */ zy5 R = new zy5(29);

    public /* synthetic */ zy5(byte b) {
        this.o = b;
    }

    @Override // defpackage.w11
    public int a(Context context, String str, boolean z2) {
        return z11.d(context, str, z2);
    }

    @Override // defpackage.w11
    public int b(Context context, String str) {
        return z11.a(context, str);
    }

    @Override // defpackage.q06
    public Object zza() {
        switch (this.o) {
            case u42.s /* 0 */:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(3, "45817994", false).get()).booleanValue());
            case 1:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(10, "45771837", false).get()).booleanValue());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(13, "45770414", true).get()).booleanValue());
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                su5.p.get();
                return new Boolean(((Boolean) tu5.a.b(14, "45770417", true).get()).booleanValue());
            case su3.LONG_FIELD_NUMBER /* 4 */:
                List list = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(1, 3600000L, "measurement.app_uninstalled_additional_ad_id_cache_time").get();
            case 5:
                List list2 = xc6.a;
                lv5.p.get();
                return (Boolean) mv5.a.b(2, "measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true).get();
            case 6:
                List list3 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(12, 10L, "45776281").get()).longValue());
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                List list4 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(79, 10L, "measurement.upload.max_realtime_events_per_day").get()).longValue());
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                List list5 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(48, "measurement.sgtm.service_upload_apps_list", "de.aboutyou.mobile.app").get();
            case 9:
                List list6 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(56, 120000L, "measurement.sgtm.upload.retry_interval").get();
            case 10:
                List list7 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(41, -1L, "measurement.sgtm.batch.retry_max_count").get()).longValue());
            case 11:
                List list8 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(50, 50L, "45784435").get()).longValue());
            case w17.c /* 12 */:
                List list9 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(53, 600000L, "measurement.sgtm.upload.min_delay_after_background").get();
            case 13:
                List list10 = xc6.a;
                return (Boolean) uv5.a.b(4, "45845613", false).get();
            case 14:
                List list11 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(39, 14400000L, "measurement.sgtm.batch.long_queuing_threshold").get();
            case ho4.e /* 15 */:
                List list12 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(70, 3600000L, "measurement.upload.interval").get();
            case 16:
                List list13 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(26, 60000L, "measurement.alarm_manager.minimum_interval").get();
            case 17:
                List list14 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(7, "measurement.config.url_authority", "app-measurement.com").get();
            case 18:
                List list15 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(15, 605000L, "measurement.upload.google_signal_max_queue_time").get();
            case 19:
                List list16 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(37, 1000L, "measurement.service_client.reconnect_millis").get();
            case 20:
                List list17 = xc6.a;
                jv5.p.get();
                return (Long) kv5.a.c(4, -1L, "measurement.test.long_flag").get();
            case 21:
                List list18 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(21, 50L, "measurement.experiment.max_ids").get()).longValue());
            case 22:
                List list19 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(66, 604800000L, "measurement.sdk.attribution.cache.ttl").get();
            case 23:
            default:
                List list20 = xc6.a;
                return (Boolean) dv5.a.get();
            case 24:
                List list21 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(63, "measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion").get();
            case 25:
                List list22 = xc6.a;
                cu5.p.get();
                return (String) du5.a.e(14, "measurement.rb.attribution.event_params", "value|currency").get();
            case 26:
                List list23 = xc6.a;
                cu5.p.get();
                return Integer.valueOf((int) ((Long) du5.a.c(59, 16L, "measurement.rb.attribution.max_retry_delay_seconds").get()).longValue());
            case 27:
                List list24 = xc6.a;
                cu5.p.get();
                return (Boolean) du5.a.b(30, "measurement.config.notify_trigger_uris_on_backgrounded", true).get();
            case 28:
                List list25 = xc6.a;
                return (Boolean) xu5.b.get();
        }
    }
}
