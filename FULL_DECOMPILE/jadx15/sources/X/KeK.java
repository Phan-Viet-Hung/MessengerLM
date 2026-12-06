package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.threading.launcher.MetaAINonCanonicalThreadsLauncherHelper;
import com.facebook.messaging.channels.pause.msys.repo.ChannelPauseRepository;
import com.facebook.messaging.encryptedbackups.virtualdevice.EncryptedBackupsVirtualDeviceTypesRepository;
import com.facebook.messaging.friending.immersiveprofile.viewmodel.ImmersiveProfileViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photobucket.share.ShareMomentLinkViewModel;
import com.facebook.messaging.photobucket.share.ShareMomentViewModel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeK extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeK(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A05 = obj;
    }

    public static void A00(Object obj, KeK keK) {
        keK.A04 = obj;
        keK.A00 |= Integer.MIN_VALUE;
    }

    public static void A01(KeK keK) {
        keK.A01 = null;
        keK.A02 = null;
        keK.A03 = null;
        keK.A00 = 1;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        A00(obj, this);
        switch (i) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 15:
                return ((KdR) this.A05).collect(null, this);
            case 3:
            case 6:
            case 8:
            case 11:
            case 12:
            default:
                return ((KdS) this.A05).collect(null, this);
            case 4:
                return ((KdY) this.A05).A00(null, this);
            case 5:
                return ((MetaAINonCanonicalThreadsLauncherHelper) this.A05).A02(this);
            case 7:
                return ChannelPauseRepository.A00((ChannelPauseRepository) this.A05, (String) null, (String) null, (String) null, this);
            case 9:
                return ((EncryptedBackupsVirtualDeviceTypesRepository) this.A05).A00((FbUserSession) null, this);
            case 10:
                return ImmersiveProfileViewModel.A02((FbUserSession) null, (ImmersiveProfileViewModel) this.A05, (ThreadKey) null, this);
            case 13:
                return ShareMomentLinkViewModel.A00((ShareMomentLinkViewModel) this.A05, this);
            case 14:
                return ShareMomentViewModel.A02((ShareMomentViewModel) this.A05, (JVF) null, this);
        }
    }
}
