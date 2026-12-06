package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fds.patterns.multiselect.FDSMultiSelectPatternBottomSheetDialogFragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MsG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5584MsG implements Yai {
    public final int $t;
    public final Object A00;

    public C5584MsG(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    public final void ERf(Integer num) throws 0Up {
        MQS mqs;
        EnumC4105MBz enumC4105MBz;
        switch (this.$t) {
            case 0:
                Function1 function1 = (Function1) this.A00;
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    enumC4105MBz = EnumC4105MBz.SWIPE_AWAY;
                } else if (iIntValue == 1) {
                    enumC4105MBz = EnumC4105MBz.BACK_BUTTON;
                } else if (iIntValue == 2) {
                    enumC4105MBz = EnumC4105MBz.TOUCH_OUTSIDE;
                } else if (iIntValue == 3) {
                    enumC4105MBz = EnumC4105MBz.ACCESSIBILITY_ACTION;
                } else {
                    if (iIntValue != 4) {
                        throw 18k.A1A();
                    }
                    enumC4105MBz = EnumC4105MBz.OTHER;
                }
                function1.invoke(enumC4105MBz);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(num);
                FDSMultiSelectPatternBottomSheetDialogFragment fDSMultiSelectPatternBottomSheetDialogFragment = (FDSMultiSelectPatternBottomSheetDialogFragment) this.A00;
                M2C m2c = fDSMultiSelectPatternBottomSheetDialogFragment.A00;
                if (m2c != null) {
                    mqs = (MQS) 001.A0W(AbstractC4586MVl.A01, m2c.A00);
                    if (mqs == null) {
                        mqs = null;
                    }
                } else {
                    mqs = null;
                }
                if (num == 0Rv.A01) {
                    if (mqs != null) {
                        mqs.A08();
                        return;
                    }
                } else if (mqs != null) {
                    mqs.A09();
                }
                fDSMultiSelectPatternBottomSheetDialogFragment.finish();
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((FbFragmentActivity) this.A00).finish();
                return;
            default:
                BRe.A02((BRe) this.A00, "rooms_lobby_call_details_bottom_sheet_hidden");
                return;
        }
    }
}
