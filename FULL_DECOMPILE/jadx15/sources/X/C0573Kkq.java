package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aiagent.groupchat.membernotice.OwnerMuseGroupMemberNoticeBottomSheetFragment;
import com.facebook.messaging.aibot.nux.ownermuseconsent.OwnerMuseAddToGroupConsentBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kkq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0573Kkq extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0573Kkq(Object obj, int i, int i2) {
        super(0);
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    public /* bridge */ /* synthetic */ Object invoke() {
        OwnerMuseAddToGroupConsentBottomSheetFragment ownerMuseAddToGroupConsentBottomSheetFragment;
        OwnerMuseGroupMemberNoticeBottomSheetFragment ownerMuseGroupMemberNoticeBottomSheetFragment;
        int i;
        boolean z;
        JEQ jeq;
        boolean z2;
        OwnerMuseAddToGroupConsentBottomSheetFragment ownerMuseAddToGroupConsentBottomSheetFragment2;
        int i2;
        boolean z3;
        Function1 function1;
        switch (this.$t) {
            case 0:
                ownerMuseAddToGroupConsentBottomSheetFragment = (OwnerMuseGroupMemberNoticeBottomSheetFragment) this.A01;
                int i3 = this.A00;
                Jzh jzh = OwnerMuseGroupMemberNoticeBottomSheetFragment.A05;
                if (!((OwnerMuseGroupMemberNoticeBottomSheetFragment) ownerMuseAddToGroupConsentBottomSheetFragment).A02 && i3 == ((OwnerMuseGroupMemberNoticeBottomSheetFragment) ownerMuseAddToGroupConsentBottomSheetFragment).A00 && ((Fragment) ownerMuseAddToGroupConsentBottomSheetFragment).mView != null && OwnerMuseGroupMemberNoticeBottomSheetFragment.A06(ownerMuseAddToGroupConsentBottomSheetFragment, JEO.A02)) {
                    ownerMuseAddToGroupConsentBottomSheetFragment.A1O();
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                OwnerMuseGroupMemberNoticeBottomSheetFragment ownerMuseGroupMemberNoticeBottomSheetFragment2 = (OwnerMuseGroupMemberNoticeBottomSheetFragment) this.A01;
                int i4 = this.A00;
                Jzh jzh2 = OwnerMuseGroupMemberNoticeBottomSheetFragment.A05;
                if (!ownerMuseGroupMemberNoticeBottomSheetFragment2.A02 && i4 == ownerMuseGroupMemberNoticeBottomSheetFragment2.A00 && ((Fragment) ownerMuseGroupMemberNoticeBottomSheetFragment2).mView != null && !ownerMuseGroupMemberNoticeBottomSheetFragment2.A04 && ownerMuseGroupMemberNoticeBottomSheetFragment2.A03) {
                    OwnerMuseGroupMemberNoticeBottomSheetFragment.A05(ownerMuseGroupMemberNoticeBottomSheetFragment2, JEO.A04);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ownerMuseGroupMemberNoticeBottomSheetFragment = (OwnerMuseGroupMemberNoticeBottomSheetFragment) this.A01;
                i = this.A00;
                z = true;
                Jzh jzh3 = OwnerMuseGroupMemberNoticeBottomSheetFragment.A05;
                if (!ownerMuseGroupMemberNoticeBottomSheetFragment.A02 && i == ownerMuseGroupMemberNoticeBottomSheetFragment.A00 && ((Fragment) ownerMuseGroupMemberNoticeBottomSheetFragment).mView != null) {
                    ownerMuseGroupMemberNoticeBottomSheetFragment.A01 = z;
                    OwnerMuseGroupMemberNoticeBottomSheetFragment.A03(ownerMuseGroupMemberNoticeBottomSheetFragment);
                }
                break;
            case 3:
                ownerMuseGroupMemberNoticeBottomSheetFragment = (OwnerMuseGroupMemberNoticeBottomSheetFragment) this.A01;
                i = this.A00;
                z = false;
                Jzh jzh4 = OwnerMuseGroupMemberNoticeBottomSheetFragment.A05;
                if (!ownerMuseGroupMemberNoticeBottomSheetFragment.A02) {
                    ownerMuseGroupMemberNoticeBottomSheetFragment.A01 = z;
                    OwnerMuseGroupMemberNoticeBottomSheetFragment.A03(ownerMuseGroupMemberNoticeBottomSheetFragment);
                }
                break;
            case 4:
                ownerMuseAddToGroupConsentBottomSheetFragment = (OwnerMuseAddToGroupConsentBottomSheetFragment) this.A01;
                int i5 = this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                if (!ownerMuseAddToGroupConsentBottomSheetFragment.A03 && i5 == ownerMuseAddToGroupConsentBottomSheetFragment.A00 && ((Fragment) ownerMuseAddToGroupConsentBottomSheetFragment).mView != null) {
                    Bundle bundle = ((Fragment) ownerMuseAddToGroupConsentBottomSheetFragment).mArguments;
                    if (bundle != null && bundle.getBoolean("owner_muse_info_mode", false)) {
                        jeq = JEQ.A02;
                        OwnerMuseAddToGroupConsentBottomSheetFragment.A06(ownerMuseAddToGroupConsentBottomSheetFragment, jeq);
                        ownerMuseAddToGroupConsentBottomSheetFragment.A1O();
                    } else if (!ownerMuseAddToGroupConsentBottomSheetFragment.A03 && !ownerMuseAddToGroupConsentBottomSheetFragment.A04) {
                        OwnerMuseAddToGroupConsentBottomSheetFragment.A07(ownerMuseAddToGroupConsentBottomSheetFragment, JEQ.A02, true);
                        ownerMuseAddToGroupConsentBottomSheetFragment.A1O();
                    }
                }
                break;
            case 5:
                ownerMuseAddToGroupConsentBottomSheetFragment = (OwnerMuseAddToGroupConsentBottomSheetFragment) this.A01;
                int i6 = this.A00;
                Gq9 gq10 = MigBottomSheetDialogFragment.A00;
                if (!ownerMuseAddToGroupConsentBottomSheetFragment.A03 && i6 == ownerMuseAddToGroupConsentBottomSheetFragment.A00 && ((Fragment) ownerMuseAddToGroupConsentBottomSheetFragment).mView != null) {
                    Bundle bundle2 = ((Fragment) ownerMuseAddToGroupConsentBottomSheetFragment).mArguments;
                    if (bundle2 != null) {
                        z2 = bundle2.getBoolean("owner_muse_info_mode", false);
                    }
                    jeq = JEQ.A04;
                    if (z2) {
                        OwnerMuseAddToGroupConsentBottomSheetFragment.A06(ownerMuseAddToGroupConsentBottomSheetFragment, jeq);
                    } else if (!ownerMuseAddToGroupConsentBottomSheetFragment.A03 && !ownerMuseAddToGroupConsentBottomSheetFragment.A04) {
                        OwnerMuseAddToGroupConsentBottomSheetFragment.A07(ownerMuseAddToGroupConsentBottomSheetFragment, jeq, false);
                    }
                    ownerMuseAddToGroupConsentBottomSheetFragment.A1O();
                }
                break;
            case 6:
                ownerMuseAddToGroupConsentBottomSheetFragment2 = (OwnerMuseAddToGroupConsentBottomSheetFragment) this.A01;
                i2 = this.A00;
                z3 = true;
                Gq9 gq11 = MigBottomSheetDialogFragment.A00;
                if (!ownerMuseAddToGroupConsentBottomSheetFragment2.A03 && i2 == ownerMuseAddToGroupConsentBottomSheetFragment2.A00 && ((Fragment) ownerMuseAddToGroupConsentBottomSheetFragment2).mView != null) {
                    ownerMuseAddToGroupConsentBottomSheetFragment2.A02 = z3;
                    OwnerMuseAddToGroupConsentBottomSheetFragment.A05(ownerMuseAddToGroupConsentBottomSheetFragment2);
                }
                break;
            case 7:
                ownerMuseAddToGroupConsentBottomSheetFragment2 = (OwnerMuseAddToGroupConsentBottomSheetFragment) this.A01;
                i2 = this.A00;
                z3 = false;
                Gq9 gq12 = MigBottomSheetDialogFragment.A00;
                if (!ownerMuseAddToGroupConsentBottomSheetFragment2.A03) {
                    ownerMuseAddToGroupConsentBottomSheetFragment2.A02 = z3;
                    OwnerMuseAddToGroupConsentBottomSheetFragment.A05(ownerMuseAddToGroupConsentBottomSheetFragment2);
                }
                break;
            case 8:
            case 9:
                ((7Yi) this.A01).A04(this.A00);
                break;
            case 10:
                function1 = ((IvH) this.A01).A04;
                Fv3.A1Z(function1, this.A00);
                break;
            default:
                function1 = ((ItU) this.A01).A02;
                Fv3.A1Z(function1, this.A00);
                break;
        }
        return Unit.INSTANCE;
    }
}
