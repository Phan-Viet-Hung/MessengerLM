package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.linkhandling.logger.model.DeepLinkLauncherSource;
import com.facebook.messaging.messengerkids.plugins.core.mesettings.MessengerKidsProfileSetting;
import com.facebook.messaging.usernamesetting.plugins.mesetting.usernamesetting.UsernameSettingImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* JADX INFO: renamed from: X.KPt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0066KPt implements InterfaceC0805Kpv {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C0066KPt(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.$t = i;
        this.A04 = obj4;
        this.A01 = obj;
        this.A02 = obj3;
        this.A03 = obj2;
        this.A00 = obj5;
    }

    @Override // X.InterfaceC0805Kpv
    public void onClick(View view) {
        if (this.$t == 0) {
            Intent intentA0D = 4HW.A0D();
            intentA0D.setAction("android.intent.action.VIEW");
            intentA0D.addFlags(335544320);
            JuR juR = (JuR) this.A02;
            String strA00 = juR.A00();
            String strA0y = 0SF.A0y("fb://neo/fallback?target=profile", "&fbid=", strA00, "&referrer=android_messenger_me_tab");
            MessengerKidsProfileSetting messengerKidsProfileSetting = (MessengerKidsProfileSetting) this.A04;
            19I.A0H(messengerKidsProfileSetting.A04);
            FbUserSession fbUserSession = messengerKidsProfileSetting.A02;
            int i = juR.A00;
            0K2 r6 = 1Nf.A00(fbUserSession).A5Z("mk_messenger_me_tab");
            if (r6.isSampled()) {
                r6.A9w("action", "mk_kid_tapped");
                r6.A8A("badge_count", Integer.valueOf(i));
                r6.A9w("kid_id", strA00);
                r6.EAs();
            }
            JuR juR2 = new JuR(juR.A01, juR.A02, juR.A03, 18k.A11(juR.A04), 0);
            List list = (List) this.A01;
            int iIndexOf = list.indexOf(juR);
            list.remove(juR);
            list.add(iIndexOf, juR2);
            ((JRp) 1DJ.A06(fbUserSession, 115925)).A04 = list;
            ((InterfaceC0677Knq) this.A03).G4Y();
            Uri uriA0G = 4HW.A0G(strA0y);
            b8x b8xVarA0S = HqC.A0S(fbUserSession);
            Context context = (Context) this.A00;
            Intent data = intentA0D.setData(uriA0G);
            csz.A0a(data);
            Uri uri = Uri.parse("https://m.facebook.com/neo/fallback");
            csz.A0a(uri);
            Qmm qmmA01 = Qmm.A01(data, uri);
            DeepLinkLauncherSource deepLinkLauncherSource = DeepLinkLauncherSource.A0q;
            b6y b6yVar = new b6y();
            b6yVar.A06 = "MessengerKidsProfileSetting#getChildRowClickListener:1#onClick:1";
            HqD.A1I(b6yVar, S20.A00);
            Fv4.A0t(context, b6yVar, b8xVarA0S, deepLinkLauncherSource, qmmA01);
            return;
        }
        UsernameSettingImplementation usernameSettingImplementation = (UsernameSettingImplementation) this.A04;
        Context context2 = (Context) this.A01;
        FbUserSessionImpl fbUserSessionImpl = (FbUserSession) this.A02;
        0YG r4 = (0YG) this.A03;
        MigColorScheme migColorScheme = (MigColorScheme) this.A00;
        JL8 jl8 = (JL8) 1DJ.A06(fbUserSessionImpl, 115512);
        19I.A0H(usernameSettingImplementation.A02);
        K2T.A00(fbUserSessionImpl, "Username");
        String str = fbUserSessionImpl.A00;
        csz.A0o(str);
        2bI r1 = 2bI.A05;
        2bL r13 = 2bL.A0M;
        2bM r3 = 2bM.A0p;
        2bQ r12 = 2bQ.A07;
        Long lA1S = Skh.A1S(str);
        2lG r10 = 2lG.A27;
        2Or r9 = 7Br.A0J(1Nf.A00(jl8.A00).A5Z(18j.A00(913)), 192);
        if (0K2.A00(r9)) {
            r9.A0B(r1, "event_type");
            HyV hyV = new HyV();
            HqD.A19(r13, r3, hyV);
            HqA.A1A((07b) null, hyV);
            r9.A0C(hyV, "surface");
            HyX hyX = new HyX();
            hyX.A01(r12, "type");
            HyY hyY = new HyY();
            hyY.A06("id", lA1S);
            hyX.A02(hyY, "user");
            HyW hyW = new HyW();
            hyW.A01(r10, "type");
            hyX.A02(hyW, "button");
            r9.A0C(hyX, "target");
            r9.EAs();
        }
        ((OoY) 1DJ.A06(fbUserSessionImpl, 148829)).A00();
        PA6 pa6 = new PA6(context2, r4, fbUserSessionImpl, migColorScheme);
        usernameSettingImplementation.A00 = pa6;
        pa6.A00(fbUserSessionImpl);
    }
}
