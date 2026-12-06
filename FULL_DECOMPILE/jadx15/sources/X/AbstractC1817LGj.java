package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LGj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1817LGj extends LH3 {
    public MXP A00;
    public LI5 A01;
    public boolean A02;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        InterfaceC6740NTi interfaceC6740NTi;
        3DF r9;
        InterfaceC6740NTi interfaceC6740NTi2;
        csz.A0q(c4439MPo, 0);
        LI5 li5 = this.A01;
        if (li5 == null) {
            throw 001.A0P();
        }
        1PS r1 = super.A02;
        Context context = r1.A0B;
        r1.A09 = true;
        MXP mxp = this.A00;
        2JS r22 = 2JS.A07;
        20X r6 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        3DF r4 = (mxp == null || (interfaceC6740NTi2 = mxp.A00) == null) ? null : interfaceC6740NTi2.ASx(c4439MPo);
        if (r4 != null) {
            AbstractC1602L6v.A1I(r4, arrayListA0z);
        }
        2IP r8 = new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, r22, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        1Nv r7 = new 1Nv();
        if (mxp != null) {
            Integer num = mxp.A01;
            if (num == null) {
                r8.measureMightNotCacheInternalNode(r1, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0), r7);
            } else {
                r7.A01 = AbstractC4456MQh.A00(context, num.intValue());
            }
        }
        int i = r7.A01;
        2JS r28 = 2JS.A06;
        new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, r28, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        int iMax = (int) Math.max(i, new 1Nv().A01);
        2JR r24 = 2JR.A03;
        2JS r23 = 2JS.A04;
        1Rt r5 = 2H1.A0U(2H1.A0C(r6, 2J6.A0Q()), AbstractC1603L6w.A0W(4MF.A01(r1), 69D.A0e));
        Float fA0i = ANR.A0i();
        1Rt r18 = 2QL.A0Q(r5, (1S9) null, (Float) null, fA0i, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        Float fA0d = 7Bs.A0d();
        csz.A0q(context, 0);
        float f = iMax;
        1Rt r30 = 2QL.A0Q(r6, Fv7.A0w(Math.round(f / 18m.A00(context))), fA0d, fA0i, (Float) null);
        ArrayList arrayListA0z3 = 001.A0z();
        MXP mxp2 = this.A00;
        if (mxp2 != null && (interfaceC6740NTi = mxp2.A00) != null && (r9 = interfaceC6740NTi.ASx(c4439MPo)) != null) {
            AbstractC1602L6v.A1I(r9, arrayListA0z3);
        }
        arrayListA0z2.add(new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, r22, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        1Rt r31 = 2QL.A0Q(Fv8.A0W(r6, Fv3.A03(this.A00 == null ? 0.0f : 4MF.A01(r1).A04(69D.A0C)), AbstractC1602L6v.A0G(4MF.A01(r1), 69D.A0D)), (1S9) null, fA0d, fA0d, (Float) null);
        ArrayList arrayListA0z4 = 001.A0z();
        CharSequence charSequence = li5.A02;
        if (charSequence != null) {
            C1826LGs c1826LGs = new C1826LGs(r1);
            c1826LGs.A06 = charSequence;
            c1826LGs.A03 = MEL.HEADLINE3_EMPHASIZED;
            c1826LGs.A0T(true);
            c1826LGs.A05 = true;
            C5174MiE c5174MiEA00 = C5174MiE.A00();
            c5174MiEA00.A03(MDF.A02);
            c5174MiEA00.A01 = 2;
            c5174MiEA00.A04 = TextUtils.TruncateAt.END;
            c1826LGs.A04 = c5174MiEA00.A01();
            3DF r10 = c1826LGs.ASx(c4439MPo);
            if (r10 != null) {
                AbstractC1602L6v.A1I(r10, arrayListA0z4);
            }
        }
        arrayListA0z2.add(new 2IP(r31, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        arrayListA0z2.add(new 2IP(2QL.A0Q(r6, Fv7.A0w(Math.round(f / 18m.A00(context))), fA0d, fA0i, (Float) null), (1S9) null, (1S9) null, (2JS) null, r28, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        2JV r11 = new 2JV(r18, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r23, r24, (5tT) null, (String) null, arrayListA0z2, false);
        2pS r2 = 2pQ.A01(r1, "FDSInternalBottomSheetHeader");
        r2.A0I();
        r2.A27(r11);
        r2.A27(this.A02 ? null : new LHT(null, EnumC4112MCh.A02, 0Rv.A00, 1, true));
        return r2;
    }

    public final void A0V(int i) {
        String strA0M = AbstractC5347Mmr.A0M(this, i);
        if (strA0M == null) {
            ((AbstractC5347Mmr) this).A00 = true;
            return;
        }
        LI5 li5 = this.A01;
        li5.A02 = strA0M;
        li5.A03 = true;
    }

    public final void A0W(CharSequence charSequence) {
        LI5 li5 = this.A01;
        if (charSequence == null) {
            ((AbstractC5347Mmr) this).A00 = true;
            charSequence = null;
        }
        li5.A02 = charSequence;
    }
}
