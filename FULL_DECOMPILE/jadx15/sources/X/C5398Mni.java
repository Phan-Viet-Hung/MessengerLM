package X;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import kotlin.Unit;

/* JADX INFO: renamed from: X.Mni, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5398Mni implements AudioManager.OnCommunicationDeviceChangedListener {
    public final /* synthetic */ MetaAiRsysSdkRealTimeSession A00;
    public final /* synthetic */ 8pM A01;
    public final /* synthetic */ 5z9 A02;

    public C5398Mni(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, 8pM r2, 5z9 r3) {
        this.A00 = metaAiRsysSdkRealTimeSession;
        this.A01 = r2;
        this.A02 = r3;
    }

    @Override // android.media.AudioManager.OnCommunicationDeviceChangedListener
    public final void onCommunicationDeviceChanged(AudioDeviceInfo audioDeviceInfo) {
        if (MetaAiRsysSdkRealTimeSession.A0A(audioDeviceInfo, this.A01)) {
            Dhg.A1J(this.A02, Unit.INSTANCE);
        }
    }
}
