package X;

import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.plugins.channellist.createorsuggestchatentrypointviewbinder.CreateOrSuggestChatEntryPointViewBinderImplementation;
import com.facebook.messaging.marketplace.plugins.marketplacefolder.threadlistqp.viewbinder.MarketplaceInboxQuickPromotionViewBinderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.repository.NotesRepository;
import com.google.common.collect.ImmutableList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlP extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlP(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Long lA1S;
        switch (this.$t) {
            case 0:
                CreateOrSuggestChatEntryPointViewBinderImplementation createOrSuggestChatEntryPointViewBinderImplementation = (CreateOrSuggestChatEntryPointViewBinderImplementation) this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                3Oz r4 = (3Oz) this.A00;
                190.A03(115380);
                boolean z = r4.A03;
                HqC.A0W(createOrSuggestChatEntryPointViewBinderImplementation.A03).A03(createOrSuggestChatEntryPointViewBinderImplementation.A01, new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(r4.A00), String.valueOf(r4.A01), (String) null, (String) null, z ? "chat_create_button" : "chat_suggest_button", "channel_list", z ? "render_chat_creation_sheet" : "render_chat_suggestion_bottom_sheet", "messenger", (String) null, (java.util.Map) null));
                boolean z2 = r4.A03;
                5KX r6 = createOrSuggestChatEntryPointViewBinderImplementation.A02;
                Context context = createOrSuggestChatEntryPointViewBinderImplementation.A00;
                String strValueOf = String.valueOf(r4.A01);
                long j = r4.A00;
                if (!z2) {
                    JwT.A00(context, r6, (CommunityChannelPrivacyType) null, (Long) null, "channel_list", "chat_suggest_button", "messenger_community_messaging:channel_list", strValueOf, "CHAT_SUGGESTION", j).A01(fbUserSession);
                } else {
                    Jsp.A00(fbUserSession, JwT.A00(context, r6, (CommunityChannelPrivacyType) null, (Long) null, "channel_list", "chat_create_button", "messenger_community_messaging:channel_list", strValueOf, "CREATION_CLASSIC", j), false);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ImmutableList immutableList = (ImmutableList) obj;
                csz.A0n(immutableList);
                001.A07().post(new KcF((CgZ) this.A02, immutableList, (Function1) this.A00, (Function1) this.A01));
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                3mG r2 = ((MarketplaceInboxQuickPromotionViewBinderImplementation) this.A02).A02;
                3Zo r0 = (3Zo) this.A00;
                csz.A0n(r0);
                if (r2.A05.add(r0.A01._promotionId)) {
                    RpL rpL = (RpL) this.A01;
                    csz.A0p(rpL);
                    RpL.A02(rpL, (String) null, (java.util.Map) null);
                }
                break;
            case 3:
                ((4ax) HqA.A0f(this.A00, 131103)).A0K(8eU.A0y, 2bL.A0E, 2bM.A0d, 001.A04(this.A01), 001.A04(this.A02));
                break;
            default:
                1R7 r3 = Fv3.A0L(obj);
                JRE jre = (JRE) HqA.A0f(this.A00, 115859);
                View viewA00 = r3.A00();
                2qv r5 = (2qv) this.A02;
                int i = 2qv.A0C;
                0YG r11 = r5.A00;
                ThreadSummary threadSummary = ((2Pc) this.A01).A03;
                csz.A0o(r11);
                csz.A0f(threadSummary);
                ThreadKey threadKeyA0S = 18k.A0S(threadSummary);
                ThreadParticipant threadParticipantA08 = ((2iq) 19I.A0F(jre.A04)).A08(threadSummary);
                if (threadParticipantA08 != null && (lA1S = Skh.A1S(HqA.A0w(threadParticipantA08.A05.A0F))) != null) {
                    long jLongValue = lA1S.longValue();
                    Note noteCQr = ((NotesRepository) 19I.A0F(jre.A02)).CQr(lA1S);
                    if (noteCQr != null && (noteCQr.A0Z || noteCQr.A0W)) {
                        2OW r1 = (2OW) 19I.A0F(jre.A03);
                        FbUserSession fbUserSession2 = jre.A00;
                        if (r1.A0C(fbUserSession2)) {
                            4HX.A0N().A00(18l.A08(viewA00), fbUserSession2, 4HW.A0U(String.valueOf(jLongValue))).A03(new KKf(2, noteCQr, jre, new 5Gd(viewA00), threadKeyA0S, r11));
                        }
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
