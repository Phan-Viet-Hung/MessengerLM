package X;

import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.psi.model.MetaAiPsiMessageModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LkG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2892LkG extends 1NX {
    public MetaAIPsiConversationModel A00;
    public LDH A01;
    public String A02;
    public boolean A03;

    public 1Jx render(2Gk r89) {
        1PS r3 = Fv3.A0N(r89);
        Object objA0L = r3.A0L(NS1.class);
        if (objA0L == null) {
            throw 001.A0P();
        }
        InterfaceC7005Nba interfaceC7005NbaA00 = C5205Mjh.A00((NS1) objA0L);
        20X r10 = 1Rt.A02;
        1Rt r78 = 2H1.A06(2H1.A02(r10), 50.0f);
        ArrayList arrayListA0z = 001.A0z();
        long jA0c = 2J6.A0c(16.0f);
        1Rt r2 = 2H1.A0U(r10, 1S9.A06(jA0c));
        boolean z = this.A03;
        1Rt r25 = Fv6.A0S(r2, Double.doubleToRawLongBits(z ? interfaceC7005NbaA00.FuR(MGW.A07) + 16.0f : 0.0d));
        long jA07 = ANS.A07();
        6C6 r20 = 8et.A0U;
        04s r0 = r3.A03.A01;
        XTE xte = r0.A06;
        boolean z2 = r0.A0O;
        boolean z3 = r0.A0g;
        Integer num = 0Rv.A00;
        8ek r4 = Fv3.A0b(r3);
        1Rt r58 = Fv6.A0M(r10, 2J6.A0M());
        MetaAIPsiConversationModel metaAIPsiConversationModel = this.A00;
        List<MetaAiPsiMessageModel> list = metaAIPsiConversationModel.A02;
        8ek.A02(new C3489Ltt(null, null, r58, 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A0D, GqK.A00, 2ZT.A0K(r4, new Object[]{7Bs.A0i(list), metaAIPsiConversationModel.A00, this.A02}, 2132035652), null, null, null, null, null, 0, 0, 0, false, false, false, false), r4, 4HV.A00(393));
        for (MetaAiPsiMessageModel metaAiPsiMessageModel : list) {
            String str = metaAiPsiMessageModel.A00;
            C2640LgC c2640LgC = new C2640LgC();
            c2640LgC.A00 = metaAiPsiMessageModel;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            8ek.A02(c2640LgC, r4, str);
        }
        arrayListA0z.add(new 8er(r20, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r25, (2rI) null, (5pK) null, 9Pv.A09(r3, xte, AbstractC1600L6t.A08(r3.A0E, 1, jA07), z2, z3), r4.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
        if (z) {
            1Rt r45 = 20Y.A0G(Fv6.A0h(AbstractC1603L6w.A0I(2QL.A06(r10), jA07), 1S9.A06(jA0c), Fv5.A0t(), jA0c), interfaceC7005NbaA00.AYS(MGY.A1t, AbstractC5253Mkf.A03(r89)));
            ArrayList arrayListA0z2 = 001.A0z();
            C6563NMl c6563NMlA03 = C6563NMl.A03(this, 77);
            C3245Lpx c3245Lpx = new C3245Lpx();
            c3245Lpx.A00 = null;
            c3245Lpx.A01 = c6563NMlA03;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3245Lpx);
            arrayListA0z.add(new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return new 2IP(r78, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
