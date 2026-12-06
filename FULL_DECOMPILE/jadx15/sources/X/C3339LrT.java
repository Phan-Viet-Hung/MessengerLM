package X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LrT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3339LrT extends 1NX {
    public static final long A04;
    public static final long A05;
    public static final long A06;
    public static final long A07 = 2J6.A0H();
    public static final long A08;
    public static final long A09;
    public emx A00;
    public Integer A01;
    public List A02;
    public Function1 A03;

    static {
        long jA0E = 2J6.A0E();
        A06 = jA0E;
        A09 = 2J6.A0d(52);
        A04 = jA0E;
        A05 = 2J6.A09();
        A08 = 2J6.A0d(200);
    }

    public 1Jx render(2Gk r21) {
        csz.A0q(r21, 0);
        List list = this.A02;
        if (list.isEmpty()) {
            return null;
        }
        if (list.size() != 1) {
            return AP1.A02(r21, Fv6.A0L(1Rt.A02, 1S9.A04(A07, -1)), new NOK(this, Math.max(r21.Fzs(A08), (AbstractC1603L6w.A04(r21) - r21.Fzs(A06)) - r21.Fzs(A09)), 2), 2J6.A0d(-1));
        }
        1Rt r10 = Fv6.A0e(2H1.A0H(1Rt.A02, 1S9.A06(1S9.A04(A07, -1))), 1S9.A06(A06), A05);
        ArrayList arrayListA0z = 001.A0z();
        long j = C3403LsV.A07;
        emx emxVar = this.A00;
        ContactEntryModel contactEntryModel = (ContactEntryModel) list.get(0);
        Integer num = this.A01;
        C6557NMf c6557NMfA02 = C6557NMf.A02(this, 44);
        String strA0V = 0SF.A0V("autofill-contact-card-fill-button-", 0);
        String strA0V2 = 0SF.A0V("autofill-contact-card-", 0);
        18m.A0r(1, emxVar, contactEntryModel, num);
        C3403LsV c3403LsV = new C3403LsV();
        c3403LsV.A01 = emxVar;
        c3403LsV.A00 = contactEntryModel;
        c3403LsV.A03 = num;
        c3403LsV.A06 = c6557NMfA02;
        c3403LsV.A05 = strA0V;
        c3403LsV.A04 = strA0V2;
        c3403LsV.A02 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3403LsV);
        return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
