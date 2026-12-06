package com.meta.foa.performancelogging.aibot.promptlogger;

import X.1Vl;
import X.AbstractC4520MSx;
import X.C5003MfC;
import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface FOAMessagingAiVoicePromptLogger extends FOAMessagingPerformanceLogger {
    public static final C5003MfC Companion = C5003MfC.A01;

    void annotateContextTokenList(1Vl r1);

    void annotateIsFirstUserPrompt();

    void annotateIsProactivePrompt(boolean z);

    void annotateLastContextToken(String str);

    void annotateLocalCallId(String str);

    void annotateTurnId(String str);

    boolean isFirstResponseReceived();

    void markerPointFirstResponseReceived();

    void markerPointVoiceSessionStatus(AbstractC4520MSx abstractC4520MSx);

    void onEndFlowSucceed(String str);

    void onStartFlow(Long l);
}
