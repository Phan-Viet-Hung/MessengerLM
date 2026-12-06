package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.fds.FDSButton;
import com.facebook.messaging.montage.archive.MontageArchiveFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lnd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3101Lnd extends 1NX {
    public int A00;
    public Drawable A01;
    public View.OnClickListener A02;
    public C4607MWg A03;
    public MigColorScheme A04;
    public CharSequence A05;
    public CharSequence A06;
    public CharSequence A07;
    public boolean A08;

    public 1Jx render(2Gk r34) {
        csz.A0q(r34, 0);
        2JR r28 = 2JR.A03;
        2JS r27 = 2JS.A04;
        20X r12 = 1Rt.A02;
        1Rt r0 = 2QL.A0Q(2H1.A0W(r12, 4HX.A0S(r34, 2132410379)), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        MigColorScheme migColorScheme = this.A04;
        1Rt r23 = Fv5.A0X(r0, migColorScheme);
        ArrayList arrayListA0z = 001.A0z();
        1PS r10 = r34.A0D;
        2KG r5 = 2KB.A04(r10);
        r5.A26(this.A01);
        r5.A23(migColorScheme.ChD());
        r5.A10(2132410396);
        r5.A19(2132410396);
        CharSequence charSequence = this.A07;
        CharSequence charSequence2 = this.A06;
        r5.A1m(002.A0J(charSequence2, " ", 18m.A0m(charSequence)));
        Fv7.A1H(r5, arrayListA0z);
        2RU r6 = 1Rq.A04(r10, 0);
        r6.A2L(false);
        r6.A2B(3);
        r6.A2K(charSequence);
        r6.A2G(2132410378);
        r6.A2C(migColorScheme.ChL());
        r6.A26();
        2J8 r1 = 2J8.A09;
        r6.A1e(r1, 2132410478);
        2J8 r8 = 2J8.A03;
        r6.A1e(r8, 2132410381);
        Fv3.A1S(r6, arrayListA0z);
        ArrayList arrayListA0z2 = 001.A0z();
        if (this.A08) {
            2KG r7 = 2KB.A04(r10);
            r7.A25(this.A00);
            r7.A10(2132410478);
            r7.A19(2132410478);
            r7.A23(migColorScheme.ChD());
            r7.A1e(r1, 2132410368);
            r7.A1Y(2J8.A07, 2.1324104E9f);
            Fv7.A1H(r7, arrayListA0z2);
        }
        if (charSequence2 != null && charSequence2.length() != 0) {
            2RU r2 = 1Rq.A04(r10, 0);
            r2.A2L(false);
            r2.A2K(charSequence2);
            r2.A2G(2132410478);
            r2.A2C(migColorScheme.ChL());
            r2.A26();
            r2.A1e(r8, 2132410382);
            Fv3.A1S(r2, arrayListA0z2);
        }
        arrayListA0z.add(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        CharSequence charSequence3 = this.A05;
        if (charSequence3 != null && charSequence3.length() != 0) {
            Integer num = 0Rv.A00;
            arrayListA0z.add(new FDSButton(null, null, num, num, num, charSequence3.toString(), C6616NOn.A02(r34, this, 77), false, true, false));
        }
        2IP r22 = new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, r27, r28, (5tT) null, (String) null, arrayListA0z, false);
        C4607MWg c4607MWg = this.A03;
        if (c4607MWg != null) {
            MontageArchiveFragment.A03(c4607MWg.A00);
        }
        return r22;
    }
}
