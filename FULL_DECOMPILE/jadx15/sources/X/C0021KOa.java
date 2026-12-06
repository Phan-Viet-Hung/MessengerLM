package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.creategroupwithmenuitem.CreateGroupWithMenuItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.datamodel.OmnipickerParam;

/* JADX INFO: renamed from: X.KOa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0021KOa implements InterfaceC0680Knt {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CreateGroupWithMenuItemImplementation A01;
    public final /* synthetic */ ThreadSummary A02;

    public C0021KOa(FbUserSession fbUserSession, CreateGroupWithMenuItemImplementation createGroupWithMenuItemImplementation, ThreadSummary threadSummary) {
        this.A02 = threadSummary;
        this.A01 = createGroupWithMenuItemImplementation;
        this.A00 = fbUserSession;
    }

    @Override // X.InterfaceC0680Knt
    public void ECJ() {
        ThreadKey threadKey = this.A02.A0e;
        boolean zA19 = threadKey.A19();
        PH6 ph6 = (PH6) 19I.A0F(this.A01.A01);
        OmnipickerParam omnipickerParamA03 = zA19 ? ph6.A03() : ph6.A04();
        37H r1 = (37H) 1DJ.A06(this.A00, 98851);
        JH9 jh9 = JH9.A03;
        62D r0 = omnipickerParamA03.A01;
        csz.A0a(r0);
        r1.A09(37H.A00(r0), jh9, OfK.A09, threadKey, (java.util.Map) null);
    }
}
