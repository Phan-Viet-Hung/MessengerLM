package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.quicksilver.toast.QuicksilverToastUtils$showCustomUpdateSentToast$1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mke, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5252Mke {
    public static final void A00(Context context, NS8 ns8, NS9 ns9, Vsx vsx, Runnable runnable) {
        if (vsx != null) {
            String strChY = vsx.ChY();
            String strBQo = vsx.BQo();
            String strBQw = vsx.BQw();
            if (strChY == null || strBQo == null || strBQw == null) {
                return;
            }
            19I r11 = 19H.A00(166175);
            1PS r7 = new 1PS(context, (1uG) null, (1Pk) null);
            MXK mxk = MXK.A01;
            C1822LGo c1822LGoA0D = AbstractC5347Mmr.A0D(r7, strChY);
            C1845LHy c1845LHy = new C1845LHy(r7);
            c1845LHy.A00 = EnumC4114MCj.A02;
            c1845LHy.A0X(ady.ACP);
            c1822LGoA0D.A02 = C5210Mjm.A01(c1845LHy);
            LGD lgd = new LGD(r7);
            lgd.A05 = strBQo;
            lgd.A0W(strBQo);
            AbstractC5347Mmr.A0Y(lgd, c1822LGoA0D, new 2LP((1PS) null, (Function0) null, new C6603NOa(context, r11, runnable, strBQw, 2)));
            AbstractC4862Mct.A00(CallerContext.A0A("QuicksilverToastUtils"), mxk, c1822LGoA0D, ns8, ns9, r7, null).A01();
        }
    }

    public static final void A01(Context context, Runnable runnable, String str, String str2, String str3) {
        C5210Mjm c5210MjmA02;
        csz.A0n(context);
        csz.A0o(str);
        1PS r8 = new 1PS(context, (1uG) null, (1Pk) null);
        MXK mxk = MXK.A01;
        C1822LGo c1822LGoA0D = AbstractC5347Mmr.A0D(r8, str);
        MWO mwoA00 = null;
        if (str3 != null) {
            LI2 li2 = new LI2(r8);
            EnumC4154MDx enumC4154MDx = EnumC4154MDx.A02;
            li2.A01 = enumC4154MDx;
            li2.A00 = Uri.EMPTY;
            li2.A00 = 09E.A04(str3);
            li2.A01 = enumC4154MDx;
            c5210MjmA02 = C5210Mjm.A02(li2);
        } else {
            c5210MjmA02 = null;
        }
        c1822LGoA0D.A02 = c5210MjmA02;
        if (str2 != null && runnable != null) {
            LGD lgd = new LGD(r8);
            lgd.A05 = str2;
            lgd.A0W(str2);
            ((AbstractC1825LGr) lgd).A03 = new 2LP((1PS) null, (Function0) null, C6611NOi.A03(runnable, 143));
            mwoA00 = MWO.A00(lgd);
        }
        c1822LGoA0D.A03 = mwoA00;
        AbstractC4862Mct.A00(CallerContext.A0A("QuicksilverToastUtils"), mxk, c1822LGoA0D, null, null, r8, null).A01();
    }

    public static final void A02(FbUserSession fbUserSession, 8M6 r17, String str, String str2, String str3, String str4, Function0 function0, boolean z) {
        Activity activityA0D;
        String string;
        RunnableC6340NBp runnableC6340NBp;
        18n.A19(fbUserSession, r17);
        if (!18k.A1Y(1B2.A09(), 36316499704294011L) || (activityA0D = ANS.A0I().A0D()) == null || activityA0D.isFinishing()) {
            return;
        }
        String strA0x = str != null ? 4HW.A0x(activityA0D, str, 2132024250) : activityA0D.getString(2132024249);
        if (18k.A1Y(1B2.A09(), 36316499703114352L)) {
            string = activityA0D.getString(2132024248);
            runnableC6340NBp = new RunnableC6340NBp(fbUserSession, str3, str4, function0, z);
        } else {
            string = null;
            runnableC6340NBp = null;
        }
        1G9.A06(1EX.A02(), new QuicksilverToastUtils$showCustomUpdateSentToast$1(activityA0D, fbUserSession, runnableC6340NBp, str3, str4, strA0x, string, str2, null, z), 1EX.A08());
    }

    public static final void A03(FbUserSession fbUserSession, String str, String str2, String str3, boolean z) {
        2Or r2 = new 2Or(1Nf.A00(fbUserSession).A5Z(18j.A00(183)), 113);
        if (((0dB) r2).A00.isSampled()) {
            r2.A0F("custom_update_event", str);
            r2.A0F("game_id", str2);
            r2.A0F("session_id", str3);
            r2.A0D("is_e2ee", Boolean.valueOf(z));
            r2.EAs();
        }
    }
}
