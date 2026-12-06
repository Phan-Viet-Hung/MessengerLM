package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lrs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3364Lrs extends 1NX {
    public static final Integer A05 = 0Rv.A07;
    public int A00;
    public C4713MaP A01;
    public C4443MPs A02;
    public fum A03;
    public fum A04;

    public 1Jx render(2Gk r69) {
        Fqo fqoA0G;
        csz.A0q(r69, 0);
        C4443MPs c4443MPs = this.A02;
        String str = c4443MPs.A04;
        if (str == null) {
            str = "";
        }
        fum fumVar = this.A04;
        if (fumVar == null || str.length() <= 0) {
            fumVar = null;
        }
        20X r5 = 1Rt.A02;
        1Rt r58 = 2H1.A0j(2H1.A02(r5), AbstractC5346Mmq.A0K(r69, MGX.A0Z), AbstractC5346Mmq.A0K(r69, MGX.A0Y));
        2JR r53 = 2JR.A06;
        2JS r62 = 2JS.A07;
        ArrayList arrayListA0z = 001.A0z();
        String strA0y = AbstractC5346Mmq.A0P(r69, MGU.A0O) ? Fv5.A0y(r69, String.valueOf(this.A00 + 1), this.A02.A03, 2132029623) : this.A02.A03;
        MGV mgv = MGV.A0Q;
        MGY mgy = MGY.A2d;
        1QN r18 = 1QN.A07;
        1RT r20 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z.add(new C3489Ltt(null, null, null, r18, null, r20, mgy, mgv, gqK, strA0y, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        2JS r12 = 2JS.A04;
        long jA09 = AbstractC5346Mmq.A09(r69, MGX.A0T);
        1Rt r47 = 2H1.A0O(ANS.A0P(r5, 2J6.A07()), Fv5.A0o());
        1S9 r48 = 1S9.A06(jA09);
        ArrayList arrayListA0z2 = 001.A0z();
        8f2 r6 = Fv3.A0G(r69);
        r6.A28("MetaAIPlannerSourceComponent");
        r6.A0f(16.0f);
        r6.A0S(16.0f);
        r6.A1X(r12);
        2Qr r7 = new 2Qr(2Qp.A0i);
        7HS r4 = 7HS.A0V;
        r7.A04(AbstractC5346Mmq.A0E(r69, r4, null));
        r7.A0M = 8f6.A05;
        ANS.A1A(r6, r7);
        C4443MPs c4443MPs2 = this.A02;
        String str2 = c4443MPs2.A01;
        if (str2 != null) {
            Uri uriA04 = null;
            try {
                uriA04 = 09E.A04(str2);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            fqoA0G = 8f3.A03(uriA04, c4443MPs2.A05);
        } else {
            fqoA0G = AbstractC5346Mmq.A0G(r69, r4, null);
        }
        r6.A27(fqoA0G);
        r6.A25(new LIB(r69, this, 8));
        ANS.A1B(r6, arrayListA0z2);
        String str3 = c4443MPs2.A04;
        if (str3 == null) {
            str3 = "";
        }
        Uri uriA05 = null;
        try {
            uriA05 = 09E.A04(3C9.A0H(str3, "www.", ""));
        } catch (SecurityException | UnsupportedOperationException unused2) {
        }
        arrayListA0z2.add(new C3489Ltt(TextUtils.TruncateAt.END, null, null, r18, null, r20, MGY.A2p, MGV.A05, gqK, String.valueOf(uriA05 != null ? uriA05.getHost() : null), null, null, null, null, null, 1, 0, 0, false, false, false, false));
        arrayListA0z.add(new 2JV(r47, r48, (1S9) null, (1S9) null, (2JS) null, r12, r53, (5tT) null, (String) null, arrayListA0z2, false));
        return MU6.A00(new 2IP(r58, (1S9) null, (1S9) null, (2JS) null, r62, r53, (5tT) null, (String) null, arrayListA0z, false), c4443MPs.A03, new C6516NKq(str, this, 21), fumVar != null ? new NOZ(str, fumVar, 29) : null);
    }
}
