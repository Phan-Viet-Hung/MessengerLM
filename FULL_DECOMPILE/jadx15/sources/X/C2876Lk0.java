package X;

import android.graphics.Color;
import android.text.TextUtils;
import app.hushmessenger.extension.MaterialYouTheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2876Lk0 extends 1NX {
    public C4731Maj A00;
    public M4O A01;
    public C5158Mhx A02;
    public fum A03;

    public 1Jx render(2Gk r65) {
        String strA12;
        20X r2 = Fv3.A0S(r65, 0);
        1Rt r54 = 2QR.A05(C1612L7f.A00(20Y.A0S(Fv3.A0W(r2, AbstractC1601L6u.A0E().widthPixels), "ai_studio_hero_thread_preview"), this, 78), C1612L7f.A03(this, 79), 0.0f);
        ArrayList arrayListA0z = 001.A0z();
        1Rt r44 = 2QL.A08(2H1.A08(AbstractC1601L6u.A0X(r2, new C3688Lx8(2QR.A05(2H1.A03(Fv3.A0W(r2, AbstractC1601L6u.A0E().widthPixels), 100.0f), C1612L7f.A03(this, 80), 0.8f), this.A02, null, null, null, null, 124), arrayListA0z), 100.0f), Fv8.A0o());
        ArrayList arrayListA0z2 = 001.A0z();
        1Rt r12 = 2QL.A06(Fv5.A0Q(r2, 100.0f));
        ArrayList arrayListA0z3 = 001.A0z();
        int iA06 = AbstractC5346Mmq.A06(r65, MGY.A3K, null);
        Color.alpha(iA06);
        Color.red(iA06);
        Color.green(iA06);
        Color.blue(iA06);
        arrayListA0z3.add(new C3692LxC(new float[]{0.0f, 0.6f, 1.0f}, new int[]{MaterialYouTheme.parseColor("#000A1317"), MaterialYouTheme.parseColor("#8F121E24"), MaterialYouTheme.parseColor("#FF1C2B33")}, 12));
        arrayListA0z2.add(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        1Rt r34 = 2H1.A0L(Fv6.A0O(r2, 2J6.A0B()), Fv6.A0u(110));
        ArrayList arrayListA0z4 = 001.A0z();
        M4O m4o = this.A01;
        String str = m4o.A04;
        MGV mgv = MGV.A0b;
        MGY mgy = MGY.A2f;
        1QN r15 = 1QN.A01;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        1Rt r14 = 2H1.A0L(r2, Fv6.A0u(2));
        1RT r17 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z4.add(new C3489Ltt(truncateAt, null, r14, r15, null, r17, mgy, mgv, gqK, str, null, null, null, null, null, 2, 0, 0, false, false, false, false));
        arrayListA0z4.add(new C3489Ltt(truncateAt, null, C6615NOm.A01(20Y.A0S(r2, m4o.A0D ? "parody_ai_characters_by_creator_name_hybrid" : "ai_characters_by_creator_name_hybrid"), r65, this, 37), r15, null, r17, MGY.A2q, MGV.A02, gqK, 2ZT.A0J(r65, 4HW.A12(m4o.A02), m4o.A0D ? 2132034189 : 2132018466), null, null, null, null, null, 1, 0, 0, false, false, false, false));
        String str2 = m4o.A09;
        if (str2 != null && (strA12 = 4HW.A12(str2)) != null) {
            arrayListA0z4.add(new C3489Ltt(null, null, ANS.A0P(r2, 2J6.A0d(12)), r15, null, r17, MGY.A0A, MGV.A03, gqK, strA12, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        }
        arrayListA0z2.add(new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        arrayListA0z.add(new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
