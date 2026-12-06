package X;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEQ implements NTJ, DY2 {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -1370404718) {
            return null;
        }
        CFV cfv = new CFV(lm3.A00);
        String strA0F = cfv.A0F("type");
        String strA0F2 = cfv.A0F("data");
        String strA0F3 = cfv.A0F("uuid");
        String strA0E = cfv.A0E("initial_response");
        String strA0E2 = cfv.A0E("versioning_id");
        C6177N5h c6177N5h = new C6177N5h();
        c6177N5h.A03 = strA0F;
        c6177N5h.A01 = strA0F2;
        c6177N5h.A04 = strA0F3;
        c6177N5h.A02 = strA0E;
        c6177N5h.A05 = strA0E2;
        c6177N5h.A00 = "bloks_attachment";
        return C5307Mm5.A03(c6177N5h);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof C6177N5h) ? null : 0;
    }

    public CharSequence DFf(Context context, CGZ cgz) {
        csz.A0n(cgz);
        if (cgz.A0H() == null) {
            return null;
        }
        return context != null ? context.getString(2132029184) : "Sent an attachment";
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6177N5h) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
