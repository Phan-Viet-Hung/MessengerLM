package X;

import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Mv6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5760Mv6 implements InterfaceC6724NSs {
    public final /* synthetic */ 2Vu A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ 2Vu A02;

    public C5760Mv6(2Vu r1, 2Vu r2, 2Vu r3) {
        this.A00 = r1;
        this.A02 = r2;
        this.A01 = r3;
    }

    @Override // X.InterfaceC6724NSs
    public void EwC(ArrayList arrayList) {
        this.A01.A02(arrayList);
    }

    @Override // X.InterfaceC6724NSs
    public void F4b(AvatarAudioMessagePose avatarAudioMessagePose, boolean z) {
        this.A00.A02(avatarAudioMessagePose);
        this.A02.A00();
    }
}
