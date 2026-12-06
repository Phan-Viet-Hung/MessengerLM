package X;

import android.text.TextUtils;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3531Lua extends 1NX {
    public static final long A06 = 2J6.A0d(17);
    public static final long A07 = AbstractC1603L6w.A07();
    public final 7HS A00;
    public final String A01;
    public final String A02;
    public final Function0 A03;
    public final boolean A04;
    public final boolean A05;

    public C3531Lua(7HS r1, String str, String str2, Function0 function0, boolean z, boolean z2) {
        csz.A0o(str2);
        this.A01 = str;
        this.A02 = str2;
        this.A05 = z;
        this.A04 = z2;
        this.A00 = r1;
        this.A03 = function0;
    }

    public 1Jx render(2Gk r61) {
        csz.A0q(r61, 0);
        2JR r48 = 2JR.A03;
        20X r1 = 1Rt.A02;
        1Rt r42 = Fvp.A01(AbstractC5346Mmq.A0J(r61, r1, MGW.A2A), this, 143);
        ArrayList arrayListA0z = 001.A0z();
        1Rt r2 = 2QL.A0Q(r1, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        2JS r7 = 2JS.A04;
        1Rt r50 = 2QL.A0R(r2, r7);
        ArrayList arrayListA0z2 = 001.A0z();
        String str = this.A01;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        MGV mgv = MGV.A0l;
        MGY mgy = MGY.A2d;
        1QN r13 = 1QN.A07;
        1RT r15 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z2.add(new C3489Ltt(truncateAt, null, null, r13, null, r15, mgy, mgv, gqK, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        boolean z = this.A05;
        if (z) {
            String str2 = this.A02;
            arrayListA0z2.add(new C3489Ltt(null, null, null, r13, null, r15, MGY.A2p, MGV.A0y, gqK, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        }
        ArrayList arrayListA10 = Fv5.A10(new 2IP(r50, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z);
        if (!z) {
            arrayListA10.add(new C3489Ltt(null, null, null, r13, null, r15, MGY.A2p, mgv, gqK, this.A02, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        }
        if (this.A04) {
            AbstractC1601L6u.A1R(Fv6.A0V(Fv5.A0W(r1, A06), A07), this.A00, AbstractC5346Mmq.A0N(r61, MGY.A2p, null), arrayListA10);
        }
        arrayListA0z.add(new 2JV(r1, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r7, (2JR) null, (5tT) null, (String) null, arrayListA10, false));
        return new 2JV(r42, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r48, (5tT) null, (String) null, arrayListA0z, false);
    }
}
