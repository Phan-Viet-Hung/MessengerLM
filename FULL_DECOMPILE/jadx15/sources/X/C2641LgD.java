package X;

import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LgD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2641LgD extends 1NX {
    public LDH A00;

    public 1Jx render(2Gk r55) {
        int size;
        List<MetaAIPsiConversationModel> listA00;
        csz.A0q(r55, 0);
        LDH ldh = this.A00;
        MetaAIPsiQueryModel metaAIPsiQueryModel = (MetaAIPsiQueryModel) ldh.A04.getValue();
        20X r9 = 1Rt.A02;
        1Rt r44 = 2H1.A06(2H1.A02(2H1.A0U(r9, Fv5.A0m())), 50.0f);
        ArrayList arrayListA0z = 001.A0z();
        1Rt r34 = 2QL.A0Q(r9, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        List list = metaAIPsiQueryModel.A02;
        if (list != null) {
            Iterator it = list.iterator();
            size = 0;
            while (it.hasNext()) {
                size += ((MetaAIPsiConversationModel) it.next()).A02.size();
            }
        } else {
            size = 0;
        }
        1Rt r14 = Fv6.A0M(r9, 2J6.A0M());
        Integer numValueOf = Integer.valueOf(size);
        String str = metaAIPsiQueryModel.A00;
        if (str == null) {
            str = "";
        }
        String strA0y = Fv5.A0y(r55, numValueOf, str, 2132035653);
        arrayListA0z2.add(new C3489Ltt(null, null, r14, 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A0D, GqK.A00, strA0y, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        if (list == null || (listA00 = NCK.A00(list, 20)) == null) {
            listA00 = QJa.A00;
        }
        for (MetaAIPsiConversationModel metaAIPsiConversationModel : listA00) {
            String str2 = metaAIPsiConversationModel.A00;
            String strA0J = 2ZT.A0J(r55, 7Bs.A0i(metaAIPsiConversationModel.A02), 2132035656);
            List list2 = metaAIPsiConversationModel.A01;
            C6570NMs c6570NMsA00 = C6570NMs.A00(metaAIPsiConversationModel, this, 145);
            C3321LrB c3321LrB = new C3321LrB();
            c3321LrB.A00 = str2;
            c3321LrB.A01 = strA0J;
            c3321LrB.A02 = list2;
            c3321LrB.A03 = c6570NMsA00;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3321LrB);
        }
        arrayListA0z.add(new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        if (ldh.A06) {
            1Rt r2 = AbstractC5321MmQ.A05(null, Fv6.A0u(21), 1S9.A06(2J6.A09()));
            C6563NMl c6563NMlA03 = C6563NMl.A03(this, 78);
            C3245Lpx c3245Lpx = new C3245Lpx();
            c3245Lpx.A00 = r2;
            c3245Lpx.A01 = c6563NMlA03;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3245Lpx);
        }
        return new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
