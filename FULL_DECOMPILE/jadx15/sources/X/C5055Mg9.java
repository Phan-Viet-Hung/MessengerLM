package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.rsys.metaaivoicestate.api.gen.Conversation;
import com.facebook.rsys.metaaivoicestate.api.gen.RelevantMessage;
import com.facebook.xapp.messaging.aibot.psi.model.PsiSearchMessage;
import com.facebook.xapp.messaging.aibot.psi.model.PsiSearchThread;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: renamed from: X.Mg9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5055Mg9 {
    public static final C5055Mg9 A00 = new C5055Mg9();

    public final ArrayList A00(FbUserSession fbUserSession, List list) {
        csz.A0n(fbUserSession);
        ArrayList arrayListA0z = 001.A0z();
        int offset = (int) (((long) TimeZone.getDefault().getOffset(new Date().getTime())) / 3600000);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PsiSearchThread psiSearchThread = (PsiSearchThread) it.next();
            ArrayList arrayListA0z2 = 001.A0z();
            for (PsiSearchMessage psiSearchMessage : psiSearchThread.A02) {
                int number = iKc.A0J.getNumber();
                String str = psiSearchMessage.A03;
                String str2 = psiSearchMessage.A06;
                String str3 = psiSearchMessage.A04;
                arrayListA0z2.add(new RelevantMessage(number, str, str2, csz.areEqual(str3, ((FbUserSessionImpl) fbUserSession).A00), 18k.A0E(psiSearchMessage.A01), offset, psiSearchMessage.A05, psiSearchMessage.A00, psiSearchMessage.A02, str3, true));
            }
            String str4 = psiSearchThread.A01;
            String str5 = psiSearchThread.A00;
            arrayListA0z.add(new Conversation(str4, str5, (String) QJb.A0x(psiSearchThread.A03), arrayListA0z2, csz.areEqual(str5, ((FbUserSessionImpl) fbUserSession).A00), true));
        }
        return arrayListA0z;
    }
}
