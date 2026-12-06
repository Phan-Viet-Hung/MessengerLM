package X;

import android.content.Context;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.LqK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3268LqK extends 1NX {
    public final ContactEntryModel A00;
    public final emx A01;
    public final boolean A02;

    public C3268LqK(ContactEntryModel contactEntryModel, emx emxVar, Integer num, boolean z) {
        18m.A1A(emxVar, contactEntryModel, num);
        this.A01 = emxVar;
        this.A00 = contactEntryModel;
        this.A02 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r40) throws 0Up {
        int i;
        1P0 r0;
        csz.A0q(r40, 0);
        emx emxVar = this.A01;
        ContactEntryModel contactEntryModel = this.A00;
        02y r1 = MQZ.A00(contactEntryModel.A00, emxVar);
        String str = (String) r1.first;
        String str2 = (String) r1.second;
        List list = emxVar.A0H.A0B.A01;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    r0 = null;
                    break;
                }
                if (((ContactEntryModel) it.next()).A02 == 7V2.A02) {
                    1PS r15 = r40.A0D;
                    int iOrdinal = contactEntryModel.A02.ordinal();
                    if (iOrdinal == 0) {
                        i = 2132541668;
                    } else {
                        if (iOrdinal != 1) {
                            throw 18k.A1A();
                        }
                        i = 2132672706;
                    }
                    long jA0H = 2J6.A0H();
                    r0 = C5329MmZ.A05(emxVar, r15, null, i, jA0H, jA0H);
                    break;
                }
            }
        } else {
            r0 = null;
            break;
        }
        20X r26 = 1Rt.A02;
        1S9 r27 = Fv5.A0u();
        ArrayList arrayListA0v = ANS.A0v(r0);
        1Rt r29 = 2QL.A01(r26);
        2JS r33 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        1Rt r16 = 2QL.A03(r26);
        ArrayList arrayListA0z2 = 001.A0z();
        long jA03 = 2J6.A03();
        C4850Mch c4850Mch = emxVar.A0O;
        1js r9 = 1js.A1h;
        int iA00 = C4850Mch.A00(c4850Mch, r9);
        boolean z = this.A02;
        1PS r2 = r40.A0D;
        arrayListA0z2.add(8hY.A0D(z ? AbstractC1602L6v.A0N(r2.A0B, 4MF.A01(r2), MEL.HEADLINE3) : c4850Mch.A03(r2), r40, str, iA00, jA03));
        arrayListA0z.add(new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        1Rt r17 = 2QL.A03(r26);
        ArrayList arrayListA0z3 = 001.A0z();
        Iterator it2 = 39F.A0D(str2, "\n", 0).iterator();
        while (it2.hasNext()) {
            String strA0n = 001.A0n(it2);
            long jA05 = 2J6.A05();
            int iA01 = z ? C4850Mch.A00(c4850Mch, r9) : C4850Mch.A00(c4850Mch, 1js.A2C);
            Context context = r2.A0B;
            4MF r4 = 4MF.A01(r2);
            arrayListA0z3.add(8hY.A0D(z ? AbstractC1602L6v.A0M(context, r4, MEL.BODY2) : AbstractC1602L6v.A0M(context, r4, MEL.BODY4), r40, strA0n, iA01, jA05));
        }
        arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0v.add(new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, r33, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        return new 2JV(r26, r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0v, false);
    }
}
