package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lhu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2746Lhu extends 1NX {
    public FbUserSession A00;
    public MZM A01;
    public MWF A02;

    public 1Jx render(2Gk r53) {
        csz.A0q(r53, 0);
        r53.A09(-657271748, 0);
        try {
            2Vu r11 = Fv5.A0H(r53, C6566NMo.A07(54));
            MM6 mm6 = (MM6) r11.getValue();
            if (mm6 != null) {
                FbUserSession fbUserSession = this.A00;
                C6557NMf c6557NMfA02 = C6557NMf.A02(r11, 57);
                csz.A0q(fbUserSession, 0);
                C2747Lhv c2747Lhv = new C2747Lhv();
                c2747Lhv.A00 = fbUserSession;
                c2747Lhv.A01 = mm6;
                c2747Lhv.A02 = c6557NMfA02;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2747Lhv;
            }
            long jA07 = ANS.A07();
            6C6 r17 = 8et.A0U;
            20X r22 = 1Rt.A02;
            1PS r9 = r53.A0D;
            04s r0 = r9.A03.A01;
            XTE xte = r0.A06;
            boolean z = r0.A0O;
            boolean z2 = r0.A0g;
            Integer num = 0Rv.A00;
            8ek r7 = Fv3.A0b(r9);
            Collection collectionValues = this.A01.A00.values();
            for (MM6 mm7 : QJb.A1V(collectionValues, new ByQ(new Function1[]{C6608NOf.A01(7), C6608NOf.A01(8)}, 4)).subList(0, Math.min(5, collectionValues.size()))) {
                8ek.A02(new C3341LrV(mm7, C6569NMr.A03(mm7, this, 9), C6569NMr.A03(mm7, r11, 10)), r7, Integer.valueOf(mm7.A00.A04));
            }
            return new 8er(r17, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r22, (2rI) null, (5pK) null, 9Pv.A09(r9, xte, AbstractC1601L6u.A03(r9, 1, jA07), z, z2), r7.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
        } catch (Throwable th) {
            r53.A07();
            throw th;
        }
    }
}
