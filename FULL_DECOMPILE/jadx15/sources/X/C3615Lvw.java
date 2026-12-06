package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3615Lvw extends 1NX {
    public Bundle A00;
    public FbUserSession A01;
    public hVi A02;
    public MigColorScheme A03;
    public 5TW A04;
    public Function0 A05;
    public Function0 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public static final 1Jx A03(2Gk r12, 1Rt r13, C3615Lvw c3615Lvw, boolean z) {
        if (!z) {
            2JS r9 = 2JS.A04;
            2JR r10 = 2JR.A03;
            1Rt r4 = L8W.A00(Fv4.A0V(Fv3.A0U(2H1.A0I(Fv4.A0S(20Y.A0J(1Rt.A02, 2131430455), 2J6.A0C()), Fv5.A0r())), r12, 2132036024), c3615Lvw, 40).A00(r13);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(Fv5.A0g(1i4.A5Q, 1zw.A08, (1Rt) null, 2HT.A0K, c3615Lvw.A03));
            return new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r9, r10, (5tT) null, (String) null, arrayListA0z, false);
        }
        Function0 function0 = c3615Lvw.A05;
        C2856Ljg c2856Ljg = new C2856Ljg();
        c2856Ljg.A02 = function0;
        c2856Ljg.A03 = false;
        c2856Ljg.A01 = r13;
        c2856Ljg.A00 = 32.0f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2856Ljg;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024 A[PHI: r3
      0x0024: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:7:0x0010, B:5:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    public static final MsgrQuicksnapArchiveReaction A04(Bundle bundle) {
        String string;
        ArrayList<String> stringArrayList;
        0V3[] r0 = MsgrQuicksnapArchiveReaction.A04;
        String string2 = null;
        if (bundle != null && (string = bundle.getString("reactor_id")) != null) {
            string = bundle.getString("reactor_name");
            stringArrayList = bundle.getStringArrayList(7Bq.A00(266));
            if (stringArrayList != null) {
                List listA1O = QJa.A00;
                if (bundle != null) {
                }
            } else {
                List listA1O2 = QJa.A00;
                if (bundle != null) {
                }
            }
            return new MsgrQuicksnapArchiveReaction(string, string, string2, listA1O2);
        }
        String string3 = "";
        if (bundle != null) {
            string = bundle.getString("reactor_name");
            stringArrayList = bundle.getStringArrayList(7Bq.A00(266));
            if (stringArrayList != null || (listA1O2 = QJb.A1O(stringArrayList)) == null) {
            }
            return new MsgrQuicksnapArchiveReaction(string3, string, string2, listA1O2);
        }
        string = null;
        List listA1O3 = QJa.A00;
        if (bundle != null) {
        }
        return new MsgrQuicksnapArchiveReaction(string3, string, string2, listA1O3);
        string2 = bundle.getString("profile_picture_uri");
        return new MsgrQuicksnapArchiveReaction(string3, string, string2, listA1O3);
    }

    public static final void A05(Handler handler, 2Gk r52, 2np r53, 2np r54, 2np r55, 2np r56, 2Vu r57, 2Vu r58, C3615Lvw c3615Lvw, MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReaction, 5Dx r61, String str, String str2, String str3, List list, boolean z) {
        boolean z2;
        String str4;
        String strA12 = 4HW.A12(str3);
        if (strA12.length() == 0 || Fv7.A1a(r53)) {
            return;
        }
        long jA04 = 001.A04(Fv3.A0u(r54)) + 1;
        r54.A03(Long.valueOf(jA04));
        A06(r53, r58, true);
        if (z && c3615Lvw.A0C) {
            z2 = true;
            r61.Foo("");
            C6608NOf.A02(r57, 135);
        } else {
            z2 = false;
        }
        YT7 yt7 = new YT7(1, jA04, r54, r53, r58);
        cG8 cg8 = new cG8(r52, r54, r53, r58, r57, r61, strA12, 0, jA04, z, z2);
        if (str.length() != 0) {
            19H.A02(164811);
            FbUserSession fbUserSession = c3615Lvw.A01;
            if (18k.A1Y(18k.A0X(fbUserSession, 0), 72341439851995850L)) {
                1xf r10 = new 1xf();
                RunnableC6326NBb runnableC6326NBb = new RunnableC6326NBb(r55, r56, yt7, r10);
                ((Set) Fv3.A0u(r55)).add(runnableC6326NBb);
                handler.postDelayed(runnableC6326NBb, 30000L);
                Object objA03 = 190.A03(131327);
                Context context = r52.A0D.A0B;
                String str5 = msgrQuicksnapArchiveReaction.A00;
                String str6 = msgrQuicksnapArchiveReaction.A01;
                if (str6 == null) {
                    str6 = "";
                }
                String str7 = (String) QJb.A0y(list);
                String str8 = str7 != null ? str7 : "";
                Feg feg = new Feg(0, handler, r56, r55, runnableC6326NBb, cg8, r10);
                csz.A0q(context, 0);
                csz.A0f(str5);
                csz.A0i(str2);
                Long lA1S = Skh.A1S(str5);
                if (lA1S == null) {
                    str4 = "Dropping reaction reply: non-numeric reactorId";
                } else {
                    if (lA1S.longValue() != 0) {
                        if (QJX.A19(str8)) {
                            str8 = null;
                        }
                        SendTamXMAMessageParams sendTamXMAMessageParams = new SendTamXMAMessageParams(false, (Integer) null, (Integer) null, (Integer) null, (Long) null, "none", 0SF.A0b(Nc0.A00(186), str), str6, str5, str, str2, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, str8, (String) null, (List) null, 4, 2023, false);
                        C1617L7k c1617L7kA04 = C1617L7k.A04(feg, 23);
                        Q4J q4j = new Q4J(context, fbUserSession, objA03, sendTamXMAMessageParams, feg, strA12, 4);
                        190.A03(100286);
                        Hsi hsi = new Hsi(context);
                        2T0 r6 = 4HX.A0N().A00(context, fbUserSession, UserKey.A01(str5)).A00();
                        C0268KXs c0268KXs = new C0268KXs(fbUserSession, hsi, 5);
                        1Ip r2 = 1Ip.A01;
                        1JE.A0G(new C5998Mz5(c1617L7kA04, q4j, 1), 2FM.A01(c0268KXs, r6, r2), r2);
                        c3615Lvw.A06.invoke();
                        return;
                    }
                    str4 = "Dropping reaction reply: zero reactorId";
                }
                0sS.A0E("MsgrQuicksnapReactionReplySender", str4);
                feg.invoke(false);
                ((Set) Fv3.A0u(r55)).remove(runnableC6326NBb);
                handler.removeCallbacks(runnableC6326NBb);
                return;
            }
        }
        cg8.invoke(false);
    }

    public static final void A06(2np r0, 2Vu r1, boolean z) {
        AbstractC1601L6u.A1Q(r0, z);
        NOI.A00(r1, 9, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:100:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:103:0x0411  */
    /* JADX WARN: Code duplicated, block: B:106:0x045a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0460  */
    /* JADX WARN: Code duplicated, block: B:110:0x0467  */
    /* JADX WARN: Code duplicated, block: B:112:0x046a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0481  */
    /* JADX WARN: Code duplicated, block: B:121:0x04df  */
    /* JADX WARN: Code duplicated, block: B:124:0x053e  */
    /* JADX WARN: Code duplicated, block: B:127:0x054e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0552 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x056a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0570  */
    /* JADX WARN: Code duplicated, block: B:138:0x0576  */
    /* JADX WARN: Code duplicated, block: B:142:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:143:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:144:0x0600  */
    /* JADX WARN: Code duplicated, block: B:145:0x0608  */
    /* JADX WARN: Code duplicated, block: B:152:0x030c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x003a  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e A[PHI: r34
      0x003e: PHI (r34v3 boolean) = (r34v0 boolean), (r34v4 boolean) binds: [B:19:0x003c, B:17:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:48:0x0145  */
    /* JADX WARN: Code duplicated, block: B:54:0x016c  */
    /* JADX WARN: Code duplicated, block: B:72:0x021f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x0252  */
    /* JADX WARN: Code duplicated, block: B:80:0x0282  */
    /* JADX WARN: Code duplicated, block: B:83:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:87:0x0304  */
    /* JADX WARN: Code duplicated, block: B:91:0x0314  */
    /* JADX WARN: Code duplicated, block: B:93:0x032a  */
    /* JADX WARN: Code duplicated, block: B:95:0x032e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0396  */
    /* JADX WARN: Code duplicated, block: B:98:0x039f  */
    /* JADX WARN: Code duplicated, block: B:99:0x03a8 A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x0460, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public 1Jx render(2Gk r119) throws 0S4 {
        String string;
        boolean z;
        boolean z2;
        2Vu r37;
        5Dx r28;
        4nJ r70;
        MigColorScheme migColorScheme;
        66S r73;
        hVi hvi;
        Yoq yoq;
        1PX r27;
        5t7 r33;
        Handler handler;
        19I r30;
        String str;
        String str2;
        Long lA1S;
        boolean z3;
        int i;
        boolean z4;
        List listA15;
        String str3;
        String strA15;
        2np r80;
        2Vu r85;
        2np r81;
        2np r23;
        2np r22;
        2JS r102;
        20X r10;
        long jA0G;
        1Rz r15;
        boolean z5;
        1Rt r19;
        1Rz r11;
        long jA0d;
        long jA08;
        1Rz r9;
        int i2;
        String str4;
        boolean z6;
        String strA0I;
        long jA0d2;
        boolean z7;
        1Jx r63;
        long jA07;
        1Rt r7;
        boolean z8;
        Integer numValueOf;
        String strA0q;
        int i3;
        1Rt r6;
        long jA09;
        1S9 r5;
        1Rt r98;
        csz.A0q(r119, 0);
        Bundle bundle = this.A00;
        MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReactionA04 = A04(bundle);
        String string2 = bundle != null ? bundle.getString("quicksnap_id") : null;
        if (string2 == null) {
            string2 = "";
        }
        if (bundle == null || (string = bundle.getString("preview_uri")) == null) {
            string = "";
        }
        boolean z9 = this.A0B;
        try {
            if (z9 && this.A07) {
                z = true;
                if (!this.A09) {
                    z = false;
                    if (z9) {
                        if (this.A08) {
                            z2 = true;
                            if (!this.A0D) {
                            }
                        }
                    }
                } else if (this.A08) {
                    z2 = true;
                    if (!this.A0D) {
                    }
                }
                r119.A09(2142301561, 0);
                L75 l75A04 = L75.A04(89);
                Object[] objArr = 1OA.A00;
                r37 = ANR.A0U(r119, l75A04, objArr);
                r119.A09(2142301562, 0);
                r28 = (5Dx) 2Gp.A00(r119, new Fvh(r119, 72), new Object[0]);
                r119.A07();
                r119.A09(2142301563, 0);
                r70 = (4nJ) 2Gp.A00(r119, C1617L7k.A04(r119, 19), new Object[0]);
                r119.A07();
                r119.A09(2142301564, 0);
                migColorScheme = this.A03;
                r73 = (66S) C1617L7k.A01(r119, this, new Object[]{migColorScheme}, 18);
                r119.A07();
                csz.A0p(r73);
                r119.A09(2142301565, 0);
                hvi = (hVi) C6569NMr.A02(r119, this, new Object[]{this.A02}, 141);
                r119.A07();
                r119.A09(2142301566, 0);
                yoq = (Yoq) C1617L7k.A01(r119, this, new Object[0], 20);
                r119.A07();
                r119.A09(2142301567, 0);
                r27 = (1PX) C1617L7k.A01(r119, this, new Object[0], 21);
                r119.A07();
                r119.A09(2142301568, 0);
                boolean z10 = this.A0D;
                2Vw.A00(r119, C6571NMt.A02(r27, yoq, this, 44), new Object[]{Boolean.valueOf(z10)});
                r119.A07();
                r119.A09(2142301569, 0);
                r33 = (5t7) C1617L7k.A01(r119, r37, new Object[0], 22);
                r119.A07();
                r119.A09(2142301570, 0);
                handler = (Handler) L75.A02(r119, new Object[0], 84);
                r119.A07();
                r30 = 19H.A00(32869);
                str = msgrQuicksnapArchiveReactionA04.A02;
                str2 = msgrQuicksnapArchiveReactionA04.A00;
                lA1S = Skh.A1S(str2);
                if (lA1S == null) {
                    z3 = false;
                    i = 1;
                    z4 = false;
                } else {
                    z3 = false;
                    i = 1;
                    z4 = false;
                }
                r119.A09(1986839030, 0);
                listA15 = Fv6.A15(r119, C6569NMr.A03(msgrQuicksnapArchiveReactionA04, this, 142), new Object[]{Boolean.valueOf(this.A0A), msgrQuicksnapArchiveReactionA04});
                r119.A09(1986839031, 0);
                str3 = msgrQuicksnapArchiveReactionA04.A01;
                strA15 = AbstractC1602L6v.A15(r119, C6569NMr.A03(listA15, msgrQuicksnapArchiveReactionA04, 143), new Object[]{str3, listA15});
                r119.A09(1986839032, 0);
                r80 = L75.A00(r119, 88);
                r119.A09(1986839033, 0);
                r85 = ANR.A0U(r119, L75.A04(87), objArr);
                r119.A09(1986839034, 0);
                r81 = L75.A00(r119, 86);
                r119.A09(1986839035, 0);
                r23 = L75.A00(r119, 83);
                r119.A09(1986839036, 0);
                r22 = L75.A00(r119, 85);
                r119.A09(1986839037, 0);
                2Vw.A00(r119, C6571NMt.A02(handler, r23, r22, 46), new Object[]{Unit.INSTANCE});
                r119.A07();
                r102 = 2JS.A04;
                r10 = 1Rt.A02;
                1Rt r8 = 2H1.A02(r10);
                jA0G = 2J6.A0G();
                1Rt r108 = 2H1.A0k(r8, 1S9.A06(jA0G), Fv5.A0p());
                r15 = Fv3.A0a();
                z5 = this.A07;
                if (z5) {
                    1Rt r12 = Fv8.A0S(r10, 53);
                    long jA010 = ANS.A07();
                    r15.A00(A03(r119, AbstractC1603L6w.A0O(2QL.A06(Fv6.A0V(r12, jA010)), jA0G, jA010), this, z));
                }
                r19 = Fv5.A0U(Fv4.A0Q(r10, 83), 80);
                if (!QJX.A19(strA15)) {
                    r19 = 2Jv.A02(2Jv.A07(r19, strA15));
                }
                r11 = Fv3.A0a();
                jA0d = 2J6.A0d(70);
                1Rt r13 = 2QL.A06(Fv4.A0S(r10, jA0d));
                long jA011 = 2J6.A09();
                jA08 = 2J6.A08();
                1Rt r92 = AbstractC1603L6w.A0O(r13, jA08, jA011);
                r9 = Fv3.A0a();
                if (str != null) {
                    r9.A00(new C3501Lu5(new 99n(new PicSquare(new PicSquareUrlWithSize(((5RA) 19I.A0F(r30)).A00(), str), (PicSquareUrlWithSize) null, (PicSquareUrlWithSize) null), 2ZT.A0I(r119, 2132030853), 0), r119.Fzs(jA0d)));
                } else if (z3) {
                    UserKey userKeyA01 = UserKey.A01(str2);
                    FbUserSession fbUserSession = this.A01;
                    2sW r44 = 2sV.A0E;
                    2sZ r45 = 2sZ.A02;
                    1Rt r42 = 20Y.A0R(Fv4.A0S(r10, jA0d), "msgr_quicksnap_reaction_detail_avatar_fallback");
                    2qm r46 = 2qm.A09;
                    r9.A00(new 3HB(fbUserSession, (5nA) null, r42, (5bq) null, r44, r45, r46, r46, 2sY.A05, migColorScheme, userKeyA01, (PicSquare) null, (5WY) null, (Long) null, str3, (String) null, (int[]) null, 0, false, false, false));
                }
                r11.A00(new 2IP(r92, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r9.A00, false));
                if (z4) {
                    r11.A00(2ZU.A01(2ZT.A0F(r119, 2132542533), 2QL.A0H(2QL.A06(Fv8.A0S(r10, 25)), Fv6.A0u(5), 1S9.A06(ANS.A07()))));
                }
                i2 = 0;
                for (Object obj : listA15) {
                    i3 = i2 + 1;
                    if (i2 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    String str5 = (String) obj;
                    2JR r103 = 2JR.A03;
                    r6 = 2QL.A06(Fv8.A0S(r10, 25));
                    jA09 = ANS.A07();
                    r5 = 1S9.A06(jA09);
                    if (i2 != 0) {
                        r98 = 2QL.A0J(r6, r5, 1S9.A06(jA09));
                    } else if (i2 != i) {
                        r98 = 2QL.A0I(r6, r5, 1S9.A06(jA09));
                    } else {
                        r98 = 2QL.A0G(r6, r5, 1S9.A06(jA09));
                    }
                    r11.A00(new 2IP(r98, (1S9) null, (1S9) null, (2JS) null, r102, r103, (5tT) null, (String) null, Fv3.A10(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0C, migColorScheme, (4Yd) null, (4Yc) null, str5, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, i, false, i, false, false, false, false), Fv3.A0a()), false));
                    i2 = i3;
                }
                r15.A00(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r11.A00, false));
                str4 = str3;
                if (str3 == null) {
                    str4 = "";
                }
                r15.A00(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, ANS.A0P(r10, 2J6.A0F()), (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0D, migColorScheme, (4Yd) null, (4Yc) null, str4, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, i, 0, -1, i, false, i, false, false, false, false));
                if (z9) {
                    if (!Fv7.A1b(r37)) {
                        if (4HX.A1X(r85)) {
                        }
                    }
                    if (str3 != null) {
                        strA0I = 2ZT.A0I(r119, 2132036025);
                    } else {
                        strA0I = 2ZT.A0I(r119, 2132036025);
                    }
                    if (z2) {
                        1Rt r39 = ANS.A0P(2H1.A02(r10), jA08);
                        1Rz r14 = Fv3.A0a();
                        boolean z11 = !4HX.A1X(r85);
                        NO6 no6 = new NO6(handler, r119, r80, r81, r22, r23, r37, r85, this, msgrQuicksnapArchiveReactionA04, r28, string2, string, listA15, 0);
                        GJd gJd = new GJd();
                        gJd.A00 = migColorScheme;
                        gJd.A02 = z11;
                        gJd.A01 = no6;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r15.A00(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(gJd, r14), false));
                    }
                    1Rt r16 = 2H1.A02(r10);
                    if (z2) {
                        jA0d2 = ANS.A07();
                    } else {
                        jA0d2 = 2J6.A0d(28);
                    }
                    1Rt r18 = ANS.A0P(r16, jA0d2);
                    1Rz r17 = Fv3.A0a();
                    FbUserSession fbUserSession2 = this.A01;
                    537 r1 = new 537();
                    r1.A03 = z6;
                    r1.A05 = 002.A0p(((CharSequence) r37.getValue()).length());
                    r1.A00((CharSequence) r37.getValue());
                    r1.A04 = false;
                    r1.A00 = r33;
                    5OT r110 = new 5OT(r1);
                    2LP r20 = new 2LP((1PS) null, (Function0) null, new NO6(handler, r119, r80, r81, r22, r23, r37, r85, this, msgrQuicksnapArchiveReactionA04, r28, string2, string, listA15, i));
                    if (str3 == null) {
                        str3 = "";
                    }
                    String strA0q2 = QJX.A0q(str3, str3, ' ');
                    Function0 function0 = this.A05;
                    z7 = this.A0E;
                    Function0 function1 = z7 ? function0 : null;
                    if (z5) {
                        r63 = null;
                    } else {
                        r63 = null;
                    }
                    jA07 = ANS.A07();
                    r7 = Fv8.A0W(r10, jA07, jA08);
                    z8 = this.A0C;
                    if (z8) {
                        r7 = AbstractC1604L6x.A0K(r7, jA07, jA08);
                    }
                    if (z2) {
                        r7 = Fv6.A0R(r7, jA07);
                    }
                    if (z8) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(2ZT.A00(r119, 2132345152));
                    }
                    2IP r2 = new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new C3582LvP(fbUserSession2, r63, r27, r20, r7, 20Y.A0B(r10), null, hvi, r70, r110, r28, r73, numValueOf, strA0q2, strA0I, null, C1617L7k.A04(r28, 17), function1, L75.A04(91), L75.A04(92), yoq, 4, z7, false, false, i), r17), false);
                    AjZ.A00(r2, "reaction_reply_composer");
                    r15.A00(r2);
                }
                return new 2IP(r108, (1S9) null, (1S9) null, (2JS) null, r102, (2JR) null, (5tT) null, (String) null, r15.A00, false);
            }
            z = false;
            if (z9) {
                if (this.A08) {
                    z2 = true;
                    if (!this.A0D) {
                    }
                }
            }
            r119.A09(2142301561, 0);
            L75 l75A05 = L75.A04(89);
            Object[] objArr2 = 1OA.A00;
            r37 = ANR.A0U(r119, l75A05, objArr2);
            r119.A09(2142301562, 0);
            r28 = (5Dx) 2Gp.A00(r119, new Fvh(r119, 72), new Object[0]);
            r119.A07();
            r119.A09(2142301563, 0);
            r70 = (4nJ) 2Gp.A00(r119, C1617L7k.A04(r119, 19), new Object[0]);
            r119.A07();
            r119.A09(2142301564, 0);
            migColorScheme = this.A03;
            r73 = (66S) C1617L7k.A01(r119, this, new Object[]{migColorScheme}, 18);
            r119.A07();
            csz.A0p(r73);
            r119.A09(2142301565, 0);
            hvi = (hVi) C6569NMr.A02(r119, this, new Object[]{this.A02}, 141);
            r119.A07();
            r119.A09(2142301566, 0);
            yoq = (Yoq) C1617L7k.A01(r119, this, new Object[0], 20);
            r119.A07();
            r119.A09(2142301567, 0);
            r27 = (1PX) C1617L7k.A01(r119, this, new Object[0], 21);
            r119.A07();
            r119.A09(2142301568, 0);
            boolean z12 = this.A0D;
            2Vw.A00(r119, C6571NMt.A02(r27, yoq, this, 44), new Object[]{Boolean.valueOf(z12)});
            r119.A07();
            r119.A09(2142301569, 0);
            r33 = (5t7) C1617L7k.A01(r119, r37, new Object[0], 22);
            r119.A07();
            r119.A09(2142301570, 0);
            handler = (Handler) L75.A02(r119, new Object[0], 84);
            r119.A07();
            r30 = 19H.A00(32869);
            str = msgrQuicksnapArchiveReactionA04.A02;
            str2 = msgrQuicksnapArchiveReactionA04.A00;
            lA1S = Skh.A1S(str2);
            if (lA1S == null && lA1S.longValue() != 0) {
                z3 = true;
                i = 1;
                z4 = true;
                if (!this.A04.E72(this.A01, UserKey.A01(str2))) {
                }
                r119.A09(1986839030, 0);
                listA15 = Fv6.A15(r119, C6569NMr.A03(msgrQuicksnapArchiveReactionA04, this, 142), new Object[]{Boolean.valueOf(this.A0A), msgrQuicksnapArchiveReactionA04});
                r119.A09(1986839031, 0);
                str3 = msgrQuicksnapArchiveReactionA04.A01;
                strA15 = AbstractC1602L6v.A15(r119, C6569NMr.A03(listA15, msgrQuicksnapArchiveReactionA04, 143), new Object[]{str3, listA15});
                r119.A09(1986839032, 0);
                r80 = L75.A00(r119, 88);
                r119.A09(1986839033, 0);
                r85 = ANR.A0U(r119, L75.A04(87), objArr2);
                r119.A09(1986839034, 0);
                r81 = L75.A00(r119, 86);
                r119.A09(1986839035, 0);
                r23 = L75.A00(r119, 83);
                r119.A09(1986839036, 0);
                r22 = L75.A00(r119, 85);
                r119.A09(1986839037, 0);
                2Vw.A00(r119, C6571NMt.A02(handler, r23, r22, 46), new Object[]{Unit.INSTANCE});
                r119.A07();
                r102 = 2JS.A04;
                r10 = 1Rt.A02;
                1Rt r21 = 2H1.A02(r10);
                jA0G = 2J6.A0G();
                1Rt r109 = 2H1.A0k(r21, 1S9.A06(jA0G), Fv5.A0p());
                r15 = Fv3.A0a();
                z5 = this.A07;
                if (z5 && !z9 && !z12) {
                    1Rt r111 = Fv8.A0S(r10, 53);
                    long jA012 = ANS.A07();
                    r15.A00(A03(r119, AbstractC1603L6w.A0O(2QL.A06(Fv6.A0V(r111, jA012)), jA0G, jA012), this, z));
                }
                r19 = Fv5.A0U(Fv4.A0Q(r10, 83), 80);
                if (!QJX.A19(strA15)) {
                    r19 = 2Jv.A02(2Jv.A07(r19, strA15));
                }
                r11 = Fv3.A0a();
                jA0d = 2J6.A0d(70);
                1Rt r112 = 2QL.A06(Fv4.A0S(r10, jA0d));
                long jA013 = 2J6.A09();
                jA08 = 2J6.A08();
                1Rt r93 = AbstractC1603L6w.A0O(r112, jA08, jA013);
                r9 = Fv3.A0a();
                if (str != null) {
                    r9.A00(new C3501Lu5(new 99n(new PicSquare(new PicSquareUrlWithSize(((5RA) 19I.A0F(r30)).A00(), str), (PicSquareUrlWithSize) null, (PicSquareUrlWithSize) null), 2ZT.A0I(r119, 2132030853), 0), r119.Fzs(jA0d)));
                } else if (z3) {
                    UserKey userKeyA02 = UserKey.A01(str2);
                    FbUserSession fbUserSession3 = this.A01;
                    2sW r47 = 2sV.A0E;
                    2sZ r48 = 2sZ.A02;
                    1Rt r43 = 20Y.A0R(Fv4.A0S(r10, jA0d), "msgr_quicksnap_reaction_detail_avatar_fallback");
                    2qm r49 = 2qm.A09;
                    r9.A00(new 3HB(fbUserSession3, (5nA) null, r43, (5bq) null, r47, r48, r49, r49, 2sY.A05, migColorScheme, userKeyA02, (PicSquare) null, (5WY) null, (Long) null, str3, (String) null, (int[]) null, 0, false, false, false));
                }
                r11.A00(new 2IP(r93, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r9.A00, false));
                if (z4) {
                    r11.A00(2ZU.A01(2ZT.A0F(r119, 2132542533), 2QL.A0H(2QL.A06(Fv8.A0S(r10, 25)), Fv6.A0u(5), 1S9.A06(ANS.A07()))));
                }
                i2 = 0;
                while (r18.hasNext()) {
                    i3 = i2 + 1;
                    if (i2 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    String str6 = (String) obj;
                    2JR r104 = 2JR.A03;
                    r6 = 2QL.A06(Fv8.A0S(r10, 25));
                    jA09 = ANS.A07();
                    r5 = 1S9.A06(jA09);
                    if (i2 != 0) {
                        r98 = 2QL.A0J(r6, r5, 1S9.A06(jA09));
                    } else if (i2 != i) {
                        r98 = 2QL.A0I(r6, r5, 1S9.A06(jA09));
                    } else {
                        r98 = 2QL.A0G(r6, r5, 1S9.A06(jA09));
                    }
                    r11.A00(new 2IP(r98, (1S9) null, (1S9) null, (2JS) null, r102, r104, (5tT) null, (String) null, Fv3.A10(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0C, migColorScheme, (4Yd) null, (4Yc) null, str6, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, i, false, i, false, false, false, false), Fv3.A0a()), false));
                    i2 = i3;
                }
                r15.A00(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r11.A00, false));
                str4 = str3;
                if (str3 == null) {
                    str4 = "";
                }
                r15.A00(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, ANS.A0P(r10, 2J6.A0F()), (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0D, migColorScheme, (4Yd) null, (4Yc) null, str4, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, i, 0, -1, i, false, i, false, false, false, false));
                if (z9) {
                    if (!Fv7.A1b(r37)) {
                        z6 = 4HX.A1X(r85) ? false : true;
                    }
                    if (str3 != null || (strA0q = QJX.A0q(str3, str3, ' ')) == null || QJX.A19(strA0q)) {
                        strA0I = 2ZT.A0I(r119, 2132036025);
                    } else {
                        strA0I = 2ZT.A0J(r119, strA0q, 2132036026);
                    }
                    if (z2) {
                        1Rt r310 = ANS.A0P(2H1.A02(r10), jA08);
                        1Rz r113 = Fv3.A0a();
                        boolean z13 = !4HX.A1X(r85);
                        NO6 no7 = new NO6(handler, r119, r80, r81, r22, r23, r37, r85, this, msgrQuicksnapArchiveReactionA04, r28, string2, string, listA15, 0);
                        GJd gJd2 = new GJd();
                        gJd2.A00 = migColorScheme;
                        gJd2.A02 = z13;
                        gJd2.A01 = no7;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r15.A00(new 2IP(r310, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(gJd2, r113), false));
                    }
                    1Rt r114 = 2H1.A02(r10);
                    if (z2) {
                        jA0d2 = ANS.A07();
                    } else {
                        jA0d2 = 2J6.A0d(28);
                    }
                    1Rt r115 = ANS.A0P(r114, jA0d2);
                    1Rz r116 = Fv3.A0a();
                    FbUserSession fbUserSession4 = this.A01;
                    537 r3 = new 537();
                    r3.A03 = z6;
                    r3.A05 = 002.A0p(((CharSequence) r37.getValue()).length());
                    r3.A00((CharSequence) r37.getValue());
                    r3.A04 = false;
                    r3.A00 = r33;
                    5OT r117 = new 5OT(r3);
                    2LP r24 = new 2LP((1PS) null, (Function0) null, new NO6(handler, r119, r80, r81, r22, r23, r37, r85, this, msgrQuicksnapArchiveReactionA04, r28, string2, string, listA15, i));
                    if (str3 == null) {
                        str3 = "";
                    }
                    String strA0q3 = QJX.A0q(str3, str3, ' ');
                    Function0 function2 = this.A05;
                    z7 = this.A0E;
                    if (z7) {
                    }
                    if (z5 || z12 || z7) {
                        r63 = null;
                    } else {
                        r63 = A03(r119, r10, this, z);
                    }
                    jA07 = ANS.A07();
                    r7 = Fv8.A0W(r10, jA07, jA08);
                    z8 = this.A0C;
                    if (z8) {
                        r7 = AbstractC1604L6x.A0K(r7, jA07, jA08);
                    }
                    if (z2) {
                        r7 = Fv6.A0R(r7, jA07);
                    }
                    if (z8) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(2ZT.A00(r119, 2132345152));
                    }
                    2IP r4 = new 2IP(r115, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new C3582LvP(fbUserSession4, r63, r27, r24, r7, 20Y.A0B(r10), null, hvi, r70, r117, r28, r73, numValueOf, strA0q3, strA0I, null, C1617L7k.A04(r28, 17), function1, L75.A04(91), L75.A04(92), yoq, 4, z7, false, false, i), r116), false);
                    AjZ.A00(r4, "reaction_reply_composer");
                    r15.A00(r4);
                }
                return new 2IP(r109, (1S9) null, (1S9) null, (2JS) null, r102, (2JR) null, (5tT) null, (String) null, r15.A00, false);
            }
            z3 = false;
            i = 1;
            z4 = false;
            r119.A09(1986839030, 0);
            listA15 = Fv6.A15(r119, C6569NMr.A03(msgrQuicksnapArchiveReactionA04, this, 142), new Object[]{Boolean.valueOf(this.A0A), msgrQuicksnapArchiveReactionA04});
            r119.A09(1986839031, 0);
            str3 = msgrQuicksnapArchiveReactionA04.A01;
            strA15 = AbstractC1602L6v.A15(r119, C6569NMr.A03(listA15, msgrQuicksnapArchiveReactionA04, 143), new Object[]{str3, listA15});
            r119.A09(1986839032, 0);
            r80 = L75.A00(r119, 88);
            r119.A09(1986839033, 0);
            r85 = ANR.A0U(r119, L75.A04(87), objArr2);
            r119.A09(1986839034, 0);
            r81 = L75.A00(r119, 86);
            r119.A09(1986839035, 0);
            r23 = L75.A00(r119, 83);
            r119.A09(1986839036, 0);
            r22 = L75.A00(r119, 85);
            r119.A09(1986839037, 0);
            2Vw.A00(r119, C6571NMt.A02(handler, r23, r22, 46), new Object[]{Unit.INSTANCE});
            r119.A07();
            r102 = 2JS.A04;
            r10 = 1Rt.A02;
            1Rt r25 = 2H1.A02(r10);
            jA0G = 2J6.A0G();
            1Rt r1010 = 2H1.A0k(r25, 1S9.A06(jA0G), Fv5.A0p());
            r15 = Fv3.A0a();
            z5 = this.A07;
            if (z5) {
                1Rt r118 = Fv8.A0S(r10, 53);
                long jA014 = ANS.A07();
                r15.A00(A03(r119, AbstractC1603L6w.A0O(2QL.A06(Fv6.A0V(r118, jA014)), jA0G, jA014), this, z));
            }
            r19 = Fv5.A0U(Fv4.A0Q(r10, 83), 80);
            if (!QJX.A19(strA15)) {
                r19 = 2Jv.A02(2Jv.A07(r19, strA15));
            }
            r11 = Fv3.A0a();
            jA0d = 2J6.A0d(70);
            1Rt r1110 = 2QL.A06(Fv4.A0S(r10, jA0d));
            long jA015 = 2J6.A09();
            jA08 = 2J6.A08();
            1Rt r94 = AbstractC1603L6w.A0O(r1110, jA08, jA015);
            r9 = Fv3.A0a();
            if (str != null) {
                r9.A00(new C3501Lu5(new 99n(new PicSquare(new PicSquareUrlWithSize(((5RA) 19I.A0F(r30)).A00(), str), (PicSquareUrlWithSize) null, (PicSquareUrlWithSize) null), 2ZT.A0I(r119, 2132030853), 0), r119.Fzs(jA0d)));
            } else if (z3) {
                UserKey userKeyA03 = UserKey.A01(str2);
                FbUserSession fbUserSession5 = this.A01;
                2sW r410 = 2sV.A0E;
                2sZ r411 = 2sZ.A02;
                1Rt r412 = 20Y.A0R(Fv4.A0S(r10, jA0d), "msgr_quicksnap_reaction_detail_avatar_fallback");
                2qm r413 = 2qm.A09;
                r9.A00(new 3HB(fbUserSession5, (5nA) null, r412, (5bq) null, r410, r411, r413, r413, 2sY.A05, migColorScheme, userKeyA03, (PicSquare) null, (5WY) null, (Long) null, str3, (String) null, (int[]) null, 0, false, false, false));
            }
            r11.A00(new 2IP(r94, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r9.A00, false));
            if (z4) {
                r11.A00(2ZU.A01(2ZT.A0F(r119, 2132542533), 2QL.A0H(2QL.A06(Fv8.A0S(r10, 25)), Fv6.A0u(5), 1S9.A06(ANS.A07()))));
            }
            i2 = 0;
            while (r18.hasNext()) {
                i3 = i2 + 1;
                if (i2 < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                String str7 = (String) obj;
                2JR r105 = 2JR.A03;
                r6 = 2QL.A06(Fv8.A0S(r10, 25));
                jA09 = ANS.A07();
                r5 = 1S9.A06(jA09);
                if (i2 != 0) {
                    r98 = 2QL.A0J(r6, r5, 1S9.A06(jA09));
                } else if (i2 != i) {
                    r98 = 2QL.A0I(r6, r5, 1S9.A06(jA09));
                } else {
                    r98 = 2QL.A0G(r6, r5, 1S9.A06(jA09));
                }
                r11.A00(new 2IP(r98, (1S9) null, (1S9) null, (2JS) null, r102, r105, (5tT) null, (String) null, Fv3.A10(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0C, migColorScheme, (4Yd) null, (4Yc) null, str7, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, i, false, i, false, false, false, false), Fv3.A0a()), false));
                i2 = i3;
            }
            r15.A00(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r11.A00, false));
            str4 = str3;
            if (str3 == null) {
                str4 = "";
            }
            r15.A00(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, ANS.A0P(r10, 2J6.A0F()), (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0D, migColorScheme, (4Yd) null, (4Yc) null, str4, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, i, 0, -1, i, false, i, false, false, false, false));
            if (z9) {
                if (!Fv7.A1b(r37)) {
                    if (4HX.A1X(r85)) {
                    }
                }
                if (str3 != null) {
                    strA0I = 2ZT.A0I(r119, 2132036025);
                } else {
                    strA0I = 2ZT.A0I(r119, 2132036025);
                }
                if (z2) {
                    1Rt r311 = ANS.A0P(2H1.A02(r10), jA08);
                    1Rz r1111 = Fv3.A0a();
                    boolean z14 = !4HX.A1X(r85);
                    NO6 no8 = new NO6(handler, r119, r80, r81, r22, r23, r37, r85, this, msgrQuicksnapArchiveReactionA04, r28, string2, string, listA15, 0);
                    GJd gJd3 = new GJd();
                    gJd3.A00 = migColorScheme;
                    gJd3.A02 = z14;
                    gJd3.A01 = no8;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r15.A00(new 2IP(r311, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(gJd3, r1111), false));
                }
                1Rt r1112 = 2H1.A02(r10);
                if (z2) {
                    jA0d2 = ANS.A07();
                } else {
                    jA0d2 = 2J6.A0d(28);
                }
                1Rt r1113 = ANS.A0P(r1112, jA0d2);
                1Rz r1114 = Fv3.A0a();
                FbUserSession fbUserSession6 = this.A01;
                537 r26 = new 537();
                r26.A03 = z6;
                r26.A05 = 002.A0p(((CharSequence) r37.getValue()).length());
                r26.A00((CharSequence) r37.getValue());
                r26.A04 = false;
                r26.A00 = r33;
                5OT r1115 = new 5OT(r26);
                2LP r29 = new 2LP((1PS) null, (Function0) null, new NO6(handler, r119, r80, r81, r22, r23, r37, r85, this, msgrQuicksnapArchiveReactionA04, r28, string2, string, listA15, i));
                if (str3 == null) {
                    str3 = "";
                }
                String strA0q4 = QJX.A0q(str3, str3, ' ');
                Function0 function3 = this.A05;
                z7 = this.A0E;
                if (z7) {
                }
                if (z5) {
                    r63 = null;
                } else {
                    r63 = null;
                }
                jA07 = ANS.A07();
                r7 = Fv8.A0W(r10, jA07, jA08);
                z8 = this.A0C;
                if (z8) {
                    r7 = AbstractC1604L6x.A0K(r7, jA07, jA08);
                }
                if (z2) {
                    r7 = Fv6.A0R(r7, jA07);
                }
                if (z8) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(2ZT.A00(r119, 2132345152));
                }
                2IP r31 = new 2IP(r1113, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new C3582LvP(fbUserSession6, r63, r27, r29, r7, 20Y.A0B(r10), null, hvi, r70, r1115, r28, r73, numValueOf, strA0q4, strA0I, null, C1617L7k.A04(r28, 17), function1, L75.A04(91), L75.A04(92), yoq, 4, z7, false, false, i), r1114), false);
                AjZ.A00(r31, "reaction_reply_composer");
                r15.A00(r31);
            }
            return new 2IP(r1010, (1S9) null, (1S9) null, (2JS) null, r102, (2JR) null, (5tT) null, (String) null, r15.A00, false);
            L75 l75A06 = L75.A04(89);
            Object[] objArr3 = 1OA.A00;
            r37 = ANR.A0U(r119, l75A06, objArr3);
            r119.A09(2142301562, 0);
            r28 = (5Dx) 2Gp.A00(r119, new Fvh(r119, 72), new Object[0]);
            r119.A07();
            r119.A09(2142301563, 0);
            r70 = (4nJ) 2Gp.A00(r119, C1617L7k.A04(r119, 19), new Object[0]);
            r119.A07();
            r119.A09(2142301564, 0);
            migColorScheme = this.A03;
            r73 = (66S) C1617L7k.A01(r119, this, new Object[]{migColorScheme}, 18);
            r119.A07();
            csz.A0p(r73);
            r119.A09(2142301565, 0);
            hvi = (hVi) C6569NMr.A02(r119, this, new Object[]{this.A02}, 141);
            r119.A07();
            r119.A09(2142301566, 0);
            yoq = (Yoq) C1617L7k.A01(r119, this, new Object[0], 20);
            r119.A07();
            r119.A09(2142301567, 0);
            r27 = (1PX) C1617L7k.A01(r119, this, new Object[0], 21);
            r119.A07();
            r119.A09(2142301568, 0);
            boolean z15 = this.A0D;
            2Vw.A00(r119, C6571NMt.A02(r27, yoq, this, 44), new Object[]{Boolean.valueOf(z15)});
            r119.A07();
            r119.A09(2142301569, 0);
            r33 = (5t7) C1617L7k.A01(r119, r37, new Object[0], 22);
            r119.A07();
            r119.A09(2142301570, 0);
            handler = (Handler) L75.A02(r119, new Object[0], 84);
            r119.A07();
            r30 = 19H.A00(32869);
            str = msgrQuicksnapArchiveReactionA04.A02;
            str2 = msgrQuicksnapArchiveReactionA04.A00;
            lA1S = Skh.A1S(str2);
            if (lA1S == null) {
                z3 = false;
                i = 1;
                z4 = false;
            } else {
                z3 = false;
                i = 1;
                z4 = false;
            }
            r119.A09(1986839030, 0);
            listA15 = Fv6.A15(r119, C6569NMr.A03(msgrQuicksnapArchiveReactionA04, this, 142), new Object[]{Boolean.valueOf(this.A0A), msgrQuicksnapArchiveReactionA04});
            r119.A09(1986839031, 0);
            str3 = msgrQuicksnapArchiveReactionA04.A01;
            strA15 = AbstractC1602L6v.A15(r119, C6569NMr.A03(listA15, msgrQuicksnapArchiveReactionA04, 143), new Object[]{str3, listA15});
            r119.A09(1986839032, 0);
            r80 = L75.A00(r119, 88);
            r119.A09(1986839033, 0);
            r85 = ANR.A0U(r119, L75.A04(87), objArr3);
            r119.A09(1986839034, 0);
            r81 = L75.A00(r119, 86);
            r119.A09(1986839035, 0);
            r23 = L75.A00(r119, 83);
            r119.A09(1986839036, 0);
            r22 = L75.A00(r119, 85);
            r119.A09(1986839037, 0);
            2Vw.A00(r119, C6571NMt.A02(handler, r23, r22, 46), new Object[]{Unit.INSTANCE});
            r119.A07();
            r102 = 2JS.A04;
            r10 = 1Rt.A02;
            1Rt r210 = 2H1.A02(r10);
            jA0G = 2J6.A0G();
            1Rt r1011 = 2H1.A0k(r210, 1S9.A06(jA0G), Fv5.A0p());
            r15 = Fv3.A0a();
            z5 = this.A07;
            if (z5) {
                1Rt r1116 = Fv8.A0S(r10, 53);
                long jA016 = ANS.A07();
                r15.A00(A03(r119, AbstractC1603L6w.A0O(2QL.A06(Fv6.A0V(r1116, jA016)), jA0G, jA016), this, z));
            }
            r19 = Fv5.A0U(Fv4.A0Q(r10, 83), 80);
            if (!QJX.A19(strA15)) {
                r19 = 2Jv.A02(2Jv.A07(r19, strA15));
            }
            r11 = Fv3.A0a();
            jA0d = 2J6.A0d(70);
            1Rt r1117 = 2QL.A06(Fv4.A0S(r10, jA0d));
            long jA017 = 2J6.A09();
            jA08 = 2J6.A08();
            1Rt r95 = AbstractC1603L6w.A0O(r1117, jA08, jA017);
            r9 = Fv3.A0a();
            if (str != null) {
                r9.A00(new C3501Lu5(new 99n(new PicSquare(new PicSquareUrlWithSize(((5RA) 19I.A0F(r30)).A00(), str), (PicSquareUrlWithSize) null, (PicSquareUrlWithSize) null), 2ZT.A0I(r119, 2132030853), 0), r119.Fzs(jA0d)));
            } else if (z3) {
                UserKey userKeyA04 = UserKey.A01(str2);
                FbUserSession fbUserSession7 = this.A01;
                2sW r414 = 2sV.A0E;
                2sZ r415 = 2sZ.A02;
                1Rt r416 = 20Y.A0R(Fv4.A0S(r10, jA0d), "msgr_quicksnap_reaction_detail_avatar_fallback");
                2qm r417 = 2qm.A09;
                r9.A00(new 3HB(fbUserSession7, (5nA) null, r416, (5bq) null, r414, r415, r417, r417, 2sY.A05, migColorScheme, userKeyA04, (PicSquare) null, (5WY) null, (Long) null, str3, (String) null, (int[]) null, 0, false, false, false));
            }
            r11.A00(new 2IP(r95, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r9.A00, false));
            if (z4) {
                r11.A00(2ZU.A01(2ZT.A0F(r119, 2132542533), 2QL.A0H(2QL.A06(Fv8.A0S(r10, 25)), Fv6.A0u(5), 1S9.A06(ANS.A07()))));
            }
            i2 = 0;
            while (r18.hasNext()) {
                i3 = i2 + 1;
                if (i2 < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                String str8 = (String) obj;
                2JR r106 = 2JR.A03;
                r6 = 2QL.A06(Fv8.A0S(r10, 25));
                jA09 = ANS.A07();
                r5 = 1S9.A06(jA09);
                if (i2 != 0) {
                    r98 = 2QL.A0J(r6, r5, 1S9.A06(jA09));
                } else if (i2 != i) {
                    r98 = 2QL.A0I(r6, r5, 1S9.A06(jA09));
                } else {
                    r98 = 2QL.A0G(r6, r5, 1S9.A06(jA09));
                }
                r11.A00(new 2IP(r98, (1S9) null, (1S9) null, (2JS) null, r102, r106, (5tT) null, (String) null, Fv3.A10(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0C, migColorScheme, (4Yd) null, (4Yc) null, str8, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, i, false, i, false, false, false, false), Fv3.A0a()), false));
                i2 = i3;
            }
            r15.A00(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r11.A00, false));
            str4 = str3;
            if (str3 == null) {
                str4 = "";
            }
            r15.A00(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, ANS.A0P(r10, 2J6.A0F()), (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0D, migColorScheme, (4Yd) null, (4Yc) null, str4, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, i, 0, -1, i, false, i, false, false, false, false));
            if (z9) {
                if (!Fv7.A1b(r37)) {
                    if (4HX.A1X(r85)) {
                    }
                }
                if (str3 != null) {
                    strA0I = 2ZT.A0I(r119, 2132036025);
                } else {
                    strA0I = 2ZT.A0I(r119, 2132036025);
                }
                if (z2) {
                    1Rt r312 = ANS.A0P(2H1.A02(r10), jA08);
                    1Rz r1118 = Fv3.A0a();
                    boolean z16 = !4HX.A1X(r85);
                    NO6 no9 = new NO6(handler, r119, r80, r81, r22, r23, r37, r85, this, msgrQuicksnapArchiveReactionA04, r28, string2, string, listA15, 0);
                    GJd gJd4 = new GJd();
                    gJd4.A00 = migColorScheme;
                    gJd4.A02 = z16;
                    gJd4.A01 = no9;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r15.A00(new 2IP(r312, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(gJd4, r1118), false));
                }
                1Rt r1119 = 2H1.A02(r10);
                if (z2) {
                    jA0d2 = ANS.A07();
                } else {
                    jA0d2 = 2J6.A0d(28);
                }
                1Rt r11110 = ANS.A0P(r1119, jA0d2);
                1Rz r11111 = Fv3.A0a();
                FbUserSession fbUserSession8 = this.A01;
                537 r211 = new 537();
                r211.A03 = z6;
                r211.A05 = 002.A0p(((CharSequence) r37.getValue()).length());
                r211.A00((CharSequence) r37.getValue());
                r211.A04 = false;
                r211.A00 = r33;
                5OT r11112 = new 5OT(r211);
                2LP r212 = new 2LP((1PS) null, (Function0) null, new NO6(handler, r119, r80, r81, r22, r23, r37, r85, this, msgrQuicksnapArchiveReactionA04, r28, string2, string, listA15, i));
                if (str3 == null) {
                    str3 = "";
                }
                String strA0q5 = QJX.A0q(str3, str3, ' ');
                Function0 function4 = this.A05;
                z7 = this.A0E;
                if (z7) {
                }
                if (z5) {
                    r63 = null;
                } else {
                    r63 = null;
                }
                jA07 = ANS.A07();
                r7 = Fv8.A0W(r10, jA07, jA08);
                z8 = this.A0C;
                if (z8) {
                    r7 = AbstractC1604L6x.A0K(r7, jA07, jA08);
                }
                if (z2) {
                    r7 = Fv6.A0R(r7, jA07);
                }
                if (z8) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(2ZT.A00(r119, 2132345152));
                }
                2IP r32 = new 2IP(r11110, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new C3582LvP(fbUserSession8, r63, r27, r212, r7, 20Y.A0B(r10), null, hvi, r70, r11112, r28, r73, numValueOf, strA0q5, strA0I, null, C1617L7k.A04(r28, 17), function1, L75.A04(91), L75.A04(92), yoq, 4, z7, false, false, i), r11111), false);
                AjZ.A00(r32, "reaction_reply_composer");
                r15.A00(r32);
            }
            return new 2IP(r1011, (1S9) null, (1S9) null, (2JS) null, r102, (2JR) null, (5tT) null, (String) null, r15.A00, false);
        } catch (Throwable th) {
            r119.A07();
            throw th;
        }
        z2 = false;
        r119.A09(2142301561, 0);
    }
}
