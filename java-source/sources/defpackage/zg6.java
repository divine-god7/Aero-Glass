package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zg6 extends yl6 {
    public static final Pair L = new Pair("", 0L);
    public final ij3 A;
    public final kg6 B;
    public final pg6 C;
    public final pg6 D;
    public boolean E;
    public final kg6 F;
    public final pg6 G;
    public final ij3 H;
    public final ij3 I;
    public final pg6 J;
    public final ki0 K;
    public SharedPreferences q;
    public SharedPreferences r;
    public c15 s;
    public final pg6 t;
    public final ij3 u;
    public String v;
    public boolean w;
    public long x;
    public final pg6 y;
    public final kg6 z;

    public zg6(ui6 ui6Var) {
        super(ui6Var);
        this.y = new pg6(this, "session_timeout", 1800000L);
        this.z = new kg6(this, "start_new_session", true);
        this.C = new pg6(this, "last_pause_time", 0L);
        this.D = new pg6(this, "session_id", 0L);
        this.A = new ij3(this, "non_personalized_ads");
        o35.q("last_received_uri_timestamps_by_source");
        new Bundle();
        this.B = new kg6(this, "allow_remote_dynamite", false);
        this.t = new pg6(this, "first_open_time", 0L);
        new pg6(this, "app_install_time", 0L);
        this.u = new ij3(this, "app_instance_id");
        this.F = new kg6(this, "deep_link_retrieval_complete", false);
        this.G = new pg6(this, "deep_link_retrieval_attempts", 0L);
        this.H = new ij3(this, "firebase_feature_rollouts");
        this.I = new ij3(this, "deferred_attribution_cache");
        this.J = new pg6(this, "deferred_attribution_cache_timestamp", 0L);
        this.K = new ki0(this);
    }

    @Override // defpackage.yl6
    public final boolean S() {
        return true;
    }

    public final Pair V(String str) {
        ui6 ui6Var = (ui6) this.o;
        G();
        if (!Y().i(z86.p)) {
            return new Pair("", Boolean.FALSE);
        }
        ui6Var.y.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String str2 = this.v;
        if (str2 != null && elapsedRealtime < this.x) {
            return new Pair(str2, Boolean.valueOf(this.w));
        }
        this.x = ui6Var.r.Y(str, xc6.b) + elapsedRealtime;
        try {
            d4 a = e4.a(ui6Var.o);
            this.v = "";
            String str3 = a.c;
            if (str3 != null) {
                this.v = str3;
            }
            this.w = a.b;
        } catch (Exception e) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.A.b(e, "Unable to get advertising id");
            this.v = "";
        }
        return new Pair(this.v, Boolean.valueOf(this.w));
    }

    public final SharedPreferences W() {
        G();
        T();
        o35.t(this.q);
        return this.q;
    }

    public final SharedPreferences X() {
        G();
        T();
        SharedPreferences sharedPreferences = this.r;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        ui6 ui6Var = (ui6) this.o;
        String valueOf = String.valueOf(ui6Var.o.getPackageName());
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        af6 af6Var = gf6Var.B;
        String concat = valueOf.concat("_preferences");
        af6Var.b(concat, "Default prefs file");
        SharedPreferences sharedPreferences2 = ui6Var.o.getSharedPreferences(concat, 0);
        this.r = sharedPreferences2;
        return sharedPreferences2;
    }

    public final c96 Y() {
        G();
        return c96.c(W().getInt("consent_source", 100), W().getString("consent_settings", "G1"));
    }

    public final void Z(boolean z) {
        G();
        gf6 gf6Var = ((ui6) this.o).t;
        ui6.m(gf6Var);
        gf6Var.B.b(Boolean.valueOf(z), "App measurement setting deferred collection");
        SharedPreferences.Editor edit = W().edit();
        edit.putBoolean("deferred_analytics_collection", z);
        edit.apply();
    }

    public final boolean a0(long j) {
        return j - this.y.a() > this.C.a();
    }
}
