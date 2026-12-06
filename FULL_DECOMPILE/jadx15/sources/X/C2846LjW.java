package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LjW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2846LjW extends 1NX {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public 96v A03;

    public 1Jx render(2Gk r28) {
        csz.A0q(r28, 0);
        96v r10 = this.A03;
        boolean z = r10.A01 == 1BH.A05;
        boolean zA0q = 002.A0q(18l.A09(r28.A0D.A0B).getLayoutDirection(), 1);
        2LP r7 = new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 96));
        int i = z ? this.A01 : this.A00;
        boolean z2 = r10.A08;
        boolean z3 = r10.A09;
        if (!z) {
            z2 = z3;
        }
        r28.A09(-1072588236, 0);
        long j = ((long) i) | 9221401712017801216L;
        try {
            4tk r15 = ei0.A03(r28, z2 ? AbstractC1602L6v.A0f(1MO.A03(220L)) : new AoW(), "FriendshipButtonPressedStateWidth", j);
            r28.A07();
            boolean z4 = r10.A07;
            2JR r22 = z4 ? 2JR.A06 : 2JR.A05;
            20X r2 = 1Rt.A02;
            1Rt r16 = Fv3.A0W(r2, Math.max(this.A00, this.A01));
            ArrayList arrayListA0z = 001.A0z();
            FbUserSession fbUserSession = this.A02;
            1Rt r5 = 20Y.A0F(2H1.A0E(r2, j), zA0q != z4 ? 0.0f : 100.0f, 50.0f);
            arrayListA0z.add(MRQ.A00(fbUserSession, r7, r5.A00(Fv8.A0X(r5, 8fz.A04, new C5928Mxp(r28, r15, 1S9.A06(j), i), new Object[]{r15}, L75.A04(24))), r10, z));
            return new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r22, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r28.A07();
            throw th;
        }
    }
}
