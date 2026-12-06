package X;

/* JADX INFO: renamed from: X.LGr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1825LGr extends LH3 {
    public MCZ A00;
    public EnumC4126MCv A01;
    public EnumC4127MCw A02;
    public 5nA A03;
    public String A04;
    public String A05;
    public boolean A06;
    public int A07;
    public int A08;
    public C4563MUo A09;

    public AbstractC1825LGr(1PS r2) {
        super(r2);
        this.A06 = true;
        this.A02 = EnumC4127MCw.TWO_LINES;
        this.A01 = EnumC4126MCv.A02;
        this.A09 = C4563MUo.A00;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MEL A00(EnumC4090MBk enumC4090MBk) throws 0Up {
        int iOrdinal = enumC4090MBk.ordinal();
        if (iOrdinal == 0) {
            return MEL.BODY1;
        }
        if (iOrdinal == 1) {
            return MEL.BODY2;
        }
        if (iOrdinal == 2) {
            return MEL.BODY3;
        }
        if (iOrdinal == 3) {
            return MEL.BODY4;
        }
        throw 18k.A1A();
    }

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        EnumC4090MBk enumC4090MBk;
        csz.A0n(c4439MPo);
        1PS r6 = super.A02;
        C1839LHr c1839LHrA00 = AbstractC4471MQw.A00(r6);
        5T1 r10 = AbstractC4916Mdl.A01(r6, "FDSInternalActionTextButton");
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r6);
        String str = this.A05;
        if (str == null) {
            throw 001.A0Q("Required value was null.");
        }
        c1826LGsA0I.A06 = str;
        MCZ mcz = this.A00;
        if ((mcz == null || (enumC4090MBk = mcz.hierarchyLevel) == null) && (enumC4090MBk = c4439MPo.A02) == null) {
            enumC4090MBk = EnumC4090MBk.LEVEL_3;
        }
        C5174MiE c5174MiEA0K = AbstractC5347Mmr.A0K(c1826LGsA0I, A00(enumC4090MBk));
        c5174MiEA0K.A01 = this.A02.maxLines;
        c5174MiEA0K.A02(this.A06 ? 1js.A0E : 1js.A0i);
        c5174MiEA0K.A0F = true;
        AbstractC5347Mmr.A0a(c1826LGsA0I, c5174MiEA0K, this.A01.horizontalAlignment);
        AbstractC5347Mmr.A0T(c1826LGsA0I, 4);
        r10.A26(c1826LGsA0I.ASx(c4439MPo));
        ((2Ik) r10).A02 = 2JS.A07;
        ((2Ik) r10).A03 = 2JS.A04;
        ((2Ik) r10).A04 = 2JR.A03;
        r10.A0P(0.0f);
        r10.A1x(this.A06);
        2J8 r11 = 2J8.A0A;
        r10.A1Z(r11, 8.0f);
        2J8 r5 = 2J8.A05;
        r10.A1Z(r5, 10.0f);
        r10.A1Y(r5, -10.0f);
        2J8 r2 = 2J8.A09;
        int i = this.A08;
        1PW r4 = super.A03;
        r10.A1d(r2, i - r4.A03(8.0f));
        r10.A1d(2J8.A03, this.A07 - r4.A03(8.0f));
        r10.A1c(r11, 4.0f);
        r10.A1c(r5, 8.0f);
        c1839LHrA00.A04 = r10;
        c1839LHrA00.A06 = this.A06 ? this.A03 : null;
        String str2 = this.A04;
        if (str2 == null) {
            str2 = this.A05;
        }
        c1839LHrA00.A0A = str2;
        LGO lgoA0E = AbstractC5347Mmr.A0E(r6);
        lgoA0E.A01 = EnumC4056MAb.RECTANGLE;
        lgoA0E.A01(4MF.A01(r6).A08(4MH.A0X));
        c1839LHrA00.A0X(lgoA0E);
        c1839LHrA00.A0D = "android.widget.Button";
        return c1839LHrA00.A0W();
    }

    @Override // X.LH3
    public void A0M(2J8 r3, int i) {
        int iA03 = 4HW.A03(r3);
        if (iA03 == 1) {
            this.A08 = i;
            return;
        }
        if (iA03 != 3) {
            if (iA03 != 7) {
                if (iA03 != 8) {
                    super.A0M(r3, i);
                    return;
                }
                this.A08 = i;
                this.A07 = i;
                super.A0M(2J8.A08, i);
                super.A0M(2J8.A04, i);
                return;
            }
            this.A08 = i;
        }
        this.A07 = i;
    }

    @Override // X.LH3
    public void A0P(CharSequence charSequence) {
        String strA0v = 7Bt.A0v(charSequence);
        if (strA0v == null) {
            ((AbstractC5347Mmr) this).A00 = true;
            strA0v = null;
        }
        this.A04 = strA0v;
    }

    public final void A0V(5nA r1) {
        this.A03 = r1;
    }

    public final void A0W(String str) {
        csz.A0n(str);
        this.A04 = str;
    }

    public final void A0X(String str) {
        if (str == null) {
            ((AbstractC5347Mmr) this).A00 = true;
            str = null;
        }
        this.A05 = str;
    }
}
