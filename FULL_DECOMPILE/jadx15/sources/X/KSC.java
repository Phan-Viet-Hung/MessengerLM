package X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.odinusecases.metaai.psi.m4a.M4APSIAppJob;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSC implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 19I A01;
    public final /* synthetic */ 4qS A02;
    public final /* synthetic */ M4APSIAppJob A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ boolean A05;

    public KSC(19I r1, 4qS r2, M4APSIAppJob m4APSIAppJob, List list, int i, boolean z) {
        this.A02 = r2;
        this.A00 = i;
        this.A03 = m4APSIAppJob;
        this.A05 = z;
        this.A04 = list;
        this.A01 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        JQa jQa = (JQa) obj;
        Number number = jQa.A01;
        List list = jQa.A03;
        if (number == null || list == null || list.isEmpty()) {
            return;
        }
        4qS r3 = this.A02;
        MailboxFutureImpl mailboxFutureImplA02 = new 82X(r3).A02();
        int i = this.A00;
        M4APSIAppJob m4APSIAppJob = this.A03;
        boolean z = this.A05;
        mailboxFutureImplA02.A9g(new S6B(this.A01, r3, m4APSIAppJob, number, list, this.A04, i, z));
    }
}
