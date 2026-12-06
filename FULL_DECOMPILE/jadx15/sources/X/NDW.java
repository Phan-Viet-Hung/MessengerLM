package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDW implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        CGd cGd;
        CFX cfxA0H;
        Integer num;
        Integer num2;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQD) || (cGd = ((NQD) abstractC4550MUbA00).A00) == null || (cfxA0H = cGd.A0H()) == null) {
            return null;
        }
        int iOrdinal = ((MFG) cfxA0H.A0C("addon_action_type", MFG.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).ordinal();
        if (iOrdinal == 1) {
            num = 0Rv.A00;
        } else {
            if (iOrdinal != 3) {
                return null;
            }
            num = 0Rv.A01;
        }
        int iOrdinal2 = ((MFF) cfxA0H.A0C("addon_action_alignment", MFF.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).ordinal();
        if (iOrdinal2 == 2) {
            num2 = 0Rv.A00;
        } else {
            if (iOrdinal2 != 1) {
                return null;
            }
            num2 = 0Rv.A01;
        }
        ImmutableList<L76> immutableListA0A = cfxA0H.A0A("primitives", CFW.class);
        ArrayList arrayListA0z = 001.A0z();
        for (L76 l76 : immutableListA0A) {
            C5086Mgk c5086Mgk = C5086Mgk.A00;
            LM3 lm3 = new LM3(l76.A00);
            NQE nqe = new NQE();
            nqe.A00 = lm3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C5307Mm5 c5307Mm5A01 = c5086Mgk.A01(new C5146Mhl(c5146Mhl.A02, null, null, nqe, c5146Mhl.A05, 0L, c5146Mhl.A06));
            if (c5307Mm5A01 != null) {
                arrayListA0z.add(c5307Mm5A01);
            }
        }
        if (arrayListA0z.isEmpty()) {
            return null;
        }
        return C5307Mm5.A02(new N62(num2, num, arrayListA0z));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return !(interfaceC6732NTa instanceof N62) ? null : 300;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N62) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
