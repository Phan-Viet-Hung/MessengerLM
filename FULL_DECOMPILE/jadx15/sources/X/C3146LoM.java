package X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3146LoM extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Typeface A04;
    public 9S6 A05;
    public FbUserSession A06;
    public 1Rt A07;
    public NTT A08;
    public NTU A09;
    public ImmutableList A0A;
    public boolean A0B;

    public 1Jx render(2Gk r25) {
        csz.A0q(r25, 0);
        02y[] r18 = Fv9.A1b();
        FbUserSession fbUserSession = this.A06;
        NTT ntt = this.A08;
        ImmutableList immutableList = this.A0A;
        int i = this.A00;
        int i2 = this.A01;
        int i3 = this.A02;
        int i4 = this.A03;
        Typeface typeface = this.A04;
        NTU ntu = this.A09;
        boolean z = this.A0B;
        long jA0C = 2ZT.A0C(r25, 2132410381);
        9S6 r10 = this.A05;
        1Rt r9 = this.A07;
        1S9 r8 = 1S9.A06(9221401712017801216L);
        1S9 r7 = 1S9.A06(9221401712017801216L);
        1S9 r6 = 1S9.A06(9221401712017801216L);
        1S9 r5 = 1S9.A06(9221401712017801216L);
        1S9 r4 = 1S9.A06(jA0C);
        csz.A0q(fbUserSession, 0);
        csz.A0q(ntt, 1);
        csz.A0k(immutableList);
        csz.A0q(r9, 19);
        C3179Lot c3179Lot = new C3179Lot();
        c3179Lot.A06 = fbUserSession;
        c3179Lot.A0D = ntt;
        c3179Lot.A00 = i;
        c3179Lot.A01 = i2;
        c3179Lot.A02 = i3;
        c3179Lot.A03 = i4;
        c3179Lot.A0F = immutableList;
        c3179Lot.A04 = typeface;
        c3179Lot.A0E = ntu;
        c3179Lot.A0H = z;
        c3179Lot.A0B = r8;
        c3179Lot.A09 = r7;
        c3179Lot.A0C = r6;
        c3179Lot.A08 = r5;
        c3179Lot.A0A = r4;
        c3179Lot.A05 = r10;
        c3179Lot.A0G = "ReactionListItemRecyclerList";
        c3179Lot.A07 = r9;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return Fv3.A0Y(c3179Lot, (02y[]) null, r18);
    }
}
