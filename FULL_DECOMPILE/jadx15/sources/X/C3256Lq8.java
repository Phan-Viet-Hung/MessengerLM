package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSButtonGroup;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.Lq8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3256Lq8 extends 1NX {
    public static final CallerContext A02 = CallerContext.A0A("HeaderTransparencyInterstitialComponent");
    public FbUserSession A00;
    public RTP A01;

    public 1Jx render(2Gk r38) {
        csz.A0q(r38, 0);
        Rk6 rk6 = (Rk6) 190.A03(166082);
        RgX rgX = (RgX) 195.A02(166080);
        Rn9 rn9 = (Rn9) 195.A02(166079);
        2JS r2 = 2JS.A04;
        20X r10 = 1Rt.A02;
        1Rt r1 = 2QL.A0R(r10, r2);
        1PS r13 = r38.A0D;
        1Rt r27 = 2H1.A0l(20Y.A02(Fv3.A08(Fv5.A01(1js.A2N, r13)), r1), 1S9.A06(2J6.A0Y()), 1S9.A06(2J6.A0U()));
        ArrayList arrayListA0z = 001.A0z();
        2KG r12 = 2KB.A04(r13);
        r12.A0F();
        r12.A1I(new 2LP((1PS) null, (Function0) null, new QKn(r38, this, 7)));
        r12.A23(Fv5.A01(1js.A29, r13));
        r12.A25(2132476384);
        2J8 r9 = 2J8.A09;
        r12.A1Z(r9, 12.0f);
        r12.A1Z(2J8.A07, 12.0f);
        r12.A0L();
        ANS.A18(r12, arrayListA0z);
        1Rz r11 = Fv3.A0a();
        csz.A0n(r13);
        C1829LGv c1829LGv = new C1829LGv(r13);
        c1829LGv.A00 = EnumC4090MBk.LEVEL_2;
        ((2Ik) c1829LGv.A0G).A02 = r2;
        c1829LGv.AAd(r2);
        c1829LGv.A0L(r9, 96.0f);
        c1829LGv.A07 = RgX.A00(rgX, "title");
        c1829LGv.A06 = RgX.A00(rgX, "sub_title");
        EnumC4059MAe enumC4059MAe = EnumC4059MAe.BOTTOM;
        String strA00 = RgX.A00(rgX, "description");
        c1829LGv.A04 = enumC4059MAe;
        c1829LGv.A08 = strA00;
        arrayListA0z.add(new 1Ro(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(c1829LGv.A0D(A02), r11), false), 1Ry.A00().A00, (9B0) null, (fum) null, (Function3) null, 16366, false, false, false, true, true));
        arrayListA0z.add(new 2IP(2QL.A0Q(r10, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        boolean zA02 = rk6.A02(Rn9.A01(rn9).A05(), ((7P5) 19I.A0F(rgX.A00)).A09(), Rn9.A01(rn9).A0F());
        String strA01 = RgX.A00(rgX, zA02 ? "cancel_button_text" : "cancel_button_text_consent_required");
        Integer num = 0Rv.A0Y;
        QKn qKn = new QKn(r38, this, 5);
        Integer num2 = 0Rv.A00;
        arrayListA0z.add(new FDSButtonGroup(C2497Ld8.A00(num, strA01, qKn, true, false), C2497Ld8.A00(num2, RgX.A00(rgX, zA02 ? Nc0.A00(17) : "confirm_button_text_consent_required"), new QKn(r38, this, 6), true, false), null, 0Rv.A0C, num2, num2));
        return new 2IP(r27, (1S9) null, (1S9) null, r2, r2, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
