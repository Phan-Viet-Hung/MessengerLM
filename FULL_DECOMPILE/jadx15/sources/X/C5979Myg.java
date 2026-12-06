package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.sharedinterfaces.gemstone.logging.GemstoneLoggingData;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;

/* JADX INFO: renamed from: X.Myg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5979Myg implements Hna {
    public FbUserSession A00;
    public ThreadKey A01;

    public void Eoz(1PS r4, 5Du r5, H8b h8b, BFb bFb) {
        String str;
        csz.A0n(r4);
        csz.A0f(bFb);
        BotResponseMetadata botResponseMetadataCHL = bFb.BTQ().CHL(5AC.A00);
        if (botResponseMetadataCHL == null || (str = botResponseMetadataCHL.A0F) == null) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        csz.A0o(fbUserSession);
        JW7.A00(fbUserSession, r4, str, "BOT_FEEDBACK_POSITIVE");
    }

    public /* synthetic */ void Ep1(View view, 1PS r2, 5Du r3, H8b h8b, BFb bFb) {
        6bS.A00(r2, r3, h8b, this, bFb);
    }

    public void Ep3(FbUserSession fbUserSession, 1PS r8, BFb bFb) {
        EnumC4241MHq enumC4241MHqValueOf;
        csz.A0n(fbUserSession);
        csz.A0o(r8);
        GemstoneLoggingData gemstoneLoggingDataA00 = MR6.A00();
        MWV mwv = (MWV) 18n.A0Q(r8.A0B, 131351);
        0K2 r2 = 1Nf.A00(fbUserSession).A5Z("dating_genai_matchmaker_thread_message_actions_vpv");
        if (r2.isSampled()) {
            2HS r3 = (2HS) 1DJ.A06(fbUserSession, 65621);
            r2.A9w(18j.A00(93), gemstoneLoggingDataA00.A00);
            String strA0A = r3.A0A();
            if (strA0A == null) {
                strA0A = "";
            }
            r2.A9w(ANQ.A00(16), strA0A);
            r2.A9w(18j.A00(3034), "");
            try {
                enumC4241MHqValueOf = EnumC4241MHq.valueOf("MESSAGE_THREAD_VIEW");
            } catch (IllegalArgumentException unused) {
                enumC4241MHqValueOf = EnumC4241MHq.A01;
            }
            r2.A7o(enumC4241MHqValueOf, css.A00(201));
            r2.A9w(18j.A00(3193), gemstoneLoggingDataA00.A03);
            r2.A9w(000.A00(257), "");
            18l.A1N(mwv.A00);
            r2.A9w(4HV.A00(336), "");
            r2.EAs();
        }
    }
}
