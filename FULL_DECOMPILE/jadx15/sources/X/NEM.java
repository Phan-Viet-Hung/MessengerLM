package X;

import android.content.Context;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEM implements NTJ, DY2 {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -1046266113) {
            return null;
        }
        JSONObject jSONObject = lm3.A00;
        String strA16 = 4HW.A16(jSONObject, "language");
        String strA0n = 4HX.A0n(jSONObject, "title");
        ImmutableList immutableListA01 = L76.A01(C1879LJg.class, "code_blocks", jSONObject);
        if (immutableListA01 == null) {
            immutableListA01 = ImmutableList.of();
        }
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = immutableListA01.iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectA1F = 4HW.A1F(it);
            arrayListA0z.add(new C4759MbB(4HW.A16(jSONObjectA1F, "content"), AbstractC1602L6v.A0y(MFK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "type", jSONObjectA1F).toString()));
        }
        return C5307Mm5.A02(new N63(strA16, arrayListA0z, strA0n));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return !(interfaceC6732NTa instanceof N63) ? null : 200;
    }

    public CharSequence DFf(Context context, CGZ cgz) {
        csz.A0n(cgz);
        if (4HX.A04(cgz) != -1046266113) {
            return null;
        }
        ImmutableList immutableListA01 = L76.A01(C1879LJg.class, "code_blocks", cgz.A00);
        if (immutableListA01 == null) {
            immutableListA01 = ImmutableList.of();
        }
        return QJb.A15("", "", "", immutableListA01, L82.A01(117));
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N63) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
