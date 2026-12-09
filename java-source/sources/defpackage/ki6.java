package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ki6 extends tw6 implements hv5 {
    public static final tz5 D = h17.a();
    public final xp A;
    public final xp B;
    public final xp C;
    public final xp r;
    public final xp s;
    public final xp t;
    public final xp u;
    public final xp v;
    public final xp w;
    public final xp x;
    public final hd0 y;
    public final qh6 z;

    public ki6(xx6 xx6Var) {
        super(xx6Var);
        this.r = new xp(0);
        this.s = new xp(0);
        this.t = new xp(0);
        this.u = new xp(0);
        this.v = new xp(0);
        this.w = new xp(0);
        this.A = new xp(0);
        this.B = new xp(0);
        this.C = new xp(0);
        this.x = new xp(0);
        this.y = new hd0(this);
        this.z = new qh6((Object) this, (byte) 0);
    }

    public static final xp b0(oj6 oj6Var) {
        xp xpVar = new xp(0);
        for (hk6 hk6Var : oj6Var.x()) {
            xpVar.put(hk6Var.t(), hk6Var.u());
        }
        return xpVar;
    }

    public static final z86 c0(int i) {
        int i2 = i - 1;
        if (i2 == 1) {
            return z86.p;
        }
        if (i2 == 2) {
            return z86.q;
        }
        if (i2 == 3) {
            return z86.r;
        }
        if (i2 != 4) {
            return null;
        }
        return z86.s;
    }

    public final t86 W(String str, z86 z86Var) {
        G();
        X(str);
        yi6 i0 = i0(str);
        if (i0 != null) {
            Iterator it = i0.y().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                th6 th6Var = (th6) it.next();
                if (c0(th6Var.t()) == z86Var) {
                    int u = th6Var.u() - 1;
                    if (u == 1) {
                        return t86.s;
                    }
                    if (u == 2) {
                        return t86.r;
                    }
                }
            }
        }
        return t86.p;
    }

    public final void X(String str) {
        T();
        G();
        o35.q(str);
        xp xpVar = this.w;
        if (xpVar.get(str) == null) {
            da6 da6Var = this.p.q;
            xx6.V(da6Var);
            ki0 Z = da6Var.Z(str);
            xp xpVar2 = this.C;
            xp xpVar3 = this.B;
            xp xpVar4 = this.A;
            xp xpVar5 = this.r;
            if (Z == null) {
                xpVar5.put(str, null);
                this.t.put(str, null);
                this.s.put(str, null);
                this.u.put(str, null);
                this.v.put(str, null);
                xpVar.put(str, null);
                xpVar4.put(str, null);
                xpVar3.put(str, null);
                xpVar2.put(str, null);
                this.x.put(str, null);
                return;
            }
            mj6 mj6Var = (mj6) a0(str, (byte[]) Z.p).k();
            Y(str, mj6Var);
            oj6 oj6Var = (oj6) mj6Var.e();
            xpVar5.put(str, b0(oj6Var));
            Z(str, oj6Var);
            mj6Var.c();
            ((oj6) mj6Var.p).R();
            xpVar.put(str, (oj6) mj6Var.e());
            xpVar4.put(str, ((oj6) mj6Var.p).G());
            xpVar3.put(str, (String) Z.q);
            xpVar2.put(str, (String) Z.r);
        }
    }

    public final void Y(String str, mj6 mj6Var) {
        ui6 ui6Var = (ui6) this.o;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        xp xpVar = new xp(0);
        xp xpVar2 = new xp(0);
        xp xpVar3 = new xp(0);
        Iterator it = Collections.unmodifiableList(((oj6) mj6Var.p).F()).iterator();
        while (it.hasNext()) {
            hashSet.add(((dj6) it.next()).t());
        }
        arrayList.addAll(Collections.unmodifiableList(((oj6) mj6Var.p).L()));
        for (int i = 0; i < ((oj6) mj6Var.p).A(); i++) {
            gj6 gj6Var = (gj6) ((oj6) mj6Var.p).B(i).k();
            if (gj6Var.h().isEmpty()) {
                gf6 gf6Var = ui6Var.t;
                ui6.m(gf6Var);
                gf6Var.w.a("EventConfig contained null event name");
            } else {
                String h = gj6Var.h();
                String d = gs6.d(gj6Var.h(), li6.a, li6.d);
                if (!TextUtils.isEmpty(d)) {
                    gj6Var.c();
                    ((ij6) gj6Var.p).A(d);
                    mj6Var.c();
                    ((oj6) mj6Var.p).P(i, (ij6) gj6Var.e());
                }
                if (((ij6) gj6Var.p).u() && ((ij6) gj6Var.p).v()) {
                    xpVar.put(h, Boolean.TRUE);
                }
                if (((ij6) gj6Var.p).w() && ((ij6) gj6Var.p).x()) {
                    xpVar2.put(gj6Var.h(), Boolean.TRUE);
                }
                if (((ij6) gj6Var.p).y()) {
                    if (((ij6) gj6Var.p).z() < 2 || ((ij6) gj6Var.p).z() > 65535) {
                        gf6 gf6Var2 = ui6Var.t;
                        ui6.m(gf6Var2);
                        gf6Var2.w.c("Invalid sampling rate. Event name, sample rate", gj6Var.h(), Integer.valueOf(((ij6) gj6Var.p).z()));
                    } else {
                        xpVar3.put(gj6Var.h(), Integer.valueOf(((ij6) gj6Var.p).z()));
                    }
                }
            }
        }
        this.s.put(str, hashSet);
        this.v.put(str, arrayList);
        this.t.put(str, xpVar);
        this.u.put(str, xpVar2);
        this.x.put(str, xpVar3);
    }

    public final void Z(String str, oj6 oj6Var) {
        if (oj6Var.E() == 0) {
            this.y.e(str);
            return;
        }
        ui6 ui6Var = (ui6) this.o;
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        gf6Var.B.b(Integer.valueOf(oj6Var.E()), "EES programs found");
        byte b = 0;
        xq6 xq6Var = (xq6) oj6Var.D().get(0);
        try {
            je6.b = ((Boolean) xc6.d1.a(null)).booleanValue();
            j06 j06Var = new j06();
            ((l34) j06Var.a.r).a.put("internal.remoteConfig", new zh6(this, str, (byte) 2));
            ((l34) j06Var.a.r).a.put("internal.appMetadata", new zh6(this, str, b));
            ((l34) j06Var.a.r).a.put("internal.logger", new ci6(this, b));
            j06Var.b(xq6Var);
            this.y.d(str, j06Var);
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.B.c("EES program loaded for appId, activities", str, Integer.valueOf(xq6Var.u().u()));
            for (rq6 rq6Var : xq6Var.u().t()) {
                gf6 gf6Var3 = ui6Var.t;
                ui6.m(gf6Var3);
                gf6Var3.B.b(rq6Var.t(), "EES program activity");
            }
        } catch (d36 unused) {
            gf6 gf6Var4 = ((ui6) this.o).t;
            ui6.m(gf6Var4);
            gf6Var4.t.b(str, "Failed to load EES program. appId");
        }
    }

    public final oj6 a0(String str, byte[] bArr) {
        ui6 ui6Var = (ui6) this.o;
        if (bArr == null) {
            return oj6.N();
        }
        try {
            mj6 mj6Var = (mj6) hy6.D0(oj6.M(), bArr);
            if (ui6Var.r.b0(null, xc6.c1)) {
                for (int i = 0; i < ((oj6) mj6Var.p).y(); i++) {
                    hk6 z = ((oj6) mj6Var.p).z(i);
                    fk6 fk6Var = (fk6) z.k();
                    tz5 tz5Var = D;
                    String str2 = (String) tz5Var.r(z.t());
                    fk6Var.c();
                    ((hk6) fk6Var.p).v(str2);
                    String str3 = (String) tz5Var.r(z.u());
                    fk6Var.c();
                    ((hk6) fk6Var.p).w(str3);
                    hk6 hk6Var = (hk6) fk6Var.e();
                    mj6Var.c();
                    ((oj6) mj6Var.p).O(i, hk6Var);
                }
            }
            oj6 oj6Var = (oj6) mj6Var.e();
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.B.c("Parsed config. version, gmp_app_id", oj6Var.t() ? Long.valueOf(oj6Var.u()) : null, oj6Var.v() ? oj6Var.w() : null);
            return oj6Var;
        } catch (RuntimeException e) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.w.c("Unable to merge remote config. appId", gf6.V(str), e);
            return oj6.N();
        } catch (rs5 e2) {
            gf6 gf6Var3 = ui6Var.t;
            ui6.m(gf6Var3);
            gf6Var3.w.c("Unable to merge remote config. appId", gf6.V(str), e2);
            return oj6.N();
        }
    }

    @Override // defpackage.hv5
    public final String c(String str, String str2) {
        G();
        X(str);
        Map map = (Map) this.r.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    public final oj6 d0(String str) {
        T();
        G();
        o35.q(str);
        X(str);
        return (oj6) this.w.get(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x033c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0320, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02cb, code lost:
    
        r0 = r13.t;
        defpackage.ui6.m(r0);
        r0 = r0.w;
        r3 = defpackage.gf6.V(r30);
        r4 = java.lang.Integer.valueOf(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02e0, code lost:
    
        if (r14.t() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x02e2, code lost:
    
        r5 = java.lang.Integer.valueOf(r14.u());
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02ef, code lost:
    
        r0.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r3, r4, java.lang.String.valueOf(r5));
        r27 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02ee, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02eb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x061f, code lost:
    
        r24.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0622, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0382, code lost:
    
        r27 = r6;
        r5 = r5.v().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0392, code lost:
    
        if (r5.hasNext() == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0394, code lost:
    
        r6 = (defpackage.ah6) r5.next();
        r8.T();
        r8.G();
        defpackage.o35.q(r30);
        defpackage.o35.t(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x03ae, code lost:
    
        if (r6.v().isEmpty() == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x03da, code lost:
    
        r14 = r6.a();
        r23 = r5;
        r5 = new android.content.ContentValues();
        r5.put(r3, r30);
        r26 = r3;
        r5.put("audience_id", java.lang.Integer.valueOf(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x03f5, code lost:
    
        if (r6.t() == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x03f7, code lost:
    
        r3 = java.lang.Integer.valueOf(r6.u());
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0401, code lost:
    
        r5.put(r0, r3);
        r28 = r0;
        r5.put("property_name", r6.v());
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0413, code lost:
    
        if (r6.z() == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0415, code lost:
    
        r3 = java.lang.Boolean.valueOf(r6.A());
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x041f, code lost:
    
        r5.put("session_scoped", r3);
        r5.put("data", r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0431, code lost:
    
        if (r8.K0().insertWithOnConflict("property_filters", null, r5, 5) != (-1)) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0446, code lost:
    
        r5 = r23;
        r3 = r26;
        r0 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0433, code lost:
    
        r0 = r13.t;
        defpackage.ui6.m(r0);
        r0.t.b(defpackage.gf6.V(r30), "Failed to insert property filter (got -1). appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0444, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x044e, code lost:
    
        r1 = r13.t;
        defpackage.ui6.m(r1);
        r1.t.c("Error storing property filter. appId", defpackage.gf6.V(r30), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x041e, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0400, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x03b0, code lost:
    
        r0 = r13.t;
        defpackage.ui6.m(r0);
        r0 = r0.w;
        r3 = defpackage.gf6.V(r30);
        r4 = java.lang.Integer.valueOf(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03c5, code lost:
    
        if (r6.t() == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x03c7, code lost:
    
        r5 = java.lang.Integer.valueOf(r6.u());
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03d1, code lost:
    
        r0.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r3, r4, java.lang.String.valueOf(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03d0, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0260, code lost:
    
        r0 = r5.v().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x026c, code lost:
    
        if (r0.hasNext() == false) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0278, code lost:
    
        if (((defpackage.ah6) r0.next()).t() != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x027a, code lost:
    
        r0 = r13.t;
        defpackage.ui6.m(r0);
        r0.w.c("Property filter with no ID. Audience definition ignored. appId, audienceId", defpackage.gf6.V(r30), java.lang.Integer.valueOf(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x028f, code lost:
    
        r0 = r5.y().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0297, code lost:
    
        r14 = r0.hasNext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x029b, code lost:
    
        r23 = r0;
        r0 = "filter_id";
        r24 = r1;
        r25 = r3;
        r3 = "app_id";
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x02ad, code lost:
    
        if (r14 == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x02af, code lost:
    
        r14 = (defpackage.ag6) r23.next();
        r8.T();
        r8.G();
        defpackage.o35.q(r30);
        defpackage.o35.t(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02c9, code lost:
    
        if (r14.v().isEmpty() == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x02fa, code lost:
    
        r26 = r5;
        r5 = r14.a();
        r27 = r6;
        r6 = new android.content.ContentValues();
        r6.put("app_id", r30);
        r6.put("audience_id", java.lang.Integer.valueOf(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0315, code lost:
    
        if (r14.t() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0317, code lost:
    
        r1 = java.lang.Integer.valueOf(r14.u());
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0321, code lost:
    
        r6.put("filter_id", r1);
        r6.put("event_name", r14.v());
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0331, code lost:
    
        if (r14.D() == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0333, code lost:
    
        r0 = java.lang.Boolean.valueOf(r14.E());
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x033d, code lost:
    
        r6.put("session_scoped", r0);
        r6.put("data", r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x034f, code lost:
    
        if (r8.K0().insertWithOnConflict("event_filters", null, r6, 5) != (-1)) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0351, code lost:
    
        r0 = r13.t;
        defpackage.ui6.m(r0);
        r0.t.b(defpackage.gf6.V(r30), "Failed to insert event filter (got -1). appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0364, code lost:
    
        r0 = r23;
        r1 = r24;
        r3 = r25;
        r5 = r26;
        r6 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0362, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0370, code lost:
    
        r1 = r13.t;
        defpackage.ui6.m(r1);
        r1.t.c("Error storing event filter. appId", defpackage.gf6.V(r30), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x045e, code lost:
    
        r8.T();
        r8.G();
        defpackage.o35.q(r30);
        r0 = r8.K0();
        r0.delete("property_filters", "app_id=? and audience_id=?", new java.lang.String[]{r30, java.lang.String.valueOf(r7)});
        r0.delete("event_filters", "app_id=? and audience_id=?", new java.lang.String[]{r30, java.lang.String.valueOf(r7)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0481, code lost:
    
        r1 = r24;
        r3 = r25;
        r0 = r27;
     */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05e7 A[Catch: SQLiteException -> 0x05f8, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x05f8, blocks: (B:174:0x05d0, B:176:0x05e7), top: B:173:0x05d0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e0(java.lang.String r30, byte[] r31, java.lang.String r32, java.lang.String r33) {
        /*
            Method dump skipped, instructions count: 1571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki6.e0(java.lang.String, byte[], java.lang.String, java.lang.String):void");
    }

    public final boolean f0(String str, String str2) {
        Boolean bool;
        G();
        X(str);
        if ("1".equals(c(str, "measurement.upload.blacklist_internal")) && vy6.y0(str2)) {
            return true;
        }
        if ("1".equals(c(str, "measurement.upload.blacklist_public")) && vy6.W0(str2)) {
            return true;
        }
        Map map = (Map) this.t.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean g0(String str, String str2) {
        Boolean bool;
        G();
        X(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.u.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean h0(String str, z86 z86Var) {
        G();
        X(str);
        yi6 i0 = i0(str);
        if (i0 == null) {
            return false;
        }
        for (th6 th6Var : i0.t()) {
            if (z86Var == c0(th6Var.t())) {
                return th6Var.u() == 2;
            }
        }
        return false;
    }

    public final yi6 i0(String str) {
        G();
        X(str);
        oj6 d0 = d0(str);
        if (d0 == null || !d0.H()) {
            return null;
        }
        return d0.I();
    }
}
