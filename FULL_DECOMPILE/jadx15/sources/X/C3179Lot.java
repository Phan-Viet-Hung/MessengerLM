package X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lot, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3179Lot extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Typeface A04;
    public 9S6 A05;
    public FbUserSession A06;
    public 1Rt A07;
    public 1S9 A08;
    public 1S9 A09;
    public 1S9 A0A;
    public 1S9 A0B;
    public 1S9 A0C;
    public NTT A0D;
    public NTU A0E;
    public ImmutableList A0F;
    public String A0G;
    public boolean A0H;

    public 1Jx render(2Gk r53) {
        1PS r9 = Fv3.A0N(r53);
        Context context = r9.A0B;
        1S9 r0 = this.A0B;
        1S9 r1 = this.A09;
        1S9 r2 = this.A0C;
        1S9 r3 = this.A08;
        1S9 r15 = this.A0A;
        9S6 r14 = this.A05;
        1Rt r22 = this.A07.A00(20Y.A0S(1Rt.A02, this.A0G));
        long jA07 = ANS.A07();
        6C6 r17 = 8et.A0U;
        04s r4 = r9.A03.A01;
        XTE xte = r4.A06;
        boolean z = r4.A0O;
        boolean z2 = r4.A0g;
        Integer num = 0Rv.A00;
        8ek r6 = Fv3.A0b(r9);
        2m7 r5 = 2m6.A04(r6.A00);
        r5.A26(0);
        r5.A25(0);
        r5.A00.A02 = 1;
        8ek.A02(r5.A23(), r6, "scroll_anchor");
        8ek.A05(r6, this.A0F, L82.A01(66), L81.A0K(context, this, 39));
        return new 8er(r17, (6CF) null, (5yA) null, r14, (2Cj) null, r22, (2rI) null, (5pK) null, 9Pv.A0A(r9, xte, AbstractC1601L6u.A03(r9, 1, jA07), z, z2), r6.A01, (62i) null, (9Ua) null, r0, r1, r2, r3, r15, false, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
    }
}
