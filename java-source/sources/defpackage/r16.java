package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class r16 extends dz5 implements u16 {
    public static u16 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return queryLocalInterface instanceof u16 ? (u16) queryLocalInterface : new o16(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService", (byte) 3);
    }

    @Override // defpackage.dz5
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        boolean z;
        boolean z2 = false;
        c26 c26Var = null;
        k26 k26Var = null;
        c26 c26Var2 = null;
        c26 c26Var3 = null;
        c26 c26Var4 = null;
        c26 c26Var5 = null;
        s26 s26Var = null;
        s26 s26Var2 = null;
        s26 s26Var3 = null;
        c26 c26Var6 = null;
        c26 c26Var7 = null;
        c26 c26Var8 = null;
        c26 c26Var9 = null;
        c26 c26Var10 = null;
        c26 c26Var11 = null;
        k36 k36Var = null;
        c26 c26Var12 = null;
        c26 c26Var13 = null;
        c26 c26Var14 = null;
        c26 c26Var15 = null;
        c26 c26Var16 = null;
        switch (i) {
            case 1:
                k32 K = jc3.K(parcel.readStrongBinder());
                n36 n36Var = (n36) gz5.a(parcel, n36.CREATOR);
                long readLong = parcel.readLong();
                gz5.d(parcel);
                initialize(K, n36Var, readLong);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Bundle bundle = (Bundle) gz5.a(parcel, Bundle.CREATOR);
                boolean z3 = parcel.readInt() != 0;
                boolean z4 = parcel.readInt() != 0;
                long readLong2 = parcel.readLong();
                gz5.d(parcel);
                logEvent(readString, readString2, bundle, z3, z4, readLong2);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                Bundle bundle2 = (Bundle) gz5.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var = queryLocalInterface instanceof c26 ? (c26) queryLocalInterface : new x16(readStrongBinder);
                }
                c26 c26Var17 = c26Var;
                long readLong3 = parcel.readLong();
                gz5.d(parcel);
                logEventAndBundle(readString3, readString4, bundle2, c26Var17, readLong3);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                k32 K2 = jc3.K(parcel.readStrongBinder());
                ClassLoader classLoader = gz5.a;
                boolean z5 = parcel.readInt() != 0;
                long readLong4 = parcel.readLong();
                gz5.d(parcel);
                setUserProperty(readString5, readString6, K2, z5, readLong4);
                break;
            case 5:
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                ClassLoader classLoader2 = gz5.a;
                boolean z6 = parcel.readInt() != 0;
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var16 = queryLocalInterface2 instanceof c26 ? (c26) queryLocalInterface2 : new x16(readStrongBinder2);
                }
                gz5.d(parcel);
                getUserProperties(readString7, readString8, z6, c26Var16);
                break;
            case 6:
                String readString9 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var15 = queryLocalInterface3 instanceof c26 ? (c26) queryLocalInterface3 : new x16(readStrongBinder3);
                }
                gz5.d(parcel);
                getMaxUserProperties(readString9, c26Var15);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                String readString10 = parcel.readString();
                long readLong5 = parcel.readLong();
                gz5.d(parcel);
                setUserId(readString10, readLong5);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                Bundle bundle3 = (Bundle) gz5.a(parcel, Bundle.CREATOR);
                long readLong6 = parcel.readLong();
                gz5.d(parcel);
                setConditionalUserProperty(bundle3, readLong6);
                break;
            case 9:
                String readString11 = parcel.readString();
                String readString12 = parcel.readString();
                Bundle bundle4 = (Bundle) gz5.a(parcel, Bundle.CREATOR);
                gz5.d(parcel);
                clearConditionalUserProperty(readString11, readString12, bundle4);
                break;
            case 10:
                String readString13 = parcel.readString();
                String readString14 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var14 = queryLocalInterface4 instanceof c26 ? (c26) queryLocalInterface4 : new x16(readStrongBinder4);
                }
                gz5.d(parcel);
                getConditionalUserProperties(readString13, readString14, c26Var14);
                break;
            case 11:
                ClassLoader classLoader3 = gz5.a;
                boolean z7 = parcel.readInt() != 0;
                long readLong7 = parcel.readLong();
                gz5.d(parcel);
                setMeasurementEnabled(z7, readLong7);
                break;
            case w17.c /* 12 */:
                long readLong8 = parcel.readLong();
                gz5.d(parcel);
                resetAnalyticsData(readLong8);
                break;
            case 13:
                long readLong9 = parcel.readLong();
                gz5.d(parcel);
                setMinimumSessionDuration(readLong9);
                break;
            case 14:
                long readLong10 = parcel.readLong();
                gz5.d(parcel);
                setSessionTimeoutDuration(readLong10);
                break;
            case ho4.e /* 15 */:
                k32 K3 = jc3.K(parcel.readStrongBinder());
                String readString15 = parcel.readString();
                String readString16 = parcel.readString();
                long readLong11 = parcel.readLong();
                gz5.d(parcel);
                setCurrentScreen(K3, readString15, readString16, readLong11);
                break;
            case 16:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var13 = queryLocalInterface5 instanceof c26 ? (c26) queryLocalInterface5 : new x16(readStrongBinder5);
                }
                gz5.d(parcel);
                getCurrentScreenName(c26Var13);
                break;
            case 17:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var12 = queryLocalInterface6 instanceof c26 ? (c26) queryLocalInterface6 : new x16(readStrongBinder6);
                }
                gz5.d(parcel);
                getCurrentScreenClass(c26Var12);
                break;
            case 18:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    k36Var = queryLocalInterface7 instanceof k36 ? (k36) queryLocalInterface7 : new v26(readStrongBinder7, "com.google.android.gms.measurement.api.internal.IStringProvider", (byte) 3);
                }
                gz5.d(parcel);
                setInstanceIdProvider(k36Var);
                break;
            case 19:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var11 = queryLocalInterface8 instanceof c26 ? (c26) queryLocalInterface8 : new x16(readStrongBinder8);
                }
                gz5.d(parcel);
                getCachedAppInstanceId(c26Var11);
                break;
            case 20:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var10 = queryLocalInterface9 instanceof c26 ? (c26) queryLocalInterface9 : new x16(readStrongBinder9);
                }
                gz5.d(parcel);
                getAppInstanceId(c26Var10);
                break;
            case 21:
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var9 = queryLocalInterface10 instanceof c26 ? (c26) queryLocalInterface10 : new x16(readStrongBinder10);
                }
                gz5.d(parcel);
                getGmpAppId(c26Var9);
                break;
            case 22:
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var8 = queryLocalInterface11 instanceof c26 ? (c26) queryLocalInterface11 : new x16(readStrongBinder11);
                }
                gz5.d(parcel);
                generateEventId(c26Var8);
                break;
            case 23:
                String readString17 = parcel.readString();
                long readLong12 = parcel.readLong();
                gz5.d(parcel);
                beginAdUnitExposure(readString17, readLong12);
                break;
            case 24:
                String readString18 = parcel.readString();
                long readLong13 = parcel.readLong();
                gz5.d(parcel);
                endAdUnitExposure(readString18, readLong13);
                break;
            case 25:
                k32 K4 = jc3.K(parcel.readStrongBinder());
                long readLong14 = parcel.readLong();
                gz5.d(parcel);
                onActivityStarted(K4, readLong14);
                break;
            case 26:
                k32 K5 = jc3.K(parcel.readStrongBinder());
                long readLong15 = parcel.readLong();
                gz5.d(parcel);
                onActivityStopped(K5, readLong15);
                break;
            case 27:
                k32 K6 = jc3.K(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) gz5.a(parcel, Bundle.CREATOR);
                long readLong16 = parcel.readLong();
                gz5.d(parcel);
                onActivityCreated(K6, bundle5, readLong16);
                break;
            case 28:
                k32 K7 = jc3.K(parcel.readStrongBinder());
                long readLong17 = parcel.readLong();
                gz5.d(parcel);
                onActivityDestroyed(K7, readLong17);
                break;
            case 29:
                k32 K8 = jc3.K(parcel.readStrongBinder());
                long readLong18 = parcel.readLong();
                gz5.d(parcel);
                onActivityPaused(K8, readLong18);
                break;
            case 30:
                k32 K9 = jc3.K(parcel.readStrongBinder());
                long readLong19 = parcel.readLong();
                gz5.d(parcel);
                onActivityResumed(K9, readLong19);
                break;
            case 31:
                k32 K10 = jc3.K(parcel.readStrongBinder());
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var7 = queryLocalInterface12 instanceof c26 ? (c26) queryLocalInterface12 : new x16(readStrongBinder12);
                }
                long readLong20 = parcel.readLong();
                gz5.d(parcel);
                onActivitySaveInstanceState(K10, c26Var7, readLong20);
                break;
            case 32:
                Bundle bundle6 = (Bundle) gz5.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface13 = readStrongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var6 = queryLocalInterface13 instanceof c26 ? (c26) queryLocalInterface13 : new x16(readStrongBinder13);
                }
                long readLong21 = parcel.readLong();
                gz5.d(parcel);
                performAction(bundle6, c26Var6, readLong21);
                break;
            case 33:
                int readInt = parcel.readInt();
                String readString19 = parcel.readString();
                k32 K11 = jc3.K(parcel.readStrongBinder());
                k32 K12 = jc3.K(parcel.readStrongBinder());
                k32 K13 = jc3.K(parcel.readStrongBinder());
                gz5.d(parcel);
                logHealthData(readInt, readString19, K11, K12, K13);
                break;
            case 34:
                IBinder readStrongBinder14 = parcel.readStrongBinder();
                if (readStrongBinder14 != null) {
                    IInterface queryLocalInterface14 = readStrongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    s26Var3 = queryLocalInterface14 instanceof s26 ? (s26) queryLocalInterface14 : new n26(readStrongBinder14);
                }
                gz5.d(parcel);
                setEventInterceptor(s26Var3);
                break;
            case 35:
                IBinder readStrongBinder15 = parcel.readStrongBinder();
                if (readStrongBinder15 != null) {
                    IInterface queryLocalInterface15 = readStrongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    s26Var2 = queryLocalInterface15 instanceof s26 ? (s26) queryLocalInterface15 : new n26(readStrongBinder15);
                }
                gz5.d(parcel);
                registerOnMeasurementEventListener(s26Var2);
                break;
            case 36:
                IBinder readStrongBinder16 = parcel.readStrongBinder();
                if (readStrongBinder16 != null) {
                    IInterface queryLocalInterface16 = readStrongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    s26Var = queryLocalInterface16 instanceof s26 ? (s26) queryLocalInterface16 : new n26(readStrongBinder16);
                }
                gz5.d(parcel);
                unregisterOnMeasurementEventListener(s26Var);
                break;
            case 37:
                HashMap readHashMap = parcel.readHashMap(gz5.a);
                gz5.d(parcel);
                initForTests(readHashMap);
                break;
            case 38:
                IBinder readStrongBinder17 = parcel.readStrongBinder();
                if (readStrongBinder17 != null) {
                    IInterface queryLocalInterface17 = readStrongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var5 = queryLocalInterface17 instanceof c26 ? (c26) queryLocalInterface17 : new x16(readStrongBinder17);
                }
                int readInt2 = parcel.readInt();
                gz5.d(parcel);
                getTestFlag(c26Var5, readInt2);
                break;
            case 39:
                ClassLoader classLoader4 = gz5.a;
                boolean z8 = parcel.readInt() != 0;
                gz5.d(parcel);
                setDataCollectionEnabled(z8);
                break;
            case 40:
                IBinder readStrongBinder18 = parcel.readStrongBinder();
                if (readStrongBinder18 != null) {
                    IInterface queryLocalInterface18 = readStrongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var4 = queryLocalInterface18 instanceof c26 ? (c26) queryLocalInterface18 : new x16(readStrongBinder18);
                }
                gz5.d(parcel);
                isDataCollectionEnabled(c26Var4);
                break;
            case 41:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) gz5.a(parcel, Bundle.CREATOR);
                gz5.d(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long readLong22 = parcel.readLong();
                gz5.d(parcel);
                clearMeasurementEnabled(readLong22);
                break;
            case 44:
                Bundle bundle8 = (Bundle) gz5.a(parcel, Bundle.CREATOR);
                long readLong23 = parcel.readLong();
                gz5.d(parcel);
                setConsent(bundle8, readLong23);
                break;
            case 45:
                Bundle bundle9 = (Bundle) gz5.a(parcel, Bundle.CREATOR);
                long readLong24 = parcel.readLong();
                gz5.d(parcel);
                setConsentThirdParty(bundle9, readLong24);
                break;
            case 46:
                IBinder readStrongBinder19 = parcel.readStrongBinder();
                if (readStrongBinder19 != null) {
                    IInterface queryLocalInterface19 = readStrongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var3 = queryLocalInterface19 instanceof c26 ? (c26) queryLocalInterface19 : new x16(readStrongBinder19);
                }
                gz5.d(parcel);
                getSessionId(c26Var3);
                break;
            case 48:
                Intent intent = (Intent) gz5.a(parcel, Intent.CREATOR);
                gz5.d(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                s36 s36Var = (s36) gz5.a(parcel, s36.CREATOR);
                String readString20 = parcel.readString();
                String readString21 = parcel.readString();
                long readLong25 = parcel.readLong();
                gz5.d(parcel);
                setCurrentScreenByScionActivityInfo(s36Var, readString20, readString21, readLong25);
                break;
            case 51:
                s36 s36Var2 = (s36) gz5.a(parcel, s36.CREATOR);
                long readLong26 = parcel.readLong();
                gz5.d(parcel);
                onActivityStartedByScionActivityInfo(s36Var2, readLong26);
                break;
            case 52:
                s36 s36Var3 = (s36) gz5.a(parcel, s36.CREATOR);
                long readLong27 = parcel.readLong();
                gz5.d(parcel);
                onActivityStoppedByScionActivityInfo(s36Var3, readLong27);
                break;
            case 53:
                s36 s36Var4 = (s36) gz5.a(parcel, s36.CREATOR);
                Bundle bundle10 = (Bundle) gz5.a(parcel, Bundle.CREATOR);
                long readLong28 = parcel.readLong();
                gz5.d(parcel);
                onActivityCreatedByScionActivityInfo(s36Var4, bundle10, readLong28);
                break;
            case 54:
                s36 s36Var5 = (s36) gz5.a(parcel, s36.CREATOR);
                long readLong29 = parcel.readLong();
                gz5.d(parcel);
                onActivityDestroyedByScionActivityInfo(s36Var5, readLong29);
                break;
            case 55:
                s36 s36Var6 = (s36) gz5.a(parcel, s36.CREATOR);
                long readLong30 = parcel.readLong();
                gz5.d(parcel);
                onActivityPausedByScionActivityInfo(s36Var6, readLong30);
                break;
            case 56:
                s36 s36Var7 = (s36) gz5.a(parcel, s36.CREATOR);
                long readLong31 = parcel.readLong();
                gz5.d(parcel);
                onActivityResumedByScionActivityInfo(s36Var7, readLong31);
                break;
            case 57:
                s36 s36Var8 = (s36) gz5.a(parcel, s36.CREATOR);
                IBinder readStrongBinder20 = parcel.readStrongBinder();
                if (readStrongBinder20 != null) {
                    IInterface queryLocalInterface20 = readStrongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c26Var2 = queryLocalInterface20 instanceof c26 ? (c26) queryLocalInterface20 : new x16(readStrongBinder20);
                }
                long readLong32 = parcel.readLong();
                gz5.d(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(s36Var8, c26Var2, readLong32);
                break;
            case 58:
                IBinder readStrongBinder21 = parcel.readStrongBinder();
                if (readStrongBinder21 != null) {
                    IInterface queryLocalInterface21 = readStrongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    k26Var = queryLocalInterface21 instanceof k26 ? (k26) queryLocalInterface21 : new f26(readStrongBinder21, "com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback", (byte) 3);
                }
                gz5.d(parcel);
                retrieveAndUploadBatches(k26Var);
                break;
            case 59:
                String readString22 = parcel.readString();
                String readString23 = parcel.readString();
                Bundle bundle11 = (Bundle) gz5.a(parcel, Bundle.CREATOR);
                if (parcel.readInt() != 0) {
                    z = false;
                    z2 = true;
                } else {
                    z = false;
                }
                boolean z9 = parcel.readInt() != 0 ? true : z;
                long readLong33 = parcel.readLong();
                long readLong34 = parcel.readLong();
                gz5.d(parcel);
                logEventWithElapsedTime(readString22, readString23, bundle11, z2, z9, readLong33, readLong34);
                break;
            case 60:
                k32 K14 = jc3.K(parcel.readStrongBinder());
                n36 n36Var2 = (n36) gz5.a(parcel, n36.CREATOR);
                long readLong35 = parcel.readLong();
                long readLong36 = parcel.readLong();
                gz5.d(parcel);
                initializeWithElapsedTime(K14, n36Var2, readLong35, readLong36);
                break;
            case 61:
                long readLong37 = parcel.readLong();
                long readLong38 = parcel.readLong();
                gz5.d(parcel);
                resetAnalyticsDataWithElapsedTime(readLong37, readLong38);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
