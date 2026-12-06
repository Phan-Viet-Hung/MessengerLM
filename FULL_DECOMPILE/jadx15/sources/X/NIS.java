package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.socialmessenger.creation.audience.fragment.ShareWithAudienceFragment;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceSelection;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.util.List;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIS extends Vvj implements Function1 {
    public final int $t;

    /* JADX WARN: Illegal instructions before constructor call */
    public NIS(Object obj, int i) {
        Class<ShareWithAudienceFragment> cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.$t = i;
        switch (i) {
            case 0:
                cls = SettableFuture.class;
                str = "setException(Ljava/lang/Throwable;)Z";
                i2 = 8;
                i3 = 1;
                str2 = "setException";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                cls = 5z9.class;
                str = "complete(Ljava/lang/Object;)Z";
                i2 = 8;
                i3 = 1;
                str2 = "complete";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                cls = 5nA.class;
                str = "dispatchEvent(Ljava/lang/Object;)Ljava/lang/Object;";
                i2 = 8;
                i3 = 1;
                str2 = "dispatchEvent";
                break;
            case 3:
                cls = HD8.class;
                str = "dateWithDefaultTime(JLjava/util/TimeZone;)J";
                i2 = 0;
                i3 = 1;
                str2 = "dateWithDefaultTime";
                break;
            case 4:
                cls = ShareWithAudienceFragment.class;
                str = "commitAudience$fbandroid_java_com_facebook_messaging_socialmessenger_creation_audience_fragment_fragment(Lcom/facebook/messaging/socialmessenger/creation/audience/model/AudienceSelection;Z)V";
                i2 = 0;
                i3 = 1;
                str2 = "commitAudience";
                break;
            case 5:
                cls = List.class;
                str = "add(Ljava/lang/Object;)Z";
                i2 = 8;
                i3 = 1;
                str2 = "add";
                break;
            case 6:
            case 8:
            case 9:
                cls = C4006M8d.class;
                str = "navToMEmuOnboarding$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Lcom/meta/metaai/imagine/creation/impl/viewmodel/MEmuOnboardingInputData;ZZ)V";
                i2 = 0;
                i3 = 1;
                str2 = "navToMEmuOnboarding";
                break;
            case 7:
            case 10:
                cls = C4006M8d.class;
                str = "navToResults$fbandroid_java_com_meta_metaai_imagine_creation_impl_fragment_fragment(Ljava/lang/String;Lcom/meta/metaai/imagine/service/model/ImagineGeneratedMedia;)V";
                i2 = 0;
                i3 = 1;
                str2 = "navToResults";
                break;
            case 11:
            case 12:
                cls = C1746LCy.class;
                str = "handleImagineEvent(Lcom/meta/metaai/imagine/creation/impl/viewmodel/ImagineEvent;Z)V";
                i2 = 0;
                i3 = 1;
                str2 = "handleImagineEvent";
                break;
            default:
                cls = ImagineVideoViewModel.class;
                str = "onPromptPieceSelected(Lcom/meta/metaai/imagine/video/model/ImagineVideoPromptPiece;Z)V";
                i2 = 0;
                i3 = 1;
                str2 = "onPromptPieceSelected";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                Throwable th = (Throwable) obj;
                csz.A0n(th);
                ((3Bl) ((Vvj) this).receiver).setException(th);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Dhg.A1J((5z9) ((Vvj) this).receiver, obj);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(obj);
                ((5nA) ((Vvj) this).receiver).A00(obj);
                break;
            case 3:
                long jA04 = 001.A04(obj);
                TimeZone timeZone = TimeZone.getDefault();
                csz.A0a(timeZone);
                return Long.valueOf(HD8.A00(timeZone, jA04));
            case 4:
                AudienceSelection audienceSelection = (AudienceSelection) obj;
                csz.A0q(audienceSelection, 0);
                ShareWithAudienceFragment shareWithAudienceFragment = (ShareWithAudienceFragment) ((Vvj) this).receiver;
                1Bu r0 = ShareWithAudienceFragment.A0C;
                shareWithAudienceFragment.A25(audienceSelection, false);
                break;
            case 5:
                csz.A0n(obj);
                ((List) ((Vvj) this).receiver).add(obj);
                break;
            case 7:
                ((C4006M8d) ((Vvj) this).receiver).A0R(null, ANR.A0u(obj));
                break;
            case 10:
                ((C4006M8d) ((Vvj) this).receiver).A0R(null, ANR.A0u(obj));
                break;
            case 11:
            case 12:
                NRK nrk = (NRK) obj;
                csz.A0q(nrk, 0);
                ((C1746LCy) ((Vvj) this).receiver).A0F(nrk, false);
                break;
            case 13:
                ImagineVideoPromptPiece imagineVideoPromptPiece = (ImagineVideoPromptPiece) obj;
                csz.A0q(imagineVideoPromptPiece, 0);
                ((ImagineVideoViewModel) ((Vvj) this).receiver).A0K(imagineVideoPromptPiece, false);
                break;
        }
        return Unit.INSTANCE;
    }
}
