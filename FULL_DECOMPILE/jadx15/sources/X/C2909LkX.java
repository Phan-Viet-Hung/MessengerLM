package X;

import com.facebook.rsys.metaaivoicestate.api.gen.Conversation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LkX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2909LkX extends 1NX {
    public MOB A00;
    public Function0 A01;
    public Function1 A02;
    public boolean A03;

    public 1Jx render(2Gk r21) {
        List listA1S = null;
        C4814Mc6 c4814Mc6 = null;
        1Rt r9 = 2H1.A0I(Fv3.A0S(r21, 0), Fv5.A0o());
        ArrayList arrayListA0z = 001.A0z();
        if (this.A03) {
            List list = this.A00.A01;
            ArrayList arrayListA02 = 39B.A02(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA02.add(((Conversation) it.next()).conversationProfilePicUrls);
            }
            listA1S = QJb.A1S(arrayListA02, 3);
        } else {
            String strA0I = 2ZT.A0I(r21, this.A00.A02 ? 2132035664 : 2132035657);
            c4814Mc6 = new C4814Mc6();
            c4814Mc6.A05 = strA0I;
            c4814Mc6.A01 = null;
            c4814Mc6.A02 = null;
            c4814Mc6.A03 = null;
            c4814Mc6.A04 = null;
            c4814Mc6.A00 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C6568NMq c6568NMqA01 = C6568NMq.A01(r21, this, 88);
        C5309Mm7 c5309Mm7A17 = Fv8.A17();
        C3568LvB c3568LvB = new C3568LvB();
        c3568LvB.A06 = null;
        c3568LvB.A05 = null;
        c3568LvB.A09 = c5309Mm7A17;
        c3568LvB.A08 = null;
        c3568LvB.A03 = c4814Mc6;
        c3568LvB.A04 = listA1S;
        c3568LvB.A01 = null;
        c3568LvB.A00 = null;
        c3568LvB.A07 = c6568NMqA01;
        c3568LvB.A0A = null;
        c3568LvB.A02 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3568LvB);
        return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
