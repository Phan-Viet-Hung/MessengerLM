package X;

import android.os.Bundle;
import android.view.View;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.PromptSheetAIViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8T extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "PersistentPromptSheetFragment";
    public final 0V3 A00;

    public M8T() {
        C6563NMl c6563NMlA03 = C6563NMl.A03(this, 64);
        0V3 r3 = C6563NMl.A01(0Rv.A0C, C6563NMl.A03(this, 61), 62);
        this.A00 = AbstractC1602L6v.A0R(r3, C6563NMl.A03(r3, 63), c6563NMlA03, 18k.A1D(PromptSheetAIViewModel.class), 12);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.AbstractC3907M3x
    public void A0O(Function0 function0) throws 0S4 {
        csz.A0x("promptSheetLogger");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.AbstractC1735LCe
    public void onDestroy() throws 0S4 {
        05s.A02(-1538736613);
        csz.A0x("promptSheetPerfLogger");
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        AbstractC5296Mlq.A04(this, C3995M7s.class);
        A0D();
        csz.A0n((Object) null);
        throw 0S4.createAndThrow();
    }
}
