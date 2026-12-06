package X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lml, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3047Lml extends 1NX {
    public int A00;
    public FbUserSession A01;
    public 1Jx A02;
    public FvK A03;
    public U6d A04;
    public String A05;
    public Function1 A06;

    public 1Jx render(2Gk r33) {
        List<C2390LbD> listA1S;
        csz.A0q(r33, 0);
        r33.A09(599251986, 0);
        try {
            2Vu r5 = L7B.A02(r33, 147);
            r33.A09(599251987, 0);
            JUj jUj = (JUj) L7G.A01(r33, this, new Object[0], 51);
            r33.A07();
            r33.A09(599251988, 0);
            MSX msx = (MSX) L7B.A04(r33, new Object[0], 144);
            r33.A07();
            r33.A09(599251989, 0);
            2Gp.A00(r33, L7B.A06(143), new Object[0]);
            r33.A07();
            r33.A09(599251990, 0);
            C5019MfS c5019MfS = (C5019MfS) L7B.A04(r33, new Object[0], 146);
            r33.A07();
            r33.A09(599251991, 0);
            C5223Mk2 c5223Mk2 = (C5223Mk2) L7B.A04(r33, new Object[0], 145);
            r33.A07();
            r33.A09(599251992, 0);
            2np r12 = L7B.A01(r33, 142);
            r33.A09(599251993, 0);
            2LP r1 = new 2LP((1PS) null, (Function0) null, C6610NOh.A03(C1612L7f.A03(c5223Mk2, 3), 123));
            1PS r0 = r33.A0D;
            r0.A0F().A02 = r1;
            r33.A07();
            r33.A09(599251994, 0);
            2Vw.A00(r33, new Fvu(77, r12, jUj, r5), new Object[]{Unit.INSTANCE});
            QJa qJa = (List) Fv4.A0i(r33, r5);
            if (qJa == null) {
                qJa = QJa.A00;
            }
            ArrayList arrayListA0z = 001.A0z();
            for (Object obj : qJa) {
                if (!((C2390LbD) obj).A01.A06) {
                    arrayListA0z.add(obj);
                }
            }
            int size = arrayListA0z.size();
            int i = this.A00;
            if (size >= i - 1) {
                listA1S = QJb.A1S(arrayListA0z, i - 1);
                ArrayList arrayListA02 = 39B.A02(listA1S);
                Iterator it = listA1S.iterator();
                while (it.hasNext()) {
                    arrayListA02.add(((C2390LbD) it.next()).A01.A02);
                }
                if (AbstractC1602L6v.A0n(c5223Mk2.A02).isMarkerOn(755121316)) {
                    AbstractC1602L6v.A0n(c5223Mk2.A02).markerAnnotate(755121316, "quest_ids", 001.A1b(arrayListA02, 0));
                }
            } else {
                List list = (List) r5.getValue();
                if (list != null && list.isEmpty() && AbstractC1602L6v.A0n(c5223Mk2.A02).isMarkerOn(755121316)) {
                    AbstractC1602L6v.A0n(c5223Mk2.A02).markerPoint(755121316, "locked_stickers_less_than_threshold");
                    C5223Mk2.A01(c5223Mk2, (short) 4);
                }
                listA1S = QJa.A00;
            }
            r33.A09(599251995, 0);
            2Vw.A00(r33, L7M.A00(listA1S, this, r33, c5019MfS, 27), new Object[]{listA1S});
            r33.A07();
            boolean zIsEmpty = listA1S.isEmpty();
            20X r6 = 1Rt.A02;
            ArrayList arrayListA0z2 = 001.A0z();
            if (!zIsEmpty) {
                1Jx r2 = this.A02;
                if (r2 != null) {
                    arrayListA0z2.add(r2);
                }
                boolean z = !18k.A1Y(18k.A0X(this.A01, 0), 72341177844048008L);
                1Rt r19 = 2QR.A01(C6615NOm.A00(r6, msx, this, 10), C1612L7f.A03(c5223Mk2, 2));
                ArrayList arrayListA0z3 = 001.A0z();
                for (C2390LbD c2390LbD : listA1S) {
                    1Rt r21 = 2QR.A04(20Y.A0T(2H1.A02(2QL.A0Q(r6, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null)), L8U.A00(msx, c2390LbD, this, r33, 39)), L89.A00(msx, this, c2390LbD, 60));
                    ArrayList arrayListA0z4 = 001.A0z();
                    2Qr r3 = AbstractC1602L6v.A0T();
                    r3.A0W = true;
                    2Qp r4 = Fv3.A0I(r3);
                    8f2 r7 = 8f0.A05(r0);
                    r7.A24(c2390LbD.A00);
                    r7.A26(r4);
                    r7.A1g(2J8.A0A, 2132410373);
                    r7.A1g(2J8.A05, 2132410372);
                    Fv7.A1I(r7, arrayListA0z4);
                    if (z) {
                        Drawable drawableA0C = 4HX.A0I().A0C(1i4.A1H, 1zw.A03, this.A03.FZA(0Rv.A0S));
                        1Rt r14 = 2QL.A06(2H1.A0W(AbstractC1602L6v.A0b(r6), Fv6.A0u(3)));
                        1PW r8 = r0.A0E;
                        Fv7.A18(drawableA0C, 2QL.A02(2H1.A0b(r14, AbstractC1600L6t.A0Z(r8.A06(2132410373)), Fv4.A0d(r8.A06(2132410372)))), arrayListA0z4, true);
                    }
                    arrayListA0z3.add(new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                }
                FbUserSession fbUserSession = this.A01;
                FvK fvK = this.A03;
                U6d u6d = this.A04;
                String str = this.A05;
                csz.A0q(fbUserSession, 0);
                7Bs.A17(1, fvK, u6d, str);
                C2866Ljq c2866Ljq = new C2866Ljq();
                c2866Ljq.A00 = fbUserSession;
                c2866Ljq.A01 = fvK;
                c2866Ljq.A02 = u6d;
                c2866Ljq.A03 = str;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z3.add(c2866Ljq);
                arrayListA0z2.add(new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
            return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r33.A07();
            throw th;
        }
    }
}
