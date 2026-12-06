package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.plugins.threadviewbutton.joincall.implementation.JoinCallButtonImplementation;
import com.facebook.messaging.rtc.plugins.threadviewbutton.voip.implementation.VoipButtonImplementation;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* JADX INFO: renamed from: X.KWy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0248KWy implements 78N {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C0248KWy(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005c  */
    public void EQv(View view, String str, int i) {
        boolean z;
        if (this.$t != 0) {
            csz.A0q(view, 1);
            VoipButtonImplementation voipButtonImplementation = (VoipButtonImplementation) this.A01;
            19I.A0H(voipButtonImplementation.A05);
            FbUserSession fbUserSession = voipButtonImplementation.A02;
            C6b.A00(fbUserSession, 0Rv.A15, "Thread", voipButtonImplementation.A0G);
            B2t.A01(view);
            ThreadKey threadKey = voipButtonImplementation.A0D;
            if (threadKey.A1b()) {
                ThreadSummary threadSummary = voipButtonImplementation.A0F.A03;
                if (threadSummary == null) {
                    0sS.A0E(000.A00(233), ANQ.A00(205));
                } else {
                    Context context = voipButtonImplementation.A00;
                    if (!1WZ.A00(context)) {
                        z = 1yw.A00(context);
                    }
                    boolean zA01 = Bmx.A01(threadSummary);
                    19I.A0H(voipButtonImplementation.A06);
                    String strA01 = Hro.A01(((2jR) 19I.A0F(voipButtonImplementation.A0B)).A01(fbUserSession, threadSummary), false, z, zA01);
                    PGU pgu = (PGU) 19I.A0F(voipButtonImplementation.A0A);
                    NavigationTrigger navigationTrigger = voipButtonImplementation.A0E;
                    pgu.A02(context, fbUserSession, threadKey, threadSummary, (String) null, strA01, 7Bt.A0v(navigationTrigger), false);
                    19I.A0H(voipButtonImplementation.A04);
                    BHO.A00(fbUserSession, navigationTrigger, threadKey.A02, true, false);
                }
            }
        } else {
            csz.A0q(view, 1);
            B2t.A01(view);
            JoinCallButtonImplementation joinCallButtonImplementation = (JoinCallButtonImplementation) this.A01;
            if (i != 16) {
                if (i == 25) {
                    19I.A0H(joinCallButtonImplementation.A03);
                    FbUserSession fbUserSession2 = joinCallButtonImplementation.A01;
                    C6b.A00(fbUserSession2, 0Rv.A1G, "Thread", joinCallButtonImplementation.A0C);
                    if (joinCallButtonImplementation.A08.A1b()) {
                        JoinCallButtonImplementation.A00(joinCallButtonImplementation, true);
                    } else {
                        ((7o0) 19I.A0F(joinCallButtonImplementation.A05)).A0J(fbUserSession2, false, BUL.A08.sourceName);
                    }
                }
            } else if (joinCallButtonImplementation.A08.A1b()) {
                JoinCallButtonImplementation.A00(joinCallButtonImplementation, false);
            } else {
                ((7o0) 19I.A0F(joinCallButtonImplementation.A05)).A0J(joinCallButtonImplementation.A01, false, BUL.A08.sourceName);
            }
        }
        ((78N) this.A00).EQv(view, str, i);
    }

    public /* synthetic */ void EQw() {
    }

    public /* synthetic */ void ERB(View view, String str, String str2, int i) {
        csz.A0f(view);
        EQv(view, str, i);
    }

    public void EnI(View view, int i) {
    }
}
