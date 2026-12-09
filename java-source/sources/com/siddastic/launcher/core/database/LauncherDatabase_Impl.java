package com.siddastic.launcher.core.database;

import com.siddastic.launcher.core.database.LauncherDatabase_Impl;
import defpackage.be2;
import defpackage.ff2;
import defpackage.fz3;
import defpackage.g44;
import defpackage.gf2;
import defpackage.gr4;
import defpackage.if2;
import defpackage.k40;
import defpackage.ka2;
import defpackage.kn;
import defpackage.o60;
import defpackage.s31;
import defpackage.wy1;
import defpackage.zf1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class LauncherDatabase_Impl extends LauncherDatabase {
    public final gr4 k;
    public final gr4 l;
    public final gr4 m;
    public final gr4 n;

    public LauncherDatabase_Impl() {
        final byte b = 0;
        this.k = new gr4(new zf1(this) { // from class: hf2
            public final /* synthetic */ LauncherDatabase_Impl p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b2 = b;
                LauncherDatabase_Impl launcherDatabase_Impl = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        return new k40(launcherDatabase_Impl);
                    case 1:
                        return new wy1(launcherDatabase_Impl);
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        return new be2(launcherDatabase_Impl);
                    default:
                        return new kn(launcherDatabase_Impl);
                }
            }
        });
        final byte b2 = 1;
        this.l = new gr4(new zf1(this) { // from class: hf2
            public final /* synthetic */ LauncherDatabase_Impl p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b2;
                LauncherDatabase_Impl launcherDatabase_Impl = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        return new k40(launcherDatabase_Impl);
                    case 1:
                        return new wy1(launcherDatabase_Impl);
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        return new be2(launcherDatabase_Impl);
                    default:
                        return new kn(launcherDatabase_Impl);
                }
            }
        });
        final byte b3 = 2;
        this.m = new gr4(new zf1(this) { // from class: hf2
            public final /* synthetic */ LauncherDatabase_Impl p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b3;
                LauncherDatabase_Impl launcherDatabase_Impl = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        return new k40(launcherDatabase_Impl);
                    case 1:
                        return new wy1(launcherDatabase_Impl);
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        return new be2(launcherDatabase_Impl);
                    default:
                        return new kn(launcherDatabase_Impl);
                }
            }
        });
        final byte b4 = 3;
        this.n = new gr4(new zf1(this) { // from class: hf2
            public final /* synthetic */ LauncherDatabase_Impl p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b4;
                LauncherDatabase_Impl launcherDatabase_Impl = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        return new k40(launcherDatabase_Impl);
                    case 1:
                        return new wy1(launcherDatabase_Impl);
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        return new be2(launcherDatabase_Impl);
                    default:
                        return new kn(launcherDatabase_Impl);
                }
            }
        });
    }

    @Override // defpackage.c44
    public final List a(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        int i = 2;
        arrayList.add(new gf2(1, i, (byte) 0));
        int i2 = 3;
        arrayList.add(new gf2(i, i2, (byte) 1));
        int i3 = 4;
        arrayList.add(new gf2(i2, i3, (byte) 2));
        int i4 = 5;
        arrayList.add(new gf2(i3, i4, (byte) 3));
        int i5 = 6;
        arrayList.add(new gf2(i4, i5, (byte) 4));
        byte b = 7;
        arrayList.add(new gf2(i5, b, (byte) 5));
        int i6 = 8;
        arrayList.add(new gf2(b, i6, (byte) 6));
        arrayList.add(new gf2(i6, 9, b));
        arrayList.add(new ff2((byte) 1));
        arrayList.add(new ff2((byte) 0));
        return arrayList;
    }

    @Override // defpackage.c44
    public final ka2 b() {
        return new ka2(this, new LinkedHashMap(), new LinkedHashMap(), "apps", "profiles", "home_pages", "home_items", "launches", "app_overrides");
    }

    @Override // defpackage.c44
    public final g44 c() {
        return new if2(this);
    }

    @Override // defpackage.c44
    public final Set e() {
        return new LinkedHashSet();
    }

    @Override // defpackage.c44
    public final LinkedHashMap f() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        o60 a = fz3.a(k40.class);
        s31 s31Var = s31.o;
        linkedHashMap.put(a, s31Var);
        linkedHashMap.put(fz3.a(wy1.class), s31Var);
        linkedHashMap.put(fz3.a(be2.class), s31Var);
        linkedHashMap.put(fz3.a(kn.class), s31Var);
        return linkedHashMap;
    }

    @Override // com.siddastic.launcher.core.database.LauncherDatabase
    public final k40 k() {
        return (k40) this.k.getValue();
    }

    @Override // com.siddastic.launcher.core.database.LauncherDatabase
    public final wy1 l() {
        return (wy1) this.l.getValue();
    }

    @Override // com.siddastic.launcher.core.database.LauncherDatabase
    public final be2 m() {
        return (be2) this.m.getValue();
    }

    @Override // com.siddastic.launcher.core.database.LauncherDatabase
    public final kn n() {
        return (kn) this.n.getValue();
    }
}
