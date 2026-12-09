package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xi6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ k57 p;
    public final /* synthetic */ ul6 q;

    public /* synthetic */ xi6(ul6 ul6Var, k57 k57Var, byte b) {
        this.o = b;
        this.p = k57Var;
        this.q = ul6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        k57 k57Var = this.p;
        ul6 ul6Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                xx6 xx6Var = ul6Var.d;
                xx6Var.W();
                xx6Var.e().G();
                xx6Var.m0();
                o35.t(k57Var);
                String str = k57Var.o;
                o35.q(str);
                if (((Boolean) xc6.f1.a(null)).booleanValue()) {
                    da6 da6Var = xx6Var.q;
                    xx6.V(da6Var);
                    da6Var.W(str, k57Var.V);
                }
                if (xx6Var.f0().b0(null, xc6.x0)) {
                    xx6Var.b().getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    int Z = xx6Var.f0().Z(null, xc6.r0);
                    xx6Var.f0();
                    long longValue = currentTimeMillis - ((Long) xc6.e.a(null)).longValue();
                    for (int i = 0; i < Z && xx6Var.H(null, longValue); i++) {
                    }
                } else {
                    xx6Var.f0();
                    long intValue = ((Integer) xc6.l.a(null)).intValue();
                    for (int i2 = 0; i2 < intValue && xx6Var.H(str, 0L); i2++) {
                    }
                }
                boolean b0 = xx6Var.f0().b0(str, xc6.M);
                xw6 xw6Var = xx6Var.x;
                if (b0) {
                    xw6Var.G();
                    if (xw6Var.T(str).c == xe6.s) {
                        xx6Var.d().B.b(str, "[sgtm] Going background, trigger client side upload. appId");
                        int Z2 = xx6Var.f0().Z(str, xc6.r0);
                        for (int i3 = 0; i3 < Z2 && xx6Var.H(str, 0L); i3++) {
                        }
                        xx6Var.b().getClass();
                        xx6Var.s(str, System.currentTimeMillis());
                        break;
                    }
                } else {
                    int b2 = x06.b(k57Var.S);
                    xw6Var.G();
                    if (b2 == 2 && !xw6.W(str)) {
                        ki6 ki6Var = xw6Var.p.o;
                        xx6.V(ki6Var);
                        oj6 d0 = ki6Var.d0(str);
                        if (d0 != null && d0.J() && !d0.K().u().isEmpty()) {
                            xx6Var.d().B.b(str, "[sgtm] Going background, trigger client side upload. appId");
                            xx6Var.b().getClass();
                            xx6Var.s(str, System.currentTimeMillis());
                            break;
                        }
                    }
                }
                break;
            case 1:
                xx6 xx6Var2 = ul6Var.d;
                xx6Var2.W();
                xx6Var2.e().G();
                xx6Var2.m0();
                o35.t(k57Var);
                String str2 = k57Var.o;
                o35.q(str2);
                if (((Boolean) xc6.f1.a(null)).booleanValue()) {
                    da6 da6Var2 = xx6Var2.q;
                    xx6.V(da6Var2);
                    da6Var2.W(str2, k57Var.V);
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                xx6 xx6Var3 = ul6Var.d;
                xx6Var3.W();
                if (xx6Var3.N != null) {
                    ArrayList arrayList = new ArrayList();
                    xx6Var3.O = arrayList;
                    arrayList.addAll(xx6Var3.N);
                }
                da6 da6Var3 = xx6Var3.q;
                xx6.V(da6Var3);
                ui6 ui6Var = (ui6) da6Var3.o;
                String str3 = k57Var.o;
                o35.t(str3);
                o35.q(str3);
                da6Var3.G();
                da6Var3.T();
                try {
                    SQLiteDatabase K0 = da6Var3.K0();
                    String[] strArr = {str3};
                    int delete = K0.delete("apps", "app_id=?", strArr) + K0.delete("events", "app_id=?", strArr) + K0.delete("events_snapshot", "app_id=?", strArr) + K0.delete("user_attributes", "app_id=?", strArr) + K0.delete("conditional_properties", "app_id=?", strArr) + K0.delete("raw_events", "app_id=?", strArr) + K0.delete("raw_events_metadata", "app_id=?", strArr) + K0.delete("queue", "app_id=?", strArr) + K0.delete("audience_filter_values", "app_id=?", strArr) + K0.delete("main_event_params", "app_id=?", strArr) + K0.delete("default_event_params", "app_id=?", strArr) + K0.delete("trigger_uris", "app_id=?", strArr) + K0.delete("upload_queue", "app_id=?", strArr) + K0.delete("diagnostic_signals", "app_id=?", strArr);
                    if (delete > 0) {
                        gf6 gf6Var = ui6Var.t;
                        ui6.m(gf6Var);
                        gf6Var.B.c("Reset analytics data. app, records", str3, Integer.valueOf(delete));
                    }
                } catch (SQLiteException e) {
                    gf6 gf6Var2 = ui6Var.t;
                    ui6.m(gf6Var2);
                    gf6Var2.t.c("Error resetting analytics data. appId, error", gf6.V(str3), e);
                }
                if (k57Var.v) {
                    xx6Var3.Z(k57Var);
                    break;
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                xx6 xx6Var4 = ul6Var.d;
                xx6Var4.W();
                xx6Var4.e().G();
                xx6Var4.m0();
                o35.q(k57Var.o);
                xx6Var4.d0(k57Var);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                xx6 xx6Var5 = ul6Var.d;
                xx6Var5.W();
                xx6Var5.e().G();
                xx6Var5.m0();
                o35.q(k57Var.o);
                xx6Var5.n0(k57Var);
                xx6Var5.o0(k57Var);
                break;
            case 5:
                xx6 xx6Var6 = ul6Var.d;
                xx6Var6.W();
                xx6Var6.Z(k57Var);
                break;
            case 6:
                xx6 xx6Var7 = ul6Var.d;
                xx6Var7.W();
                xx6Var7.o0(k57Var);
                break;
            default:
                xx6 xx6Var8 = ul6Var.d;
                xx6Var8.W();
                xx6Var8.n0(k57Var);
                break;
        }
    }
}
