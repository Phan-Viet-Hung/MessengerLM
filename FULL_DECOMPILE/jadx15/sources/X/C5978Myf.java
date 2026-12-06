package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.bottomsheet.FDSBottomSheet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Myf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5978Myf implements Hna {
    public FbUserSession A00;
    public ThreadKey A01;

    public void Eoz(1PS r27, 5Du r28, H8b h8b, BFb bFb) {
        String str;
        boolean zA1T = 18m.A1T(r27, bFb);
        6Bf r4 = bFb.BTQ();
        BotResponseMetadata botResponseMetadataCHL = r4.CHL(5AC.A00);
        if (botResponseMetadataCHL == null || (str = botResponseMetadataCHL.A0F) == null) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        csz.A0q(fbUserSession, 1);
        Context context = r27.A0B;
        Activity activityA00 = 09Y.A00(context);
        if (activityA00 == null) {
            new 5FK(fbUserSession, context).A00(this.A01, new AiBotFeedbackParams(0Rv.A15, str, r4.CD4().A0B, r4.getId(), zA1T), true);
            return;
        }
        MWU mwu = (MWU) 1FV.A01(context, 116179);
        NON non = new NON(fbUserSession, r27, str, 1);
        FDSBottomSheet fDSBottomSheet = mwu.A00;
        if (fDSBottomSheet != null) {
            fDSBottomSheet.A02();
        }
        mwu.A00 = null;
        String string = activityA00.getString(2132024354);
        1uG r1 = r27.A03;
        04s r6 = 04s.A00(r1.A01).A00;
        boolean z = r1.A02;
        1Pa r0 = r1.A00;
        csz.A0q(r6, zA1T ? 1 : 0);
        1PS r3 = new 1PS(context, new 1uG(r0, r6, z), r27.A06);
        ady adyVar = ady.A5r;
        String string2 = activityA00.getString(2132024436);
        C6610NOh c6610NOhA03 = C6610NOh.A03(mwu, 120);
        Integer num = 0Rv.A00;
        EnumC4125MCu enumC4125MCu = EnumC4125MCu.A02;
        EnumC4250MHz enumC4250MHz = EnumC4250MHz.FILLED;
        C2435Lbw c2435Lbw = new C2435Lbw();
        c2435Lbw.A00 = adyVar;
        c2435Lbw.A04 = string2;
        c2435Lbw.A05 = c6610NOhA03;
        c2435Lbw.A03 = num;
        c2435Lbw.A02 = enumC4125MCu;
        c2435Lbw.A01 = enumC4250MHz;
        c2435Lbw.A06 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MY4 my4 = new MY4(c2435Lbw, string, zA1T);
        C6616NOn c6616NOnA02 = C6616NOn.A02(non, mwu, 28);
        C2618Lfp c2618Lfp = new C2618Lfp();
        c2618Lfp.A00 = c6616NOnA02;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        FDSBottomSheet fDSBottomSheet2 = new FDSBottomSheet(activityA00, null, my4, c2618Lfp, r3, 0Rv.A01, null, string, C6610NOh.A03(mwu, 121), null, zA1T ? 1 : 0, zA1T, zA1T);
        mwu.A00 = fDSBottomSheet2;
        fDSBottomSheet2.A04();
    }

    public /* synthetic */ void Ep1(View view, 1PS r2, 5Du r3, H8b h8b, BFb bFb) {
        6bS.A00(r2, r3, h8b, this, bFb);
    }

    public /* synthetic */ void Ep3(FbUserSession fbUserSession, 1PS r2, BFb bFb) {
    }
}
