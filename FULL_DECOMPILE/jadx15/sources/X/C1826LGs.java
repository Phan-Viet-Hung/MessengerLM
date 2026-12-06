package X;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.Spanned;
import android.util.TypedValue;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* JADX INFO: renamed from: X.LGs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1826LGs extends LH3 {
    public int A00;
    public int A01;
    public MCC A02;
    public MEL A03;
    public MZ1 A04;
    public Boolean A05;
    public CharSequence A06;
    public Float A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public C1826LGs(1PS r2) {
        super(r2);
        this.A04 = MZ1.A0I;
        this.A08 = true;
        this.A02 = MCC.ON_SURFACE;
    }

    public static final C2507LdI A00(MCC mcc) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        float fBXy;
        float fBXy2;
        float fBXy3;
        long j;
        MobileConfigUnsafeContext mobileConfigUnsafeContextA0M = 18l.A0M(mcc);
        int iOrdinal = mcc.ordinal();
        if (iOrdinal == 2 || iOrdinal == 4) {
            mobileConfigUnsafeContext = mobileConfigUnsafeContextA0M;
            fBXy = (float) mobileConfigUnsafeContext.BXy(73183910560071762L);
            fBXy2 = (float) mobileConfigUnsafeContext.BXy(73183910556926027L);
            fBXy3 = (float) mobileConfigUnsafeContext.BXy(73183910560006225L);
            j = 73183910557122637L;
        } else {
            if (iOrdinal != 5) {
                return new C2507LdI(0.0f, 0.0f, 0.0f, 0.0f);
            }
            mobileConfigUnsafeContext = mobileConfigUnsafeContextA0M;
            fBXy = (float) mobileConfigUnsafeContext.BXy(73183910559809614L);
            fBXy2 = (float) mobileConfigUnsafeContext.BXy(73183910559875151L);
            fBXy3 = (float) mobileConfigUnsafeContext.BXy(73183910560137299L);
            j = 73183910559940688L;
        }
        return new C2507LdI(fBXy, fBXy2, fBXy3, (float) mobileConfigUnsafeContext.BXy(j));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009c  */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        Object objG0H;
        boolean z;
        csz.A0q(c4439MPo, 0);
        1kA r13 = 1kA.A00();
        NTL ntl = r13.A00;
        if (ntl.E2A()) {
            CharSequence charSequence = this.A06;
            if (charSequence == null) {
                throw 001.A0Q("Required value was null.");
            }
            MEL mel = this.A03;
            if (mel == null) {
                throw 001.A0Q("Required value was null.");
            }
            4O7 r10 = (4O7) A0B().A03.get();
            if (r10 == null) {
                objG0H = null;
            } else {
                4MF r11 = c4439MPo.A04;
                float fA01 = 6jp.A01(r11, mel);
                Float f = this.A07;
                1PS r2 = super.A02;
                Resources resourcesA04 = r2.A04();
                float fFloatValue = Float.valueOf(AbstractC4867Mcy.A01(f, fA01, resourcesA04.getConfiguration().fontScale)).floatValue();
                int iA00 = 4HW.A00(this.A0A ? Math.round(TypedValue.applyDimension(2, fFloatValue, resourcesA04.getDisplayMetrics())) : super.A03.A04(fFloatValue));
                Typeface typefaceA04 = 6jp.A04(r2.A0B, r11, mel);
                C2507LdI c2507LdIA00 = A00(A0V());
                CharSequence charSequenceEHG = this.A04.A0F ? this.A06 : r10.EHG(iA00, charSequence);
                2RU r3 = 1Rq.A04(r2, 0);
                r3.A2K(charSequenceEHG);
                if (this.A0A) {
                    r3.A2F(iA00);
                } else {
                    r3.A2A(fFloatValue);
                }
                r3.A2M(false);
                if (this.A04.A0G) {
                    z = c2507LdIA00.A03 <= 1.0f;
                }
                r3.A2L(z);
                1Rq r4 = r3.A01;
                r4.A0A = 0;
                r4.A0D = c4439MPo.A00(1js.A0E);
                r3.A2H(typefaceA04);
                csz.A0n(c4439MPo);
                MZ1 mz1 = this.A04;
                1js r6 = 1js.A1h;
                C5224Mk3 c5224Mk3 = mz1.A06;
                r3.A2C(c5224Mk3 == null ? c4439MPo.A00(r6) : c4439MPo.A01(c5224Mk3));
                MZ1 mz2 = this.A04;
                MR1.A00(mz2, r3, r4);
                float f2 = mz2.A03;
                1PW r7 = ((3DF) r3).A03;
                r4.A0K = r7.A03(f2);
                MZ1 mz3 = this.A04;
                r4.A0a = mz3.A0A;
                r4.A0W = mz3.A07;
                float fFloatValue2 = Float.valueOf(AbstractC4867Mcy.A00(this.A07, 6jp.A00(r11, r13, mel) + super.A03.A07(2131492885), resourcesA04.getConfiguration().fontScale)).floatValue();
                if (this.A09) {
                    r4.A01 = r7.A03(0.0f);
                } else if (this.A0A) {
                    r4.A03 = TypedValue.applyDimension(2, fFloatValue2, resourcesA04.getDisplayMetrics());
                } else {
                    r3.A27(fFloatValue2);
                }
                MZ1 mz4 = this.A04;
                4Yc r0 = mz4.A09;
                if (r0 != null) {
                    r4.A0Z = r0;
                }
                5dD r1 = mz4.A05;
                if (r1 != null) {
                    r4.A0U = r1;
                }
                if ((charSequence instanceof Spanned) && mz4.A0E) {
                    r4.A0c = true;
                    r4.A00 = mz4.A00;
                    r4.A0A = c4439MPo.A00(1js.A1A);
                    AbstractC1603L6w.A14((Spanned) charSequence, r3, charSequence);
                }
                if (typefaceA04 != null) {
                    AbstractC5202Mje.A00(typefaceA04, r3, iA00, this.A01, this.A00);
                }
                float f3 = c2507LdIA00.A03;
                if (f3 > 0.0f) {
                    r4.A0M = AbstractC1602L6v.A07(c2507LdIA00.A02);
                    r4.A05 = r7.A03(0.0f);
                    r4.A06 = r7.A03(0.0f);
                    r3.A28(f3);
                }
                float f4 = c2507LdIA00.A01;
                if (f4 > 0.0f) {
                    r4.A04 = r7.A03(f4);
                    r4.A0L = AbstractC1602L6v.A07(c2507LdIA00.A00);
                }
                Boolean bool = this.A05;
                objG0H = r3;
                if (bool != null) {
                    r3.A1z(bool.booleanValue());
                    objG0H = r3;
                }
            }
        } else {
            objG0H = ntl.G0H("fds_text_build", L89.A00(c4439MPo, r13, this, 15));
        }
        return (3DF) objG0H;
    }

    public final MCC A0V() {
        C5224Mk3 c5224Mk3;
        1js r1;
        return (!this.A08 || (c5224Mk3 = this.A04.A06) == null || (r1 = c5224Mk3.A02) == null || !((r1 == 1js.A11 || r1 == 1js.A1O || r1 == 1js.A1j || r1 == 1js.A2E || r1 == 1js.A1g || r1 == 1js.A24) && this.A02 == MCC.ON_SURFACE)) ? this.A02 : MCC.ON_MEDIA;
    }

    public final void A0W(MZ1 mz1) {
        this.A04 = mz1;
    }

    public void A0X(2J8 r2, float f) {
        csz.A0n(r2);
        A0M(r2, super.A03.A03(f));
    }

    public void A0Y(2J8 r2, float f) {
        AbstractC5347Mmr.A0U(this, super.A03, r2, f);
    }

    @Override // X.LH3
    /* JADX INFO: renamed from: A0Z, reason: merged with bridge method [inline-methods] */
    public void A0M(2J8 r3, int i) {
        int iA03 = 4HW.A03(r3);
        if (iA03 == 1) {
            this.A01 = i;
            return;
        }
        if (iA03 != 3) {
            if (iA03 != 7) {
                if (iA03 != 8) {
                    super.A0M(r3, i);
                    return;
                }
                this.A01 = i;
                this.A00 = i;
                super.A0M(2J8.A08, i);
                super.A0M(2J8.A04, i);
                return;
            }
            this.A01 = i;
        }
        this.A00 = i;
    }

    public void A0a(2J8 r2, int i) {
        A0M(r2, super.A03.A06(i));
    }
}
