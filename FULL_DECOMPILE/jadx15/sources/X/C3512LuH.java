package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LuH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3512LuH extends 1NX {
    public final MigColorScheme A00;
    public final NotePrompt A01;
    public final FbUserSession A02;
    public final boolean A03;

    public C3512LuH(FbUserSession fbUserSession, MigColorScheme migColorScheme, NotePrompt notePrompt, boolean z) {
        csz.A0n(fbUserSession);
        csz.A0f(notePrompt);
        this.A02 = fbUserSession;
        this.A00 = migColorScheme;
        this.A01 = notePrompt;
        this.A03 = z;
    }

    private final String A03(65P r8, boolean z) {
        4Xp r6 = (4Xp) 195.A02(65605);
        NotePrompt notePrompt = this.A01;
        String strA0N = 4Xp.A0N(r6, notePrompt.A01 * 1000, true);
        return z ? 2ZT.A0J(r8, strA0N, 2132033244) : Fv5.A0y(r8, HqA.A0v(notePrompt.A06), strA0N, 2132033243);
    }

    public 1Jx render(2Gk r47) {
        20X r5 = Fv3.A0S(r47, 0);
        long jA0N = 2J6.A0N();
        1Rt r36 = 2QL.A0Q(2H1.A0x(r5, 1S9.A06(jA0N), 1S9.A06(jA0N), (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
        2JS r40 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        MigColorScheme migColorScheme = this.A00;
        String str = this.A01.A08;
        20V r16 = 20V.A0D;
        2QF r14 = 2QF.A0B;
        2Qs r12 = 2Qs.A02;
        String strA0y = 4HW.A0y(r47.A0D.A04(), str, 2132033214);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        5dD r9 = 1VA.A03;
        2QN r13 = 2QN.A04;
        arrayListA0z.add(new 2QO(alignment, truncateAt, r9, (5nA) null, (1Rt) null, r12, r13, r14, (5Dq) null, r16, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, strA0y, 1.0f, 0.0f, Float.MAX_VALUE, 2, 0, -1, true, false, true, false, false, false, true));
        boolean z = this.A03;
        String strA03 = A03(r47, z);
        arrayListA0z.add(new 2QO(alignment, truncateAt, r9, (5nA) null, (1Rt) null, r12, r13, 2QF.A0D, (5Dq) null, 20V.A02, migColorScheme, (4Yd) null, (4Yc) null, strA03, (CharSequence) null, A03(r47, z), 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, true));
        return new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, r40, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
