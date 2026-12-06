package X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.Mby, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4806Mby {
    public ArrayList A01;
    public boolean A02;
    public final List A05 = 001.A0z();
    public final Handler A03 = 001.A07();
    public final 19I A04 = 19h.A00(99224);
    public AvatarAudioMessagePose A00 = AvatarAudioMessagePose.A0D;

    public final Integer A00(FbUserSession fbUserSession) {
        csz.A0n(fbUserSession);
        if (this.A00.equals(AvatarAudioMessagePose.A0D)) {
            return null;
        }
        19I.A0H(this.A04);
        if (18k.A1Y(1B2.A09(), 36317186893033131L)) {
            return Integer.valueOf(this.A00.A00);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    public final void A01(AvatarAudioMessagePose avatarAudioMessagePose) {
        boolean z;
        csz.A0n(avatarAudioMessagePose);
        if (this.A00.equals(avatarAudioMessagePose)) {
            return;
        }
        this.A00 = avatarAudioMessagePose;
        for (InterfaceC6724NSs interfaceC6724NSs : this.A05) {
            AvatarAudioMessagePose avatarAudioMessagePose2 = this.A00;
            if (this.A02) {
                z = true;
                if (avatarAudioMessagePose2.equals(AvatarAudioMessagePose.A0D)) {
                    z = false;
                }
            } else {
                z = false;
            }
            interfaceC6724NSs.F4b(avatarAudioMessagePose2, z);
        }
    }

    public final void A02(boolean z) {
        AvatarAudioMessagePose avatarAudioMessagePose;
        this.A02 = false;
        if (z) {
            ArrayList arrayList = this.A01;
            if (arrayList == null) {
                this.A02 = true;
                return;
            } else {
                if (arrayList.size() <= 1) {
                    return;
                }
                Object obj = arrayList.get(1);
                csz.A0a(obj);
                avatarAudioMessagePose = (AvatarAudioMessagePose) obj;
            }
        } else {
            avatarAudioMessagePose = AvatarAudioMessagePose.A0D;
        }
        A01(avatarAudioMessagePose);
    }
}
