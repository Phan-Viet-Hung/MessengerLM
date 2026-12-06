package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.notify.mute.MuteNotificationHelper;

/* JADX INFO: renamed from: X.KPe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0051KPe implements InterfaceC0805Kpv {
    public Context A00;
    public FbUserSession A01;
    public 19I A02;
    public 19I A03;
    public 19I A04;
    public 19I A05;
    public JtK A06;
    public 0V3 A07;

    @Override // X.InterfaceC0805Kpv
    public void onClick(View view) {
        JtK jtK = this.A06;
        ThreadKey threadKeyA00 = jtK.A00();
        J3v j3v = jtK.A01;
        ThreadSummary threadSummary = j3v.A04;
        1CW r3 = threadSummary != null ? threadSummary.A10 : null;
        1rX r0 = HqC.A0e(this.A05);
        FbUserSession fbUserSession = this.A01;
        if (r0.A03(fbUserSession, threadKeyA00).A03()) {
            jtK.A00 = 0Rv.A0N;
            jtK.A01(JEJ.A02);
            return;
        }
        1rU r1 = (1rU) this.A07.getValue();
        JEZ jez = JEZ.A09;
        csz.A0n(fbUserSession);
        19I.A0H(r1.A01);
        MuteNotificationHelper muteNotificationHelper = new MuteNotificationHelper(0ZN.A00());
        ((JpO) 19I.A0F(muteNotificationHelper.A0A)).A00(fbUserSession, threadKeyA00, (KOY) null, jez, JEJ.A02, 18l.A0f(), 001.A1W(r3, 1CW.A09));
        MuteNotificationHelper.A03(fbUserSession, threadKeyA00, (KOY) null, muteNotificationHelper);
        19I.A0H(this.A02);
        if (18k.A1Y(18l.A0M(fbUserSession), 72341079059800010L)) {
            ((Jt1) 19I.A0F(this.A03)).A01(threadKeyA00, (String) null, 28L, false);
        }
        j3v.A1q();
    }
}
