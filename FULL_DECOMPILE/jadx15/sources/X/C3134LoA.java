package X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LoA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3134LoA extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Typeface A04;
    public 9S6 A05;
    public FbUserSession A06;
    public NTT A07;
    public NTU A08;
    public ImmutableList A09;
    public boolean A0A;

    public 1Jx render(2Gk r30) {
        csz.A0q(r30, 0);
        02y[] r17 = Fv9.A1b();
        20X r14 = 1Rt.A02;
        Float fValueOf = Float.valueOf(1.0f);
        1Rt r19 = 2QL.A0Q(r14, (1S9) null, fValueOf, (Float) null, (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        FbUserSession fbUserSession = this.A06;
        NTT ntt = this.A07;
        int i = this.A00;
        int i2 = this.A01;
        int i3 = this.A02;
        int i4 = this.A03;
        Typeface typeface = this.A04;
        ImmutableList immutableList = this.A09;
        NTU ntu = this.A08;
        boolean z = this.A0A;
        9S6 r1 = this.A05;
        1Rt r0 = 2QL.A0Q(r14, 1S9.A05(1.0f), fValueOf, fValueOf, (Float) null);
        18m.A1A(fbUserSession, ntt, immutableList);
        C3146LoM c3146LoM = new C3146LoM();
        c3146LoM.A06 = fbUserSession;
        c3146LoM.A08 = ntt;
        c3146LoM.A0A = immutableList;
        c3146LoM.A00 = i;
        c3146LoM.A01 = i2;
        c3146LoM.A02 = i3;
        c3146LoM.A03 = i4;
        c3146LoM.A04 = typeface;
        c3146LoM.A05 = r1;
        c3146LoM.A09 = ntu;
        c3146LoM.A0B = z;
        c3146LoM.A07 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3146LoM);
        return Fv3.A0Y(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r17);
    }
}
