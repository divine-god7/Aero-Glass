package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public interface u16 extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(c26 c26Var);

    void getAppInstanceId(c26 c26Var);

    void getCachedAppInstanceId(c26 c26Var);

    void getConditionalUserProperties(String str, String str2, c26 c26Var);

    void getCurrentScreenClass(c26 c26Var);

    void getCurrentScreenName(c26 c26Var);

    void getGmpAppId(c26 c26Var);

    void getMaxUserProperties(String str, c26 c26Var);

    void getSessionId(c26 c26Var);

    void getTestFlag(c26 c26Var, int i);

    void getUserProperties(String str, String str2, boolean z, c26 c26Var);

    void initForTests(Map map);

    void initialize(k32 k32Var, n36 n36Var, long j);

    void initializeWithElapsedTime(k32 k32Var, n36 n36Var, long j, long j2);

    void isDataCollectionEnabled(c26 c26Var);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, c26 c26Var, long j);

    void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z, boolean z2, long j, long j2);

    void logHealthData(int i, String str, k32 k32Var, k32 k32Var2, k32 k32Var3);

    void onActivityCreated(k32 k32Var, Bundle bundle, long j);

    void onActivityCreatedByScionActivityInfo(s36 s36Var, Bundle bundle, long j);

    void onActivityDestroyed(k32 k32Var, long j);

    void onActivityDestroyedByScionActivityInfo(s36 s36Var, long j);

    void onActivityPaused(k32 k32Var, long j);

    void onActivityPausedByScionActivityInfo(s36 s36Var, long j);

    void onActivityResumed(k32 k32Var, long j);

    void onActivityResumedByScionActivityInfo(s36 s36Var, long j);

    void onActivitySaveInstanceState(k32 k32Var, c26 c26Var, long j);

    void onActivitySaveInstanceStateByScionActivityInfo(s36 s36Var, c26 c26Var, long j);

    void onActivityStarted(k32 k32Var, long j);

    void onActivityStartedByScionActivityInfo(s36 s36Var, long j);

    void onActivityStopped(k32 k32Var, long j);

    void onActivityStoppedByScionActivityInfo(s36 s36Var, long j);

    void performAction(Bundle bundle, c26 c26Var, long j);

    void registerOnMeasurementEventListener(s26 s26Var);

    void resetAnalyticsData(long j);

    void resetAnalyticsDataWithElapsedTime(long j, long j2);

    void retrieveAndUploadBatches(k26 k26Var);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(k32 k32Var, String str, String str2, long j);

    void setCurrentScreenByScionActivityInfo(s36 s36Var, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(s26 s26Var);

    void setInstanceIdProvider(k36 k36Var);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, k32 k32Var, boolean z, long j);

    void unregisterOnMeasurementEventListener(s26 s26Var);
}
