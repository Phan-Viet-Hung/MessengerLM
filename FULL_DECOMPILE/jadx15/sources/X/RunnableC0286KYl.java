package X;

import androidx.lifecycle.LiveData;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aiinitiatedmessaging.businessassistant.data.ThreadSettingsBusinessAssistantProactiveMessagingData;

/* JADX INFO: renamed from: X.KYl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0286KYl implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSettingsBusinessAssistantProactiveMessagingData$onSubscribe$1";
    public final /* synthetic */ ThreadSettingsBusinessAssistantProactiveMessagingData A00;

    public RunnableC0286KYl(ThreadSettingsBusinessAssistantProactiveMessagingData threadSettingsBusinessAssistantProactiveMessagingData) {
        this.A00 = threadSettingsBusinessAssistantProactiveMessagingData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadSettingsBusinessAssistantProactiveMessagingData threadSettingsBusinessAssistantProactiveMessagingData = this.A00;
        if (threadSettingsBusinessAssistantProactiveMessagingData.A02 == null) {
            LiveData liveDataApj = ((Q6D) 18k.A0n(threadSettingsBusinessAssistantProactiveMessagingData.A04)).Apj(threadSettingsBusinessAssistantProactiveMessagingData.A03, threadSettingsBusinessAssistantProactiveMessagingData.A05);
            Hqa hqaA00 = Hqa.A00(threadSettingsBusinessAssistantProactiveMessagingData, 3);
            threadSettingsBusinessAssistantProactiveMessagingData.A01 = liveDataApj;
            threadSettingsBusinessAssistantProactiveMessagingData.A02 = hqaA00;
            liveDataApj.observeForever(hqaA00);
        }
    }
}
