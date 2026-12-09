package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class da6 extends tw6 {
    public final aa6 r;
    public final fw6 s;
    public static final String[] t = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] u = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};
    public static final String[] v = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] w = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;", "last_diagnostics_signal_upload_timestamp", "ALTER TABLE apps ADD COLUMN last_diagnostics_signal_upload_timestamp INTEGER;", "last_session_checkpoint_timestamp", "ALTER TABLE apps ADD COLUMN last_session_checkpoint_timestamp INTEGER;", "is_app_in_background", "ALTER TABLE apps ADD COLUMN is_app_in_background INTEGER;", "session_timeout_millis", "ALTER TABLE apps ADD COLUMN session_timeout_millis INTEGER;"};
    public static final String[] x = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;", "elapsed_time", "ALTER TABLE raw_events ADD COLUMN elapsed_time INTEGER;"};
    public static final String[] y = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;", "events_count", "ALTER TABLE queue ADD COLUMN events_count INTEGER;"};
    public static final String[] z = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] A = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] B = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public static final String[] C = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    public static final String[] D = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};
    public static final String[] E = {"sum", "ALTER TABLE diagnostic_signals ADD COLUMN sum INTEGER;"};

    public da6(xx6 xx6Var) {
        super(xx6Var);
        this.s = new fw6(((ui6) this.o).y);
        aw5 aw5Var = ((ui6) this.o).r;
        this.r = new aa6(this, ((ui6) this.o).o);
    }

    public static final void l0(ContentValues contentValues, Object obj) {
        o35.q("value");
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
            return;
        }
        if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            kp.q("Invalid value type");
        }
    }

    public static final String v0(List list) {
        return list.isEmpty() ? "" : ru3.o(" AND (upload_type IN (", TextUtils.join(", ", list), "))");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r3 == 0) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Type inference failed for: r3v0, types: [da6, tw6, ur5] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.c96 A0(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.o
            ui6 r0 = (defpackage.ui6) r0
            defpackage.o35.t(r4)
            r3.G()
            r3.T()
            java.lang.String[] r4 = new java.lang.String[]{r4}
            java.lang.String r1 = "select consent_state, consent_source from consent_settings where app_id=? limit 1;"
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r3.K0()     // Catch: java.lang.Throwable -> L47 android.database.sqlite.SQLiteException -> L4a
            android.database.Cursor r3 = r3.rawQuery(r1, r4)     // Catch: java.lang.Throwable -> L47 android.database.sqlite.SQLiteException -> L4a
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            if (r4 != 0) goto L36
            gf6 r4 = r0.t     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            defpackage.ui6.m(r4)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            af6 r4 = r4.B     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            java.lang.String r1 = "No data found"
            r4.a(r1)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
        L2e:
            r3.close()
            goto L5c
        L32:
            r4 = move-exception
            goto L45
        L34:
            r4 = move-exception
            goto L4d
        L36:
            r4 = 0
            java.lang.String r4 = r3.getString(r4)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            r1 = 1
            int r1 = r3.getInt(r1)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            c96 r2 = defpackage.c96.c(r1, r4)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            goto L2e
        L45:
            r2 = r3
            goto L62
        L47:
            r3 = move-exception
            r4 = r3
            goto L62
        L4a:
            r3 = move-exception
            r4 = r3
            r3 = r2
        L4d:
            gf6 r0 = r0.t     // Catch: java.lang.Throwable -> L32
            defpackage.ui6.m(r0)     // Catch: java.lang.Throwable -> L32
            af6 r0 = r0.t     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = "Error querying database."
            r0.b(r4, r1)     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L5c
            goto L2e
        L5c:
            if (r2 != 0) goto L61
            c96 r3 = defpackage.c96.c
            return r3
        L61:
            return r2
        L62:
            if (r2 == 0) goto L67
            r2.close()
        L67:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.A0(java.lang.String):c96");
    }

    public final void B0(String str, c96 c96Var) {
        o35.t(str);
        o35.t(c96Var);
        G();
        T();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", c96Var.g());
        contentValues.put("consent_source", Integer.valueOf(c96Var.b));
        p0(contentValues);
    }

    public final void C0(String str, String str2, String str3, long j, long j2) {
        Cursor cursor;
        Cursor query;
        long j3;
        ui6 ui6Var = (ui6) this.o;
        G();
        T();
        o35.t(str);
        o35.t(str3);
        o35.q(str2);
        try {
            SQLiteDatabase K0 = K0();
            String[] strArr = {str, str2, str3};
            aw5 aw5Var = ui6Var.r;
            gf6 gf6Var = ui6Var.t;
            av6 av6Var = ui6Var.y;
            boolean b0 = aw5Var.b0(str, xc6.k1);
            try {
                query = K0.query("diagnostic_signals", b0 ? new String[]{"count", "sum"} : new String[]{"count"}, "app_id = ? AND signal_name = ? AND metadata = ?", strArr, null, null, null);
            } catch (Throwable th) {
                th = th;
                cursor = null;
            }
            try {
                long j4 = 0;
                if (query.moveToFirst()) {
                    j3 = query.getLong(0);
                    if (b0 && !query.isNull(1)) {
                        j4 = query.getLong(1);
                    }
                } else {
                    j3 = -1;
                }
                query.close();
                if (j3 != -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("count", Long.valueOf(j3 + j));
                    av6Var.getClass();
                    contentValues.put("last_increment_timestamp", Long.valueOf(System.currentTimeMillis()));
                    if (b0) {
                        contentValues.put("sum", Long.valueOf(j4 + j2));
                    }
                    if (K0.update("diagnostic_signals", contentValues, "app_id = ? AND signal_name = ? AND metadata = ?", strArr) == 0) {
                        ui6.m(gf6Var);
                        gf6Var.t.c("Failed to update diagnostic signal count (got 0). appId, signalName", gf6.V(str), str2);
                        return;
                    }
                    return;
                }
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("app_id", str);
                contentValues2.put("signal_name", str2);
                contentValues2.put("metadata", str3);
                av6Var.getClass();
                contentValues2.put("last_increment_timestamp", Long.valueOf(System.currentTimeMillis()));
                contentValues2.put("count", Long.valueOf(j));
                if (b0) {
                    contentValues2.put("sum", Long.valueOf(j2));
                }
                if (K0.insertWithOnConflict("diagnostic_signals", null, contentValues2, 4) == -1) {
                    ui6.m(gf6Var);
                    gf6Var.t.c("Failed to insert diagnostic signal (got -1). appId, signalName", gf6.V(str), str2);
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = query;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.t.d("Error storing diagnostic signal. appId, signalName", gf6.V(str), str2, e);
        }
    }

    public final void D0(String str, c96 c96Var) {
        o35.t(str);
        G();
        T();
        B0(str, A0(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", c96Var.g());
        p0(contentValues);
    }

    public final c96 E0(String str) {
        o35.t(str);
        G();
        T();
        return c96.c(100, o0("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final kx5 F0(String str, an6 an6Var, String str2) {
        kx5 q0 = q0("events", str, an6Var.y());
        if (q0 != null) {
            long j = q0.e + 1;
            long j2 = q0.d + 1;
            return new kx5(q0.a, q0.b, q0.c + 1, j2, j, q0.f, q0.g, q0.h, q0.i, q0.j, q0.k);
        }
        ui6 ui6Var = (ui6) this.o;
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        gf6Var.w.c("Event aggregate wasn't created during raw event logging. appId, event", gf6.V(str), ui6Var.x.a(str2));
        return new kx5(str, an6Var.y(), 1L, 1L, 1L, an6Var.A(), 0L, null, null, null, null);
    }

    public final boolean G0() {
        return ((ui6) this.o).o.getDatabasePath("google_app_measurement.db").exists();
    }

    public final void H0() {
        T();
        K0().beginTransaction();
    }

    public final void I0() {
        T();
        K0().setTransactionSuccessful();
    }

    public final void J0() {
        T();
        K0().endTransaction();
    }

    public final SQLiteDatabase K0() {
        G();
        try {
            return this.r.getWritableDatabase();
        } catch (SQLiteException e) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.w.b(e, "Error opening database");
            throw e;
        }
    }

    public final kx5 L0(String str, String str2) {
        return q0("events", str, str2);
    }

    public final void M0(String str) {
        kx5 q0;
        s0("events_snapshot", str);
        Cursor cursor = null;
        try {
            try {
                cursor = K0().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursor.moveToFirst()) {
                    do {
                        String string = cursor.getString(0);
                        if (string != null && (q0 = q0("events", str, string)) != null) {
                            r0("events_snapshot", q0);
                        }
                    } while (cursor.moveToNext());
                }
            } catch (SQLiteException e) {
                gf6 gf6Var = ((ui6) this.o).t;
                ui6.m(gf6Var);
                gf6Var.t.c("Error creating snapshot. appId", gf6.V(str), e);
            }
            if (cursor != null) {
                cursor.close();
            }
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0059, code lost:
    
        if (r8 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005b, code lost:
    
        r0("events", r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c1, code lost:
    
        if (r8 != null) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void N0(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.N0(java.lang.String):void");
    }

    public final void O0(String str, String str2) {
        o35.q(str);
        o35.q(str2);
        G();
        T();
        try {
            K0().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            ui6 ui6Var = (ui6) this.o;
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.d("Error deleting user property. appId", gf6.V(str), ui6Var.x.c(str2), e);
        }
    }

    public final boolean P0(oy6 oy6Var) {
        ui6 ui6Var = (ui6) this.o;
        String str = oy6Var.b;
        G();
        T();
        String str2 = oy6Var.a;
        String str3 = oy6Var.c;
        if (Q0(str2, str3) == null) {
            if (vy6.W0(str3)) {
                if (m0("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str2}) >= Math.max(Math.min(ui6Var.r.Z(str2, xc6.f0), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str3)) {
                long m0 = m0("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str2, str});
                aw5 aw5Var = ui6Var.r;
                if (m0 >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str2);
        contentValues.put("origin", str);
        contentValues.put("name", str3);
        contentValues.put("set_timestamp", Long.valueOf(oy6Var.d));
        l0(contentValues, oy6Var.e);
        try {
            if (K0().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.b(gf6.V(str2), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.t.c("Error storing user property. appId", gf6.V(str2), e);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.oy6 Q0(java.lang.String r12, java.lang.String r13) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.o
            r1 = r0
            ui6 r1 = (defpackage.ui6) r1
            defpackage.o35.q(r12)
            defpackage.o35.q(r13)
            r11.G()
            r11.T()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r11.K0()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            java.lang.String r4 = "user_attributes"
            java.lang.String r0 = "set_timestamp"
            java.lang.String r5 = "value"
            java.lang.String r6 = "origin"
            java.lang.String[] r5 = new java.lang.String[]{r0, r5, r6}     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            java.lang.String r6 = "app_id=? and name=?"
            java.lang.String[] r7 = new java.lang.String[]{r12, r13}     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            boolean r0 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            if (r0 != 0) goto L37
            goto L95
        L37:
            r0 = 0
            long r8 = r3.getLong(r0)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            r0 = 1
            java.lang.Object r10 = r11.i0(r3, r0)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            if (r10 != 0) goto L44
            goto L95
        L44:
            r11 = 2
            java.lang.String r6 = r3.getString(r11)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            oy6 r4 = new oy6     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            r5 = r12
            r7 = r13
            r4.<init>(r5, r6, r7, r8, r10)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            boolean r11 = r3.moveToNext()     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            if (r11 == 0) goto L6d
            gf6 r11 = r1.t     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            defpackage.ui6.m(r11)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            af6 r11 = r11.t     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            java.lang.String r12 = "Got multiple records for user property, expected one. appId"
            cf6 r13 = defpackage.gf6.V(r5)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            r11.b(r13, r12)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            goto L6d
        L67:
            r0 = move-exception
            r11 = r0
            goto L75
        L6a:
            r0 = move-exception
        L6b:
            r11 = r0
            goto L7f
        L6d:
            r3.close()
            return r4
        L71:
            r0 = move-exception
            r5 = r12
            r7 = r13
            goto L6b
        L75:
            r2 = r3
            goto L9b
        L77:
            r0 = move-exception
            r11 = r0
            goto L9b
        L7a:
            r0 = move-exception
            r5 = r12
            r7 = r13
            r11 = r0
            r3 = r2
        L7f:
            gf6 r12 = r1.t     // Catch: java.lang.Throwable -> L67
            defpackage.ui6.m(r12)     // Catch: java.lang.Throwable -> L67
            af6 r12 = r12.t     // Catch: java.lang.Throwable -> L67
            java.lang.String r13 = "Error querying user property. appId"
            cf6 r0 = defpackage.gf6.V(r5)     // Catch: java.lang.Throwable -> L67
            fe6 r1 = r1.x     // Catch: java.lang.Throwable -> L67
            java.lang.String r1 = r1.c(r7)     // Catch: java.lang.Throwable -> L67
            r12.d(r13, r0, r1, r11)     // Catch: java.lang.Throwable -> L67
        L95:
            if (r3 == 0) goto L9a
            r3.close()
        L9a:
            return r2
        L9b:
            if (r2 == 0) goto La0
            r2.close()
        La0:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.Q0(java.lang.String, java.lang.String):oy6");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List R0(java.lang.String r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.o
            r1 = r0
            ui6 r1 = (defpackage.ui6) r1
            defpackage.o35.q(r13)
            r12.G()
            r12.T()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r10 = "1000"
            r11 = 0
            android.database.sqlite.SQLiteDatabase r2 = r12.K0()     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L88
            java.lang.String r3 = "user_attributes"
            java.lang.String r4 = "name"
            java.lang.String r5 = "origin"
            java.lang.String r6 = "set_timestamp"
            java.lang.String r7 = "value"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7}     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L88
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L88
            java.lang.String r9 = "rowid"
            aw5 r7 = r1.r     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L88
            r7 = 0
            r8 = 0
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L88
            boolean r2 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L88
            if (r2 == 0) goto L9d
        L3e:
            r2 = 0
            java.lang.String r6 = r11.getString(r2)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L88
            r2 = 1
            java.lang.String r2 = r11.getString(r2)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L88
            if (r2 != 0) goto L4c
            java.lang.String r2 = ""
        L4c:
            r5 = r2
            goto L52
        L4e:
            r0 = move-exception
            r12 = r0
            r4 = r13
            goto L8b
        L52:
            r2 = 2
            long r7 = r11.getLong(r2)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L88
            r2 = 3
            java.lang.Object r9 = r12.i0(r11, r2)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L88
            if (r9 != 0) goto L73
            gf6 r2 = r1.t     // Catch: android.database.sqlite.SQLiteException -> L4e java.lang.Throwable -> L70
            defpackage.ui6.m(r2)     // Catch: android.database.sqlite.SQLiteException -> L4e java.lang.Throwable -> L70
            af6 r2 = r2.t     // Catch: android.database.sqlite.SQLiteException -> L4e java.lang.Throwable -> L70
            java.lang.String r3 = "Read invalid user property value, ignoring it. appId"
            cf6 r4 = defpackage.gf6.V(r13)     // Catch: android.database.sqlite.SQLiteException -> L4e java.lang.Throwable -> L70
            r2.b(r4, r3)     // Catch: android.database.sqlite.SQLiteException -> L4e java.lang.Throwable -> L70
            r4 = r13
            goto L7c
        L70:
            r0 = move-exception
            r12 = r0
            goto La3
        L73:
            oy6 r3 = new oy6     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L88
            r4 = r13
            r3.<init>(r4, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L85
            r0.add(r3)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L85
        L7c:
            boolean r13 = r11.moveToNext()     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L85
            if (r13 != 0) goto L83
            goto L9d
        L83:
            r13 = r4
            goto L3e
        L85:
            r0 = move-exception
        L86:
            r12 = r0
            goto L8b
        L88:
            r0 = move-exception
            r4 = r13
            goto L86
        L8b:
            gf6 r13 = r1.t     // Catch: java.lang.Throwable -> L70
            defpackage.ui6.m(r13)     // Catch: java.lang.Throwable -> L70
            af6 r13 = r13.t     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = "Error querying user properties. appId"
            cf6 r1 = defpackage.gf6.V(r4)     // Catch: java.lang.Throwable -> L70
            r13.c(r0, r1, r12)     // Catch: java.lang.Throwable -> L70
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L70
        L9d:
            if (r11 == 0) goto La2
            r11.close()
        La2:
            return r0
        La3:
            if (r11 == 0) goto La8
            r11.close()
        La8:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.R0(java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b2, code lost:
    
        defpackage.ui6.m(r13);
        r13.t.b(1000, "Read more than the max allowed user properties, ignoring excess");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0125  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List S0(java.lang.String r17, java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.S0(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    public final boolean T0(at5 at5Var) {
        ui6 ui6Var = (ui6) this.o;
        G();
        T();
        String str = at5Var.o;
        o35.t(str);
        if (Q0(str, at5Var.q.p) == null) {
            long m0 = m0("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            aw5 aw5Var = ui6Var.r;
            if (m0 >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", at5Var.p);
        contentValues.put("name", at5Var.q.p);
        Object b = at5Var.q.b();
        o35.t(b);
        l0(contentValues, b);
        contentValues.put("active", Boolean.valueOf(at5Var.s));
        contentValues.put("trigger_event_name", at5Var.t);
        contentValues.put("trigger_timeout", Long.valueOf(at5Var.v));
        ey5 ey5Var = at5Var.u;
        vy6 vy6Var = ui6Var.w;
        gf6 gf6Var = ui6Var.t;
        ui6.k(vy6Var);
        contentValues.put("timed_out_event", vy6.D0(ey5Var));
        contentValues.put("creation_timestamp", Long.valueOf(at5Var.r));
        ui6.k(vy6Var);
        contentValues.put("triggered_event", vy6.D0(at5Var.w));
        contentValues.put("triggered_timestamp", Long.valueOf(at5Var.q.q));
        contentValues.put("time_to_live", Long.valueOf(at5Var.x));
        contentValues.put("expired_event", vy6.D0(at5Var.y));
        try {
            if (K0().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            ui6.m(gf6Var);
            gf6Var.t.b(gf6.V(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e) {
            ui6.m(gf6Var);
            gf6Var.t.c("Error storing conditional user property", gf6.V(str), e);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.at5 U0(java.lang.String r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.U0(java.lang.String, java.lang.String):at5");
    }

    @Override // defpackage.tw6
    public final void V() {
        xb6 xb6Var = ((ui6) this.o).u;
        ui6.m(xb6Var);
        xb6Var.b0(new dw0((Object) this, (byte) 6));
    }

    public final void V0(String str, String str2) {
        o35.q(str);
        o35.q(str2);
        G();
        T();
        try {
            K0().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            ui6 ui6Var = (ui6) this.o;
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.d("Error deleting conditional property", gf6.V(str), ui6Var.x.c(str2), e);
        }
    }

    public final void W(String str, boolean z2) {
        ui6 ui6Var = (ui6) this.o;
        o35.q(str);
        G();
        T();
        new ContentValues().put("is_app_in_background", Boolean.valueOf(z2));
        try {
            if (K0().update("apps", r1, "app_id = ?", new String[]{str}) == 0) {
                gf6 gf6Var = ui6Var.t;
                ui6.m(gf6Var);
                gf6Var.t.b(gf6.V(str), "Failed to update background status (got -1). appId");
            }
        } catch (SQLiteException e) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.t.c("Error updating app background status. appId", gf6.V(str), e);
        }
    }

    public final List W0(String str, String str2, String str3) {
        o35.q(str);
        G();
        T();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return X0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final void X(db6 db6Var, boolean z2) {
        ui6 ui6Var = (ui6) this.o;
        ui6 ui6Var2 = db6Var.a;
        G();
        T();
        String H = db6Var.H();
        o35.t(H);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", H);
        z86 z86Var = z86.q;
        xx6 xx6Var = this.p;
        if (z2) {
            contentValues.put("app_instance_id", (String) null);
        } else if (xx6Var.c(H).i(z86Var)) {
            contentValues.put("app_instance_id", db6Var.I());
        }
        contentValues.put("gmp_app_id", db6Var.K());
        if (xx6Var.c(H).i(z86.p)) {
            xb6 xb6Var = ui6Var2.u;
            ui6.m(xb6Var);
            xb6Var.G();
            contentValues.put("resettable_device_id_hash", db6Var.e);
        }
        xb6 xb6Var2 = ui6Var2.u;
        ui6.m(xb6Var2);
        xb6Var2.G();
        contentValues.put("last_bundle_index", Long.valueOf(db6Var.g));
        xb6 xb6Var3 = ui6Var2.u;
        ui6.m(xb6Var3);
        xb6Var3.G();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(db6Var.h));
        xb6 xb6Var4 = ui6Var2.u;
        ui6.m(xb6Var4);
        xb6Var4.G();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(db6Var.i));
        contentValues.put("app_version", db6Var.R());
        xb6 xb6Var5 = ui6Var2.u;
        ui6.m(xb6Var5);
        xb6Var5.G();
        contentValues.put("app_store", db6Var.l);
        xb6 xb6Var6 = ui6Var2.u;
        ui6.m(xb6Var6);
        xb6Var6.G();
        contentValues.put("gmp_version", Long.valueOf(db6Var.m));
        xb6 xb6Var7 = ui6Var2.u;
        ui6.m(xb6Var7);
        xb6Var7.G();
        contentValues.put("dev_cert_hash", Long.valueOf(db6Var.n));
        xb6 xb6Var8 = ui6Var2.u;
        ui6.m(xb6Var8);
        xb6Var8.G();
        contentValues.put("measurement_enabled", Boolean.valueOf(db6Var.o));
        xb6 xb6Var9 = ui6Var2.u;
        xb6 xb6Var10 = ui6Var2.u;
        ui6.m(xb6Var9);
        xb6Var9.G();
        contentValues.put("day", Long.valueOf(db6Var.N));
        ui6.m(xb6Var10);
        xb6Var10.G();
        contentValues.put("daily_public_events_count", Long.valueOf(db6Var.O));
        ui6.m(xb6Var10);
        xb6Var10.G();
        contentValues.put("daily_events_count", Long.valueOf(db6Var.P));
        ui6.m(xb6Var10);
        xb6Var10.G();
        contentValues.put("daily_conversions_count", Long.valueOf(db6Var.Q));
        xb6 xb6Var11 = ui6Var2.u;
        ui6.m(xb6Var11);
        xb6Var11.G();
        contentValues.put("config_fetched_time", Long.valueOf(db6Var.V));
        xb6 xb6Var12 = ui6Var2.u;
        ui6.m(xb6Var12);
        xb6Var12.G();
        contentValues.put("failed_config_fetch_time", Long.valueOf(db6Var.W));
        contentValues.put("app_version_int", Long.valueOf(db6Var.T()));
        contentValues.put("firebase_instance_id", db6Var.N());
        ui6.m(xb6Var10);
        xb6Var10.G();
        contentValues.put("daily_error_events_count", Long.valueOf(db6Var.R));
        ui6.m(xb6Var10);
        xb6Var10.G();
        contentValues.put("daily_realtime_events_count", Long.valueOf(db6Var.S));
        ui6.m(xb6Var10);
        xb6Var10.G();
        contentValues.put("health_monitor_sample", db6Var.T);
        contentValues.put("android_id", (Long) 0L);
        xb6 xb6Var13 = ui6Var2.u;
        ui6.m(xb6Var13);
        xb6Var13.G();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(db6Var.p));
        contentValues.put("dynamite_version", Long.valueOf(db6Var.b()));
        if (xx6Var.c(H).i(z86Var)) {
            xb6 xb6Var14 = ui6Var2.u;
            ui6.m(xb6Var14);
            xb6Var14.G();
            contentValues.put("session_stitching_token", db6Var.t);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(db6Var.C()));
        xb6 xb6Var15 = ui6Var2.u;
        ui6.m(xb6Var15);
        xb6Var15.G();
        contentValues.put("target_os_version", Long.valueOf(db6Var.v));
        xb6 xb6Var16 = ui6Var2.u;
        ui6.m(xb6Var16);
        xb6Var16.G();
        contentValues.put("session_stitching_token_hash", Long.valueOf(db6Var.w));
        lv5.p.get();
        aw5 aw5Var = ui6Var.r;
        gf6 gf6Var = ui6Var.t;
        if (aw5Var.b0(H, xc6.M0)) {
            xb6 xb6Var17 = ui6Var2.u;
            ui6.m(xb6Var17);
            xb6Var17.G();
            contentValues.put("ad_services_version", Integer.valueOf(db6Var.x));
            xb6 xb6Var18 = ui6Var2.u;
            ui6.m(xb6Var18);
            xb6Var18.G();
            contentValues.put("attribution_eligibility_status", Long.valueOf(db6Var.B));
        }
        xb6 xb6Var19 = ui6Var2.u;
        ui6.m(xb6Var19);
        xb6Var19.G();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(db6Var.y));
        contentValues.put("npa_metadata_value", db6Var.A());
        xb6 xb6Var20 = ui6Var2.u;
        ui6.m(xb6Var20);
        xb6Var20.G();
        contentValues.put("bundle_delivery_index", Long.valueOf(db6Var.F));
        contentValues.put("sgtm_preview_key", db6Var.G());
        ui6.m(xb6Var10);
        xb6Var10.G();
        contentValues.put("dma_consent_state", Integer.valueOf(db6Var.D));
        ui6.m(xb6Var10);
        xb6Var10.G();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(db6Var.E));
        contentValues.put("serialized_npa_metadata", db6Var.s());
        contentValues.put("client_upload_eligibility", Integer.valueOf(db6Var.t()));
        xb6 xb6Var21 = ui6Var2.u;
        ui6.m(xb6Var21);
        xb6Var21.G();
        ArrayList arrayList = db6Var.s;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                ui6.m(gf6Var);
                gf6Var.w.b(H, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        if (aw5Var.b0(null, xc6.J0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        xb6 xb6Var22 = ui6Var2.u;
        ui6.m(xb6Var22);
        xb6Var22.G();
        contentValues.put("unmatched_pfo", db6Var.z);
        xb6 xb6Var23 = ui6Var2.u;
        ui6.m(xb6Var23);
        xb6Var23.G();
        contentValues.put("unmatched_uwa", db6Var.A);
        xb6 xb6Var24 = ui6Var2.u;
        ui6.m(xb6Var24);
        xb6Var24.G();
        contentValues.put("ad_campaign_info", db6Var.H);
        if (aw5Var.b0(H, xc6.Q0)) {
            xb6 xb6Var25 = ui6Var2.u;
            ui6.m(xb6Var25);
            xb6Var25.G();
            contentValues.put("last_diagnostics_signal_upload_timestamp", Long.valueOf(db6Var.J));
        }
        if (aw5Var.b0(H, xc6.f1)) {
            xb6 xb6Var26 = ui6Var2.u;
            ui6.m(xb6Var26);
            xb6Var26.G();
            contentValues.put("last_session_checkpoint_timestamp", Long.valueOf(db6Var.K));
            xb6 xb6Var27 = ui6Var2.u;
            ui6.m(xb6Var27);
            xb6Var27.G();
            contentValues.put("is_app_in_background", Boolean.valueOf(db6Var.L));
            xb6 xb6Var28 = ui6Var2.u;
            ui6.m(xb6Var28);
            xb6Var28.G();
            contentValues.put("session_timeout_millis", Long.valueOf(db6Var.M));
        }
        try {
            SQLiteDatabase K0 = K0();
            if (K0.update("apps", contentValues, "app_id = ?", new String[]{H}) == 0 && K0.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                ui6.m(gf6Var);
                gf6Var.t.b(gf6.V(H), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e) {
            ui6.m(gf6Var);
            gf6Var.t.c("Error storing app. appId", gf6.V(H), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
    
        r0 = r1.t;
        defpackage.ui6.m(r0);
        r0.t.b(1000, "Read more than the max allowed conditional properties, ignoring extra");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List X0(java.lang.String r29, java.lang.String[] r30) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.X0(java.lang.String, java.lang.String[]):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.q96 Y(long r35, java.lang.String r37, long r38, boolean r40, boolean r41, boolean r42, boolean r43, boolean r44, boolean r45) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.Y(long, java.lang.String, long, boolean, boolean, boolean, boolean, boolean, boolean):q96");
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0441  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.db6 Y0(java.lang.String r56) {
        /*
            Method dump skipped, instructions count: 1099
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.Y0(java.lang.String):db6");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0087  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ki0 Z(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.o
            r1 = r0
            ui6 r1 = (defpackage.ui6) r1
            defpackage.o35.q(r12)
            r11.G()
            r11.T()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r11.K0()     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L72
            java.lang.String r4 = "apps"
            java.lang.String r11 = "remote_config"
            java.lang.String r0 = "config_last_modified_time"
            java.lang.String r5 = "e_tag"
            java.lang.String[] r5 = new java.lang.String[]{r11, r0, r5}     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L72
            java.lang.String r6 = "app_id=?"
            java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L72
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r11 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L72
            boolean r0 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            if (r0 != 0) goto L33
            goto L85
        L33:
            r0 = 0
            byte[] r0 = r11.getBlob(r0)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r3 = 1
            java.lang.String r3 = r11.getString(r3)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r4 = 2
            java.lang.String r4 = r11.getString(r4)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            boolean r5 = r11.moveToNext()     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            if (r5 == 0) goto L5e
            gf6 r5 = r1.t     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            defpackage.ui6.m(r5)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            af6 r5 = r5.t     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            java.lang.String r6 = "Got multiple records for app config, expected one. appId"
            cf6 r7 = defpackage.gf6.V(r12)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r5.b(r7, r6)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            goto L5e
        L59:
            r0 = move-exception
            r12 = r0
            goto L6c
        L5c:
            r0 = move-exception
            goto L75
        L5e:
            if (r0 != 0) goto L61
            goto L85
        L61:
            ki0 r5 = new ki0     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r6 = 25
            r5.<init>(r0, r3, r4, r6)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r11.close()
            return r5
        L6c:
            r2 = r11
            goto L8b
        L6e:
            r0 = move-exception
            r11 = r0
            r12 = r11
            goto L8b
        L72:
            r0 = move-exception
            r11 = r0
            r11 = r2
        L75:
            gf6 r1 = r1.t     // Catch: java.lang.Throwable -> L59
            defpackage.ui6.m(r1)     // Catch: java.lang.Throwable -> L59
            af6 r1 = r1.t     // Catch: java.lang.Throwable -> L59
            java.lang.String r3 = "Error querying remote config. appId"
            cf6 r12 = defpackage.gf6.V(r12)     // Catch: java.lang.Throwable -> L59
            r1.c(r3, r12, r0)     // Catch: java.lang.Throwable -> L59
        L85:
            if (r11 == 0) goto L8a
            r11.close()
        L8a:
            return r2
        L8b:
            if (r2 == 0) goto L90
            r2.close()
        L90:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.Z(java.lang.String):ki0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x01ca, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0186, code lost:
    
        r20 = r11;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0189, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0193, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ee A[LOOP:5: B:125:0x01e8->B:127:0x01ee, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x044f A[Catch: SQLiteException -> 0x045a, TRY_LEAVE, TryCatch #2 {SQLiteException -> 0x045a, blocks: (B:14:0x0442, B:16:0x044f), top: B:13:0x0442 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x03a5 A[LOOP:0: B:5:0x039f->B:7:0x03a5, LOOP_END] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v9, types: [af6] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a0(java.lang.String r32, defpackage.go6 r33, java.lang.String r34, java.util.Map r35, defpackage.xe6 r36, java.lang.Long r37) {
        /*
            Method dump skipped, instructions count: 1129
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.a0(java.lang.String, go6, java.lang.String, java.util.Map, xe6, java.lang.Long):long");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    public final List b0(String str, nw6 nw6Var, int i) {
        ?? r3;
        G();
        T();
        Cursor cursor = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = new ArrayList();
                if (TextUtils.isEmpty(str)) {
                    sb.append("1=1");
                } else {
                    sb.append("app_id=?");
                    arrayList.add(str);
                }
                sb.append(v0(nw6Var.o));
                sb.append(" AND NOT ");
                sb.append(u0());
                cursor = K0().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, "creation_timestamp ASC", i > 0 ? String.valueOf(i) : null);
                r3 = new ArrayList();
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(0);
                    String string = cursor.getString(1);
                    o35.t(string);
                    ey6 t0 = t0(j, string, cursor.getBlob(2), cursor.getString(3), cursor.getString(4), cursor.getInt(5), cursor.getInt(6), cursor.getLong(7), cursor.getLong(8), cursor.getLong(9));
                    if (t0 != null) {
                        r3.add(t0);
                    }
                }
            } catch (SQLiteException e) {
                gf6 gf6Var = ((ui6) this.o).t;
                ui6.m(gf6Var);
                gf6Var.t.c("Error when querying MeasurementBatch from upload_queue. appId", str, e);
                r3 = Collections.EMPTY_LIST;
            }
            return r3;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public final boolean c0(String str) {
        xe6[] xe6VarArr = {xe6.q};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(xe6VarArr[0].o));
        String v0 = v0(arrayList);
        String u0 = u0();
        return m0(ge.j(new StringBuilder((v0.length() + 61) + u0.length()), "SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?", v0, " AND NOT ", u0), new String[]{str}) != 0;
    }

    public final void d0(Long l) {
        ui6 ui6Var = (ui6) this.o;
        G();
        T();
        try {
            if (K0().delete("upload_queue", "rowid=?", new String[]{l.toString()}) != 1) {
                gf6 gf6Var = ui6Var.t;
                ui6.m(gf6Var);
                gf6Var.w.a("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.t.b(e, "Failed to delete a MeasurementBatch in a upload_queue table");
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String e0() {
        /*
            r4 = this;
            android.database.sqlite.SQLiteDatabase r0 = r4.K0()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L22
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            if (r2 == 0) goto L35
            r2 = 0
            java.lang.String r4 = r0.getString(r2)     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            r0.close()
            return r4
        L1a:
            r4 = move-exception
            goto L1e
        L1c:
            r2 = move-exception
            goto L25
        L1e:
            r1 = r0
            goto L3b
        L20:
            r4 = move-exception
            goto L3b
        L22:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L25:
            java.lang.Object r4 = r4.o     // Catch: java.lang.Throwable -> L1a
            ui6 r4 = (defpackage.ui6) r4     // Catch: java.lang.Throwable -> L1a
            gf6 r4 = r4.t     // Catch: java.lang.Throwable -> L1a
            defpackage.ui6.m(r4)     // Catch: java.lang.Throwable -> L1a
            af6 r4 = r4.t     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "Database error getting next bundle app id"
            r4.b(r2, r3)     // Catch: java.lang.Throwable -> L1a
        L35:
            if (r0 == 0) goto L3a
            r0.close()
        L3a:
            return r1
        L3b:
            if (r1 == 0) goto L40
            r1.close()
        L40:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.e0():java.lang.String");
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00f9: MOVE (r10 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:250), block:B:62:0x00f9 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013f A[LOOP:1: B:42:0x0139->B:44:0x013f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f0() {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.f0():void");
    }

    public final void g0(ArrayList arrayList) {
        ui6 ui6Var = (ui6) this.o;
        G();
        T();
        o35.t(arrayList);
        if (arrayList.size() == 0) {
            kp.q("Given Integer is zero");
            return;
        }
        if (G0()) {
            String join = TextUtils.join(",", arrayList);
            StringBuilder sb = new StringBuilder(String.valueOf(join).length() + 2);
            sb.append('(');
            sb.append(join);
            sb.append(')');
            String sb2 = sb.toString();
            if (m0(yk2.f(new StringBuilder(sb2.length() + 80), "SELECT COUNT(1) FROM queue WHERE rowid IN ", sb2, " AND retry_count =  2147483647 LIMIT 1"), null) > 0) {
                gf6 gf6Var = ui6Var.t;
                ui6.m(gf6Var);
                gf6Var.w.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase K0 = K0();
                StringBuilder sb3 = new StringBuilder(sb2.length() + 127);
                sb3.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb3.append(sb2);
                sb3.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                K0.execSQL(sb3.toString());
            } catch (SQLiteException e) {
                gf6 gf6Var2 = ui6Var.t;
                ui6.m(gf6Var2);
                gf6Var2.t.b(e, "Error incrementing retry count. error");
            }
        }
    }

    public final void h0(Long l) {
        ui6 ui6Var = (ui6) this.o;
        G();
        T();
        if (G0()) {
            StringBuilder sb = new StringBuilder(l.toString().length() + 86);
            sb.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb.append(l);
            sb.append(" AND retry_count =  2147483647 LIMIT 1");
            if (m0(sb.toString(), null) > 0) {
                gf6 gf6Var = ui6Var.t;
                ui6.m(gf6Var);
                gf6Var.w.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase K0 = K0();
                ui6Var.y.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder(String.valueOf(currentTimeMillis).length() + 60);
                sb2.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb2.append(currentTimeMillis);
                String sb3 = sb2.toString();
                StringBuilder sb4 = new StringBuilder(sb3.length() + 34 + l.toString().length() + 29);
                sb4.append("UPDATE upload_queue");
                sb4.append(sb3);
                sb4.append(" WHERE rowid = ");
                sb4.append(l);
                sb4.append(" AND retry_count < 2147483647");
                K0.execSQL(sb4.toString());
            } catch (SQLiteException e) {
                gf6 gf6Var2 = ui6Var.t;
                ui6.m(gf6Var2);
                gf6Var2.t.b(e, "Error incrementing retry count. error");
            }
        }
    }

    public final Object i0(Cursor cursor, int i) {
        ui6 ui6Var = (ui6) this.o;
        int type = cursor.getType(i);
        if (type == 0) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i));
        }
        if (type == 3) {
            return cursor.getString(i);
        }
        if (type != 4) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.t.b(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
            return null;
        }
        gf6 gf6Var3 = ui6Var.t;
        ui6.m(gf6Var3);
        gf6Var3.t.a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    public final long j0(String str) {
        ui6 ui6Var = (ui6) this.o;
        o35.q(str);
        G();
        T();
        o35.q(str);
        o35.q("first_open_count");
        G();
        T();
        SQLiteDatabase K0 = K0();
        K0.beginTransaction();
        long j = 0;
        try {
            try {
                StringBuilder sb = new StringBuilder(48);
                sb.append("select first_open_count from app2 where app_id=?");
                long n0 = n0(sb.toString(), new String[]{str}, -1L);
                if (n0 == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (K0.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        gf6 gf6Var = ui6Var.t;
                        ui6.m(gf6Var);
                        gf6Var.t.c("Failed to insert column (got -1). appId", gf6.V(str), "first_open_count");
                        return -1L;
                    }
                    n0 = 0;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + n0));
                    if (K0.update("app2", contentValues2, "app_id = ?", new String[]{str}) != 0) {
                        K0.setTransactionSuccessful();
                        return n0;
                    }
                    gf6 gf6Var2 = ui6Var.t;
                    ui6.m(gf6Var2);
                    gf6Var2.t.c("Failed to update column (got 0). appId", gf6.V(str), "first_open_count");
                    return -1L;
                } catch (SQLiteException e) {
                    e = e;
                    j = n0;
                    gf6 gf6Var3 = ui6Var.t;
                    ui6.m(gf6Var3);
                    gf6Var3.t.d("Error inserting column. appId", gf6.V(str), "first_open_count", e);
                    return j;
                }
            } finally {
                K0.endTransaction();
            }
        } catch (SQLiteException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0220 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018c A[Catch: all -> 0x0079, SQLiteException -> 0x007c, LOOP:0: B:48:0x018c->B:57:?, LOOP_START, TRY_LEAVE, TryCatch #4 {all -> 0x0079, blocks: (B:3:0x0017, B:8:0x002b, B:11:0x0049, B:13:0x0065, B:21:0x006d, B:24:0x0071, B:25:0x00c9, B:27:0x00ef, B:28:0x0101, B:30:0x0105, B:31:0x0115, B:33:0x011b, B:34:0x012b, B:43:0x0159, B:44:0x0161, B:46:0x016c, B:48:0x018c, B:50:0x019a, B:51:0x01a4, B:53:0x01e2, B:62:0x01d2, B:63:0x01e9, B:66:0x0146, B:70:0x01fb, B:72:0x020e, B:75:0x003d, B:79:0x0088, B:81:0x008e, B:84:0x009d, B:87:0x00c1, B:90:0x0093), top: B:2:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e9 A[Catch: all -> 0x0079, SQLiteException -> 0x007c, TryCatch #4 {all -> 0x0079, blocks: (B:3:0x0017, B:8:0x002b, B:11:0x0049, B:13:0x0065, B:21:0x006d, B:24:0x0071, B:25:0x00c9, B:27:0x00ef, B:28:0x0101, B:30:0x0105, B:31:0x0115, B:33:0x011b, B:34:0x012b, B:43:0x0159, B:44:0x0161, B:46:0x016c, B:48:0x018c, B:50:0x019a, B:51:0x01a4, B:53:0x01e2, B:62:0x01d2, B:63:0x01e9, B:66:0x0146, B:70:0x01fb, B:72:0x020e, B:75:0x003d, B:79:0x0088, B:81:0x008e, B:84:0x009d, B:87:0x00c1, B:90:0x0093), top: B:2:0x0017 }] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k0(java.lang.String r21, long r22, long r24, defpackage.ce6 r26) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.k0(java.lang.String, long, long, ce6):void");
    }

    public final long m0(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = K0().rawQuery(str, strArr);
                if (!rawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j = rawQuery.getLong(0);
                rawQuery.close();
                return j;
            } catch (SQLiteException e) {
                gf6 gf6Var = ((ui6) this.o).t;
                ui6.m(gf6Var);
                gf6Var.t.c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long n0(String str, String[] strArr, long j) {
        Cursor cursor = null;
        try {
            try {
                cursor = K0().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    j = cursor.getLong(0);
                }
                cursor.close();
                return j;
            } catch (SQLiteException e) {
                gf6 gf6Var = ((ui6) this.o).t;
                ui6.m(gf6Var);
                gf6Var.t.c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final String o0(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                cursor = K0().rawQuery(str, strArr);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return "";
                }
                String string = cursor.getString(0);
                cursor.close();
                return string;
            } catch (SQLiteException e) {
                gf6 gf6Var = ((ui6) this.o).t;
                ui6.m(gf6Var);
                gf6Var.t.c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final void p0(ContentValues contentValues) {
        ui6 ui6Var = (ui6) this.o;
        try {
            SQLiteDatabase K0 = K0();
            if (contentValues.getAsString("app_id") == null) {
                gf6 gf6Var = ui6Var.t;
                ui6.m(gf6Var);
                gf6Var.v.b(gf6.V("app_id"), "Value of the primary key is not set.");
                return;
            }
            new StringBuilder(10).append("app_id = ?");
            if (K0.update("consent_settings", contentValues, r5.toString(), new String[]{r4}) == 0 && K0.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                gf6 gf6Var2 = ui6Var.t;
                ui6.m(gf6Var2);
                gf6Var2.t.c("Failed to insert/update table (got -1). key", gf6.V("consent_settings"), gf6.V("app_id"));
            }
        } catch (SQLiteException e) {
            gf6 gf6Var3 = ui6Var.t;
            ui6.m(gf6Var3);
            gf6Var3.t.d("Error storing into table. key", gf6.V("consent_settings"), gf6.V("app_id"), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0123  */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.kx5 q0(java.lang.String r24, java.lang.String r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.q0(java.lang.String, java.lang.String, java.lang.String):kx5");
    }

    public final void r0(String str, kx5 kx5Var) {
        ui6 ui6Var = (ui6) this.o;
        o35.t(kx5Var);
        G();
        T();
        ContentValues contentValues = new ContentValues();
        String str2 = kx5Var.a;
        contentValues.put("app_id", str2);
        contentValues.put("name", kx5Var.b);
        contentValues.put("lifetime_count", Long.valueOf(kx5Var.c));
        contentValues.put("current_bundle_count", Long.valueOf(kx5Var.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(kx5Var.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(kx5Var.g));
        contentValues.put("last_bundled_day", kx5Var.h);
        contentValues.put("last_sampled_complex_event_id", kx5Var.i);
        contentValues.put("last_sampling_rate", kx5Var.j);
        contentValues.put("current_session_count", Long.valueOf(kx5Var.e));
        Boolean bool = kx5Var.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (K0().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                gf6 gf6Var = ui6Var.t;
                ui6.m(gf6Var);
                gf6Var.t.b(gf6.V(str2), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.t.c("Error storing event aggregates. appId", gf6.V(str2), e);
        }
    }

    public final void s0(String str, String str2) {
        o35.q(str2);
        G();
        T();
        try {
            K0().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.t.c("Error deleting snapshot. appId", gf6.V(str2), e);
        }
    }

    public final ey6 t0(long j, String str, byte[] bArr, String str2, String str3, int i, int i2, long j2, long j3, long j4) {
        xe6 xe6Var;
        ui6 ui6Var = (ui6) this.o;
        if (TextUtils.isEmpty(str2)) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.A.a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            bo6 bo6Var = (bo6) hy6.D0(go6.A(), bArr);
            xe6[] values = xe6.values();
            int length = values.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    xe6Var = xe6.u;
                    break;
                }
                xe6Var = values[i3];
                if (xe6Var.o == i) {
                    break;
                }
                i3++;
            }
            xe6 xe6Var2 = xe6Var;
            if (xe6Var2 != xe6.q && xe6Var2 != xe6.t && i2 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = Collections.unmodifiableList(((go6) bo6Var.p).t()).iterator();
                while (it.hasNext()) {
                    jo6 jo6Var = (jo6) ((no6) it.next()).k();
                    jo6Var.c();
                    ((no6) jo6Var.p).Y0(i2);
                    arrayList.add((no6) jo6Var.e());
                }
                bo6Var.c();
                ((go6) bo6Var.p).F();
                bo6Var.c();
                ((go6) bo6Var.p).E(arrayList);
            }
            HashMap hashMap = new HashMap();
            if (str3 != null) {
                String[] split = str3.split("\r\n");
                int length2 = split.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        break;
                    }
                    String str4 = split[i4];
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] split2 = str4.split("=", 2);
                    if (split2.length != 2) {
                        gf6 gf6Var2 = ui6Var.t;
                        ui6.m(gf6Var2);
                        gf6Var2.t.b(str4, "Invalid upload header: ");
                        break;
                    }
                    hashMap.put(split2[0], split2[1]);
                    i4++;
                }
            }
            return new ey6(j, str, (go6) bo6Var.e(), str2, hashMap, xe6Var2, j2, j3, j4, i2);
        } catch (IOException e) {
            gf6 gf6Var3 = ui6Var.t;
            ui6.m(gf6Var3);
            gf6Var3.t.c("Failed to queue MeasurementBatch from upload_queue. appId", str, e);
            return null;
        }
    }

    public final String u0() {
        ((ui6) this.o).y.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.US;
        String str = "(upload_type = 1 AND ABS(creation_timestamp - " + currentTimeMillis + ") > " + ((Long) xc6.c0.a(null)) + ")";
        String str2 = "(upload_type != 1 AND ABS(creation_timestamp - " + currentTimeMillis + ") > " + ((Long) xc6.b0.a(null)).longValue() + ")";
        StringBuilder sb = new StringBuilder(str.length() + 5 + str2.length() + 1);
        sb.append('(');
        sb.append(str);
        sb.append(" OR ");
        sb.append(str2);
        sb.append(')');
        return sb.toString();
    }

    public final boolean w0(String str, String str2) {
        return m0("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    public final long x0(String str) {
        o35.q(str);
        return n0("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final void y0(String str, Long l, long j, an6 an6Var) {
        G();
        T();
        o35.t(an6Var);
        o35.q(str);
        ui6 ui6Var = (ui6) this.o;
        byte[] a = an6Var.a();
        gf6 gf6Var = ui6Var.t;
        gf6 gf6Var2 = ui6Var.t;
        ui6.m(gf6Var);
        gf6Var.B.c("Saving complex main event, appId, data size", ui6Var.x.a(str), Integer.valueOf(a.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", a);
        try {
            if (K0().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                ui6.m(gf6Var2);
                gf6Var2.t.b(gf6.V(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e) {
            ui6.m(gf6Var2);
            gf6Var2.t.c("Error storing complex main event. appId", gf6.V(str), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x029d A[Catch: SQLiteException -> 0x02b4, TRY_LEAVE, TryCatch #2 {SQLiteException -> 0x02b4, blocks: (B:77:0x0282, B:79:0x029d), top: B:76:0x0282 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z0(java.lang.String r27, java.lang.Long r28, java.lang.String r29, android.os.Bundle r30) {
        /*
            Method dump skipped, instructions count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da6.z0(java.lang.String, java.lang.Long, java.lang.String, android.os.Bundle):void");
    }
}
