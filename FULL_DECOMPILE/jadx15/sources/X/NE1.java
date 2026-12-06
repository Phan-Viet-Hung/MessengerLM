package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NE1 implements NTJ {
    /* JADX WARN: Code duplicated, block: B:16:0x008a  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        boolean z;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (abstractC4550MUbA00 instanceof NQE) {
            LM3 lm3 = ((NQE) abstractC4550MUbA00).A00;
            if (4HX.A04(lm3) == -555412451) {
                LL6 ll6 = new LL6(lm3.A00);
                String strA0E = ll6.A0E("reminder_id");
                if (strA0E == null) {
                    strA0E = "";
                }
                String strA0E2 = ll6.A0E("title");
                String strA0E3 = ll6.A0E(ANQ.A00(19));
                String strA0E4 = ll6.A0E("trigger_time");
                String strA0E5 = ll6.A0E("create_time");
                String strA00 = 4HV.A00(681);
                boolean zA0G = 4HW.A1Z(strA00, ll6.A00) ? ll6.A0G(strA00) : false;
                String strA0E6 = ll6.A0E("thumbnail_url");
                String strA0E7 = ll6.A0E("full_size_url");
                String strA0E8 = ll6.A0E("reminder_media_key");
                C6181N5l c6181N5l = new C6181N5l();
                c6181N5l.A02 = strA0E;
                c6181N5l.A05 = strA0E2;
                c6181N5l.A07 = strA0E3;
                c6181N5l.A06 = strA0E4;
                c6181N5l.A00 = strA0E5;
                c6181N5l.A0A = zA0G;
                c6181N5l.A04 = strA0E6;
                c6181N5l.A01 = strA0E7;
                c6181N5l.A03 = strA0E8;
                if (strA0E6 == null) {
                    z = strA0E7 != null;
                }
                c6181N5l.A09 = z;
                c6181N5l.A08 = QJa.A00;
                return C5307Mm5.A03(c6181N5l);
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof C6181N5l) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6181N5l) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
