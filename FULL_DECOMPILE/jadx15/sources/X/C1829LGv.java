package X;

import android.text.Layout;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LGv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1829LGv extends LH3 {
    public EnumC4090MBk A00;
    public MZs A01;
    public MZs A02;
    public MZs A03;
    public EnumC4059MAe A04;
    public MCC A05;
    public CharSequence A06;
    public CharSequence A07;
    public CharSequence A08;
    public Integer A09;
    public Integer A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public List A0E;
    public final C5174MiE A0F;
    public final 2pS A0G;
    public final C5174MiE A0H;
    public final C5174MiE A0I;

    public C1829LGv(1PS r3) {
        super(r3);
        this.A0G = 2pQ.A01(r3, "FDSTextPairing");
        this.A0I = C5174MiE.A00();
        MZs mZs = new MZs();
        mZs.A03 = 2JR.A08;
        this.A02 = mZs;
        Integer num = 0Rv.A00;
        this.A0A = num;
        this.A09 = num;
        this.A0H = C5174MiE.A00();
        this.A01 = new MZs();
        this.A0F = C5174MiE.A00();
        this.A03 = new MZs();
        this.A04 = EnumC4059MAe.BOTTOM;
        this.A05 = MCC.ON_SURFACE;
        this.A0C = true;
        this.A0D = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final float A00(EnumC4090MBk enumC4090MBk, 1PS r2) throws 0Up {
        69D r0;
        4MF r3 = 4MF.A02(r2);
        int iOrdinal = enumC4090MBk.ordinal();
        if (iOrdinal == 0) {
            r0 = 69D.A1F;
        } else if (iOrdinal == 1) {
            r0 = 69D.A1G;
        } else if (iOrdinal == 2) {
            r0 = 69D.A1H;
        } else {
            if (iOrdinal != 3) {
                throw 18k.A1A();
            }
            r0 = 69D.A1I;
        }
        return r3.A04(r0);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    public static final InterfaceC6740NTi A01(EnumC4090MBk enumC4090MBk, MYY myy, MCC mcc, MEL mel, MZ1 mz1, 1PS r11, CharSequence charSequence, Integer num, boolean z, boolean z2, boolean z3) {
        String str;
        boolean z4;
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r11);
        c1826LGsA0I.A06 = charSequence;
        c1826LGsA0I.A03 = mel;
        c1826LGsA0I.A04 = mz1;
        switch (num.intValue()) {
            case 0:
                str = "HEADLINE";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str = "BODY";
                break;
            default:
                str = "META";
                break;
        }
        LH3.A08(c1826LGsA0I).A1p(str);
        c1826LGsA0I.A0T(z2);
        c1826LGsA0I.A07 = null;
        boolean z5 = true;
        if (z3) {
            z4 = 4nZ.A00(r11.A0B);
        }
        c1826LGsA0I.A0U(z4);
        c1826LGsA0I.A0P(null);
        csz.A0n(mcc);
        c1826LGsA0I.A02 = mcc;
        c1826LGsA0I.A0S(str);
        1Jx r4 = myy.A00;
        if (r4 == null && myy.A01 == null) {
            z5 = false;
        }
        float fA00 = z ? 0.0f : A00(enumC4090MBk, r11);
        if (!z5) {
            c1826LGsA0I.A0L(2J8.A09, fA00);
            return c1826LGsA0I;
        }
        5T1 r2 = AbstractC4916Mdl.A00(r11);
        ((2Ik) r2).A03 = myy.A02;
        ((2Ik) r2).A04 = myy.A03;
        r2.A0i(fA00);
        r2.A27(r4);
        r2.A27(c1826LGsA0I.A0D(CallerContext.A08));
        r2.A27(myy.A01);
        C5598MsU c5598MsU = new C5598MsU();
        c5598MsU.A00 = r2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5598MsU;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MEL A02(EnumC4090MBk enumC4090MBk) throws 0Up {
        int iOrdinal = enumC4090MBk.ordinal();
        if (iOrdinal == 0) {
            return MEL.META1;
        }
        if (iOrdinal == 1) {
            return MEL.META2;
        }
        if (iOrdinal == 2) {
            return MEL.META3;
        }
        if (iOrdinal == 3) {
            return MEL.META4;
        }
        throw 18k.A1A();
    }

    public static MZ1 A03(1js r2, C5174MiE c5174MiE) {
        MZ1 mz1A01 = c5174MiE.A01();
        if (mz1A01.A06 != null) {
            return mz1A01;
        }
        c5174MiE.A02(r2);
        return c5174MiE.A01();
    }

    /* JADX WARN: Code duplicated, block: B:63:0x018a  */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        boolean z;
        1js r3;
        boolean z2;
        1js r6;
        1js r4;
        csz.A0q(c4439MPo, 0);
        EnumC4090MBk enumC4090MBk = this.A00;
        if (enumC4090MBk == null) {
            return null;
        }
        if (!this.A0C) {
            this.A0G.A0k(AbstractC4861Mcs.A00(69D.A1J, super.A02));
        }
        if (this.A04 == EnumC4059MAe.TOP) {
            1PS r7 = super.A02;
            Integer num = 0Rv.A0C;
            CharSequence charSequence = this.A08;
            C5174MiE c5174MiE = this.A0F;
            int iA07 = 7Br.A07(this.A05, 0);
            if (iA07 != 2) {
                r4 = iA07 != 1 ? 1js.A2C : 1js.A2D;
            } else {
                r4 = 1js.A2E;
            }
            InterfaceC6740NTi interfaceC6740NTiA01 = A01(enumC4090MBk, this.A03.A00(), this.A05, A02(enumC4090MBk), A03(r4, c5174MiE), r7, charSequence, num, true, false, !this.A0D);
            if (interfaceC6740NTiA01 != null) {
                this.A0G.A26(interfaceC6740NTiA01.ASx(c4439MPo));
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        1PS r5 = super.A02;
        boolean z3 = !z;
        Integer num2 = 0Rv.A00;
        CharSequence charSequence2 = this.A07;
        C5174MiE c5174MiE2 = this.A0I;
        int iA08 = 7Br.A07(this.A05, 0);
        if (iA08 != 2) {
            r3 = iA08 != 1 ? 1js.A1h : 1js.A1i;
        } else {
            r3 = 1js.A1j;
        }
        InterfaceC6740NTi interfaceC6740NTiA02 = A01(enumC4090MBk, this.A02.A00(), this.A05, AbstractC5179MiO.A02(enumC4090MBk, this.A0A), A03(r3, c5174MiE2), r5, charSequence2, num2, z3, this.A0B, !this.A0D);
        if (interfaceC6740NTiA02 != null) {
            this.A0G.A26(interfaceC6740NTiA02.ASx(c4439MPo));
            if (4nZ.A01(r5.A0B, true)) {
                interfaceC6740NTiA02.G6J("fds_headline_text_component");
            }
            z2 = true;
            z = true;
        } else {
            z2 = false;
        }
        2pS r8 = this.A0G;
        boolean z4 = !z;
        Integer num3 = 0Rv.A01;
        CharSequence charSequence3 = this.A06;
        InterfaceC6740NTi interfaceC6740NTiA03 = A01(enumC4090MBk, this.A01.A00(), this.A05, (this.A09 == num3 && (enumC4090MBk == EnumC4090MBk.LEVEL_3 || enumC4090MBk == EnumC4090MBk.LEVEL_4)) ? AbstractC5179MiO.A01(enumC4090MBk) : AbstractC5179MiO.A00(enumC4090MBk), A03(LHX.A03(this.A05, 001.A1T(this.A07), 001.A1T(this.A08)), this.A0H), r5, charSequence3, num3, z4, false, !this.A0D);
        if (interfaceC6740NTiA03 != null) {
            r8.A26(interfaceC6740NTiA03.ASx(c4439MPo));
            z = true;
        }
        if (this.A04 == EnumC4059MAe.BOTTOM) {
            boolean z5 = !z;
            Integer num4 = 0Rv.A0C;
            CharSequence charSequence4 = this.A08;
            C5174MiE c5174MiE3 = this.A0F;
            int iA09 = 7Br.A07(this.A05, 0);
            if (iA09 != 2) {
                r6 = iA09 != 1 ? 1js.A2C : 1js.A2D;
            } else {
                r6 = 1js.A2E;
            }
            InterfaceC6740NTi interfaceC6740NTiA04 = A01(enumC4090MBk, this.A03.A00(), this.A05, A02(enumC4090MBk), A03(r6, c5174MiE3), r5, charSequence4, num4, z5, false, !this.A0D);
            if (interfaceC6740NTiA04 != null) {
                r8.A26(interfaceC6740NTiA04.ASx(c4439MPo));
            }
        }
        List list = this.A0E;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                r8.A26((3DF) it.next());
            }
        }
        if (z2 && 4nZ.A01(r5.A0B, true)) {
            r8.A1v(false);
            r8.A1P(new 2LP((1PS) null, (Function0) null, C6608NOf.A01(13)));
        }
        return r8;
    }

    public final void A0V(Layout.Alignment alignment) {
        MDF mdf;
        csz.A0n(alignment);
        int i = AbstractC4569MUu.A00[alignment.ordinal()];
        if (i != 1) {
            mdf = i != 2 ? MDF.A03 : MDF.A04;
        } else {
            mdf = MDF.A02;
        }
        this.A0I.A03(mdf);
        this.A0H.A03(mdf);
        this.A0F.A03(mdf);
    }

    public final void A0W(LI7 li7) {
        if (li7 != null) {
            this.A06 = li7.A02;
            li7.A00(this.A0H);
        }
    }

    public final void A0X(LI8 li8) {
        if (li8 != null) {
            this.A07 = li8.A02;
            this.A0A = li8.A00;
            li8.A00(this.A0I);
        }
    }

    public final void A0Y(LI9 li9) {
        if (li9 != null) {
            this.A08 = li9.A02;
            li9.A00(this.A0F);
            this.A04 = li9.A00;
        }
    }

    public final void A0Z(C5174MiE c5174MiE) {
        if (c5174MiE != null) {
            this.A0H.A04(c5174MiE.A01());
        }
    }

    public final void A0a(C5174MiE c5174MiE) {
        if (c5174MiE != null) {
            this.A0I.A04(c5174MiE.A01());
        }
    }

    public final void A0b(3DF r2) {
        List listA0z = this.A0E;
        if (listA0z == null) {
            listA0z = 001.A0z();
            this.A0E = listA0z;
        }
        listA0z.add(r2);
    }
}
