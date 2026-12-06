package X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.status.data.model.StatusElementModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3576LvJ extends 1NX {
    public static final CallerContext A0E = CallerContext.A0A("StatusBubbleMusicElementComponent");
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final C4356MMg A02;
    public final StatusElementModel.StatusMusicElementModel A03;
    public final C5326MmW A04;
    public final Function0 A05;
    public final Function0 A06;
    public final Function0 A07;
    public final Function0 A08;
    public final boolean A09;
    public final C2518LdT A0A;
    public final Boolean A0B;
    public final Function0 A0C;
    public final boolean A0D;

    public C3576LvJ(FbUserSession fbUserSession, MigColorScheme migColorScheme, C2518LdT c2518LdT, C4356MMg c4356MMg, StatusElementModel.StatusMusicElementModel statusMusicElementModel, C5326MmW c5326MmW, Boolean bool, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, boolean z, boolean z2) {
        HqD.A1P(fbUserSession, migColorScheme, statusMusicElementModel, c2518LdT);
        this.A00 = fbUserSession;
        this.A01 = migColorScheme;
        this.A03 = statusMusicElementModel;
        this.A02 = c4356MMg;
        this.A0A = c2518LdT;
        this.A0C = function0;
        this.A09 = z;
        this.A05 = function1;
        this.A07 = function2;
        this.A06 = function3;
        this.A04 = c5326MmW;
        this.A0D = z2;
        this.A08 = function4;
        this.A0B = bool;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:23:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x0160  */
    /* JADX WARN: Code duplicated, block: B:54:0x017e  */
    /* JADX WARN: Code duplicated, block: B:57:0x019c  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:63:0x0211  */
    /* JADX WARN: Code duplicated, block: B:66:0x0250  */
    /* JADX WARN: Code duplicated, block: B:69:0x0289  */
    /* JADX WARN: Code duplicated, block: B:72:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x02be  */
    /* JADX WARN: Code duplicated, block: B:74:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x02d9  */
    public 1Jx render(2Gk r61) throws 0Up {
        String str;
        boolean z;
        Function1 function1A0r;
        boolean z2;
        Boolean bool;
        EnumC4096MBq enumC4096MBq;
        C1664L9f c1664L9fA03;
        20X r8;
        1S9 r2;
        1Rt r6;
        boolean z3;
        1Rt r5;
        ArrayList arrayListA0z;
        String str2;
        1Rt r7;
        boolean z4;
        ArrayList arrayListA0z2;
        Uri uriA04;
        String str3;
        String str4;
        String str5;
        csz.A0q(r61, 0);
        StatusElementModel.StatusMusicElementModel statusMusicElementModel = this.A03;
        String str6 = statusMusicElementModel.A0A;
        boolean z5 = this.A0A.A0A;
        r61.A09(1386382931, 0);
        try {
            MMI mmi = (MMI) 2Gp.A00(r61, new C6525NKz(this, str6, 2, z5), new Object[]{str6, Boolean.valueOf(z5)});
            r61.A07();
            r61.A09(1386382932, 0);
            EnumC4096MBq enumC4096MBq2 = (EnumC4096MBq) 4a9.A01(r61, mmi.A0D);
            r61.A07();
            C4356MMg c4356MMg = this.A02;
            AZb aZbA05 = null;
            if (c4356MMg != null) {
                r61.A08(1386382933);
                str = (String) 4a9.A01(r61, c4356MMg.A05);
                r61.A07();
                r61.A08(1386382934);
                z = true;
                if (!AbstractC1603L6w.A1b(r61, c4356MMg.A06)) {
                }
                r61.A09(1386382935, 0);
                2Vw.A00(r61, new YT6(mmi, str, str6, 2, z), new Object[]{str, Boolean.valueOf(z)});
                r61.A07();
                r61.A09(1386382936, 0);
                Function1 function1A0r2 = Fv4.A0r(r61, C6611NOi.A03(mmi, 31));
                r61.A09(1386382937, 0);
                function1A0r = Fv4.A0r(r61, new NON(this, mmi, str6, 9));
                if (c4356MMg != null) {
                    r61.A08(1386382938);
                    z2 = AbstractC1603L6w.A1b(r61, c4356MMg.A07);
                }
                r61.A09(1386382939, 0);
                C6565NMn.A01(r61, mmi, new Object[]{Boolean.valueOf(z2)}, 23, z2);
                r61.A07();
                bool = this.A0B;
                enumC4096MBq = enumC4096MBq2;
                csz.A0q(enumC4096MBq2, 0);
                if (bool != null) {
                    if (bool.equals(true)) {
                        enumC4096MBq = EnumC4096MBq.PLAYING;
                    } else {
                        if (bool.equals(false)) {
                            throw 18k.A1A();
                        }
                        enumC4096MBq = EnumC4096MBq.STOPPED;
                    }
                }
                boolean z6 = enumC4096MBq == EnumC4096MBq.PLAYING;
                if (enumC4096MBq2 != EnumC4096MBq.STOPPED && (str5 = mmi.A09) != null) {
                    aZbA05 = Tk1.A07.A05(mmi.A02, Integer.valueOf(mmi.A01), str5, mmi.A0A, mmi.A08, mmi.A00);
                }
                c1664L9fA03 = C1664L9f.A03(mmi, this, 49);
                if (z5 && this.A09) {
                    r8 = 1Rt.A02;
                    r2 = null;
                    r6 = C6611NOi.A01(2QL.A0Q(r8, (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null), c1664L9fA03, 33);
                    Function0 function0 = this.A0C;
                    if (function0 != null) {
                        r6 = 20Y.A0V(r6, C6611NOi.A03(function0, 32));
                    }
                } else {
                    r8 = 1Rt.A02;
                    r2 = null;
                    r6 = 2QL.A0Q(r8, (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null);
                }
                2JS r44 = 2JS.A04;
                1Rt r12 = 2H1.A05(r6, 100.0f);
                z3 = this.A0D;
                r5 = 2QR.A06(r12, function1A0r2, Dhh.A01(z3 ? 1 : 0), 0.0f);
                if (z3) {
                    r5 = 2QR.A07(r5, function1A0r, 1.0f, 0.0f);
                }
                1Rt r39 = 20Y.A0B(20Y.A0S(r5, "StatusBubbleMusicElement"));
                arrayListA0z = 001.A0z();
                str2 = statusMusicElementModel.A0E;
                r7 = Fv8.A0P(r8, 40.0f);
                z4 = this.A09;
                if (z4) {
                    r7 = C6611NOi.A01(r7, c1664L9fA03, 30);
                }
                1Rt r20 = 2QL.A0Q(r7, r2, r2, Float.valueOf(0.0f), r2);
                2JR r25 = 2JR.A03;
                arrayListA0z2 = 001.A0z();
                1PS r9 = r61.A0D;
                8f2 r10 = 8f0.A05(r9);
                if (str2 != null) {
                    uriA04 = 09E.A04(str2);
                } else {
                    uriA04 = null;
                }
                r10.A24(uriA04);
                2Qr r11 = HqC.A0K();
                Fv3.A1M(r11, Fv5.A02(r61, 8.0d));
                ANS.A1A(r10, r11);
                Fv6.A1B(r10, A0E, 40.0f);
                r10.A0L();
                ANS.A1B(r10, arrayListA0z2);
                if (z4) {
                    C3296Lqm c3296Lqm = new C3296Lqm();
                    c3296Lqm.A01 = enumC4096MBq;
                    c3296Lqm.A02 = c1664L9fA03;
                    c3296Lqm.A00 = r8;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c3296Lqm);
                }
                1S9 r21 = r2;
                1S9 r22 = r2;
                1S9 r26 = r2;
                1S9 r27 = r2;
                arrayListA0z.add(new 2IP(r20, r21, r22, r2, r44, r25, r26, r27, arrayListA0z2, false));
                1S9 r24 = r2;
                1Rt r46 = 2QL.A0Q(2H1.A0y(r8, r2, r21, r22, Fv6.A0t(), r24, r2, r26, r27, r2), r2, r2, Float.valueOf(100.0f), r2);
                ArrayList arrayListA0z3 = 001.A0z();
                FbUserSession fbUserSession = this.A00;
                str3 = statusMusicElementModel.A0G;
                if (str3 == null) {
                    str3 = "";
                }
                boolean zA1V = 18m.A1V(statusMusicElementModel.A02, true);
                MigColorScheme migColorScheme = this.A01;
                arrayListA0z3.add(new 8g2(fbUserSession, 20V.A03, migColorScheme, r2, r24, str3, r26, Fv5.A03(r61, 2132410421), 2ZT.A07(r61), ANS.A07(), 2J6.A0d(300), 2J6.A0Z(), zA1V, z6, true));
                str4 = statusMusicElementModel.A0D;
                if (str4 == null) {
                    str4 = "";
                }
                2Qm r13 = 2Qk.A04(r9, 0);
                Fv6.A1Q(r13, str4);
                r13.A2S(migColorScheme);
                r13.A2J(1);
                r13.A2Z(true);
                Fv7.A1Q(r13, arrayListA0z3);
                1S9 r47 = r2;
                arrayListA0z.add(new 2IP(r46, r47, r2, r2, r2, r2, r2, r2, arrayListA0z3, false));
                if (aZbA05 != null) {
                    arrayListA0z.add(new Tk1(7tU.A08, r2, mmi.A06, aZbA05, mmi.A07, false, true));
                }
                return new 2JV(r39, r2, r2, r2, r2, r44, r2, r2, r47, arrayListA0z, false);
            }
            str = null;
            z = false;
            r61.A09(1386382935, 0);
            2Vw.A00(r61, new YT6(mmi, str, str6, 2, z), new Object[]{str, Boolean.valueOf(z)});
            r61.A07();
            r61.A09(1386382936, 0);
            Function1 function1A0r3 = Fv4.A0r(r61, C6611NOi.A03(mmi, 31));
            r61.A09(1386382937, 0);
            function1A0r = Fv4.A0r(r61, new NON(this, mmi, str6, 9));
            if (c4356MMg != null) {
                r61.A08(1386382938);
                if (AbstractC1603L6w.A1b(r61, c4356MMg.A07)) {
                }
            }
            r61.A09(1386382939, 0);
            C6565NMn.A01(r61, mmi, new Object[]{Boolean.valueOf(z2)}, 23, z2);
            r61.A07();
            bool = this.A0B;
            enumC4096MBq = enumC4096MBq2;
            csz.A0q(enumC4096MBq2, 0);
            if (bool != null) {
                if (bool.equals(true)) {
                    enumC4096MBq = EnumC4096MBq.PLAYING;
                } else {
                    if (bool.equals(false)) {
                        throw 18k.A1A();
                    }
                    enumC4096MBq = EnumC4096MBq.STOPPED;
                }
            }
            if (enumC4096MBq == EnumC4096MBq.PLAYING) {
            }
            if (enumC4096MBq2 != EnumC4096MBq.STOPPED) {
                aZbA05 = Tk1.A07.A05(mmi.A02, Integer.valueOf(mmi.A01), str5, mmi.A0A, mmi.A08, mmi.A00);
            }
            c1664L9fA03 = C1664L9f.A03(mmi, this, 49);
            if (z5) {
                r8 = 1Rt.A02;
                r2 = null;
                r6 = 2QL.A0Q(r8, (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null);
            } else {
                r8 = 1Rt.A02;
                r2 = null;
                r6 = 2QL.A0Q(r8, (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null);
            }
            2JS r45 = 2JS.A04;
            1Rt r14 = 2H1.A05(r6, 100.0f);
            z3 = this.A0D;
            r5 = 2QR.A06(r14, function1A0r3, Dhh.A01(z3 ? 1 : 0), 0.0f);
            if (z3) {
                r5 = 2QR.A07(r5, function1A0r, 1.0f, 0.0f);
            }
            1Rt r310 = 20Y.A0B(20Y.A0S(r5, "StatusBubbleMusicElement"));
            arrayListA0z = 001.A0z();
            str2 = statusMusicElementModel.A0E;
            r7 = Fv8.A0P(r8, 40.0f);
            z4 = this.A09;
            if (z4) {
                r7 = C6611NOi.A01(r7, c1664L9fA03, 30);
            }
            1Rt r23 = 2QL.A0Q(r7, r2, r2, Float.valueOf(0.0f), r2);
            2JR r28 = 2JR.A03;
            arrayListA0z2 = 001.A0z();
            1PS r15 = r61.A0D;
            8f2 r16 = 8f0.A05(r15);
            if (str2 != null) {
                uriA04 = 09E.A04(str2);
            } else {
                uriA04 = null;
            }
            r16.A24(uriA04);
            2Qr r17 = HqC.A0K();
            Fv3.A1M(r17, Fv5.A02(r61, 8.0d));
            ANS.A1A(r16, r17);
            Fv6.A1B(r16, A0E, 40.0f);
            r16.A0L();
            ANS.A1B(r16, arrayListA0z2);
            if (z4) {
                C3296Lqm c3296Lqm2 = new C3296Lqm();
                c3296Lqm2.A01 = enumC4096MBq;
                c3296Lqm2.A02 = c1664L9fA03;
                c3296Lqm2.A00 = r8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3296Lqm2);
            }
            1S9 r29 = r2;
            1S9 r210 = r2;
            1S9 r211 = r2;
            1S9 r212 = r2;
            arrayListA0z.add(new 2IP(r23, r29, r210, r2, r45, r28, r211, r212, arrayListA0z2, false));
            1S9 r213 = r2;
            1Rt r48 = 2QL.A0Q(2H1.A0y(r8, r2, r29, r210, Fv6.A0t(), r213, r2, r211, r212, r2), r2, r2, Float.valueOf(100.0f), r2);
            ArrayList arrayListA0z4 = 001.A0z();
            FbUserSession fbUserSession2 = this.A00;
            str3 = statusMusicElementModel.A0G;
            if (str3 == null) {
                str3 = "";
            }
            boolean zA1V2 = 18m.A1V(statusMusicElementModel.A02, true);
            MigColorScheme migColorScheme2 = this.A01;
            arrayListA0z4.add(new 8g2(fbUserSession2, 20V.A03, migColorScheme2, r2, r213, str3, r211, Fv5.A03(r61, 2132410421), 2ZT.A07(r61), ANS.A07(), 2J6.A0d(300), 2J6.A0Z(), zA1V2, z6, true));
            str4 = statusMusicElementModel.A0D;
            if (str4 == null) {
                str4 = "";
            }
            2Qm r18 = 2Qk.A04(r15, 0);
            Fv6.A1Q(r18, str4);
            r18.A2S(migColorScheme2);
            r18.A2J(1);
            r18.A2Z(true);
            Fv7.A1Q(r18, arrayListA0z4);
            1S9 r49 = r2;
            arrayListA0z.add(new 2IP(r48, r49, r2, r2, r2, r2, r2, r2, arrayListA0z4, false));
            if (aZbA05 != null) {
                arrayListA0z.add(new Tk1(7tU.A08, r2, mmi.A06, aZbA05, mmi.A07, false, true));
            }
            return new 2JV(r310, r2, r2, r2, r2, r45, r2, r2, r49, arrayListA0z, false);
        } catch (Throwable th) {
            r61.A07();
            throw th;
        }
    }
}
