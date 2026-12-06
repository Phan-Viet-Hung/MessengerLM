package com.meta.metaai.voicecard.core.impl.ui.litho;

import X.04M;
import X.0Rv;
import X.18k;
import X.18m;
import X.18r;
import X.1HI;
import X.1Jx;
import X.1NX;
import X.1QN;
import X.1Rt;
import X.1Rz;
import X.1S9;
import X.1yl;
import X.20X;
import X.2Gk;
import X.2H1;
import X.2IP;
import X.2J6;
import X.2JR;
import X.2JS;
import X.2QL;
import X.2Qs;
import X.2Vu;
import X.2Vw;
import X.5Bx;
import X.5tT;
import X.8hY;
import X.ANR;
import X.ANS;
import X.AbstractC1604L6x;
import X.AbstractC5346Mmq;
import X.C1655L8w;
import X.C4817Mc9;
import X.C6568NMq;
import X.Fv3;
import X.Fv5;
import X.Fv6;
import X.Fv8;
import X.MGY;
import X.MNJ;
import X.MUM;
import X.NGZ;
import X.NMD;
import X.NOJ;
import X.csz;
import X.iDL;
import android.content.Context;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class VoiceCardBotTranscriptionComponentV3 extends 1NX {
    public static final Set A03 = 18r.A0O(new String[]{".", "!", "?"});
    public long A00;
    public MNJ A01;
    public String A02;

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    public static final Object A03(2Vu r6, VoiceCardBotTranscriptionComponentV3 voiceCardBotTranscriptionComponentV3, 5Bx r8) {
        NGZ ngz;
        if (r8 instanceof NGZ) {
            ngz = (NGZ) r8;
            if (ngz.$t == 21) {
                int i = ngz.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    ngz.A00 = i - Integer.MIN_VALUE;
                } else {
                    ngz = new NGZ(voiceCardBotTranscriptionComponentV3, r8, 21);
                }
            } else {
                ngz = new NGZ(voiceCardBotTranscriptionComponentV3, r8, 21);
            }
        } else {
            ngz = new NGZ(voiceCardBotTranscriptionComponentV3, r8, 21);
        }
        Object obj = ngz.A03;
        1HI r5 = 1HI.A02;
        int i2 = ngz.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            r6 = (2Vu) ngz.A01;
        }
        04M.A01(obj);
        while (!((C4817Mc9) r6.getValue()).A03.isEmpty()) {
            String str = (String) ((C4817Mc9) r6.getValue()).A03.poll();
            if (str != null) {
                NOJ.A00(r6, str, 26);
                long j = voiceCardBotTranscriptionComponentV3.A00;
                ngz.A01 = r6;
                ngz.A02 = null;
                ngz.A00 = 1;
                if (1yl.A01(ngz, j) == r5) {
                    return r5;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public 1Jx render(2Gk r25) {
        iDL idl;
        iDL idl2;
        csz.A0q(r25, 0);
        r25.A09(2120952544, 0);
        try {
            2Vu r7 = Fv5.A0H(r25, C1655L8w.A01(76));
            r25.A09(2120952545, 0);
            2Vw.A00(r25, C6568NMq.A01(r7, this, 81), new Object[]{this.A02});
            r25.A07();
            r25.A09(2120952546, 0);
            boolean zA1X = Fv8.A1X(r25, NMD.A00(this, 5), new Object[]{this.A01});
            float fA00 = MUM.A00(r25) * 0.88f;
            if (353.0f <= fA00) {
                fA00 = 353.0f;
            }
            20X r3 = 1Rt.A02;
            1Rt r1 = 2QL.A04(Fv5.A0P(r3, fA00));
            Float fA0i = ANR.A0i();
            1Rt r12 = 2H1.A0F(2QL.A0Q(r1, (1S9) null, fA0i, fA0i, (Float) null), 1S9.A05(25.0f));
            1Rz r0 = Fv3.A0a();
            MNJ mnj = this.A01;
            if (mnj == null || !mnj.A01) {
                idl = null;
            } else {
                idl = new iDL(2QL.A03(Fv6.A0S(r3, 2J6.A0S())), 1QN.A07, 0Rv.A00, (String) null);
            }
            r0.A00(idl);
            if (zA1X) {
                Integer num = 0Rv.A01;
                1QN r8 = 1QN.A07;
                MNJ mnj2 = this.A01;
                idl2 = new iDL(2QL.A03(Fv6.A0S(r3, 2J6.A0U())), r8, num, mnj2 != null ? mnj2.A00 : null);
            } else {
                idl2 = null;
            }
            r0.A00(idl2);
            1Rt r15 = AbstractC1604L6x.A0G(r3);
            2Qs r16 = 2Qs.A08;
            String str = ((C4817Mc9) r7.getValue()).A00;
            Context context = r25.A0D.A0B;
            long jA0b = 2J6.A0b(10.0f / 18m.A00(context));
            long jA0b2 = 2J6.A0b(20.0f);
            MGY mgy = MGY.A2d;
            r0.A00(8hY.A0K(r25, r15, r16, 1S9.A06(jA0b), str, AbstractC5346Mmq.A06(r25, mgy, null), 1, -2229280, jA0b2));
            if (((C4817Mc9) r7.getValue()).A02.length() > 0) {
                r0.A00(8hY.A0K(r25, ANS.A0P(AbstractC1604L6x.A0G(r3), 2J6.A0c(20.0f)), r16, 1S9.A06(2J6.A0b(10.0f / 18m.A00(context))), ((C4817Mc9) r7.getValue()).A02, AbstractC5346Mmq.A06(r25, mgy, null), 0, -2229264, jA0b2));
            }
            return new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r0.A00, false);
        } catch (Throwable th) {
            r25.A07();
            throw th;
        }
    }
}
