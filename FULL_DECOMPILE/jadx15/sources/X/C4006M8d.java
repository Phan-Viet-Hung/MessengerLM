package X;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M8d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4006M8d extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "CreationLauncherFragment";
    public C5236MkG A00;
    public Function1 A01;
    public Function1 A02;
    public Function1 A03;
    public final String A06 = __redex_internal_original_name;
    public final 0V3 A07 = C6556NMe.A01(this, 2);
    public final C4693Ma0 A04 = new C4693Ma0(LifecycleOwnerKt.getLifecycleScope(this));
    public final 0V3 A0G = C6556NMe.A01(this, 14);
    public final 0V3 A0D = C6556NMe.A01(this, 8);
    public final 0V3 A09 = C6556NMe.A01(this, 4);
    public final 0V3 A0H = C6556NMe.A01(this, 15);
    public final 0V3 A0E = C6556NMe.A01(this, 9);
    public final 0V3 A0A = C6556NMe.A01(this, 5);
    public final 0V3 A0B = C6556NMe.A01(this, 6);
    public final 0V3 A0F = C6556NMe.A01(this, 11);
    public final 0V3 A08 = C6556NMe.A01(this, 3);
    public final 0V3 A0I = C6556NMe.A01(this, 17);
    public final 0V3 A0C = C6556NMe.A01(this, 7);
    public final MZd A05 = new MZd();

    public C4006M8d() {
        NIE.A07(this, LifecycleOwnerKt.getLifecycleScope(this), 35);
    }

    public static final C4006M8d A01(Fragment fragment) {
        C4006M8d c4006M8d;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C4006M8d) || (c4006M8d = (C4006M8d) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be CreationLaunchFragment");
        }
        return c4006M8d;
    }

    public static final void A02(C4006M8d c4006M8d, Function1 function1) {
        View view = ((Fragment) c4006M8d).mView;
        if (view != null) {
            new MZE().A00(null, view, function1);
        }
    }

    @Override // X.AbstractC3907M3x, X.AbstractC1735LCe
    public boolean A0I() {
        if (super.A0I()) {
            return true;
        }
        getChildFragmentManager().A1X();
        if (getChildFragmentManager().A0T() == 0) {
            return super.A0I();
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void A0Q(ImagineGeneratedMedia imagineGeneratedMedia) throws 0S4 {
        0V3 r0 = this.A0G;
        if (!AbstractC1600L6t.A0i(r0).A0Z) {
            String str = imagineGeneratedMedia.A08;
            if (!QJX.A19(str)) {
                if (AbstractC1600L6t.A0i(r0).A0U) {
                    QJX.A19(str);
                    return;
                }
                return;
            }
        }
        ImagineCreateParams imagineCreateParamsA0i = AbstractC1600L6t.A0i(r0);
        ImagineGenerationImageRepository imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A0B.getValue();
        String str2 = imagineGeneratedMedia.A08;
        Bitmap bitmapA00 = imagineGenerationImageRepository.A04.A00(str2);
        String strA06 = bitmapA00 != null ? AbstractC5322MmR.A06(imagineGenerationImageRepository.A01, bitmapA00, str2) : null;
        String str3 = imagineGeneratedMedia.A06;
        PromptParams promptParams = AbstractC1600L6t.A0i(r0).A0A;
        String str4 = promptParams != null ? promptParams.A00 : null;
        csz.A0o(imagineCreateParamsA0i);
        if (strA06 == null) {
            strA06 = imagineGeneratedMedia.A0G;
        }
        String str5 = imagineGeneratedMedia.A0G;
        String str6 = imagineGeneratedMedia.A09;
        String str7 = imagineGeneratedMedia.A0C;
        String str8 = imagineGeneratedMedia.A0D;
        MCF mcf = imagineGeneratedMedia.A00;
        02y r1 = imagineGeneratedMedia.A0K;
        int iA0E = AbstractC1602L6v.A0E(r1);
        int iA0D = AbstractC1602L6v.A0D(r1);
        MGL mgl = imagineGeneratedMedia.A01;
        String str9 = imagineCreateParamsA0i.A0H;
        String str10 = imagineGeneratedMedia.A0F;
        String str11 = imagineGeneratedMedia.A0H;
        PromptSummaryData promptSummaryData = imagineGeneratedMedia.A02;
        SuggestionsPromptMetadata suggestionsPromptMetadata = imagineGeneratedMedia.A04;
        List listSingletonList = Collections.singletonList(new C4842McZ(mcf, mgl, promptSummaryData, suggestionsPromptMetadata != null ? suggestionsPromptMetadata.A00() : null, str2, strA06, str5, str6, str7, str8, str9, str10, str11, str4, str3, iA0E, iA0D, false, false));
        C4367MMt c4367MMt = new C4367MMt();
        c4367MMt.A00 = listSingletonList;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5213Mjp c5213Mjp = (C5213Mjp) this.A09.getValue();
        c5213Mjp.A01.flowEndSuccess(c5213Mjp.A00);
        c5213Mjp.A00 = 0L;
        Function1 function1 = this.A03;
        if (function1 == null) {
            csz.A0x("onResult");
            throw 0S4.createAndThrow();
        }
        AbstractC1601L6u.A1X(function1, c4367MMt);
        if (AbstractC1600L6t.A0i(r0).A0b) {
            A0F();
            C3916M4g c3916M4g = C3916M4g.A00;
        }
        A0O(null);
    }

    public final void A0R(ImagineGeneratedMedia imagineGeneratedMedia, String str) {
        int i = AbstractC1601L6u.A0p(this).A00;
        ((InterfaceC6751NTv) this.A0I.getValue()).As0(C6556NMe.A02(this, 10), new NON(this, imagineGeneratedMedia, str, 15), i);
    }

    public final void A0S(ImagineSuggestion imagineSuggestion) {
        int i = AbstractC1601L6u.A0p(this).A00;
        ((InterfaceC6751NTv) this.A0I.getValue()).As0(C6567NMp.A08(147), C6615NOm.A04(imagineSuggestion, this, 50), i);
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        int iA02 = 05s.A02(-1575165963);
        super.onDestroy();
        C5236MkG c5236MkG = this.A00;
        if (c5236MkG != null) {
            c5236MkG.A03(getContext());
            this.A00 = null;
        }
        05s.A08(-811855980, iA02);
    }

    public void onResume() {
        int iA02 = 05s.A02(-622348386);
        super.onResume();
        ((InterfaceC6751NTv) this.A0I.getValue()).FRg();
        05s.A08(-1379703539, iA02);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        if (this.A00 == null) {
            C5236MkG c5236MkGA00 = C5236MkG.A00(this, 15);
            this.A00 = c5236MkGA00;
            c5236MkGA00.A02(getContext());
        }
        getChildFragmentManager().A1K(new KBJ(this, 6));
        this.A0I.getValue();
        AbstractC5296Mlq.A04(this, C3996M7t.class);
    }
}
