package X;

import android.content.Context;
import com.facebook.messaging.storagemanagement.mediamanager.activity.MediaManagerActivity;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOR implements InterfaceC0679Kns {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Iuk A01;

    public KOR(Context context, Iuk iuk) {
        this.A01 = iuk;
        this.A00 = context;
    }

    @Override // X.InterfaceC0679Kns
    public void EoP(MediaItem mediaItem) {
        JVE jve = this.A01.A02;
        Context context = this.A00;
        csz.A0n(context);
        ((Ju3) 19I.A0F(jve.A0E)).A00("MEDIA_GALLERY_SEE_ALL_CLICK");
        HqE.A0t(context, 18k.A0K(context, MediaManagerActivity.class), jve.A0B);
    }
}
