package X;

import androidx.lifecycle.MutableLiveData;
import com.fbpay.w3c.CardDetails;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3186Lp0 extends 1NX {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public MutableLiveData A04;
    public MutableLiveData A05;
    public MutableLiveData A06;
    public MutableLiveData A07;
    public emx A08;
    public 1Pz A09;
    public 1Pz A0A;
    public List A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function0 A0E;
    public Function1 A0F;
    public Function1 A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    /* JADX WARN: Code duplicated, block: B:61:0x0199  */
    /* JADX WARN: Code duplicated, block: B:63:0x019f  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a9 A[PHI: r36
      0x01a9: PHI (r36v3 boolean) = (r36v0 boolean), (r36v4 boolean) binds: [B:66:0x01a7, B:64:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:78:0x0212  */
    /* JADX WARN: Code duplicated, block: B:79:0x0215  */
    /* JADX WARN: Code duplicated, block: B:80:0x0223  */
    /* JADX WARN: Code duplicated, block: B:82:0x0228  */
    public 1Jx render(2Gk r68) {
        int i;
        Integer num;
        C6557NMf c6557NMfA02;
        boolean z;
        boolean z2;
        Integer num2;
        int i2;
        csz.A0q(r68, 0);
        r68.A09(-603998035, 0);
        try {
            boolean zA1a = 4HX.A1a(AbstractC1604L6x.A0Y(this.A03, r68));
            r68.A09(-603998034, 0);
            int iA01 = 18n.A01(AbstractC1604L6x.A0d(this.A07, r68));
            r68.A09(-603998033, 0);
            Function1 function1A02 = C6610NOh.A02(r68, this, 8);
            CardDetails cardDetails = (CardDetails) this.A0B.get(iA01);
            boolean zA1V = 18m.A1V(cardDetails.A04, false);
            r68.A09(-603998032, 0);
            2Vu r13 = Fv5.A0H(r68, C6566NMo.A07(5));
            r68.A09(-603998031, 0);
            Function1 function1A03 = C6610NOh.A02(r68, r13, 7);
            r68.A09(-603998030, 0);
            String strA0f = AbstractC1604L6x.A0f(this.A00, r68);
            if (strA0f == null) {
                strA0f = "";
            }
            r68.A09(-603998029, 0);
            boolean zA1a2 = 4HX.A1a(AbstractC1604L6x.A0Y(this.A01, r68));
            r68.A09(-603998028, 0);
            Function1 function1A04 = C6610NOh.A02(r68, this, 6);
            this.A0G.invoke(C6569NMr.A03(r68, this, 1));
            int iA00 = emu.A00(cardDetails);
            boolean zA0D = emu.A0D(cardDetails, strA0f);
            r68.A09(-603998027, 0);
            String strA0f2 = AbstractC1604L6x.A0f(this.A06, r68);
            if (strA0f2 == null) {
                strA0f2 = "";
            }
            r68.A09(-603998026, 0);
            boolean zA1a3 = 4HX.A1a(AbstractC1604L6x.A0Y(this.A02, r68));
            int i3 = WsZ.A01(cardDetails.A0C).maxCardLength;
            StringBuilder sbA0q = 001.A0q();
            int length = strA0f2.length();
            for (int i4 = 0; i4 < length; i4++) {
                char cCharAt = strA0f2.charAt(i4);
                if (Character.isDigit(cCharAt)) {
                    sbA0q.append(cCharAt);
                }
            }
            boolean zA0q = 002.A0q(sbA0q.toString().length(), i3);
            r68.A09(-1544069822, 0);
            Function1 function1A0r = Fv4.A0r(r68, new C6603NOa(cardDetails, r68, this, strA0f, 0));
            r68.A09(-1544069821, 0);
            2Vw.A00(r68, new C6524NKy(0, r68, this, zA1V), new Object[]{Integer.valueOf(iA01)});
            r68.A07();
            r68.A09(-1544069820, 0);
            boolean zA1a4 = 4HX.A1a(AbstractC1604L6x.A0Y(this.A04, r68));
            r68.A09(-1544069819, 0);
            Function0 function0A11 = Fv3.A11(r68, C6557NMf.A02(this, 5));
            r68.A09(-1544069818, 0);
            dwD dwd = (dwD) K22.A00(this.A05, r68);
            r68.A07();
            boolean z3 = dwd == dwD.A04 || (!(zA1V && zA1a3) && zA0D);
            emx emxVar = this.A08;
            7Uc r3 = emxVar.A0F;
            boolean zA01 = 7Uc.A01(r3, 7V0.A0Q, true);
            7Uc r4 = r3;
            boolean zA00 = 7Uc.A00(r4, eGv.A0e, true);
            boolean zA02 = 7Uc.A00(r4, eGv.A0d, true);
            boolean z4 = this.A0I;
            String strA0I = null;
            Integer numValueOf = null;
            if (z4 && !zA1V) {
                strA0I = 2ZT.A0I(r68, 2132017733);
            }
            boolean z5 = this.A0H;
            if (!z5) {
                i2 = zA1V ? 2132017477 : 2132017475;
                if (z4 || zA1V) {
                    i = 2132017221;
                    if (z5) {
                        i = 2132017243;
                    }
                } else {
                    i = 2132017734;
                }
                if (zA00) {
                    num = null;
                    c6557NMfA02 = null;
                } else {
                    num = 2132017239;
                    c6557NMfA02 = C6557NMf.A02(this, 3);
                }
                if (zA1a) {
                    z = false;
                    if (zA1a) {
                        z2 = true;
                        if (!this.A0J) {
                        }
                    }
                    if (this.A0J) {
                        num2 = 2132017474;
                    } else {
                        num2 = null;
                    }
                    return new C3494Lty(emxVar, null, null, null, 2Qs.A08, null, null, null, numValueOf, num, dwd == dwD.A02 ? 2132017237 : null, num2, null, null, strA0I, C6557NMf.A02(this, 4), c6557NMfA02, new NOE(dwd, this, r68, r13, strA0f2, strA0f, function0A11, function1A02, function1A03, function1A0r, function1A04, iA01, i3, iA00, zA02, zA1V, zA0q, zA1a3, zA1a, zA1a2, zA1a4, zA01, zA0D), 2132017476, i, 2J6.A0H(), 2J6.A0d(5), z, z3, true, z2, false, false, zA02);
                }
                z = true;
                if (this.A0J) {
                    z = false;
                    if (zA1a) {
                        z2 = true;
                        if (!this.A0J) {
                        }
                    }
                } else {
                    z2 = true;
                    if (!this.A0J) {
                    }
                }
                if (this.A0J) {
                    num2 = 2132017474;
                } else {
                    num2 = null;
                }
                return new C3494Lty(emxVar, null, null, null, 2Qs.A08, null, null, null, numValueOf, num, dwd == dwD.A02 ? 2132017237 : null, num2, null, null, strA0I, C6557NMf.A02(this, 4), c6557NMfA02, new NOE(dwd, this, r68, r13, strA0f2, strA0f, function0A11, function1A02, function1A03, function1A0r, function1A04, iA01, i3, iA00, zA02, zA1V, zA0q, zA1a3, zA1a, zA1a2, zA1a4, zA01, zA0D), 2132017476, i, 2J6.A0H(), 2J6.A0d(5), z, z3, true, z2, false, false, zA02);
                z2 = false;
                if (this.A0J) {
                    num2 = 2132017474;
                } else {
                    num2 = null;
                }
                return new C3494Lty(emxVar, null, null, null, 2Qs.A08, null, null, null, numValueOf, num, dwd == dwD.A02 ? 2132017237 : null, num2, null, null, strA0I, C6557NMf.A02(this, 4), c6557NMfA02, new NOE(dwd, this, r68, r13, strA0f2, strA0f, function0A11, function1A02, function1A03, function1A0r, function1A04, iA01, i3, iA00, zA02, zA1V, zA0q, zA1a3, zA1a, zA1a2, zA1a4, zA01, zA0D), 2132017476, i, 2J6.A0H(), 2J6.A0d(5), z, z3, true, z2, false, false, zA02);
            }
            numValueOf = Integer.valueOf(i2);
            if (z4) {
                i = 2132017221;
                if (z5) {
                    i = 2132017243;
                }
            } else {
                i = 2132017221;
                if (z5) {
                    i = 2132017243;
                }
            }
            if (zA00) {
                num = null;
                c6557NMfA02 = null;
            } else {
                num = 2132017239;
                c6557NMfA02 = C6557NMf.A02(this, 3);
            }
            if (zA1a) {
                z = false;
                if (zA1a) {
                    z2 = true;
                    if (!this.A0J) {
                    }
                }
                if (this.A0J) {
                    num2 = 2132017474;
                } else {
                    num2 = null;
                }
                return new C3494Lty(emxVar, null, null, null, 2Qs.A08, null, null, null, numValueOf, num, dwd == dwD.A02 ? 2132017237 : null, num2, null, null, strA0I, C6557NMf.A02(this, 4), c6557NMfA02, new NOE(dwd, this, r68, r13, strA0f2, strA0f, function0A11, function1A02, function1A03, function1A0r, function1A04, iA01, i3, iA00, zA02, zA1V, zA0q, zA1a3, zA1a, zA1a2, zA1a4, zA01, zA0D), 2132017476, i, 2J6.A0H(), 2J6.A0d(5), z, z3, true, z2, false, false, zA02);
            }
            z = true;
            if (this.A0J) {
                z = false;
                if (zA1a) {
                    z2 = true;
                    if (!this.A0J) {
                    }
                }
            } else {
                z2 = true;
                if (!this.A0J) {
                }
            }
            if (this.A0J) {
                num2 = 2132017474;
            } else {
                num2 = null;
            }
            return new C3494Lty(emxVar, null, null, null, 2Qs.A08, null, null, null, numValueOf, num, dwd == dwD.A02 ? 2132017237 : null, num2, null, null, strA0I, C6557NMf.A02(this, 4), c6557NMfA02, new NOE(dwd, this, r68, r13, strA0f2, strA0f, function0A11, function1A02, function1A03, function1A0r, function1A04, iA01, i3, iA00, zA02, zA1V, zA0q, zA1a3, zA1a, zA1a2, zA1a4, zA01, zA0D), 2132017476, i, 2J6.A0H(), 2J6.A0d(5), z, z3, true, z2, false, false, zA02);
            z2 = false;
            if (this.A0J) {
                num2 = 2132017474;
            } else {
                num2 = null;
            }
            return new C3494Lty(emxVar, null, null, null, 2Qs.A08, null, null, null, numValueOf, num, dwd == dwD.A02 ? 2132017237 : null, num2, null, null, strA0I, C6557NMf.A02(this, 4), c6557NMfA02, new NOE(dwd, this, r68, r13, strA0f2, strA0f, function0A11, function1A02, function1A03, function1A0r, function1A04, iA01, i3, iA00, zA02, zA1V, zA0q, zA1a3, zA1a, zA1a2, zA1a4, zA01, zA0D), 2132017476, i, 2J6.A0H(), 2J6.A0d(5), z, z3, true, z2, false, false, zA02);
        } catch (Throwable th) {
            r68.A07();
            throw th;
        }
    }
}
