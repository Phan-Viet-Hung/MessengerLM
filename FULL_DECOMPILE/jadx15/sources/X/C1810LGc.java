package X;

import android.widget.ImageView;
import com.facebook.common.stringformat.StringFormatUtil;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LGc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1810LGc extends LH3 {
    public MJZ A00;
    public ME2 A01;
    public ME9 A02;
    public C4277MJa A03;
    public 5nA A04;
    public String A05;
    public String A06;
    public String A07;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        InterfaceC6740NTi interfaceC6740NTi;
        Integer num;
        C4277MJa c4277MJa;
        csz.A0q(c4439MPo, 0);
        if (this.A02 == null) {
            throw 001.A0Q("Required value was null.");
        }
        3DF r3 = null;
        if (this.A04 != null) {
            String strA0A = super.A03.A0A(2132023517);
            if (strA0A == null) {
                c4277MJa = null;
            } else {
                1PS r0 = super.A02;
                csz.A0q(r0, 0);
                LGJ lgj = new LGJ(r0);
                lgj.A0a(strA0A);
                lgj.A07 = this.A04;
                lgj.A04 = MDy.A02;
                lgj.A06 = EnumC4139MDi.A02;
                c4277MJa = new C4277MJa();
                c4277MJa.A00 = lgj;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            this.A03 = c4277MJa;
        }
        C4697Ma5 c4697Ma5A02 = c4439MPo.A02();
        EnumC4090MBk enumC4090MBk = EnumC4090MBk.LEVEL_2;
        c4697Ma5A02.A02 = enumC4090MBk;
        C4439MPo c4439MPoA00 = c4697Ma5A02.A00();
        1js r7 = this.A01.textColor;
        1PS r8 = super.A02;
        2pS r5 = 2pQ.A01(r8, "JavaFDSFailedLoadingState");
        r5.A0H();
        r5.A0I();
        ((2Ik) r5).A04 = 2JR.A03;
        2JS r1 = 2JS.A04;
        ((2Ik) r5).A03 = r1;
        ((2Ik) r5).A02 = r1;
        r5.A0p(24.0f);
        r5.A1v(false);
        r5.A0v(c4439MPoA00.A00(this.A01.backgroundColor));
        ME9 me9 = this.A02;
        if (me9 == null) {
            throw 001.A0Q("Required value was null.");
        }
        MJZ mjz = this.A00;
        2Ib r2 = 2IW.A00(r8);
        AbstractC1602L6v.A1B(8sO.A02(r8, (mjz == null || (num = mjz.A00) == null) ? me9.iconResId : num.intValue()), ImageView.ScaleType.FIT_CENTER, r2, true);
        r2.A0f(112.0f);
        r2.A0S(112.0f);
        r5.A27(r2.A23());
        csz.A0n(r8);
        C1829LGv c1829LGv = new C1829LGv(r8);
        c1829LGv.A00 = enumC4090MBk;
        1PW r9 = super.A03;
        ME9 me10 = this.A02;
        if (me10 == null) {
            throw 001.A0Q("Required value was null.");
        }
        String str = this.A07;
        String strA0A2 = this.A06;
        if (strA0A2 == null) {
            String strA0A3 = r9.A0A(me10.specificTitleResId);
            strA0A2 = (str == null || str.length() == 0 || strA0A3 == null || strA0A3.length() == 0) ? r9.A0A(me10.titleResId) : StringFormatUtil.formatStrLocaleSafe(strA0A3, str);
        }
        if (strA0A2 == null) {
            throw 001.A0Q("Required value was null.");
        }
        c1829LGv.A07 = strA0A2;
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        c5174MiEA00.A02(r7);
        MDF mdf = MDF.A02;
        c5174MiEA00.A03(mdf);
        c1829LGv.A0a(c5174MiEA00);
        c1829LGv.A0B = true;
        c1829LGv.A0D = false;
        ME9 me11 = this.A02;
        if (me11 == null) {
            throw 001.A0Q("Required value was null.");
        }
        String strA0A4 = this.A05;
        if ((strA0A4 == null || strA0A4.length() == 0) && (strA0A4 = r9.A0A(me11.bodyResId)) == null) {
            throw 001.A0Q("Required value was null.");
        }
        c1829LGv.A06 = strA0A4;
        C5174MiE c5174MiEA01 = C5174MiE.A00();
        c5174MiEA01.A02(r7);
        c5174MiEA01.A03(mdf);
        c1829LGv.A0Z(c5174MiEA01);
        2J8 r10 = 2J8.A09;
        c1829LGv.A0L(r10, 20.0f);
        AbstractC5347Mmr.A0U(c1829LGv, ((LH3) c1829LGv).A03, 2J8.A03, 4.0f);
        c1829LGv.A0U(4nZ.A00(r8.A0B));
        r5.A26(c1829LGv.ASx(c4439MPoA00));
        C4277MJa c4277MJa2 = this.A03;
        if (c4277MJa2 != null && (interfaceC6740NTi = c4277MJa2.A00) != null) {
            interfaceC6740NTi.EFa(r10, this.A02 == ME9.NETWORK_ERROR ? 24 : 16);
            r3 = interfaceC6740NTi.ASx(c4439MPoA00);
        }
        r5.A26(r3);
        return r5;
    }
}
