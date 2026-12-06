package X;

import android.text.SpannableStringBuilder;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.marketingmessaging.byosthreadbanner.BYOSTopComposerThreadBannerImplementation;
import com.facebook.messaging.homebase.calendars.HomebaseCalendarPickerFragment;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.media.tabcontent.SharedMediaTabContentImplementation;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.rp.platform.ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kks, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0575Kks extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0575Kks(String str, Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4 {
        List list;
        C2537LeL c2537LeL;
        SurfaceViewVideoViewController surfaceViewVideoViewController;
        String str;
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                FbUserSession fbUserSession = ((BYOSTopComposerThreadBannerImplementation) this.A00).A02;
                String str2 = this.A01;
                csz.A0f(str2);
                JO8 jo8 = (JO8) 1DJ.A06(fbUserSession, 115401);
                19I.A0I(jo8.A01, HrE.A00(jo8, 7), 7Bt.A0k(1cj.A00(HqD.A0M(str2), new 1cl(IVj.class, "SetUserImpressionCountBYOSTopComposerBannerMutation", (String) null, (String) null, "fbandroid", KhZ.A00, 1764876125, 0, 1925579960L, 1925579960L, false)), fbUserSession));
                2Or r1 = HqB.A08(fbUserSession);
                if (0K2.A00(r1)) {
                    HqE.A11(JHE.A03, r1);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String str3 = this.A01;
                if (str3 == null) {
                    return null;
                }
                int iA0V = QJX.A0V(str3, "\ue000", 0, false);
                int i = iA0V + 1;
                int iA0V2 = QJX.A0V(str3, "\ue001", i, false);
                if (iA0V < 0 || iA0V2 < 0) {
                    return null;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
                spannableStringBuilder.delete(iA0V2, iA0V2 + 1);
                spannableStringBuilder.delete(iA0V, i);
                return spannableStringBuilder;
            case 3:
                ((AGv) this.A00).FLS(this.A01, "mailbox_sdk_dispatch");
                return Unit.INSTANCE;
            case 4:
                fpi fpiVar = (fpi) ((Optional) this.A00).orNull();
                if (fpiVar != null) {
                    fpiVar.AUs(this.A01);
                }
                return Unit.INSTANCE;
            case 5:
            default:
                ((Function1) this.A00).invoke(this.A01);
                return Unit.INSTANCE;
            case 6:
                HomebaseCalendarPickerFragment homebaseCalendarPickerFragment = (HomebaseCalendarPickerFragment) this.A00;
                String str4 = this.A01;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                homebaseCalendarPickerFragment.A04 = str4;
                NQY nqy = homebaseCalendarPickerFragment.A01;
                if (!(nqy instanceof C2537LeL) || (c2537LeL = (C2537LeL) nqy) == null || (list = c2537LeL.A00) == null) {
                    list = QJa.A00;
                }
                ArrayList arrayListA0z = 001.A0z();
                for (Object obj : list) {
                    if (csz.areEqual(((IoZ) obj).A00, str4)) {
                        arrayListA0z.add(obj);
                    }
                }
                C2537LeL c2537LeL2 = new C2537LeL();
                c2537LeL2.A00 = arrayListA0z;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                homebaseCalendarPickerFragment.A01 = c2537LeL2;
                return Unit.INSTANCE;
            case 7:
                9Pw r3 = (9Pw) this.A00;
                String str5 = this.A01;
                5He r0 = ((MailboxFeature) r3).mMailboxApiHandleMetaProvider.Amp(0);
                MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r0);
                if (r0.Faj(new KS1(r3, new J6f(r0, r3), mailboxFutureImplA03, str5, 5))) {
                    return mailboxFutureImplA03;
                }
                mailboxFutureImplA03.cancel(false);
                return mailboxFutureImplA03;
            case 8:
                AdvancedCryptoSharedMediaTabContentImplementation.A05((AdvancedCryptoSharedMediaTabContentImplementation) this.A00, this.A01);
                return Unit.INSTANCE;
            case 9:
                SharedMediaTabContentImplementation.A05((SharedMediaTabContentImplementation) this.A00, this.A01);
                return Unit.INSTANCE;
            case 10:
                J39 j39 = (J39) this.A00;
                if (j39.isAdded()) {
                    Hw3 hw3 = j39.A01;
                    if (hw3 == null) {
                        csz.A0x("viewModel");
                        throw 0S4.createAndThrow();
                    }
                    hw3.A02(this.A01);
                    j39.A1q();
                }
                return Unit.INSTANCE;
            case 11:
                surfaceViewVideoViewController = (SurfaceViewVideoViewController) this.A00;
                str = this.A01;
                if (str == null) {
                    throw 001.A0P();
                }
                break;
            case 12:
                surfaceViewVideoViewController = (SurfaceViewVideoViewController) this.A00;
                str = this.A01;
                break;
        }
        ((VideoRenderSurface) 18k.A0q(surfaceViewVideoViewController.A0C)).removeRenderItem(str, new StreamInfo(surfaceViewVideoViewController.A00, (String) null));
        return Unit.INSTANCE;
    }
}
