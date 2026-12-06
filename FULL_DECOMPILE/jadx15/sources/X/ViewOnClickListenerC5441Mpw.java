package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.zero.cms.ZeroCmsUtil;
import java.util.Objects;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mpw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnClickListenerC5441Mpw implements View.OnClickListener {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public ViewOnClickListenerC5441Mpw(Object obj, Object obj2, Object obj3, String str, int i) {
        this.$t = i;
        this.A02 = obj2;
        this.A01 = obj;
        this.A03 = str;
        this.A00 = obj3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05;
        String strA04;
        ZeroCmsUtil zeroCmsUtil;
        String string;
        String str;
        int i;
        String strA0j;
        4So r9;
        7HZ r7;
        int i2;
        int i3;
        if (this.$t != 0) {
            iA05 = 05s.A05(956161809);
            C2984Llk c2984Llk = (C2984Llk) this.A02;
            Integer num = c2984Llk.A03;
            Integer num2 = 0Rv.A01;
            19I.A0H((19I) this.A00);
            FbUserSession fbUserSession = c2984Llk.A00;
            ThreadKey threadKey = c2984Llk.A01;
            csz.A0q(fbUserSession, 0);
            if (num == num2) {
                strA0j = threadKey != null ? 18m.A0j(threadKey) : null;
                r9 = 5zE.A00(threadKey);
                r7 = null;
                i2 = Integer.MIN_VALUE;
                i3 = 79;
            } else {
                strA0j = threadKey != null ? 18m.A0j(threadKey) : null;
                r9 = 5zE.A00(threadKey);
                r7 = null;
                i2 = Integer.MIN_VALUE;
                i3 = 81;
            }
            7HZ r10 = r7;
            5zE.A04(r7, r7, r9, r10, fbUserSession, r7, r7, r7, r7, strA0j, r7, r7, r7, 0, i3, i2, i2);
            c2984Llk.A04.invoke();
            ((6jQ) 190.A03(66204)).A04(Fv3.A06(this.A01), 09E.A04(this.A03), fbUserSession, threadKey, 4uX.A0a, r10);
            i = 622752123;
        } else {
            iA05 = 05s.A05(2075430955);
            Uwe uwe = ((NCF) this.A00).A02.A01;
            0Jy r1 = uwe.A0D;
            r1.get();
            1Dh r6 = C5222Mk1.A00(uwe.A0S);
            if (r6 != null) {
                C5222Mk1 c5222Mk1 = (C5222Mk1) r1.get();
                c5222Mk1.A00.get();
                long jCurrentTimeMillis = System.currentTimeMillis();
                5jn r0 = 18n.A0E(c5222Mk1.A01);
                r0.FOv(r6, jCurrentTimeMillis);
                r0.commit();
                Uwe.A0C(uwe);
            }
            uwe.A0D.get();
            FbUserSession fbUserSession2 = (FbUserSession) this.A02;
            Context context = (Context) this.A01;
            CallerContext callerContext = Uwe.A0V;
            String str2 = this.A03;
            2LP r8 = new 2LP((1PS) null, (Function0) null, new 6Ht(uwe, fbUserSession2, str2, 1));
            1PS r5 = new 1PS(context);
            0Jy r11 = C5222Mk1.A02;
            String strA05 = ((ZeroCmsUtil) r11.get()).A04(fbUserSession2, "dismiss_banner_undo_snooze_action", context.getString(2132022605));
            C1822LGo c1822LGo = new C1822LGo(r5);
            if (Objects.equals(str2, "wifi_banner")) {
                zeroCmsUtil = (ZeroCmsUtil) r11.get();
                string = context.getString(2132022616);
                str = "dismiss_wifi_banner_snooze_instant_feedback_text";
            } else {
                if (Objects.equals(str2, "autoflex_paid_mode_banner")) {
                    zeroCmsUtil = (ZeroCmsUtil) r11.get();
                    string = context.getString(2132022604);
                    str = "dismiss_autoflex_data_banner_snooze_instant_feedback_text";
                } else {
                    strA04 = "";
                }
                csz.A0n(strA04);
                c1822LGo.A04.A02 = strA04;
                LGD lgd = new LGD(r5);
                csz.A0n(strA05);
                lgd.A0X(strA05);
                lgd.A0W(strA05);
                AbstractC5347Mmr.A0Y(lgd, c1822LGo, r8);
                AbstractC4862Mct.A01(callerContext, MXK.A01, c1822LGo, null, r5).A01();
                i = 1823752874;
            }
            strA04 = zeroCmsUtil.A04(fbUserSession2, str, string);
            csz.A0n(strA04);
            c1822LGo.A04.A02 = strA04;
            LGD lgd2 = new LGD(r5);
            csz.A0n(strA05);
            lgd2.A0X(strA05);
            lgd2.A0W(strA05);
            AbstractC5347Mmr.A0Y(lgd2, c1822LGo, r8);
            AbstractC4862Mct.A01(callerContext, MXK.A01, c1822LGo, null, r5).A01();
            i = 1823752874;
        }
        05s.A0B(i, iA05);
    }
}
