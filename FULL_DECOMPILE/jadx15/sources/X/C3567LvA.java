package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.facepile.FDSFacepile;
import com.facebook.fds.text.FDSText;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.ui.consumption.reactions.ReactionsUtils;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3567LvA extends 1NX {
    public static final CallerContext A0B = CallerContext.A0A("SelfStatusViewerFooterComponent");
    public FbUserSession A00;
    public Note A01;
    public GDF A02;
    public Integer A03;
    public Long A04;
    public String A05;
    public List A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public boolean A0A;

    public static final 2JV A03(65P r24, String str, String str2) {
        2JS r21 = 2JS.A04;
        20X r1 = 1Rt.A02;
        1Rt r16 = 20Y.A0S(r1, str2);
        ArrayList arrayListA0z = 001.A0z();
        1Rt r4 = 20Y.A0E(r1, 0.5f);
        ArrayList arrayListA0z2 = 001.A0z();
        1PS r0 = r24.BMg();
        csz.A0n(r0);
        C1821LGn c1821LGn = new C1821LGn(r0);
        c1821LGn.A00 = gZ6.A04;
        c1821LGn.A01 = EnumC4155MDz.A03;
        c1821LGn.A0L(2J8.A04, 4.0f);
        LH3.A09(A0B, c1821LGn, arrayListA0z2);
        arrayListA0z.add(new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        arrayListA0z.add(new FDSText(1js.A1h, null, 5Hc.A0N, null, null, str));
        return new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r21, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0101  */
    public 1Jx render(2Gk r55) {
        List listA01;
        Integer num;
        AbstractC3495Ltz c1834LHb;
        String str;
        PicSquareUrlWithSize picSquareUrlWithSizeA00;
        csz.A0q(r55, 0);
        18w r2 = 18w.A00(100204);
        QJa qJa = this.A06;
        if (qJa != null) {
            r2.get();
            listA01 = ReactionsUtils.A01(qJa);
        } else {
            listA01 = QJa.A00;
        }
        20X r3 = 1Rt.A02;
        1Rt r42 = 2QL.A0Q(r3, (1S9) null, (Float) null, ANR.A0i(), (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        Long l = this.A04;
        Note note = this.A01;
        boolean z = note.A0U;
        Function0 function0 = this.A08;
        String str2 = note.A0N;
        Long l2 = note.A0E;
        String str3 = this.A05;
        C2999Llz c2999Llz = new C2999Llz();
        c2999Llz.A01 = l;
        c2999Llz.A05 = z;
        c2999Llz.A04 = function0;
        c2999Llz.A03 = str2;
        c2999Llz.A00 = l2;
        c2999Llz.A02 = str3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2999Llz);
        2JS r36 = 2JS.A06;
        long jA0E = 2J6.A0E();
        1Rt r31 = 2H1.A0s(r3, 1S9.A06(jA0E), 1S9.A06(jA0E), Fv6.A0u(24));
        ArrayList arrayListA0z2 = 001.A0z();
        Integer num2 = this.A03;
        boolean z2 = note.A0X;
        boolean zA1T = 001.A1T(qJa);
        boolean z3 = this.A0A;
        Integer num3 = 0Rv.A0C;
        if (num2 == num3) {
            num = 0Rv.A00;
        } else {
            num = 0Rv.A0N;
            if (num2 == num) {
                num = 0Rv.A01;
            } else if (num2 == null && z2) {
                num = 0Rv.A00;
            } else if (zA1T || z3) {
                num = num3;
            }
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            arrayListA0z2.add(A03(r55, 2ZT.A0I(r55, 2132038488), "self_status_viewer_uploading"));
        } else if (iIntValue == 1) {
            arrayListA0z2.add(A03(r55, 2ZT.A0I(r55, 2132038411), "self_status_viewer_deleting"));
        } else if (iIntValue == 2) {
            if (qJa == null) {
                qJa = QJa.A00;
            }
            FbUserSession fbUserSession = this.A00;
            19I r7 = 1DJ.A01(fbUserSession, 100203);
            String strA0I = 2ZT.A0I(r55, 2132038445);
            2JS r15 = 2JS.A04;
            1Rt r44 = 20Y.A0T(20Y.A0S(2Jv.A07(r3, strA0I), "self_status_viewer_activity_pile"), L89.A00(r7, this, listA01, 55));
            ArrayList arrayListA0z3 = 001.A0z();
            if (listA01.isEmpty()) {
                c1834LHb = new C1834LHb(ady.AH0, EnumC4248MHx.SIZE_24, EnumC4250MHz.FILLED, 1js.A1e, (L78) AbstractC1610L7d.A08(L78.A00.A0L(r15), 1S9.A06(2J6.A0S())), false);
            } else {
                List listA1S = QJb.A1S(qJa, 3);
                ArrayList arrayListA02 = 39B.A02(listA1S);
                Iterator it = listA1S.iterator();
                while (it.hasNext()) {
                    PicSquare picSquareA03 = ((LightweightInteractions) it.next()).A00.A03();
                    if (picSquareA03 == null || (picSquareUrlWithSizeA00 = picSquareA03.A00(24)) == null || (str = picSquareUrlWithSizeA00.url) == null) {
                        str = "";
                    }
                    arrayListA02.add(new MWM(str));
                }
                int iMin = Math.min(qJa.size(), 3);
                C1836LHj c1836LHj = (C1836LHj) AbstractC1610L7d.A08(C1836LHj.A00, 1S9.A06(2J6.A0S()));
                CallerContext callerContext = CallerContext.A08;
                Integer num4 = 0Rv.A01;
                Integer num5 = 0Rv.A00;
                1js r8 = 1js.A2N;
                C5600MsW c5600MsW = new C5600MsW();
                c5600MsW.A00 = r8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1834LHb = FDSFacepile.A03(callerContext, c1836LHj, c5600MsW, null, null, num3, num4, num5, num5, arrayListA02, iMin, iMin);
            }
            arrayListA0z3.add(c1834LHb);
            arrayListA0z3.add(new FDSText(1js.A1h, null, 5Hc.A0N, null, null, strA0I));
            if (!listA01.isEmpty()) {
                arrayListA0z3.add(new L8R(fbUserSession, listA01, false, false, false, false));
            }
            arrayListA0z2.add(new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        }
        arrayListA0z2.add(new 2JV(2QL.A0Q(r3, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        String strA0I2 = 2ZT.A0I(r55, this.A0A ? 2132032862 : 2132033106);
        1Rt r20 = L8W.A00(2Jv.A07(20Y.A0S(r3, "self_status_viewer_new_status"), strA0I2), this, 152);
        ArrayList arrayListA0z4 = 001.A0z();
        arrayListA0z4.add(new C1834LHb(ady.AGY, EnumC4248MHx.SIZE_24, EnumC4250MHz.FILLED, 1js.A1e, (L78) AbstractC1610L7d.A08(L78.A00.A0L(2JS.A04), 1S9.A06(2J6.A0S())), false));
        arrayListA0z4.add(new FDSText(1js.A1h, null, 5Hc.A0N, null, null, strA0I2));
        arrayListA0z2.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        arrayListA0z.add(new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r36, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
