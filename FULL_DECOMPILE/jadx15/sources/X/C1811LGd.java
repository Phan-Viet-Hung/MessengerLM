package X;

import android.text.Layout;
import android.widget.ImageView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* JADX INFO: renamed from: X.LGd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1811LGd extends LH3 {
    public MLK A00;
    public EnumC4145MDo A01;
    public EnumC4152MDv A02;
    public EnumC4140MDj A03;
    public C4279MJc A04;
    public LI4 A05;
    public LI5 A06;
    public Integer A07;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) throws 0Up {
        1js r0;
        int i;
        2Km r1;
        1js r2;
        1js r3;
        3DF r4;
        Integer num;
        LGK lgk;
        csz.A0q(c4439MPo, 0);
        3DF r21 = null;
        if (19I.A0F(A0B().A00) == null) {
            return null;
        }
        1PS r10 = super.A02;
        C4279MJc c4279MJc = this.A04;
        3DF r9 = (c4279MJc == null || (lgk = c4279MJc.A00) == null) ? null : lgk.ASx(c4439MPo);
        MobileConfigUnsafeContext mobileConfigUnsafeContextA0S = AbstractC1603L6w.A0S();
        2pS r8 = 2pQ.A00(r10, 0);
        r8.A0H();
        r8.A0R(0.0f);
        MLK mlk = this.A00;
        if (mlk == null || (r0 = mlk.A01) == null) {
            r0 = this.A01.backgroundColor;
        }
        r8.A0v(c4439MPo.A00(r0));
        ((2Ik) r8).A04 = 2JR.A03;
        ((2Ik) r8).A03 = 2JS.A04;
        20X r19 = 1Rt.A02;
        2Ii.A00(r8, 2Jv.A04(r19));
        2J8 r18 = 2J8.A09;
        r8.A1Z(r18, 20.0f);
        r8.A0p(4MF.A02(r10).A04(69D.A0f));
        EnumC4140MDj enumC4140MDj = this.A03;
        EnumC4152MDv enumC4152MDv = this.A02;
        MLK mlk2 = this.A00;
        float fBXz = (float) mobileConfigUnsafeContextA0S.BXz(73186045155999982L, 112.0d);
        int iA07 = 7Br.A07(enumC4140MDj.iconSize, 0);
        if (iA07 == 0) {
            i = 72;
        } else {
            if (iA07 != 1) {
                throw 18k.A1A();
            }
            i = 112;
        }
        float f = i;
        if (enumC4152MDv != null) {
            if (enumC4140MDj == EnumC4140MDj.A02) {
                if (fBXz == 112.0f) {
                    fBXz = 112.0f;
                }
                f = fBXz;
            }
            r1 = new 2Km(8sO.A02(r10, ((mlk2 == null || (num = mlk2.A04) == null) && (!1k7.A03(r10.A0B) || (num = enumC4152MDv.darkIconResId) == null)) ? enumC4152MDv.iconResId : num.intValue()), ImageView.ScaleType.FIT_CENTER, Fv7.A0X(r19, f), true);
        } else {
            r1 = null;
        }
        r8.A27(r1);
        if (this.A06 == null && this.A05 == null) {
            r4 = null;
        } else {
            csz.A0n(r10);
            C1829LGv c1829LGv = new C1829LGv(r10);
            Integer num2 = this.A07;
            Integer num3 = 0Rv.A0C;
            EnumC4090MBk enumC4090MBk = num2 == num3 ? EnumC4090MBk.LEVEL_3 : this.A03.fdsHierarchyLevel;
            csz.A0q(enumC4090MBk, 0);
            c1829LGv.A00 = enumC4090MBk;
            AbstractC5347Mmr.A0U(c1829LGv, ((LH3) c1829LGv).A03, r18, 4MF.A02(r10).A04(69D.A1P));
            AbstractC5347Mmr.A0U(c1829LGv, ((LH3) c1829LGv).A03, 2J8.A03, 20.0f);
            LI5 li5 = this.A06;
            c1829LGv.A0X(li5 != null ? new LI8(li5) : null);
            C5174MiE c5174MiEA00 = C5174MiE.A00();
            MLK mlk3 = this.A00;
            if (mlk3 == null || (r2 = mlk3.A03) == null) {
                r2 = this.A01.textColor;
            }
            c5174MiEA00.A02(r2);
            c1829LGv.A0a(c5174MiEA00);
            if (this.A07 != num3) {
                num3 = 0Rv.A01;
            }
            c1829LGv.A0A = num3;
            LI4 li4 = this.A05;
            c1829LGv.A0B = li4 != null;
            c1829LGv.A0D = false;
            c1829LGv.A0W(li4 != null ? new LI7(li4) : null);
            C5174MiE c5174MiEA01 = C5174MiE.A00();
            MLK mlk4 = this.A00;
            if (mlk4 == null || (r3 = mlk4.A02) == null) {
                r3 = this.A01.textColor;
            }
            c5174MiEA01.A02(r3);
            c1829LGv.A0Z(c5174MiEA01);
            c1829LGv.A0V(Layout.Alignment.ALIGN_CENTER);
            c1829LGv.A0U(1Pi.A00(r10.A0B));
            LH3.A08(c1829LGv).A0R(0.0f);
            r4 = c1829LGv.ASx(c4439MPo);
        }
        r8.A26(r4);
        if (r9 != null) {
            r9.A0j(20.0f);
            r21 = r9;
        }
        r8.A26(r21);
        return r8;
    }
}
