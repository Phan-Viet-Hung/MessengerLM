package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lrc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3348Lrc extends 1NX {
    public FbUserSession A00;
    public MigColorScheme A01;
    public 4aA A02;
    public C2524Lds A03;
    public InterfaceC6744NTn A04;

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    private final 4eI A03(2lG r5, 1iX r6, 65P r7, String str, String str2, Function0 function0, boolean z) {
        int i;
        boolean z2;
        if (!z) {
            return null;
        }
        4eJ r2 = 4eI.A04(r7.BMg());
        r2.A26(this.A00);
        20X r3 = 1Rt.A02;
        List list = this.A03.A06;
        if (list != null) {
            i = list.isEmpty() ? 0 : 4;
        }
        2Ii.A00(r2, 2QR.A04(2QR.A00(r3, i), C6616NOn.A02(r5, this, 139)));
        List list2 = this.A03.A06;
        if (list2 != null) {
            z2 = list2.isEmpty();
        }
        r2.A1u(z2);
        r2.A27(r6);
        r2.A24();
        r2.A2D(this.A01);
        r2.A0E();
        r2.A29(ANR.A0T(C6611NOi.A03(function0, 5)));
        r2.A1q(str2);
        r2.A2E(str);
        return r2.A23();
    }

    public 1Jx render(2Gk r32) {
        C2680Lgq c2680LgqA03;
        csz.A0q(r32, 0);
        190.A03(98853);
        FbUserSession fbUserSession = this.A00;
        boolean zA04 = 23E.A04(fbUserSession);
        4eI r9 = A03(2lG.A09, 1iX.A21, r32, 2ZT.A0I(r32, 2132032941), "music_notes_button", C6559NMh.A02(this, 27), zA04);
        boolean zA06 = 23E.A06(fbUserSession, true);
        4eI r1 = A03(2lG.A06, 1iX.A1Q, r32, 2ZT.A0I(r32, 2132024485), "gif_notes_button", C6559NMh.A02(this, 24), zA06);
        boolean zA00 = 23E.A00();
        4eI r4 = A03(2lG.A0A, 1iX.A1r, r32, 2ZT.A0I(r32, 2132033223), "notes_prompt_button", C6559NMh.A02(this, 28), zA00);
        if (this.A03.A0C) {
            MigColorScheme migColorScheme = this.A01;
            C6559NMh c6559NMhA02 = C6559NMh.A02(this, 25);
            csz.A0q(migColorScheme, 0);
            c2680LgqA03 = new C2680Lgq();
            c2680LgqA03.A00 = migColorScheme;
            c2680LgqA03.A01 = c6559NMhA02;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c2680LgqA03 = A03(null, 1iX.A18, r32, 2ZT.A0I(r32, 2132030187), "mood_notes_button", C6559NMh.A02(this, 26), 18k.A1Y(1B2.A06(), 72339876475441576L));
        }
        20X r21 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        long jA0W = 2J6.A0W();
        1S9 r11 = 1S9.A06(jA0W);
        1Rt r10 = 2H1.A0N(2QL.A04(r21), 1S9.A06(jA0W));
        ArrayList arrayListA0v = ANS.A0v(r9);
        if (r1 != null) {
            arrayListA0v.add(r1);
        }
        if (r4 != null) {
            arrayListA0v.add(r4);
        }
        if (c2680LgqA03 != null) {
            arrayListA0v.add(c2680LgqA03);
        }
        arrayListA0z.add(new 2JV(r10, r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0v, false));
        return new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
