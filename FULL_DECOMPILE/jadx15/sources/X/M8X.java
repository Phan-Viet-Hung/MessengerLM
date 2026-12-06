package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8X extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "PromptPiecePreviewLauncherFragment";
    public MEJ A00;
    public ImagineVideoPromptPiece A01;
    public ImagineVideoViewModel A02;
    public Function0 A03;

    @Override // X.AbstractC3907M3x
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-332411265);
        csz.A0q(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(2132804419, viewGroup, false);
        viewInflate.findViewById(2131430311).setLayoutParams(AbstractC1602L6v.A0Q());
        05s.A08(1014864350, iA02);
        return viewInflate;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-1385732981);
        super.onDestroyView();
        this.A02 = null;
        this.A01 = null;
        this.A03 = null;
        05s.A08(-827562883, iA02);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        AbstractC5296Mlq.A04(this, M8E.class);
    }
}
