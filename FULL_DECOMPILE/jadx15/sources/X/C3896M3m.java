package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.meta.foa.performancelogging.FOAMessagingPerformanceLoggerImpl;
import com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptAnnotationConstants;
import com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: X.M3m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3896M3m extends FOAMessagingPerformanceLoggerImpl implements FOAMessagingAiVoicePromptLogger {
    public 4rw A00;
    public 1YQ A01;
    public InterfaceC6707NSb A02;
    public AtomicBoolean A03;

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void annotateContextTokenList(1Vl r5) {
        ArrayList arrayListA0m = Dhh.A0m(r5, 0);
        Iterator it = r5.iterator();
        while (it.hasNext()) {
            Object obj = 18k.A1B(it).first;
            if (obj != null) {
                arrayListA0m.add(obj);
            }
        }
        markerAnnotate(this.A01, FOAMessagingAiVoicePromptAnnotationConstants.CONTEXT_TOKEN_LIST.getAnnotation(), 001.A1b(arrayListA0m, 0));
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void annotateIsFirstUserPrompt() {
        markerAnnotate(this.A01, FOAMessagingAiVoicePromptAnnotationConstants.IS_FIRST_USER_PROMPT.getAnnotation(), true);
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void annotateIsProactivePrompt(boolean z) {
        markerAnnotate(this.A01, FOAMessagingAiVoicePromptAnnotationConstants.IS_PROACTIVE_PROMPT.getAnnotation(), z);
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void annotateLastContextToken(String str) {
        csz.A0n(str);
        markerAnnotate(this.A01, FOAMessagingAiVoicePromptAnnotationConstants.LAST_CONTEXT_TOKEN.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void annotateLocalCallId(String str) {
        csz.A0n(str);
        markerAnnotate(this.A01, FOAMessagingAiVoicePromptAnnotationConstants.LOCAL_CALL_ID.getAnnotation(), str);
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void annotateTurnId(String str) {
        markerAnnotate(this.A01, FOAMessagingAiVoicePromptAnnotationConstants.TURN_ID.getAnnotation(), str);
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

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public boolean isFirstResponseReceived() {
        return this.A03.get();
    }

    public boolean isMarkerOn() {
        return isMarkerOn(this.A01);
    }

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void markerPointFirstResponseReceived() {
        if (isFirstResponseReceived()) {
            return;
        }
        AbstractC1604L6x.A0x(this.A01, "is_first_response_received", this);
        this.A03.set(true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void markerPointVoiceSessionStatus(AbstractC4520MSx abstractC4520MSx) throws 0Up {
        1YQ r1;
        Integer num;
        String str;
        csz.A0n(abstractC4520MSx);
        if (abstractC4520MSx.equals(M4Z.A00)) {
            r1 = this.A01;
            num = 0Rv.A01;
        } else if (abstractC4520MSx.equals(C3910M4a.A00)) {
            r1 = this.A01;
            num = 0Rv.A00;
        } else if (abstractC4520MSx instanceof C3914M4e) {
            r1 = this.A01;
            num = 0Rv.A0j;
        } else if (abstractC4520MSx instanceof M4Y) {
            r1 = this.A01;
            num = 0Rv.A0u;
        } else if (AbstractC4520MSx.A00(abstractC4520MSx)) {
            r1 = this.A01;
            num = 0Rv.A0C;
        } else if (abstractC4520MSx.equals(C3912M4c.A00)) {
            r1 = this.A01;
            num = 0Rv.A0Y;
        } else {
            if (!abstractC4520MSx.equals(C3913M4d.A00)) {
                throw 18k.A1A();
            }
            r1 = this.A01;
            num = 0Rv.A0N;
        }
        switch (num.intValue()) {
            case 0:
                str = "voice_session_status_connecting";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str = "voice_session_status_ambient";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "voice_session_status_listening";
                break;
            case 3:
                str = "voice_session_status_thinking";
                break;
            case 4:
                str = "voice_session_status_responding";
                break;
            case 5:
                str = "ended";
                break;
            default:
                str = "failure";
                break;
        }
        AbstractC1604L6x.A0x(r1, str, this);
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

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void onEndFlowSucceed(String str) {
        1YQ r1 = this.A01;
        markerAnnotate(r1, FOAMessagingAiVoicePromptAnnotationConstants.END_REASON.getAnnotation(), str);
        succeedForUserFlow(r1, (Long) null);
        4rw r2 = this.A00;
        if (r2 != null) {
            r2.onLoggerEnded(this, this.A02);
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

    @Override // com.meta.foa.performancelogging.aibot.promptlogger.FOAMessagingAiVoicePromptLogger
    public void onStartFlow(Long l) {
        4rw r1 = this.A00;
        if (r1 == null || !r1.onLoggerStarted(this, this.A02)) {
            return;
        }
        startForUserFlow(this.A01, l != null ? l.longValue() : AwakeTimeSinceBootClock.INSTANCE.now(), -1L, (String) null);
    }
}
