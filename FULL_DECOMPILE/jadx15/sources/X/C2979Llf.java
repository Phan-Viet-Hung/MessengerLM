package X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.Llf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2979Llf extends 1NX {
    public MN1 A00;
    public MN1 A01;
    public iS3 A02;
    public List A03;
    public fum A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r67) throws 0S4 {
        csz.A0q(r67, 0);
        r67.A09(-748058401, 0);
        try {
            2Vu r6 = Fv5.A0H(r67, C6562NMk.A04(this, 37));
            Object value = this.A01;
            if (value == null) {
                value = r6.getValue();
            }
            List list = this.A03;
            int iIndexOf = list.indexOf(value);
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            r67.A09(-748058400, 0);
            fum fumVarA12 = Fv3.A12(r67, new L95(30, value, r6, this));
            r67.A09(-748058399, 0);
            2mN r3 = Fv3.A0X("tab_indicator");
            r3.A04(2ae.A09);
            Fv3.A1F(new 1ja(), r3, 250);
            2mc.A00(r67, r3);
            20X r7 = Fv3.A0R(r67);
            1Rt r9 = 2H1.A08(r7, 100.0f);
            Float fA0i = ANR.A0i();
            1Rt r56 = 2QL.A0Q(r9, (1S9) null, (Float) null, fA0i, (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            1Rt r45 = 2Jv.A09(2QL.A0Q(r7, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), "android.widget.TabWidget");
            ArrayList arrayListA0z2 = 001.A0z();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                MN1 mn1 = (MN1) obj;
                boolean zA0q = 002.A0q(i, iIndexOf);
                String str = mn1.A00;
                MGV mgv = MGV.A1f;
                iS3 is3 = this.A02;
                arrayListA0z2.add(new C3489Ltt(null, null, 2H1.A0V(20Y.A0g(2Jv.A09(2Jv.A07(20Y.A0T(2H1.A08(r7, 100.0f / this.A03.size()), new NNC(i, 8, fumVarA12, mn1)), str), "android.app.ActionBar$Tab"), zA0q), AbstractC5346Mmq.A0K(r67, MGX.A2I)), 1QN.A01, null, 1RT.A03, zA0q ? is3.A01 : is3.A03, mgv, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                i = i2;
            }
            1Rt r10 = 2H1.A08(2QL.A08(AbstractC1601L6u.A0X(r7, new 2JV(r45, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z), Fv8.A0o()), 100.0f);
            iS3 is4 = this.A02;
            arrayListA0z.add(new 2JV(4bK.A01(r67.A0D, AbstractC5346Mmq.A0H(r67, AbstractC5346Mmq.A0J(r67, 2H1.A08(2QL.A0W(AbstractC1601L6u.A0X(r7, new 2JV(AbstractC5346Mmq.A0H(r67, AbstractC5346Mmq.A0J(r67, r10, is4.A05), is4.A02, null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), arrayListA0z), (Float) null, Float.valueOf((iIndexOf * 100.0f) / list.size()), (Float) null, (Float) null, fA0i, (Float) null, (Float) null), 100.0f / list.size()), is4.A04), is4.A00, null), "tab_indicator"), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            return new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r67.A07();
            throw th;
        }
    }
}
