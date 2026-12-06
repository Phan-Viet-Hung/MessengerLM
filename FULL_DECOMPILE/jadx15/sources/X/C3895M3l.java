package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiBotContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImpl;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceAnnotationConstants;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: X.M3l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3895M3l extends FOAMessagingPerformanceLoggerImpl implements FOAMessagingAiVoiceLogger {
    public 4rw A00;
    public 1YQ A01;
    public InterfaceC6707NSb A02;
    public Integer A03;
    public Integer A04;
    public Object A05;
    public String A06;
    public AtomicBoolean A07;
    public AtomicBoolean A08;
    public AtomicBoolean A09;
    public C4756Mb8 A0A;

    public static void A00(FOAMessagingPerformanceLoggerImpl fOAMessagingPerformanceLoggerImpl, 1YQ r2, FOAMessagingAiVoiceAnnotationConstants fOAMessagingAiVoiceAnnotationConstants, boolean z) {
        fOAMessagingPerformanceLoggerImpl.markerAnnotate(r2, fOAMessagingAiVoiceAnnotationConstants.getAnnotation(), z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateAppSessionId(String str) {
        csz.A0n(str);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.APP_SESSION_ID.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateAutoConnectUserEngaged(boolean z) {
        A00(this, this.A01, FOAMessagingAiVoiceAnnotationConstants.AUTO_CONNECT_USER_ENGAGED, z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateConnectionEndReason(String str) {
        csz.A0n(str);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.CONNECTION_STATE_END_REASON.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateConnectionEndSubreason(String str) {
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.CONNECTION_STATE_END_SUBREASON.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateEndCallFromBanner() {
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.END_CALL_FROM_BANNER.getAnnotation(), true);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateEntryPoint(String str) {
        csz.A0n(str);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.ENTRY_POINT.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateFabAppSessionId(String str) {
        csz.A0n(str);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.FAB_APP_SESSION_ID.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateHasMicPermissionFlowTriggered(boolean z) {
        A00(this, this.A01, FOAMessagingAiVoiceAnnotationConstants.HAS_MIC_PERMISSION_FLOW_TRIGGERED, z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateHasPrefetchedSessionConfig(boolean z) {
        A00(this, this.A01, FOAMessagingAiVoiceAnnotationConstants.HAS_PREFETCHED_SESSION_CONFIG, z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateIsAutoConnect(boolean z) {
        A00(this, this.A01, FOAMessagingAiVoiceAnnotationConstants.IS_AUTO_CONNECT, z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateIsConnectionDropped(boolean z) {
        A00(this, this.A01, FOAMessagingAiVoiceAnnotationConstants.IS_CONNECTION_DROPPED, z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateIsConsentFlow(boolean z) {
        A00(this, this.A01, FOAMessagingAiVoiceAnnotationConstants.IS_CONSENT_FLOW, z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateIsInternalDebugActive(boolean z) {
        A00(this, this.A01, FOAMessagingAiVoiceAnnotationConstants.IS_INTERNAL_DEBUG_ACTIVE, z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateIsMicPermissionGranted(boolean z) {
        A00(this, this.A01, FOAMessagingAiVoiceAnnotationConstants.IS_MIC_PERMISSION_GRANTED, z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateLocalCallId(String str) {
        csz.A0n(str);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.LOCAL_CALL_ID.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateSharedCallId(String str) {
        csz.A0n(str);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.SHARED_CALL_ID.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void annotateStartSessionResult(String str) {
        csz.A0n(str);
        markerAnnotate(this.A01, FOAMessagingAiVoiceAnnotationConstants.START_SESSION_RESULT.getAnnotation(), str);
    }

    public Integer getInstanceKey() {
        return Integer.valueOf(this.A01.A00);
    }

    public 1YN getMarkerStatus() {
        return getMarkerStatus(this.A01);
    }

    public Long getStartTimestamp() {
        return this.A01.A09;
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public boolean isFirstUserPrompt() {
        return this.A08.get();
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public boolean isInitialConnectionConnected() {
        return this.A09.get();
    }

    public boolean isMarkerOn() {
        return isMarkerOn(this.A01);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void isPermissionGranted(boolean z) {
        A00(this, this.A01, FOAMessagingAiVoiceAnnotationConstants.IS_PERMISSION_GRANTED, z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPoint(String str) {
        csz.A0n(str);
        AbstractC1604L6x.A0x(this.A01, str, this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointAutoConnectAwaitingPillEngaged() {
        AbstractC1604L6x.A0x(this.A01, "auto_connect_awaiting_pill_engaged", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointAutoConnectAwaitingPillShown() {
        AbstractC1604L6x.A0x(this.A01, "auto_connect_awaiting_pill_shown", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointAutoConnectUserEngaged() {
        AbstractC1604L6x.A0x(this.A01, "auto_connect_user_engaged", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointClickBannerEndCall() {
        AbstractC1604L6x.A0x(this.A01, "click_banner_end_call", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointClickMiniModeEndCall() {
        AbstractC1604L6x.A0x(this.A01, "click_mini_mode_end_call", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointConsentFlowCancel() {
        AbstractC1604L6x.A0x(this.A01, "consent_flow_cancel", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointConsentFlowStart() {
        markerPointStart(this.A01, "consent_flow", (String) null, ((FOAMessagingPerformanceLoggerImpl) this).timingContext.A00());
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointConsentFlowSuccess() {
        markerPointEnd(this.A01, "consent_flow", (String) null, ((FOAMessagingPerformanceLoggerImpl) this).timingContext.A00());
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointEndObservingSession() {
        AbstractC1604L6x.A0x(this.A01, "end_observing_session", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointFirstCaptionFrameReceived() {
        AbstractC1604L6x.A0x(this.A01, "first_caption_frame_received", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointFirstVideoFrameReceived() {
        AbstractC1604L6x.A0x(this.A01, "first_video_frame_received", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointFirstVideoFrameRendered() {
        AbstractC1604L6x.A0x(this.A01, "first_video_frame_rendered", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointInitialConnectionStart() {
        markerPointStart(this.A01, "voice_session_connection", (String) null, ((FOAMessagingPerformanceLoggerImpl) this).timingContext.A00());
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointInitialConnectionSuccess() {
        markerPointEnd(this.A01, "voice_session_connection", (String) null, ((FOAMessagingPerformanceLoggerImpl) this).timingContext.A00());
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointMicAccepted() {
        AbstractC1604L6x.A0x(this.A01, "mic_permission_accepted", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointMicDenied() {
        AbstractC1604L6x.A0x(this.A01, "mic_permission_denied", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointMicPermissionFlowStart() {
        AbstractC1604L6x.A0x(this.A01, "mic_permission_flow_start", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointMiniModeDidAppear() {
        AbstractC1604L6x.A0x(this.A01, "minimode_did_appear", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointMiniModeDidDisappear() {
        AbstractC1604L6x.A0x(this.A01, "minimode_did_disappear", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointNewVoiceNuxVoiceSelector() {
        AbstractC1604L6x.A0x(this.A01, "new_voice_nux_voice_selector_shown", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointObserverInitialConnectionConnected() {
        AbstractC1604L6x.A0x(this.A01, "observer_initial_connection_connected", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointShowNewVoiceNux() {
        AbstractC1604L6x.A0x(this.A01, "show_new_voice_nux", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointShowVoiceNux() {
        AbstractC1604L6x.A0x(this.A01, "show_voice_nux", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointStartConnectFunnel() {
        AbstractC1604L6x.A0x(this.A01, "start_connect_funnel", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointStartObservingSession() {
        AbstractC1604L6x.A0x(this.A01, "start_observing_session", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointStartSessionWithRsysSdk() {
        AbstractC1604L6x.A0x(this.A01, "start_session_with_rsys_sdk", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointUserPerceivedConnectionConnected() {
        AbstractC1604L6x.A0x(this.A01, "user_perceived_connection_connected", this);
        this.A09.set(true);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointUserScrollOnScreenToHideMiniMode() {
        AbstractC1604L6x.A0x(this.A01, "user_scroll_on_screen_to_hide_minimode", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointVoiceBannerClicked() {
        AbstractC1604L6x.A0x(this.A01, "voice_banner_clicked", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointVoiceBannerDidAppear() {
        AbstractC1604L6x.A0x(this.A01, "banner_did_appear", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointVoiceBannerDidDisappear() {
        AbstractC1604L6x.A0x(this.A01, "banner_did_disappear", this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointVoiceSessionStatus(C4418MOt c4418MOt) throws 0Up {
        Integer num;
        1YQ r1;
        Integer num2;
        MetaAiBotContent metaAiBotContent;
        1YQ r2;
        Integer num3;
        String str;
        String str2;
        1YQ r6;
        String str3;
        csz.A0q(c4418MOt, 0);
        5Ch r0 = c4418MOt.A00;
        MetaAiVoiceState metaAiVoiceState = c4418MOt.A01;
        AbstractC4520MSx abstractC4520MSxA00 = AbstractC4947MeH.A00(r0, metaAiVoiceState);
        int iIntValue = this.A04.intValue();
        if (iIntValue == 0) {
            if (AbstractC4520MSx.A00(abstractC4520MSxA00)) {
                markerPointStart(this.A01, "initial_user_prompt", (String) null, ((FOAMessagingPerformanceLoggerImpl) this).timingContext.A00());
                num = 0Rv.A0C;
            } else if (abstractC4520MSxA00.equals(C3912M4c.A00)) {
                markerPointStart(this.A01, "initial_bot_proactive_prompt", (String) null, ((FOAMessagingPerformanceLoggerImpl) this).timingContext.A00());
                num = 0Rv.A01;
            } else if (!abstractC4520MSxA00.equals(M4Z.A00) && !abstractC4520MSxA00.equals(C3913M4d.A00) && !abstractC4520MSxA00.equals(C3910M4a.A00) && !(abstractC4520MSxA00 instanceof C3914M4e) && !(abstractC4520MSxA00 instanceof M4Y)) {
                throw 18k.A1A();
            }
            this.A04 = num;
        } else if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    throw 18k.A1A();
                }
            } else if (abstractC4520MSxA00.equals(M4Z.A00) || abstractC4520MSxA00.equals(C3912M4c.A00) || abstractC4520MSxA00.equals(C3913M4d.A00)) {
                r6 = this.A01;
                str3 = "initial_user_prompt";
                markerPointEnd(r6, str3, (String) null, ((FOAMessagingPerformanceLoggerImpl) this).timingContext.A00());
                num = 0Rv.A0N;
                this.A04 = num;
            } else if (!AbstractC4520MSx.A00(abstractC4520MSxA00) && !abstractC4520MSxA00.equals(C3910M4a.A00) && !(abstractC4520MSxA00 instanceof C3914M4e) && !(abstractC4520MSxA00 instanceof M4Y)) {
                throw 18k.A1A();
            }
        } else if (abstractC4520MSxA00.equals(M4Z.A00) || AbstractC4520MSx.A00(abstractC4520MSxA00)) {
            r6 = this.A01;
            str3 = "initial_bot_proactive_prompt";
            markerPointEnd(r6, str3, (String) null, ((FOAMessagingPerformanceLoggerImpl) this).timingContext.A00());
            num = 0Rv.A0N;
            this.A04 = num;
        } else if (!abstractC4520MSxA00.equals(C3912M4c.A00) && !abstractC4520MSxA00.equals(C3913M4d.A00) && !abstractC4520MSxA00.equals(C3910M4a.A00) && !(abstractC4520MSxA00 instanceof C3914M4e) && !(abstractC4520MSxA00 instanceof M4Y)) {
            throw 18k.A1A();
        }
        if (!abstractC4520MSxA00.equals(M4Z.A00)) {
            if (abstractC4520MSxA00.equals(C3910M4a.A00)) {
                r2 = this.A01;
                num3 = 0Rv.A00;
            } else if (abstractC4520MSxA00 instanceof C3914M4e) {
                r2 = this.A01;
                num3 = 0Rv.A0j;
            } else if (abstractC4520MSxA00 instanceof M4Y) {
                r2 = this.A01;
                num3 = 0Rv.A0u;
            } else if (AbstractC4520MSx.A00(abstractC4520MSxA00)) {
                r1 = this.A01;
                num2 = 0Rv.A0C;
            } else {
                if (abstractC4520MSxA00.equals(C3912M4c.A00)) {
                    1YQ r3 = this.A01;
                    AbstractC1604L6x.A0x(r3, "initial_voice_state_responding", this);
                    if (!this.A07.get()) {
                        markerPointUserPerceivedConnectionConnected();
                    }
                    if (metaAiVoiceState == null || (metaAiBotContent = metaAiVoiceState.botContent) == null || !18m.A1V(metaAiBotContent.isProactive, true)) {
                        return;
                    }
                    A00(this, r3, FOAMessagingAiVoiceAnnotationConstants.IS_PROACTIVE_PROMPT, true);
                    return;
                }
                if (!abstractC4520MSxA00.equals(C3913M4d.A00)) {
                    throw 18k.A1A();
                }
                r1 = this.A01;
                num2 = 0Rv.A0N;
            }
            switch (num3.intValue()) {
                case 0:
                    str = "initial_voice_state_connecting";
                    break;
                case 5:
                    str = "ended";
                    break;
                default:
                    str = "failure";
                    break;
            }
            AbstractC1604L6x.A0x(r2, str, this);
            return;
        }
        r1 = this.A01;
        num2 = 0Rv.A01;
        switch (num2.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                str2 = "initial_voice_state_ambient";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str2 = "initial_voice_state_listening";
                break;
            default:
                str2 = "initial_voice_state_thinking";
                break;
        }
        AbstractC1604L6x.A0x(r1, str2, this);
        if (this.A07.get()) {
            return;
        }
        markerPointUserPerceivedConnectionConnected();
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointVoiceSheetDidAppear() {
        AbstractC1604L6x.A0x(this.A01, "voice_sheet_did_appear", this);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void markerPointVoiceSheetDidDisappear() {
        AbstractC1604L6x.A0x(this.A01, "voice_sheet_did_disappear", this);
    }

    public void onAppBackgrounded(long j) {
        1YQ r3 = this.A01;
        if (r3.A04 != 0Rv.A01) {
            AbstractC1604L6x.A0x(r3, 000.A00(249), this);
            return;
        }
        cancelBackgroundForUserFlow(r3, j, (String) null);
        4rw r1 = this.A00;
        if (r1 != null) {
            r1.onLoggerEnded(this, this.A02);
        }
        this.A00 = null;
    }

    public void onEndFlowCancel(String str) {
        cancelForUserFlow(this.A01, str);
        4rw r1 = this.A00;
        if (r1 != null) {
            r1.onLoggerEnded(this, this.A02);
        }
        this.A00 = null;
    }

    public void onEndFlowFail(String str) {
        csz.A0n(str);
        failForUserFlow(this.A01, str);
        4rw r1 = this.A00;
        if (r1 != null) {
            r1.onLoggerEnded(this, this.A02);
        }
        this.A00 = null;
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void onEndFlowSucceed() {
        succeedForUserFlow(this.A01, (Long) null);
        4rw r1 = this.A00;
        if (r1 != null) {
            r1.onLoggerEnded(this, this.A02);
        }
        this.A00 = null;
    }

    public void onEndFlowTimeout(String str) {
        csz.A0n(str);
        timeoutForUserFlow(this.A01, str);
        4rw r1 = this.A00;
        if (r1 != null) {
            r1.onLoggerEnded(this, this.A02);
        }
        this.A00 = null;
    }

    public void onLogClickEnd() {
        logClickEnd(this.A01);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void onStartFlow(Long l) {
        4rw r1 = this.A00;
        if (r1 == null || !r1.onLoggerStarted(this, this.A02)) {
            return;
        }
        startForUserFlow(this.A01, l != null ? l.longValue() : AwakeTimeSinceBootClock.INSTANCE.now(), -1L, (String) null);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void setDeferUserPerceivedConnectionConnected(boolean z) {
        this.A07.set(z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void setIsFirstUserPrompt(boolean z) {
        this.A08.set(z);
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void trackVoiceResponse(AbstractC4520MSx abstractC4520MSx, String str) {
        csz.A0n(abstractC4520MSx);
        synchronized (this.A05) {
            if (!csz.areEqual(this.A06, str)) {
                this.A06 = null;
                this.A03 = 0Rv.A00;
            }
            C4756Mb8 c4756Mb8 = this.A0A;
            if (c4756Mb8 != null) {
                if (abstractC4520MSx.equals(C3912M4c.A00)) {
                    if (this.A03 == 0Rv.A00) {
                        c4756Mb8.A01(str);
                        this.A06 = str;
                        this.A03 = 0Rv.A01;
                    }
                } else if (abstractC4520MSx.equals(M4Z.A00)) {
                    if (this.A03 == 0Rv.A01) {
                        c4756Mb8.A02(this.A06);
                        this.A06 = null;
                        this.A03 = 0Rv.A00;
                    }
                } else if ((abstractC4520MSx instanceof C3914M4e) || (abstractC4520MSx instanceof M4Y)) {
                    this.A06 = null;
                    this.A03 = 0Rv.A00;
                } else if (!AbstractC4520MSx.A00(abstractC4520MSx) && !abstractC4520MSx.equals(C3913M4d.A00) && !abstractC4520MSx.equals(C3910M4a.A00)) {
                    throw 18k.A1A();
                }
            }
        }
    }

    @Override // com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger
    public void updateLoggingParams(MetaAILoggingParams metaAILoggingParams) {
        csz.A0n(metaAILoggingParams);
        this.A0A = AbstractC4530MTh.A00(this.A02, metaAILoggingParams);
    }
}
