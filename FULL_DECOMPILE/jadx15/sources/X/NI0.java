package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.instantfeedback.FDSInstantFeedback;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.status.creation.closefriends.api.CloseFriendsConsumptionHelper;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.SubsequentSendMetadata;
import com.meta.metaai.shared.socialentity.data.SocialEntityProfileRemoteDataSource;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NI0 extends Vuz implements fum {
    public final int $t = 2;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI0(InterfaceC6707NSb interfaceC6707NSb, MGZ mgz, String str, String str2, 5Bx r6) {
        super(2, r6);
        this.A06 = str;
        this.A04 = interfaceC6707NSb;
        this.A05 = str2;
        this.A03 = mgz;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        switch (this.$t) {
            case 0:
                return new NI0((Context) this.A03, (FbUserSession) this.A04, (ThreadKey) this.A02, (GenAIPromptContextMetadata) this.A01, this.A06, this.A05, r13);
            case TonePalette.NEUTRAL /* 1 */:
                return new NI0((FbUserSession) this.A03, (FriendStatusViewerDelegate) this.A02, (M1L) this.A04, this.A06, this.A05, r13);
            default:
                String str = this.A06;
                NI0 ni0 = new NI0((InterfaceC6707NSb) this.A04, (MGZ) this.A03, str, this.A05, r13);
                ni0.A01 = obj;
                return ni0;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final Object invokeSuspend(Object obj) throws Exception {
        Context context;
        afs afsVarA1C;
        switch (this.$t) {
            case 0:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                try {
                    Context context2 = (Context) this.A03;
                    FbUserSession fbUserSession = (FbUserSession) this.A04;
                    ThreadKey threadKey = (ThreadKey) this.A02;
                    String str = this.A06;
                    GenAIPromptContextMetadata genAIPromptContextMetadata = (GenAIPromptContextMetadata) this.A01;
                    Message messageA0M = ((PM8) 18n.A0Q(context2, 149143)).A0M(fbUserSession, threadKey, String.valueOf(((5CR) 195.A02(98511)).A01()), str);
                    SubsequentSendMetadata subsequentSendMetadata = new SubsequentSendMetadata(false);
                    5qo r0 = new 5qo(messageA0M);
                    r0.A0s = genAIPromptContextMetadata;
                    r0.A0t = subsequentSendMetadata;
                    ((2FU) 1DJ.A06(fbUserSession, 114773)).A04((9Ky) null, new Message(r0), (OiS) null, 6jj.A02(7HF.A1r), false, false);
                    AbstractC5203Mjf.A01(this.A05);
                } catch (Exception e) {
                    0sS.A0H("SendToMetaAiPreSender", "Pre-send message failed", e);
                    String str2 = this.A05;
                    csz.A0n(str2);
                    synchronized (AbstractC5203Mjf.A00) {
                        HashMap map = AbstractC5203Mjf.A01;
                        C2367Laq c2367Laq = (C2367Laq) map.get(str2);
                        if (c2367Laq != null) {
                            Integer num = 0Rv.A0C;
                            long j = c2367Laq.A00;
                            C2367Laq c2367Laq2 = new C2367Laq();
                            c2367Laq2.A01 = num;
                            c2367Laq2.A00 = j;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            map.put(str2, c2367Laq2);
                        }
                    }
                }
                break;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r2 = 1HI.A02;
                try {
                    if (this.A00 != 0) {
                        04M.A01(obj);
                    } else {
                        04M.A01(obj);
                        CloseFriendsConsumptionHelper closeFriendsConsumptionHelper = (CloseFriendsConsumptionHelper) 190.A03(165538);
                        FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                        M1L m1l = (M1L) this.A04;
                        String str3 = m1l.A01;
                        String str4 = m1l.A02;
                        String str5 = m1l.A00;
                        String str6 = this.A06;
                        this.A01 = null;
                        this.A00 = 1;
                        obj = closeFriendsConsumptionHelper.A8j(fbUserSession2, str3, str4, str5, str6, this);
                        if (obj == r2) {
                            return r2;
                        }
                    }
                    if (!001.A1V(obj)) {
                        FriendStatusViewerDelegate friendStatusViewerDelegate = (FriendStatusViewerDelegate) this.A02;
                        Object[] objArr = {this.A05};
                        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L;
                        if (statusViewerBottomSheetFragment != null && (context = statusViewerBottomSheetFragment.getContext()) != null) {
                            new FDSInstantFeedback(null, null, new C5072MgU(context.getString(2132020401, Arrays.copyOf(objArr, 1)), null), new 1PS(context, (1uG) null, (1Pk) null)).A00.A01();
                        }
                    } else {
                        FbUserSession fbUserSession3 = (FbUserSession) this.A03;
                        csz.A0q(fbUserSession3, 0);
                        0K2 r3 = 1Nf.A00(fbUserSession3).A5Z("close_friends_status_curation_event");
                        if (r3.isSampled()) {
                            r3.A7o(EnumC4238MHn.CF_ADD_MEMBER, "event");
                            r3.A7o(MHX.CONSUMPTION_BOTTOM_SHEET, "surface");
                            r3.A7o(MHK.ADD_TO_LIST, "variant");
                            r3.EAs();
                        }
                    }
                } catch (Exception e2) {
                    if (e2 instanceof CancellationException) {
                        throw e2;
                    }
                }
                break;
            default:
                1HI r4 = 1HI.A02;
                try {
                    if (this.A00 != 0) {
                        04M.A01(obj);
                    } else {
                        04M.A01(obj);
                        InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A04;
                        String str7 = this.A05;
                        MGZ mgz = (MGZ) this.A03;
                        5tF r1 = AbstractC1601L6u.A0N(interfaceC6707NSb);
                        SocialEntityProfileRemoteDataSource socialEntityProfileRemoteDataSource = new SocialEntityProfileRemoteDataSource();
                        socialEntityProfileRemoteDataSource.A01 = interfaceC6707NSb;
                        socialEntityProfileRemoteDataSource.A00 = r1;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = null;
                        this.A02 = null;
                        this.A00 = 1;
                        obj = socialEntityProfileRemoteDataSource.A01(mgz, str7, this);
                        if (obj == r4) {
                            return r4;
                        }
                    }
                    afsVarA1C = (afs) obj;
                } catch (Throwable th) {
                    afsVarA1C = 4HW.A1C(th);
                }
                afs afsVar = afsVarA1C instanceof 04K ? null : afsVarA1C;
                if (afsVar == null) {
                    MW5.A00.remove(this.A06);
                } else if (!(afsVar instanceof 8Jm)) {
                    if (!(afsVar instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    MW5.A00.remove(this.A06);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI0(Context context, FbUserSession fbUserSession, ThreadKey threadKey, GenAIPromptContextMetadata genAIPromptContextMetadata, String str, String str2, 5Bx r8) {
        super(2, r8);
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A02 = threadKey;
        this.A06 = str;
        this.A01 = genAIPromptContextMetadata;
        this.A05 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI0(FbUserSession fbUserSession, FriendStatusViewerDelegate friendStatusViewerDelegate, M1L m1l, String str, String str2, 5Bx r7) {
        super(2, r7);
        this.A03 = fbUserSession;
        this.A04 = m1l;
        this.A06 = str;
        this.A02 = friendStatusViewerDelegate;
        this.A05 = str2;
    }
}
