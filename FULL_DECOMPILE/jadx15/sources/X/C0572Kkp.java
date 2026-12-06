package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.communitymessaging.plugins.channellist.threaditemcta.CommunityChannelThreadItemCTA;
import com.facebook.messaging.presence.settings.activestatus.pausedialog.ActiveStatusPauseBottomSheetDialog;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Kkp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0572Kkp extends Vuw implements Function0 {
    public final int $t;
    public final long A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0572Kkp(Object obj, long j, int i) {
        super(0);
        this.$t = i;
        this.A01 = obj;
        this.A00 = j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0031  */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        5He r0;
        MailboxFutureImpl mailboxFutureImplA03;
        MailboxCallback kuw;
        switch (this.$t) {
            case 0:
                CommunityChannelThreadItemCTA communityChannelThreadItemCTA = (CommunityChannelThreadItemCTA) this.A01;
                ((K3X) 19I.A0F(communityChannelThreadItemCTA.A04)).A02(communityChannelThreadItemCTA.A02, communityChannelThreadItemCTA.A07, communityChannelThreadItemCTA.A08, 7HF.A0a, (ThreadPreviewParams) null, this.A00);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                ActiveStatusPauseBottomSheetDialog activeStatusPauseBottomSheetDialog = (ActiveStatusPauseBottomSheetDialog) this.A01;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                1WW r1 = (1WW) 19I.A0F(activeStatusPauseBottomSheetDialog.A09);
                long j = this.A00;
                r1.A0E(Long.valueOf(j));
                if (j != 0) {
                    ((7Nd) 19I.A0F(activeStatusPauseBottomSheetDialog.A0B)).A05(((BaseMigBottomSheetDialogFragment) activeStatusPauseBottomSheetDialog).fbUserSession, j);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                J68 j68 = (J68) this.A01;
                long j2 = this.A00;
                z = false;
                r0 = ((MailboxFeature) j68).mMailboxApiHandleMetaProvider.Amp(0);
                mailboxFutureImplA03 = 390.A03(r0);
                kuw = new KUW(20, j2, new J6b(r0, j68), j68, mailboxFutureImplA03);
                if (!r0.Faj(kuw)) {
                    mailboxFutureImplA03.cancel(z);
                }
                return mailboxFutureImplA03;
            default:
                30y r4 = HqC.A0I(((ELP) this.A01).A01);
                Long lValueOf = Long.valueOf(this.A00);
                z = false;
                r0 = ((MailboxFeature) r4).mMailboxApiHandleMetaProvider.Amp(0);
                mailboxFutureImplA03 = 390.A03(r0);
                kuw = new C0123KRz(1, r4, lValueOf, mailboxFutureImplA03, new J6S(r4, r0));
                if (!r0.Faj(kuw)) {
                    mailboxFutureImplA03.cancel(z);
                }
                return mailboxFutureImplA03;
        }
    }
}
