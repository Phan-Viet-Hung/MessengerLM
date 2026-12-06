package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragmentContainer;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.meta.arenafoa.marketdetail.fragment.BaseArenaMarketBottomSheetFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M2F extends 6Hu {
    public final int $t = 0;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M2F(Context context, ExpandableBottomSheetDialogFragment expandableBottomSheetDialogFragment, int i) {
        super(context, expandableBottomSheetDialogFragment, i);
        this.A00 = expandableBottomSheetDialogFragment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() throws 0S4, 0Up {
        switch (this.$t) {
            case 0:
                ExpandableBottomSheetDialogFragment expandableBottomSheetDialogFragment = (ExpandableBottomSheetDialogFragment) this.A00;
                if (expandableBottomSheetDialogFragment.A1t()) {
                    return;
                }
                if (expandableBottomSheetDialogFragment.A1s()) {
                    ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer = expandableBottomSheetDialogFragment.A00;
                    if (expandableBottomSheetDialogFragmentContainer == null) {
                        csz.A0x("container");
                        throw 0S4.createAndThrow();
                    }
                    if (expandableBottomSheetDialogFragmentContainer.getLayoutParams().height == expandableBottomSheetDialogFragmentContainer.A01 - expandableBottomSheetDialogFragmentContainer.A03) {
                        expandableBottomSheetDialogFragmentContainer.A06 = true;
                        ExpandableBottomSheetDialogFragmentContainer.A01(expandableBottomSheetDialogFragmentContainer, expandableBottomSheetDialogFragmentContainer.A02);
                        return;
                    }
                }
                super/*android.app.Dialog*/.onBackPressed();
                return;
            case TonePalette.NEUTRAL /* 1 */:
                super/*android.app.Dialog*/.onBackPressed();
                return;
            default:
                C1747LDa c1747LDaA0l = AbstractC1601L6u.A0l((BaseArenaMarketBottomSheetFragment) this.A00);
                Yoq yoq = c1747LDaA0l.A0O;
                if (AbstractC1600L6t.A0b(yoq).A07 != 0Rv.A00) {
                    C1747LDa.A08(EnumC4211MGe.A05, c1747LDaA0l, AbstractC1600L6t.A0b(yoq), 0Rv.A0N, 4NS.A0N());
                    c1747LDaA0l.A0N(MCI.BACK);
                }
                int iIntValue = AbstractC1600L6t.A0b(yoq).A07.intValue();
                if (iIntValue == 0) {
                    c1747LDaA0l.A0Q = true;
                    EnumC4211MGe enumC4211MGe = EnumC4211MGe.A05;
                    Integer num = 0Rv.A0N;
                    4NT r10 = 4NS.A0N();
                    C5333Mmd c5333MmdA03 = C1747LDa.A03(c1747LDaA0l);
                    C1747LDa.A07(C1747LDa.A02(c5333MmdA03), enumC4211MGe, c1747LDaA0l, c5333MmdA03, num, c1747LDaA0l.A0C, c5333MmdA03.A0B, r10);
                    super/*android.app.Dialog*/.onBackPressed();
                    return;
                }
                if (iIntValue == 4) {
                    c1747LDaA0l.A0K();
                    return;
                } else {
                    if (iIntValue != 1 && iIntValue != 2 && iIntValue != 3) {
                        throw 18k.A1A();
                    }
                    c1747LDaA0l.A0O(0Rv.A0C);
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M2F(Context context, FullScreenDialogFragment fullScreenDialogFragment, int i) {
        super(context, fullScreenDialogFragment, i);
        this.A00 = fullScreenDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M2F(Context context, BaseArenaMarketBottomSheetFragment baseArenaMarketBottomSheetFragment, int i) {
        super(context, baseArenaMarketBottomSheetFragment, i);
        this.A00 = baseArenaMarketBottomSheetFragment;
    }
}
