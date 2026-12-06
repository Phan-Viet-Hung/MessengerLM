package X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3577LvK extends 1NX {
    public static final float[] A0F = {60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f};
    public final int A00;
    public final Typeface A01;
    public final 9S6 A02;
    public final FbUserSession A03;
    public final 1Jx A04;
    public final 1Rt A05;
    public final 20V A06;
    public final MigColorScheme A07;
    public final NTT A08;
    public final C5209Mjl A09;
    public final VlK A0A;
    public final NTU A0B;
    public final ImmutableList A0C;
    public final Integer A0D;
    public final boolean A0E;

    public C3577LvK(Typeface typeface, 9S6 r2, FbUserSession fbUserSession, 1Jx r4, 1Rt r5, 20V r6, MigColorScheme migColorScheme, NTT ntt, C5209Mjl c5209Mjl, VlK vlK, NTU ntu, ImmutableList immutableList, Integer num, int i, boolean z) {
        Fv6.A1Z(ntt, migColorScheme, immutableList);
        this.A03 = fbUserSession;
        this.A08 = ntt;
        this.A07 = migColorScheme;
        this.A04 = r4;
        this.A0C = immutableList;
        this.A09 = c5209Mjl;
        this.A0A = vlK;
        this.A00 = i;
        this.A0B = ntu;
        this.A06 = r6;
        this.A0D = num;
        this.A01 = typeface;
        this.A02 = r2;
        this.A0E = z;
        this.A05 = r5;
    }

    public 1Jx render(2Gk r55) {
        2JV c3146LoM;
        csz.A0q(r55, 0);
        r55.A09(893585883, 0);
        try {
            2Vu r21 = AbstractC1602L6v.A0X(r55, L7G.A03(this, 81));
            r55.A09(893585884, 0);
            NTT ntt = this.A08;
            8w1 r9 = (8w1) C1664L9f.A02(r55, this, new Object[]{ntt}, 95);
            r55.A07();
            r55.A09(893585885, 0);
            NTU ntu = this.A0B;
            C5997Mz4 c5997Mz4 = (C5997Mz4) L7G.A01(r55, this, new Object[]{ntu}, 80);
            r55.A07();
            02y[] r19 = Fv9.A1b();
            2JS r28 = 2JS.A04;
            1Rt r2 = this.A05;
            20X r4 = 1Rt.A02;
            1Rt r44 = r2.A00(2H1.A0U(r4, 1S9.A06(9221401712017801216L)));
            ArrayList arrayListA0z = 001.A0z();
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r34 = 20Y.A02(r9, 2H1.A0d(2QL.A0Q(r4, (1S9) null, fValueOf, (Float) null, (Float) null), Fv4.A0d(r55.Fzs(2ZT.A0A(r55))), Fv4.A0d(r55.Fzs(2ZT.A0A(r55)))));
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new GX3(this.A04, r4, this.A06, this.A07, c5997Mz4));
            ImmutableList immutableList = this.A0C;
            if (immutableList.isEmpty()) {
                2JR r29 = 2JR.A03;
                1Rt r23 = 2QL.A0Q(r4, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0z3 = 001.A0z();
                Fv5.A1A((Drawable) null, Fv8.A0S(r4, 50), arrayListA0z3);
                c3146LoM = new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r28, r29, (5tT) null, (String) null, arrayListA0z3, false);
            } else {
                FbUserSession fbUserSession = this.A03;
                int iA03 = Fv5.A03(r55, 2132410394);
                int iFzs = r55.Fzs(2ZT.A06(r55));
                int iFzs2 = r55.Fzs(2ZT.A08(r55));
                Integer num = this.A0D;
                int iIntValue = num != null ? num.intValue() : Fv5.A03(r55, 2132410416);
                Typeface typefaceA00 = this.A01;
                if (typefaceA00 == null) {
                    typefaceA00 = 1ms.A00(r55.A0D.A0B, 0Rv.A0N);
                }
                boolean z = this.A0E;
                9S6 r8 = this.A02;
                1Rt r3 = 2QL.A0Q(r4, 1S9.A05(1.0f), fValueOf, fValueOf, (Float) null);
                18m.A1A(fbUserSession, ntt, immutableList);
                c3146LoM = new C3146LoM();
                c3146LoM.A06 = fbUserSession;
                c3146LoM.A08 = ntt;
                c3146LoM.A0A = immutableList;
                c3146LoM.A00 = iA03;
                c3146LoM.A01 = iFzs;
                c3146LoM.A02 = iFzs2;
                c3146LoM.A03 = iIntValue;
                c3146LoM.A04 = typefaceA00;
                c3146LoM.A05 = r8;
                c3146LoM.A09 = ntu;
                c3146LoM.A0B = z;
                c3146LoM.A07 = r3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            arrayListA0z2.add(c3146LoM);
            FbUserSession fbUserSession2 = this.A03;
            C5209Mjl c5209Mjl = this.A09;
            VlK vlK = this.A0A;
            int iA04 = Fv7.A04(r21);
            C6615NOm c6615NOmA04 = C6615NOm.A04(r21, this, 18);
            csz.A0q(fbUserSession2, 0);
            7Bs.A17(1, ntt, c5209Mjl, vlK);
            C3051Lmp c3051Lmp = new C3051Lmp();
            c3051Lmp.A01 = fbUserSession2;
            c3051Lmp.A03 = ntt;
            c3051Lmp.A04 = c5209Mjl;
            c3051Lmp.A05 = vlK;
            c3051Lmp.A00 = iA04;
            c3051Lmp.A06 = c6615NOmA04;
            c3051Lmp.A02 = r4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3051Lmp);
            arrayListA0z.add(new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return Fv3.A0Y(new 2IP(r44, (1S9) null, (1S9) null, r28, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r19);
        } catch (Throwable th) {
            r55.A07();
            throw th;
        }
    }
}
