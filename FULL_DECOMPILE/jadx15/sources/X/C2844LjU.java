package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.messaging.aibot.threading.search.data.SearchResultItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LjU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2844LjU extends 1NX {
    public SearchResultItem A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;

    public 1Jx render(2Gk r65) {
        20X r8 = Fv3.A0S(r65, 0);
        1Rt r53 = C6610NOh.A00(2H1.A0m(r8, 1S9.A06(2ZT.A0A(r65)), 1S9.A06(2ZT.A08(r65))), this, 159);
        2JR r48 = 2JR.A08;
        ArrayList arrayListA0z = 001.A0z();
        ArrayList arrayListA0z2 = 001.A0z();
        2JS r41 = 2JS.A04;
        ArrayList arrayListA0z3 = 001.A0z();
        String str = this.A00.A03;
        2Qs r17 = 2Qs.A04;
        2QN r18 = 2QN.A03;
        20V r21 = 20V.A0C;
        2QF r19 = 2QF.A0B;
        MigColorScheme migColorScheme = this.A01;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        5dD r14 = 1VA.A03;
        arrayListA0z3.add(new 2QO(alignment, truncateAt, r14, (5nA) null, (1Rt) null, r17, r18, r19, (5Dq) null, r21, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        ArrayList arrayListA10 = Fv5.A10(new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, r41, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z2);
        String strArk = ((4Xp) 195.A02(65605)).Ark(0Rv.A0L, this.A00.A00);
        arrayListA10.add(new 2QO(alignment, truncateAt, r14, (5nA) null, (1Rt) null, r17, r18, 2QF.A0D, (5Dq) null, 20V.A04, this.A01, (4Yd) null, (4Yc) null, strArk, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
        arrayListA0z2.add(new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r48, (5tT) null, (String) null, arrayListA10, false));
        arrayListA0z.add(new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        arrayListA0z.add(new LHK(ady.A76, EnumC4250MHz.FILLED, MDS.A06, EnumC4104MBy.NO_BACKGROUND, (C1836LHj) AbstractC1610L7d.A05(C1836LHj.A00, Fv8.A0o()), new C5087Mgl(2ZT.A0I(r65, 2132018801), C6610NOh.A03(this, 158)), 0Rv.A00, false));
        return new 2JV(r53, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r48, (5tT) null, (String) null, arrayListA0z, false);
    }
}
