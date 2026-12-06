package X;

import android.text.TextUtils;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2965LlR extends 1NX {
    public InterfaceC6707NSb A00;
    public Mm8 A01;
    public AbstractC1742LCp A02;
    public Integer A03;
    public String A04;

    /* JADX WARN: Code duplicated, block: B:27:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    public 1Jx render(2Gk r14) {
        boolean z;
        boolean zA0q;
        1Jx c2801Lin;
        C6143N3r c6143N3r;
        csz.A0q(r14, 0);
        r14.A09(202624907, 0);
        try {
            Function1 function1A03 = C6613NOk.A03(r14, this, 134);
            r14.A09(202624908, 0);
            ex6 ex6VarA01 = AbstractC4917Mdm.A01(r14, "android.permission.CAMERA", function1A03);
            r14.A07();
            r14.A09(202624909, 0);
            2Vu r8 = C6564NMm.A01(r14, 34);
            r14.A09(202624910, 0);
            NRR nrr = (NRR) 4a9.A01(r14, this.A02.A08());
            r14.A07();
            boolean z2 = nrr instanceof C6143N3r;
            C6143N3r c6143N3r2 = null;
            if (!z2 || (c6143N3r = (C6143N3r) nrr) == null) {
                z = false;
                if (z2) {
                }
                Boolean bool = (Boolean) r8.getValue();
                boolean zBooleanValue = bool.booleanValue();
                r14.A09(202624911, 0);
                Boolean boolValueOf = Boolean.valueOf(z);
                int i = ex6VarA01.A00;
                eTw etw = new eTw();
                etw.A00 = i;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                2Vw.A00(r14, new NLI(8, r8, this, ex6VarA01, zBooleanValue, z), new Object[]{boolValueOf, etw, bool});
                r14.A07();
                r14.A09(202624912, 0);
                zA0q = 002.A0q(i, 0);
                2Vw.A00(r14, C6571NMt.A02(ex6VarA01, c6143N3r2, this, 116), new Object[]{c6143N3r2, Boolean.valueOf(zA0q)});
                r14.A07();
                if (c6143N3r2 == null) {
                    return AbstractC1600L6t.A0P();
                }
                if (zA0q) {
                    Mm8 mm8 = this.A01;
                    C6613NOk c6613NOkA04 = C6613NOk.A04(this, 133);
                    20X r1 = 1Rt.A02;
                    Integer num = this.A03;
                    csz.A0q(mm8, 1);
                    csz.A0h(num);
                    c2801Lin = new C2966LlS();
                    c2801Lin.A02 = c6143N3r2;
                    c2801Lin.A01 = mm8;
                    c2801Lin.A04 = c6613NOkA04;
                    c2801Lin.A00 = r1;
                    c2801Lin.A03 = num;
                } else {
                    CharSequence charSequenceExpandTemplate = TextUtils.expandTemplate(2ZT.A0I(r14, 2132028321), this.A04);
                    csz.A0a(charSequenceExpandTemplate);
                    String strA0I = 2ZT.A0I(r14, 2132028320);
                    20X r0 = 1Rt.A02;
                    c2801Lin = new C2801Lin();
                    c2801Lin.A01 = charSequenceExpandTemplate;
                    c2801Lin.A02 = strA0I;
                    c2801Lin.A00 = r0;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2801Lin;
            }
            z = c6143N3r.A03;
            c6143N3r2 = (C6143N3r) nrr;
            Boolean bool2 = (Boolean) r8.getValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            r14.A09(202624911, 0);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            int i2 = ex6VarA01.A00;
            eTw etw2 = new eTw();
            etw2.A00 = i2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            2Vw.A00(r14, new NLI(8, r8, this, ex6VarA01, zBooleanValue2, z), new Object[]{boolValueOf2, etw2, bool2});
            r14.A07();
            r14.A09(202624912, 0);
            zA0q = 002.A0q(i2, 0);
            2Vw.A00(r14, C6571NMt.A02(ex6VarA01, c6143N3r2, this, 116), new Object[]{c6143N3r2, Boolean.valueOf(zA0q)});
            r14.A07();
            if (c6143N3r2 == null) {
                return AbstractC1600L6t.A0P();
            }
            if (zA0q) {
                Mm8 mm9 = this.A01;
                C6613NOk c6613NOkA05 = C6613NOk.A04(this, 133);
                20X r2 = 1Rt.A02;
                Integer num2 = this.A03;
                csz.A0q(mm9, 1);
                csz.A0h(num2);
                c2801Lin = new C2966LlS();
                c2801Lin.A02 = c6143N3r2;
                c2801Lin.A01 = mm9;
                c2801Lin.A04 = c6613NOkA05;
                c2801Lin.A00 = r2;
                c2801Lin.A03 = num2;
            } else {
                CharSequence charSequenceExpandTemplate2 = TextUtils.expandTemplate(2ZT.A0I(r14, 2132028321), this.A04);
                csz.A0a(charSequenceExpandTemplate2);
                String strA0I2 = 2ZT.A0I(r14, 2132028320);
                20X r3 = 1Rt.A02;
                c2801Lin = new C2801Lin();
                c2801Lin.A01 = charSequenceExpandTemplate2;
                c2801Lin.A02 = strA0I2;
                c2801Lin.A00 = r3;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2801Lin;
        } catch (Throwable th) {
            r14.A07();
            throw th;
        }
    }
}
