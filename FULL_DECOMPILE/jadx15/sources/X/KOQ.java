package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.storagemanagement.mediamanager.fragment.FullScreenMediaViewFragment;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOQ implements InterfaceC0679Kns {
    public final /* synthetic */ I0A A00;

    public KOQ(I0A i0a) {
        this.A00 = i0a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0679Kns
    public void EoP(MediaItem mediaItem) throws 0S4 {
        csz.A0n(mediaItem);
        I0A i0a = this.A00;
        K42 k42 = i0a.A02;
        if (k42 == null) {
            csz.A0x("viewData");
            throw 0S4.createAndThrow();
        }
        JEU jeu = (JEU) k42.A05.getValue();
        if (jeu != null) {
            int iOrdinal = jeu.ordinal();
            if (iOrdinal == 3) {
                Jtl jtl = i0a.A01;
                if (jtl == null) {
                    csz.A0x("mediaManagerLogger");
                    throw 0S4.createAndThrow();
                }
                if (i0a.A00 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                jtl.A00("MEDIA_MANAGER_OPEN_SINGLE_MEDIA_VIEWER");
                FullScreenMediaViewFragment fullScreenMediaViewFragment = new FullScreenMediaViewFragment();
                Bundle bundleA06 = 001.A06();
                bundleA06.putParcelable("media_item_key", mediaItem);
                fullScreenMediaViewFragment.setArguments(bundleA06);
                fullScreenMediaViewFragment.A00 = i0a.requireActivity();
                fullScreenMediaViewFragment.A1L(((Fragment) i0a).mFragmentManager, "MediaManagerGalleryFragment");
                return;
            }
            if (iOrdinal == 4) {
                K42 k43 = i0a.A02;
                if (k43 == null) {
                    csz.A0x("viewData");
                    throw 0S4.createAndThrow();
                }
                if (k43.A05.getValue() == JEU.A06) {
                    MutableLiveData mutableLiveData = k43.A04;
                    List listA0z = (List) mutableLiveData.getValue();
                    if (listA0z == null) {
                        listA0z = 001.A0z();
                    }
                    ArrayList arrayListA0z = 001.A0z();
                    if (listA0z.indexOf(mediaItem) >= 0) {
                        for (Object obj : listA0z) {
                            ANS.A1I(((MediaItem) obj).A0D, mediaItem.A0D, obj, arrayListA0z);
                        }
                    } else {
                        arrayListA0z.addAll(listA0z);
                        arrayListA0z.add(mediaItem);
                    }
                    Fv6.A0E(k43.A07).A00(mutableLiveData, arrayListA0z);
                }
            }
        }
    }
}
