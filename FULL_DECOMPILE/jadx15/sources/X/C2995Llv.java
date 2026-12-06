package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Llv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2995Llv extends 1NX {
    public 6CF A00;
    public FbUserSession A01;
    public 37K A02;
    public 1Rt A03;
    public P3X A04;
    public MigColorScheme A05;

    public 1Jx render(2Gk r53) {
        csz.A0q(r53, 0);
        37K r4 = this.A02;
        PaginableList cachedPaginableTreeList = r4 != null ? r4.getCachedPaginableTreeList("archived_montage_messages_pagination", 37K.class, 1213604567) : null;
        r53.A09(-2033374453, 0);
        try {
            FbUserSession fbUserSession = this.A01;
            List listA13 = Fv7.A13(r53, new Ncd(cachedPaginableTreeList, this, 101), new Object[]{cachedPaginableTreeList, fbUserSession});
            1PS r5 = r53.A0D;
            Context context = r5.A0B;
            r53.A09(-2033374452, 0);
            9Ua r27 = (9Ua) 2Gp.A00(r53, C6571NMt.A02(cachedPaginableTreeList, context, this, 37), new Object[]{cachedPaginableTreeList, fbUserSession});
            r53.A07();
            6CF r1 = this.A00;
            20X r6 = 1Rt.A02;
            Float fA0d = 7Bs.A0d();
            1Rt r21 = 2QL.A0Q(r6, (1S9) null, fA0d, (Float) null, (Float) null).A00(this.A03);
            long jA07 = ANS.A07();
            6C6 r16 = 8et.A0U;
            04s r7 = r5.A03.A01;
            boolean z = r7.A0O;
            XTE xte = r7.A06;
            boolean z2 = r7.A0g;
            Integer num = 0Rv.A00;
            C5727MuZ c5727MuZ = new C5727MuZ(r5);
            if (cachedPaginableTreeList != null && !((RrW) cachedPaginableTreeList).list.isEmpty()) {
                2JS r46 = 2JS.A04;
                1Rt r42 = 2H1.A0V(r6, Fv8.A0n());
                ArrayList arrayListA0z = 001.A0z();
                2Qm r8 = 2Qk.A04(c5727MuZ.A00, 0);
                r8.A2Z(false);
                r8.A2K(2132030354);
                r8.A2D();
                r8.A26();
                r8.A2S(this.A05);
                7Bt.A1M(r8, arrayListA0z);
                C5727MuZ.A00(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, r46, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), c5727MuZ, 4HV.A00(353), false, true);
                C5727MuZ.A04(c5727MuZ, listA13, C6608NOf.A01(105), C6614NOl.A03(this, 143), L7H.A02(this, 22));
            }
            return new 8er(r16, r1, (5yA) null, (9S6) null, (2Cj) null, r21, (2rI) null, (5pK) null, 9Pv.A02(r5, xte, (DWO) null, fA0d, (Integer) null, AbstractC1601L6u.A03(r5, 1, jA07), 3, z, z2, false), c5727MuZ.A01, (62i) null, r27, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
        } catch (Throwable th) {
            r53.A07();
            throw th;
        }
    }
}
