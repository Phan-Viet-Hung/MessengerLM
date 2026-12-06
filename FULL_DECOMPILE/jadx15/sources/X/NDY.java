package X;

import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDY implements NTJ {
    /* JADX WARN: Code duplicated, block: B:12:0x0065  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        C5240MkM c5240MkMA00;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -957426294) {
            return null;
        }
        JSONObject jSONObject = lm3.A00;
        String strA16 = 4HW.A16(jSONObject, "prompt_text");
        String strA0n = 4HX.A0n(jSONObject, "title");
        String strA0n2 = 4HX.A0n(jSONObject, Nc0.A00(188));
        String strA0n3 = 4HX.A0n(jSONObject, "external_conversation_id");
        String strA0n4 = 4HX.A0n(jSONObject, "topic");
        String strA0n5 = 4HX.A0n(jSONObject, "card_id");
        NEY ney = new NEY();
        ney.A04 = strA16;
        ney.A05 = strA0n;
        ney.A03 = strA0n2;
        ney.A02 = strA0n3;
        ney.A06 = strA0n4;
        ney.A00 = strA0n5;
        ney.A01 = "chaining_suggestion";
        if (strA0n2 != null) {
            Uri uriA04 = null;
            try {
                uriA04 = 09E.A04(strA0n2);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null) {
                c5240MkMA00 = C5240MkM.A00(uriA04, 0Rv.A00, 0Rv.A01, "image/jpeg", null);
            } else {
                c5240MkMA00 = null;
            }
        } else {
            c5240MkMA00 = null;
        }
        List listA0E = 3Bc.A0E(c5240MkMA00);
        boolean z = false;
        if (!(listA0E instanceof Collection) || !listA0E.isEmpty()) {
            Iterator it = listA0E.iterator();
            while (it.hasNext()) {
                if (C5240MkM.A01(it)) {
                    z = true;
                    break;
                }
            }
        }
        ney.A07 = z;
        return C5307Mm5.A03(ney);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof NEY) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof NEY) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
