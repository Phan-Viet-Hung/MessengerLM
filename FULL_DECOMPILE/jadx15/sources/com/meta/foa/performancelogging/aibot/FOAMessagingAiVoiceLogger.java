package com.meta.foa.performancelogging.aibot;

import X.AbstractC4520MSx;
import X.C4418MOt;
import X.C5300Mlu;
import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;
import com.meta.metaai.shared.model.MetaAILoggingParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface FOAMessagingAiVoiceLogger extends FOAMessagingPerformanceLogger {
    public static final C5300Mlu Companion = C5300Mlu.A01;

    void annotateAppSessionId(String str);

    void annotateAutoConnectUserEngaged(boolean z);

    void annotateConnectionEndReason(String str);

    void annotateConnectionEndSubreason(String str);

    void annotateEndCallFromBanner();

    void annotateEntryPoint(String str);

    void annotateFabAppSessionId(String str);

    void annotateHasMicPermissionFlowTriggered(boolean z);

    void annotateHasPrefetchedSessionConfig(boolean z);

    void annotateIsAutoConnect(boolean z);

    void annotateIsConnectionDropped(boolean z);

    void annotateIsConsentFlow(boolean z);

    void annotateIsInternalDebugActive(boolean z);

    void annotateIsMicPermissionGranted(boolean z);

    void annotateLocalCallId(String str);

    void annotateSharedCallId(String str);

    void annotateStartSessionResult(String str);

    boolean isFirstUserPrompt();

    boolean isInitialConnectionConnected();

    void isPermissionGranted(boolean z);

    void markerPoint(String str);

    void markerPointAutoConnectAwaitingPillEngaged();

    void markerPointAutoConnectAwaitingPillShown();

    void markerPointAutoConnectUserEngaged();

    void markerPointClickBannerEndCall();

    void markerPointClickMiniModeEndCall();

    void markerPointConsentFlowCancel();

    void markerPointConsentFlowStart();

    void markerPointConsentFlowSuccess();

    void markerPointEndObservingSession();

    void markerPointFirstCaptionFrameReceived();

    void markerPointFirstVideoFrameReceived();

    void markerPointFirstVideoFrameRendered();

    void markerPointInitialConnectionStart();

    void markerPointInitialConnectionSuccess();

    void markerPointMicAccepted();

    void markerPointMicDenied();

    void markerPointMicPermissionFlowStart();

    void markerPointMiniModeDidAppear();

    void markerPointMiniModeDidDisappear();

    void markerPointNewVoiceNuxVoiceSelector();

    void markerPointObserverInitialConnectionConnected();

    void markerPointShowNewVoiceNux();

    void markerPointShowVoiceNux();

    void markerPointStartConnectFunnel();

    void markerPointStartObservingSession();

    void markerPointStartSessionWithRsysSdk();

    void markerPointUserPerceivedConnectionConnected();

    void markerPointUserScrollOnScreenToHideMiniMode();

    void markerPointVoiceBannerClicked();

    void markerPointVoiceBannerDidAppear();

    void markerPointVoiceBannerDidDisappear();

    void markerPointVoiceSessionStatus(C4418MOt c4418MOt);

    void markerPointVoiceSheetDidAppear();

    void markerPointVoiceSheetDidDisappear();

    void onEndFlowSucceed();

    void onStartFlow(Long l);

    void setDeferUserPerceivedConnectionConnected(boolean z);

    void setIsFirstUserPrompt(boolean z);

    void trackVoiceResponse(AbstractC4520MSx abstractC4520MSx, String str);

    void updateLoggingParams(MetaAILoggingParams metaAILoggingParams);
}
