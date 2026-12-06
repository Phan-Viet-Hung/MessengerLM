package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.presence.status.common.photos.viewer.StatusMediaViewerDialogFragment;
import com.facebook.presence.status.data.model.StatusElementModel;

/* JADX INFO: renamed from: X.Me0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4930Me0 {
    public static void A00(Fragment fragment, Object obj) {
        0YG childFragmentManager = fragment.getChildFragmentManager();
        csz.A0a(childFragmentManager);
        StatusElementModel.StatusPhotoElementModel statusPhotoElementModel = (StatusElementModel.StatusPhotoElementModel) obj;
        A01(childFragmentManager, MDB.PHOTO, statusPhotoElementModel.A05, statusPhotoElementModel.A08);
    }

    public static final void A01(0YG r6, MDB mdb, String str, String str2) {
        csz.A0o(str);
        C5215Mjr c5215Mjr = (C5215Mjr) 195.A02(131418);
        if (c5215Mjr.A00 != 0) {
            C5215Mjr.A01(c5215Mjr, (short) 4);
        }
        int i = c5215Mjr.A01;
        int i2 = i != Integer.MAX_VALUE ? i + 1 : 1;
        c5215Mjr.A01 = i2;
        c5215Mjr.A00 = i2;
        c5215Mjr.A03 = false;
        c5215Mjr.A02 = false;
        AbstractC1602L6v.A0n(c5215Mjr.A04).markerStart(971379721);
        C5215Mjr.A00(c5215Mjr, "surface", 4HV.A00(1838));
        C5215Mjr.A00(c5215Mjr, "media_type", mdb.annotationValue);
        int i3 = c5215Mjr.A00;
        StatusMediaViewerDialogFragment statusMediaViewerDialogFragment = new StatusMediaViewerDialogFragment();
        Bundle bundleA06 = 001.A06();
        bundleA06.putString("photo_url", str);
        bundleA06.putBoolean("is_creation", false);
        if (str2 != null) {
            bundleA06.putString("preview_url", str2);
        }
        if (i3 != 0) {
            bundleA06.putInt("qpl_key", i3);
        }
        statusMediaViewerDialogFragment.setArguments(bundleA06);
        statusMediaViewerDialogFragment.A1L(r6, "StatusMediaViewerDialogFragment");
    }
}
