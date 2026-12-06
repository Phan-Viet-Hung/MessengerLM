package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lur, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3548Lur extends 1NX {
    public final N01 A00;
    public final InterfaceC7003NbW A01;
    public final CharSequence A02;
    public final CharSequence A03;
    public final Function0 A04;
    public final 1Jx A05;
    public final 1Rt A06;
    public final String A07;

    public C3548Lur(1Jx r1, 1Rt r2, N01 n01, InterfaceC7003NbW interfaceC7003NbW, CharSequence charSequence, CharSequence charSequence2, String str, Function0 function0) {
        this.A02 = charSequence;
        this.A05 = r1;
        this.A03 = charSequence2;
        this.A01 = interfaceC7003NbW;
        this.A00 = n01;
        this.A04 = function0;
        this.A07 = str;
        this.A06 = r2;
    }

    public 1Jx render(2Gk r18) {
        String strAtf;
        csz.A0n(r18);
        CharSequence charSequence = this.A02;
        CharSequence charSequence2 = this.A03;
        Function0 function0 = this.A04;
        boolean z = function0 != null;
        String string = this.A07;
        if (string == null) {
            StringBuilder sbA0q = 001.A0q();
            InterfaceC7003NbW interfaceC7003NbW = this.A01;
            if (interfaceC7003NbW != null && (strAtf = interfaceC7003NbW.Atf()) != null) {
                sbA0q.append(strAtf);
            }
            if (charSequence != null) {
                001.A1K(sbA0q, charSequence);
            }
            if (charSequence2 != null) {
                001.A1K(sbA0q, charSequence2);
            }
            string = sbA0q.toString();
        }
        1Jx r5 = this.A05;
        InterfaceC7003NbW interfaceC7003NbW2 = this.A01;
        Integer num = (interfaceC7003NbW2 == null || !(interfaceC7003NbW2 instanceof N01) || (charSequence == null ? charSequence2 == null : charSequence2 != null)) ? null : 0Rv.A01;
        C6043Mzr c6043Mzr = new C6043Mzr();
        c6043Mzr.A02 = null;
        c6043Mzr.A00 = null;
        c6043Mzr.A01 = null;
        c6043Mzr.A03 = num;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Function0 function1 = z ? function0 : null;
        N01 n01 = this.A00;
        20X r7 = this.A06;
        if (r7 == null) {
            r7 = 1Rt.A02;
        }
        return new C3626Lw8(r5, null, r7, c6043Mzr, interfaceC7003NbW2, n01, charSequence, null, charSequence2, string, null, function1);
    }

    public C3548Lur() {
        this(null, null, null, null, null, null, null, null);
    }
}
