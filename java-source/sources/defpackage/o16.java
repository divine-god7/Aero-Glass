package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o16 extends yl5 implements u16 {
    @Override // defpackage.u16
    public final void beginAdUnitExposure(String str, long j) {
        Parcel I = I();
        I.writeString(str);
        I.writeLong(j);
        K(I, 23);
    }

    @Override // defpackage.u16
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel I = I();
        I.writeString(str);
        I.writeString(str2);
        gz5.b(I, bundle);
        K(I, 9);
    }

    @Override // defpackage.u16
    public final void endAdUnitExposure(String str, long j) {
        Parcel I = I();
        I.writeString(str);
        I.writeLong(j);
        K(I, 24);
    }

    @Override // defpackage.u16
    public final void generateEventId(c26 c26Var) {
        Parcel I = I();
        gz5.c(I, c26Var);
        K(I, 22);
    }

    @Override // defpackage.u16
    public final void getCachedAppInstanceId(c26 c26Var) {
        Parcel I = I();
        gz5.c(I, c26Var);
        K(I, 19);
    }

    @Override // defpackage.u16
    public final void getConditionalUserProperties(String str, String str2, c26 c26Var) {
        Parcel I = I();
        I.writeString(str);
        I.writeString(str2);
        gz5.c(I, c26Var);
        K(I, 10);
    }

    @Override // defpackage.u16
    public final void getCurrentScreenClass(c26 c26Var) {
        Parcel I = I();
        gz5.c(I, c26Var);
        K(I, 17);
    }

    @Override // defpackage.u16
    public final void getCurrentScreenName(c26 c26Var) {
        Parcel I = I();
        gz5.c(I, c26Var);
        K(I, 16);
    }

    @Override // defpackage.u16
    public final void getGmpAppId(c26 c26Var) {
        Parcel I = I();
        gz5.c(I, c26Var);
        K(I, 21);
    }

    @Override // defpackage.u16
    public final void getMaxUserProperties(String str, c26 c26Var) {
        Parcel I = I();
        I.writeString(str);
        gz5.c(I, c26Var);
        K(I, 6);
    }

    @Override // defpackage.u16
    public final void getUserProperties(String str, String str2, boolean z, c26 c26Var) {
        Parcel I = I();
        I.writeString(str);
        I.writeString(str2);
        ClassLoader classLoader = gz5.a;
        I.writeInt(z ? 1 : 0);
        gz5.c(I, c26Var);
        K(I, 5);
    }

    @Override // defpackage.u16
    public final void initialize(k32 k32Var, n36 n36Var, long j) {
        Parcel I = I();
        gz5.c(I, k32Var);
        gz5.b(I, n36Var);
        I.writeLong(j);
        K(I, 1);
    }

    @Override // defpackage.u16
    public final void initializeWithElapsedTime(k32 k32Var, n36 n36Var, long j, long j2) {
        Parcel I = I();
        gz5.c(I, k32Var);
        gz5.b(I, n36Var);
        I.writeLong(j);
        I.writeLong(j2);
        K(I, 60);
    }

    @Override // defpackage.u16
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel I = I();
        I.writeString(str);
        I.writeString(str2);
        gz5.b(I, bundle);
        I.writeInt(z ? 1 : 0);
        I.writeInt(1);
        I.writeLong(j);
        K(I, 2);
    }

    @Override // defpackage.u16
    public final void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z, boolean z2, long j, long j2) {
        Parcel I = I();
        I.writeString(str);
        I.writeString(str2);
        gz5.b(I, bundle);
        I.writeInt(z ? 1 : 0);
        I.writeInt(1);
        I.writeLong(j);
        I.writeLong(j2);
        K(I, 59);
    }

    @Override // defpackage.u16
    public final void logHealthData(int i, String str, k32 k32Var, k32 k32Var2, k32 k32Var3) {
        Parcel I = I();
        I.writeInt(5);
        I.writeString("Error with data collection. Data lost.");
        gz5.c(I, k32Var);
        gz5.c(I, k32Var2);
        gz5.c(I, k32Var3);
        K(I, 33);
    }

    @Override // defpackage.u16
    public final void onActivityCreatedByScionActivityInfo(s36 s36Var, Bundle bundle, long j) {
        Parcel I = I();
        gz5.b(I, s36Var);
        gz5.b(I, bundle);
        I.writeLong(j);
        K(I, 53);
    }

    @Override // defpackage.u16
    public final void onActivityDestroyedByScionActivityInfo(s36 s36Var, long j) {
        Parcel I = I();
        gz5.b(I, s36Var);
        I.writeLong(j);
        K(I, 54);
    }

    @Override // defpackage.u16
    public final void onActivityPausedByScionActivityInfo(s36 s36Var, long j) {
        Parcel I = I();
        gz5.b(I, s36Var);
        I.writeLong(j);
        K(I, 55);
    }

    @Override // defpackage.u16
    public final void onActivityResumedByScionActivityInfo(s36 s36Var, long j) {
        Parcel I = I();
        gz5.b(I, s36Var);
        I.writeLong(j);
        K(I, 56);
    }

    @Override // defpackage.u16
    public final void onActivitySaveInstanceStateByScionActivityInfo(s36 s36Var, c26 c26Var, long j) {
        Parcel I = I();
        gz5.b(I, s36Var);
        gz5.c(I, c26Var);
        I.writeLong(j);
        K(I, 57);
    }

    @Override // defpackage.u16
    public final void onActivityStartedByScionActivityInfo(s36 s36Var, long j) {
        Parcel I = I();
        gz5.b(I, s36Var);
        I.writeLong(j);
        K(I, 51);
    }

    @Override // defpackage.u16
    public final void onActivityStoppedByScionActivityInfo(s36 s36Var, long j) {
        Parcel I = I();
        gz5.b(I, s36Var);
        I.writeLong(j);
        K(I, 52);
    }

    @Override // defpackage.u16
    public final void registerOnMeasurementEventListener(s26 s26Var) {
        Parcel I = I();
        gz5.c(I, s26Var);
        K(I, 35);
    }

    @Override // defpackage.u16
    public final void retrieveAndUploadBatches(k26 k26Var) {
        Parcel I = I();
        gz5.c(I, k26Var);
        K(I, 58);
    }

    @Override // defpackage.u16
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel I = I();
        gz5.b(I, bundle);
        I.writeLong(j);
        K(I, 8);
    }

    @Override // defpackage.u16
    public final void setCurrentScreenByScionActivityInfo(s36 s36Var, String str, String str2, long j) {
        Parcel I = I();
        gz5.b(I, s36Var);
        I.writeString(str);
        I.writeString(str2);
        I.writeLong(j);
        K(I, 50);
    }

    @Override // defpackage.u16
    public final void setDataCollectionEnabled(boolean z) {
        throw null;
    }

    @Override // defpackage.u16
    public final void setMeasurementEnabled(boolean z, long j) {
        Parcel I = I();
        ClassLoader classLoader = gz5.a;
        I.writeInt(z ? 1 : 0);
        I.writeLong(j);
        K(I, 11);
    }

    @Override // defpackage.u16
    public final void setUserProperty(String str, String str2, k32 k32Var, boolean z, long j) {
        Parcel I = I();
        I.writeString(null);
        I.writeString(str2);
        gz5.c(I, k32Var);
        I.writeInt(0);
        I.writeLong(j);
        K(I, 4);
    }
}
