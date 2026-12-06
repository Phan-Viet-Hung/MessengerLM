package X;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M85 extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "ImagineResultsFragment";
    public final 0V3 A00;

    public M85() {
        C6556NMe c6556NMeA02 = C6556NMe.A02(this, 30);
        0V3 r3 = 0Uz.A00(0Rv.A0C, C6556NMe.A02(C6556NMe.A02(this, 27), 28));
        this.A00 = HqM.A00(r3, C6556NMe.A02(r3, 29), c6556NMeA02, 18k.A1D(LD1.class), 168);
    }

    public void onCreate(Bundle bundle) {
        ImagineSuggestion imagineSuggestion;
        Integer numValueOf;
        Parcelable.Creator creator;
        Parcelable.Creator creator2;
        int iA02 = 05s.A02(508530076);
        super.onCreate(bundle);
        Bundle bundle2 = ((Fragment) this).mArguments;
        ImagineGeneratedMedia imagineGeneratedMedia = null;
        if (bundle2 != null) {
            Object objA0z = AbstractC1601L6u.A0z(ImagineSuggestion.class);
            if (!(objA0z instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0z) == null) {
                throw AbstractC1603L6w.A0i(ImagineSuggestion.class);
            }
            imagineSuggestion = (ImagineSuggestion) Fv9.A0G(bundle2, creator2, ImagineSuggestion.class, "suggestion");
        } else {
            imagineSuggestion = null;
        }
        Bundle bundle3 = ((Fragment) this).mArguments;
        String string = bundle3 != null ? bundle3.getString("prompt") : null;
        Bundle bundle4 = ((Fragment) this).mArguments;
        if (bundle4 != null) {
            numValueOf = bundle4.containsKey("number_of_images") ? Integer.valueOf(bundle4.getInt("number_of_images")) : null;
        } else {
            numValueOf = null;
        }
        if (imagineSuggestion != null) {
            ((LD1) this.A00.getValue()).A02(imagineSuggestion, numValueOf);
        } else if (string != null) {
            LD1 ld1 = (LD1) this.A00.getValue();
            Bundle bundle5 = ((Fragment) this).mArguments;
            if (bundle5 != null) {
                Object objA0z2 = AbstractC1601L6u.A0z(ImagineGeneratedMedia.class);
                if (!(objA0z2 instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0z2) == null) {
                    throw AbstractC1603L6w.A0i(ImagineGeneratedMedia.class);
                }
                imagineGeneratedMedia = (ImagineGeneratedMedia) Fv9.A0G(bundle5, creator, ImagineGeneratedMedia.class, "passthrough_image");
            }
            ld1.A01(imagineGeneratedMedia, numValueOf, string);
        }
        05s.A08(1121032671, iA02);
    }
}
