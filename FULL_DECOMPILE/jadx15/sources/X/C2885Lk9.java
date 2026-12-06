package X;

import android.text.TextUtils;
import androidx.lifecycle.ViewModelKt;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lk9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2885Lk9 extends 1NX {
    public InterfaceC6707NSb A00;
    public Mm8 A01;
    public AbstractC1742LCp A02;
    public String A03;

    /* JADX WARN: Code duplicated, block: B:27:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d7  */
    public 1Jx render(2Gk r15) {
        boolean z;
        boolean zA0q;
        1Jx c2801Lin;
        C6143N3r c6143N3r;
        csz.A0q(r15, 0);
        r15.A09(-1841698419, 0);
        try {
            Function1 function1A03 = C6613NOk.A03(r15, this, 127);
            r15.A09(-1841698418, 0);
            ex6 ex6VarA01 = AbstractC4917Mdm.A01(r15, "android.permission.CAMERA", function1A03);
            r15.A07();
            r15.A09(-1841698417, 0);
            2Vu r9 = C6564NMm.A01(r15, 29);
            r15.A09(-1841698416, 0);
            AbstractC1742LCp abstractC1742LCp = this.A02;
            NRR nrr = (NRR) 4a9.A01(r15, abstractC1742LCp.A08());
            r15.A07();
            boolean z2 = nrr instanceof C6143N3r;
            C6143N3r c6143N3r2 = null;
            if (!z2 || (c6143N3r = (C6143N3r) nrr) == null) {
                z = false;
                if (z2) {
                }
                Boolean bool = (Boolean) r9.getValue();
                boolean zBooleanValue = bool.booleanValue();
                r15.A09(-1841698415, 0);
                Boolean boolValueOf = Boolean.valueOf(z);
                int i = ex6VarA01.A00;
                eTw etw = new eTw();
                etw.A00 = i;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                2Vw.A00(r15, new NLI(7, r9, this, ex6VarA01, zBooleanValue, z), new Object[]{boolValueOf, etw, bool});
                r15.A07();
                r15.A09(-1841698414, 0);
                zA0q = 002.A0q(i, 0);
                2Vw.A00(r15, C6571NMt.A02(ex6VarA01, c6143N3r2, this, 115), new Object[]{c6143N3r2, Boolean.valueOf(zA0q)});
                r15.A07();
                if (c6143N3r2 == null) {
                    return AbstractC1600L6t.A0P();
                }
                if (zA0q) {
                    InterfaceC6707NSb interfaceC6707NSb = this.A00;
                    5zU viewModelScope = ViewModelKt.getViewModelScope(abstractC1742LCp);
                    Mm8 mm8 = this.A01;
                    C6613NOk c6613NOkA04 = C6613NOk.A04(this, 126);
                    20X r0 = 1Rt.A02;
                    csz.A0q(interfaceC6707NSb, 0);
                    csz.A0g(mm8);
                    c2801Lin = new C3590LvX();
                    c2801Lin.A01 = interfaceC6707NSb;
                    c2801Lin.A03 = c6143N3r2;
                    c2801Lin.A05 = viewModelScope;
                    c2801Lin.A02 = mm8;
                    c2801Lin.A04 = c6613NOkA04;
                    c2801Lin.A00 = r0;
                } else {
                    CharSequence charSequenceExpandTemplate = TextUtils.expandTemplate(2ZT.A0I(r15, 2132028321), this.A03);
                    csz.A0a(charSequenceExpandTemplate);
                    String strA0I = 2ZT.A0I(r15, 2132028320);
                    20X r1 = 1Rt.A02;
                    c2801Lin = new C2801Lin();
                    c2801Lin.A01 = charSequenceExpandTemplate;
                    c2801Lin.A02 = strA0I;
                    c2801Lin.A00 = r1;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2801Lin;
            }
            z = c6143N3r.A03;
            c6143N3r2 = (C6143N3r) nrr;
            Boolean bool2 = (Boolean) r9.getValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            r15.A09(-1841698415, 0);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            int i2 = ex6VarA01.A00;
            eTw etw2 = new eTw();
            etw2.A00 = i2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            2Vw.A00(r15, new NLI(7, r9, this, ex6VarA01, zBooleanValue2, z), new Object[]{boolValueOf2, etw2, bool2});
            r15.A07();
            r15.A09(-1841698414, 0);
            zA0q = 002.A0q(i2, 0);
            2Vw.A00(r15, C6571NMt.A02(ex6VarA01, c6143N3r2, this, 115), new Object[]{c6143N3r2, Boolean.valueOf(zA0q)});
            r15.A07();
            if (c6143N3r2 == null) {
                return AbstractC1600L6t.A0P();
            }
            if (zA0q) {
                InterfaceC6707NSb interfaceC6707NSb2 = this.A00;
                5zU viewModelScope2 = ViewModelKt.getViewModelScope(abstractC1742LCp);
                Mm8 mm9 = this.A01;
                C6613NOk c6613NOkA05 = C6613NOk.A04(this, 126);
                20X r2 = 1Rt.A02;
                csz.A0q(interfaceC6707NSb2, 0);
                csz.A0g(mm9);
                c2801Lin = new C3590LvX();
                c2801Lin.A01 = interfaceC6707NSb2;
                c2801Lin.A03 = c6143N3r2;
                c2801Lin.A05 = viewModelScope2;
                c2801Lin.A02 = mm9;
                c2801Lin.A04 = c6613NOkA05;
                c2801Lin.A00 = r2;
            } else {
                CharSequence charSequenceExpandTemplate2 = TextUtils.expandTemplate(2ZT.A0I(r15, 2132028321), this.A03);
                csz.A0a(charSequenceExpandTemplate2);
                String strA0I2 = 2ZT.A0I(r15, 2132028320);
                20X r3 = 1Rt.A02;
                c2801Lin = new C2801Lin();
                c2801Lin.A01 = charSequenceExpandTemplate2;
                c2801Lin.A02 = strA0I2;
                c2801Lin.A00 = r3;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c2801Lin;
        } catch (Throwable th) {
            r15.A07();
            throw th;
        }
    }
}
