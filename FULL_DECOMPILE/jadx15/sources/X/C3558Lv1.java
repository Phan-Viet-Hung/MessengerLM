package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3558Lv1 extends 1NX {
    public final FbUserSession A00;
    public final 2BO A01;
    public final 2QF A02;
    public final MigColorScheme A03;
    public final MusicData A04;
    public final C4695Ma2 A05;
    public final InterfaceC6736NTe A06;
    public final Integer A07;
    public final boolean A08;
    public final long A09;

    public C3558Lv1(FbUserSession fbUserSession, 2BO r2, 2QF r3, MigColorScheme migColorScheme, MusicData musicData, C4695Ma2 c4695Ma2, InterfaceC6736NTe interfaceC6736NTe, Integer num, long j, boolean z) {
        HqD.A1P(fbUserSession, c4695Ma2, musicData, interfaceC6736NTe);
        csz.A0j(migColorScheme);
        this.A00 = fbUserSession;
        this.A05 = c4695Ma2;
        this.A04 = musicData;
        this.A09 = j;
        this.A06 = interfaceC6736NTe;
        this.A08 = z;
        this.A03 = migColorScheme;
        this.A01 = r2;
        this.A02 = r3;
        this.A07 = num;
    }

    private final 2IP A03(65P r15, long j) {
        float fA01 = AbstractC1600L6t.A01(2ZT.A01(r15, 2132410380));
        C4695Ma2 c4695Ma2 = this.A05;
        float f = c4695Ma2.A04;
        float f2 = (j * f) - fA01;
        boolean z = ((float) Math.abs(((long) ((float) Math.rint((double) (AbstractC1602L6v.A05(c4695Ma2.A05) / f)))) - j)) * f <= fA01;
        20X r7 = 1Rt.A02;
        1Rt r4 = Fv8.A0Y(Fv4.A0V(2QL.A09(2QL.A06(r7), ANT.A0U((int) f2)), r15, 2132038033), r15, 2132410380);
        ArrayList arrayListA0z = 001.A0z();
        MigColorScheme migColorScheme = this.A03;
        arrayListA0z.add(new 33t(r7, r15.Fzs(2ZT.A0C(r15, 2132410380)), z ? migColorScheme.C4J() : migColorScheme.ChL(), 0, 0));
        return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r67) {
        20X r2 = Fv3.A0S(r67, 0);
        1Rt r32 = 20Y.A0c(2H1.A02(r2), false);
        2JS r26 = 2JS.A04;
        2JR r27 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        String strValueOf = String.valueOf((int) Math.rint(this.A09 / 1000.0f));
        1Rt r1 = Fv8.A0Y(r2, r67, 2132410389);
        MigColorScheme migColorScheme = this.A03;
        float fA03 = Fv5.A03(r67, 2132410389) / 2.0f;
        2BO r0 = this.A01;
        1Rt r3 = Fv4.A0X(20Y.A02(2QY.A02(r0, (5Dq) null, migColorScheme, fA03), r1), r67, strValueOf, 2132032952);
        2QH r18 = 2QH.A03;
        1Rt r21 = 2H1.A0G(r3, 1S9.A07(r18));
        ArrayList arrayListA0z2 = 001.A0z();
        Integer num = this.A07;
        2QF r4 = (num == 0Rv.A0C || num == 0Rv.A0Y || 18k.A1Y(1B2.A06(), 72341680355091786L)) ? 2QF.A0D : this.A02;
        1PS r5 = r67.A0D;
        2Qm r6 = 2Qk.A04(r5, 0);
        r6.A2T(strValueOf);
        r6.A2R(20V.A05);
        r6.A2Q(r4);
        r6.A2S(migColorScheme);
        r6.A11(2qs.A04.asInt);
        r6.A1x(false);
        7Bt.A1M(r6, arrayListA0z2);
        arrayListA0z.add(new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r26, r27, (5tT) null, (String) null, arrayListA0z2, false));
        1Rt r54 = 20Y.A0W(Fv4.A0V(2H1.A0F(Fv4.A0W(Fv5.A0b(r2, r67, 2132410470), r67, 2132410389), 1S9.A07(r18)), r67, 2132038037), L8W.A03(this, 125));
        ArrayList arrayListA0z3 = 001.A0z();
        Fzm fzmA04 = Fzl.A04(r5);
        fzmA04.A28(2132410708);
        Fzm.A06(fzmA04, migColorScheme);
        1Rt r44 = Fv4.A0W(Fv5.A0b(20Y.A0G(r2, migColorScheme.CzP()), r67, 2132410470), r67, 2132410636);
        ArrayList arrayListA0z4 = 001.A0z();
        Fzm fzmA05 = Fzl.A04(r5);
        fzmA05.A28(2132410708);
        Fzm.A06(fzmA05, migColorScheme);
        1Rt r12 = 2QL.A06(r2);
        C4695Ma2 c4695Ma2 = this.A05;
        Fzm.A02(fzmA05, new 2IP(2QL.A0S(20Y.A0G(Fv4.A0W(Fv3.A0W(2QL.A09(r12, AbstractC1600L6t.A0Z((int) AbstractC1602L6v.A05(c4695Ma2.A05))), (int) c4695Ma2.A02), r67, 2132410636), migColorScheme.ChL()), 2Zs.A03), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), arrayListA0z4);
        Fzm.A02(fzmA04, new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false), arrayListA0z3);
        MusicData musicData = this.A04;
        Long l = musicData.A02;
        if (l != null) {
            arrayListA0z3.add(A03(r67, l.longValue()));
        }
        Long l2 = musicData.A03;
        if (l2 != null) {
            arrayListA0z3.add(A03(r67, l2.longValue()));
        }
        Long l3 = musicData.A04;
        if (l3 != null) {
            arrayListA0z3.add(A03(r67, l3.longValue()));
        }
        arrayListA0z.add(new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r27, (5tT) null, (String) null, arrayListA0z3, false));
        1Rt r22 = 2H1.A0G(20Y.A02(2QY.A02(r0, (5Dq) null, migColorScheme, Fv5.A03(r67, 2132410389) / 2.0f), Fv8.A0Y(r2, r67, 2132410389)), 1S9.A07(r18));
        ArrayList arrayListA0z5 = 001.A0z();
        4eJ r7 = 4eI.A04(r5);
        r7.A26(this.A00);
        boolean z = this.A08;
        r7.A27(z ? 1iX.A2E : 1iX.A2f);
        r7.A2E(2ZT.A0I(r67, z ? 2132032945 : 2132032955));
        Fv3.A1N(r7);
        r7.A24();
        r7.A2D(migColorScheme);
        r7.A29(new 2LP((1PS) null, (Function0) null, L8W.A03(this, 124)));
        arrayListA0z5.add(r7.A23());
        arrayListA0z.add(new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r26, r27, (5tT) null, (String) null, arrayListA0z5, false));
        return new 2JV(r32, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r26, r27, (5tT) null, (String) null, arrayListA0z, false);
    }
}
