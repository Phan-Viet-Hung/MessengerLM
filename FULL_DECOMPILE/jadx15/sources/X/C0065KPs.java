package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* JADX INFO: renamed from: X.KPs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0065KPs implements InterfaceC0805Kpv {
    public final Context A00;
    public final 19I A01;
    public final 0V3 A02;
    public final FbUserSession A03;
    public final ThreadSummary A04;
    public final JtK A05;

    public C0065KPs(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, JtK jtK) {
        csz.A0n(context);
        csz.A0f(jtK);
        this.A00 = context;
        this.A03 = fbUserSession;
        this.A05 = jtK;
        this.A04 = threadSummary;
        this.A02 = HqO.A0F(this, 72);
        this.A01 = HqB.A0B();
    }

    @Override // X.InterfaceC0805Kpv
    public void onClick(View view) {
        JEJ jej;
        JtK jtK = this.A05;
        ThreadKey threadKeyA00 = jtK.A00();
        0MK r7 = this.A01.A00;
        1rX r0 = (1rX) r7.get();
        FbUserSession fbUserSession = this.A03;
        ThreadSummary threadSummary = this.A04;
        boolean zA0F = r0.A0F(fbUserSession, threadSummary);
        boolean zA1K = threadKeyA00.A1K();
        boolean z = true;
        1rX r1 = (1rX) r7.get();
        boolean zA0o = zA1K ? 002.A0o(r1.A0G(fbUserSession, threadSummary) ? 1 : 0) : r1.A04(threadKeyA00).A03();
        boolean zA03 = ((1rX) r7.get()).A03(fbUserSession, threadKeyA00).A03();
        if (!zA0o && !zA03) {
            z = false;
        }
        if (zA0F) {
            zA0o = z;
            jej = JEJ.A04;
        } else {
            jej = JEJ.A03;
        }
        if (zA0o) {
            jtK.A00 = 0Rv.A01;
            jtK.A01(jej);
        } else {
            ((K1v) this.A02.getValue()).A01(fbUserSession, jtK.A00(), threadSummary, jej);
            jtK.A01.A1q();
        }
    }
}
