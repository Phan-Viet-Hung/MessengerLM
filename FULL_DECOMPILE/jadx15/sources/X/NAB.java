package X;

import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAB implements Runnable {
    public static final String __redex_internal_original_name = "AvatarAudioMessagesStateController$fetchAvailablePoses$1$onSuccess$1";
    public final /* synthetic */ C4806Mby A00;
    public final /* synthetic */ List A01;

    public NAB(C4806Mby c4806Mby, List list) {
        this.A00 = c4806Mby;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AvatarAudioMessagePose avatarAudioMessagePose;
        C4806Mby c4806Mby = this.A00;
        ArrayList arrayList = c4806Mby.A01;
        int iIndexOf = arrayList != null ? arrayList.indexOf(c4806Mby.A00) : -1;
        AvatarAudioMessagePose avatarAudioMessagePose2 = AvatarAudioMessagePose.A0D;
        ArrayList arrayListA0B = 3Bc.A0B(new AvatarAudioMessagePose[]{avatarAudioMessagePose2});
        c4806Mby.A01 = arrayListA0B;
        arrayListA0B.addAll(this.A01);
        ArrayList arrayList2 = c4806Mby.A01;
        if (arrayList2 != null) {
            Iterator it = c4806Mby.A05.iterator();
            while (it.hasNext()) {
                ((InterfaceC6724NSs) it.next()).EwC(arrayList2);
            }
        }
        if (!c4806Mby.A02) {
            ArrayList arrayList3 = c4806Mby.A01;
            if (arrayList3 == null || (avatarAudioMessagePose = (AvatarAudioMessagePose) QJb.A13(arrayList3, iIndexOf)) == null) {
                avatarAudioMessagePose = avatarAudioMessagePose2;
            }
            c4806Mby.A01(avatarAudioMessagePose);
            return;
        }
        ArrayList arrayList4 = c4806Mby.A01;
        if (arrayList4 != null && arrayList4.size() > 1) {
            Object obj = arrayList4.get(1);
            csz.A0a(obj);
            c4806Mby.A01((AvatarAudioMessagePose) obj);
        }
        c4806Mby.A02 = false;
    }
}
