package X;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.meta.metaai.imagine.service.model.SpotlightItem;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M86 extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "ImagineTopicalResultsFragment";
    public final 0V3 A00;

    public M86() {
        C6556NMe c6556NMeA02 = C6556NMe.A02(this, 34);
        0V3 r3 = 0Uz.A00(0Rv.A0C, C6556NMe.A02(C6556NMe.A02(this, 31), 32));
        this.A00 = HqM.A00(r3, C6556NMe.A02(r3, 33), c6556NMeA02, 18k.A1D(C1736LCh.class), 169);
    }

    public void onCreate(Bundle bundle) {
        SpotlightItem spotlightItem;
        Parcelable.Creator creator;
        int iA02 = 05s.A02(-983244381);
        super.onCreate(bundle);
        Bundle bundle2 = ((Fragment) this).mArguments;
        Integer numValueOf = null;
        if (bundle2 != null) {
            Object objA0z = AbstractC1601L6u.A0z(SpotlightItem.class);
            if (!(objA0z instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z) == null) {
                throw AbstractC1603L6w.A0i(SpotlightItem.class);
            }
            Parcelable parcelableA0G = Fv9.A0G(bundle2, creator, SpotlightItem.class, "spotlight_item");
            if (parcelableA0G == null) {
                throw 001.A0Q("Args was not set correctly for ImagineTopicalResultsFragment. Ensure the Fragment is initialized using ImagineTopicalResultsFragment.Args()");
            }
            spotlightItem = (SpotlightItem) parcelableA0G;
        } else {
            spotlightItem = null;
        }
        Bundle bundle3 = ((Fragment) this).mArguments;
        if (bundle3 != null) {
            numValueOf = bundle3.containsKey("number_of_images") ? Integer.valueOf(bundle3.getInt("number_of_images")) : null;
        }
        if (spotlightItem != null) {
            ((C1736LCh) this.A00.getValue()).A00(spotlightItem, numValueOf);
        }
        05s.A08(463365177, iA02);
    }
}
