package X;

import android.content.Context;
import android.os.Build;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.status.data.model.StatusElementType;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3605Lvm extends 1NX {
    public FbUserSession A00;
    public 0ry A01;
    public MigColorScheme A02;
    public 4aA A03;
    public C2524Lds A04;
    public C2518LdT A05;
    public C2380Lb3 A06;
    public C2519LdU A07;
    public java.util.Map A08;
    public java.util.Map A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public Fuk A0F;
    public Fuk A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;

    public static C3374Ls2 A03(C2519LdU c2519LdU, C3605Lvm c3605Lvm, Function1 function1) {
        MigColorScheme migColorScheme = c3605Lvm.A02;
        boolean z = c2519LdU.A0b;
        boolean z2 = c2519LdU.A0a;
        boolean z3 = c2519LdU.A0c;
        boolean z4 = c2519LdU.A0f;
        csz.A0q(function1, 0);
        csz.A0q(migColorScheme, 1);
        C3374Ls2 c3374Ls2 = new C3374Ls2();
        c3374Ls2.A01 = function1;
        c3374Ls2.A00 = migColorScheme;
        c3374Ls2.A03 = z;
        c3374Ls2.A02 = z2;
        c3374Ls2.A04 = z3;
        c3374Ls2.A05 = z4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3374Ls2;
    }

    public static final String A04(Context context, FbUserSession fbUserSession, 0ry r7, User user) {
        PicSquareUrlWithSize picSquareUrlWithSizeA00;
        String str;
        18m.A1A(context, fbUserSession, r7);
        190.A03(98874);
        0ry r3 = 0ry.A05;
        if (18k.A1Y(1B2.A06(), r7 == r3 ? 72342728329736284L : 72342522174516615L)) {
            190.A03(98874);
            if (18k.A1Y(1B2.A06(), r7 == r3 ? 72342728329670747L : 72342522174188930L)) {
                int iA00 = (int) (18m.A00(context) * 124.0f);
                PicSquare picSquareA03 = user.A03();
                if (picSquareA03 != null && (picSquareUrlWithSizeA00 = picSquareA03.A00(iA00)) != null && (str = picSquareUrlWithSizeA00.url) != null) {
                    return str;
                }
            }
        }
        return user.A05();
    }

    public static final boolean A05(C2519LdU c2519LdU) {
        csz.A0q(c2519LdU, 0);
        return c2519LdU.A0H && !c2519LdU.A0O && c2519LdU.A0K && c2519LdU.A0h;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:147:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:151:0x05be  */
    /* JADX WARN: Code duplicated, block: B:158:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:211:0x0763  */
    /* JADX WARN: Code duplicated, block: B:235:0x0865  */
    /* JADX WARN: Code duplicated, block: B:272:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bc  */
    public 1Jx render(2Gk r106) {
        boolean z;
        boolean z2;
        20X r5;
        1Rt r1;
        2QA r0;
        boolean z3;
        boolean z4;
        boolean z5;
        2JR r80;
        boolean z6;
        C3278LqU c3278LqU;
        boolean z7;
        boolean z8;
        2IP c2683Lgt;
        2IP r2;
        csz.A0q(r106, 0);
        r106.A09(-620894542, 0);
        try {
            C6559NMh c6559NMhA02 = C6559NMh.A02(this, 131);
            Object[] objArr = 1OA.A00;
            2Vu r35 = Fv5.A0I(r106, c6559NMhA02, objArr);
            1PS r7 = r106.A0D;
            Context context = r7.A0B;
            float fA00 = 18m.A00(context);
            r106.A09(-620894541, 0);
            float fA01 = Fv8.A01(r106, new NMA(fA00, 6), new Object[0]);
            r106.A09(-620894540, 0);
            List listA13 = Fv7.A13(r106, new YpC(91), new Object[0]);
            r106.A09(-620894539, 0);
            int iA06 = AbstractC5343Mmn.A06(4MH.A0p, r7, r106);
            r106.A07();
            float f = iA06;
            r106.A09(-620894538, 0);
            MigColorScheme migColorScheme = this.A02;
            9A6 r6 = (9A6) 2Gp.A00(r106, new C6552NMa(this, f, 7), new Object[]{Integer.valueOf(migColorScheme.DCs()), Float.valueOf(f)});
            r106.A07();
            r106.A09(-620894537, 0);
            1PX r39 = Fv7.A0Q(r106, fA01);
            r106.A09(-620894536, 0);
            Float fValueOf = Float.valueOf(0.0f);
            1PX r40 = Fv4.A0K(r106, fValueOf);
            r106.A09(-620894535, 0);
            2np r13 = Fv3.A0Q(r106, C6559NMh.A02(this, 130));
            r106.A09(-620894534, 0);
            2np r12 = L7B.A01(r106, 70);
            r106.A09(-620894533, 0);
            C2519LdU c2519LdU = this.A07;
            boolean z9 = c2519LdU.A0O;
            2Vw.A00(r106, new NLP(r39, r40, r12, r13, r35, this, fA01), new Object[]{Boolean.valueOf(z9)});
            r106.A07();
            r106.A09(-2067861539, 0);
            float fA02 = Fv8.A01(r106, C6559NMh.A02(r106, 129), new Object[0]);
            boolean z10 = c2519LdU.A0B;
            r106.A09(-2067861538, 0);
            1PX r24 = Fv7.A0Q(r106, Dhh.A01(z10 ? 1 : 0));
            r106.A09(-2067861537, 0);
            float f2 = fA02;
            if (z10) {
                f2 = 0.0f;
            }
            1PX r27 = Fv7.A0Q(r106, f2);
            r106.A09(-2067861536, 0);
            1PX r20 = Fv7.A0Q(r106, AbstractC1602L6v.A01(z10 ? 1 : 0));
            r106.A09(-2067861535, 0);
            1PX r22 = Fv7.A0Q(r106, z10 ? fA02 : 0.0f);
            r106.A09(-2067861534, 0);
            2np r14 = L7B.A01(r106, 66);
            r106.A09(-2067861533, 0);
            2np r15 = Fv3.A0Q(r106, C6559NMh.A02(this, 128));
            r106.A09(-2067861532, 0);
            2np r16 = L7B.A01(r106, 67);
            r106.A09(-2067861531, 0);
            boolean z11 = c2519LdU.A0G;
            2Vw.A00(r106, new C6537NLl(r20, r24, r16, r14, r27, r15, r22, this, fA02, 0), new Object[]{Boolean.valueOf(z11), Boolean.valueOf(z10)});
            Boolean bool = (Boolean) Fv4.A0i(r106, r35);
            boolean zBooleanValue = bool.booleanValue();
            boolean z12 = false;
            if (c2519LdU.A0h && !c2519LdU.A0K && !c2519LdU.A0H && !c2519LdU.A0V && !z11 && c2519LdU.A0T && !zBooleanValue) {
                z12 = true;
            }
            if (c2519LdU.A0e) {
                z = this.A06 == null;
            }
            r106.A09(-2067861530, 0);
            1Pz r17 = (1Pz) L7B.A04(r106, new Object[0], 68);
            r106.A07();
            r106.A09(-2067861508, 0);
            2np r10 = L7B.A01(r106, 69);
            r106.A09(-2067861507, 0);
            2np r18 = L7B.A01(r106, 71);
            r106.A09(-2067861506, 0);
            Boolean boolValueOf = Boolean.valueOf(c2519LdU.A0Z);
            Boolean boolValueOf2 = Boolean.valueOf(c2519LdU.A0M);
            Boolean boolValueOf3 = Boolean.valueOf(z);
            Boolean boolValueOf4 = Boolean.valueOf(c2519LdU.A0H);
            boolean z13 = c2519LdU.A0K;
            Boolean boolValueOf5 = Boolean.valueOf(z13);
            Boolean boolValueOf6 = Boolean.valueOf(c2519LdU.A0E);
            2Vw.A00(r106, new NMV(r106, r17, this, r10, r18, 3, zBooleanValue, z), new Object[]{boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, boolValueOf6, bool});
            r106.A07();
            r106.A09(-2067861505, 0);
            2Vw.A00(r106, new NLI(4, r18, this, r10, z, zBooleanValue), new Object[]{boolValueOf2, boolValueOf3, bool});
            r106.A07();
            r106.A09(-2067861504, 0);
            2Vw.A00(r106, C6571NMt.A02(r18, r10, this, 60), new Object[]{boolValueOf5, boolValueOf6});
            r106.A07();
            r106.A09(-2067861503, 0);
            2Vw.A00(r106, C6559NMh.A02(r10, 127), new Object[]{Unit.INSTANCE});
            r106.A07();
            r106.A09(-2067861502, 0);
            2Vu r31 = L7B.A03(r106, objArr, 72);
            r106.A09(-2067861501, 0);
            2Vu r30 = L7B.A03(r106, objArr, 73);
            r106.A09(-2067861500, 0);
            2Vu r93 = L7B.A03(r106, objArr, 74);
            r106.A09(-2067861499, 0);
            2Vu r96 = L7B.A03(r106, objArr, 76);
            r106.A09(-2067861477, 0);
            2Vu r29 = L7B.A03(r106, objArr, 75);
            r106.A09(-2067861476, 0);
            List list = (List) 4a9.A01(r106, this.A0G);
            r106.A07();
            r106.A09(-2067861475, 0);
            Float fValueOf2 = Float.valueOf(1.0f);
            1PX r41 = Fv4.A0K(r106, fValueOf2);
            r106.A09(-2067861474, 0);
            1PX r28 = Fv4.A0K(r106, fValueOf);
            r106.A09(-2067861473, 0);
            1PX r47 = Fv4.A0K(r106, fValueOf);
            r106.A09(-2067861472, 0);
            1PX r46 = Fv4.A0K(r106, fValueOf2);
            r106.A09(-2067861471, 0);
            1PX r45 = Fv4.A0K(r106, fValueOf);
            r106.A09(-2067861470, 0);
            1PX r44 = Fv4.A0K(r106, fValueOf2);
            r106.A09(-2067861469, 0);
            2np r43 = L7B.A01(r106, 78);
            r106.A09(-2067861468, 0);
            2np r42 = L7B.A01(r106, 77);
            Fy1 fy1 = new Fy1(new H7X(context), r29, 150);
            1G5 r8 = 7Br.A1D();
            if (Build.VERSION.SDK_INT <= 34) {
                r8.element = new ViewTreeObserverOnGlobalLayoutListenerC5459MqE(fy1, 2);
            }
            C6611NOi c6611NOiA03 = C6611NOi.A03(r8, 87);
            r106.A09(-2067861446, 0);
            StatusElementType statusElementType = this.A05.A03;
            2Vw.A00(r106, new C1633L8a(8, c6611NOiA03, r93, r31, r8, r96, r106, this, fy1), new Object[]{statusElementType});
            r106.A07();
            if (this.A0J && !c2519LdU.A0R && !c2519LdU.A0L && !z9 && !4HX.A1X(r93)) {
                z2 = statusElementType == null;
            }
            if (!c2519LdU.A0g || z13) {
                r5 = 1Rt.A02;
                r1 = Fv5.A0X(r5, migColorScheme);
            } else {
                r5 = 1Rt.A02;
                r1 = 20Y.A02(r6, r5);
            }
            1Rt r95 = 20Y.A0c(2Jv.A03(C6611NOi.A01(20Y.A0b(r1, true), this, 86)), false);
            2JR r100 = 2JR.A08;
            ArrayList arrayListA0z = 001.A0z();
            FbUserSession fbUserSession = this.A00;
            C2519LdU c2519LdU2 = this.A07;
            Integer num = c2519LdU2.A05;
            boolean z14 = c2519LdU2.A0P;
            String str = c2519LdU2.A06;
            boolean z15 = c2519LdU2.A0Q;
            boolean z16 = c2519LdU2.A0U;
            boolean z17 = c2519LdU2.A0J;
            boolean z18 = c2519LdU2.A0I;
            boolean z19 = c2519LdU2.A0W;
            C6559NMh c6559NMhA03 = C6559NMh.A02(this, 112);
            C6559NMh c6559NMhA04 = C6559NMh.A02(this, 113);
            C6559NMh c6559NMhA05 = C6559NMh.A02(this, 114);
            C6559NMh c6559NMhA06 = C6559NMh.A02(this, 115);
            C6559NMh c6559NMhA07 = C6559NMh.A02(this, 116);
            C6559NMh c6559NMhA08 = C6559NMh.A02(this, 117);
            boolean z20 = c2519LdU2.A0d;
            csz.A0q(fbUserSession, 0);
            csz.A0q(num, 1);
            csz.A0q(str, 3);
            C3482Ltm c3482Ltm = new C3482Ltm();
            c3482Ltm.A00 = fbUserSession;
            c3482Ltm.A01 = num;
            c3482Ltm.A0B = z14;
            c3482Ltm.A02 = str;
            c3482Ltm.A0C = z15;
            c3482Ltm.A0D = z16;
            c3482Ltm.A0A = z17;
            c3482Ltm.A09 = z18;
            c3482Ltm.A0E = z19;
            c3482Ltm.A03 = c6559NMhA03;
            c3482Ltm.A06 = c6559NMhA04;
            c3482Ltm.A07 = c6559NMhA05;
            c3482Ltm.A08 = c6559NMhA06;
            c3482Ltm.A04 = c6559NMhA07;
            c3482Ltm.A05 = c6559NMhA08;
            c3482Ltm.A0F = z20;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3482Ltm);
            1S9 r61 = null;
            2JS r62 = null;
            arrayListA0z.add(new 2JV(2QL.A0Q(2H1.A09(r5, 2J6.A0M()), (1S9) null, Float.valueOf(z12 ? 1.0f : 0.0f), (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            1Rt r85 = 20Y.A0c(2QL.A0Q(r5, (1S9) null, Float.valueOf(A05(this.A07) ? 1.0f : 0.0f), (Float) null, (Float) null), false);
            2JR r90 = A05(this.A07) ? 2JR.A03 : 2JR.A06;
            ArrayList arrayListA0z2 = 001.A0z();
            User user = (User) 4HW.A0s(134);
            if (user == null) {
                r0 = AbstractC1600L6t.A0P();
            } else {
                FbUserSession fbUserSession2 = this.A00;
                String strA04 = A04(context, fbUserSession2, this.A01, user);
                ArrayList arrayListA0z3 = 001.A0z();
                r61 = null;
                r62 = null;
                arrayListA0z3.add(new C3620Lw1(fbUserSession2, this.A02, this.A05, null, user, null, strA04, this.A08, this.A09, C6559NMh.A02(this, 118), C6559NMh.A02(this, 119), C6559NMh.A02(this, 120), null, null, null, this.A0A, null, this.A0C, C6611NOi.A03(this, 73), C6611NOi.A03(this, 74), C6611NOi.A03(this, 75), null, C6611NOi.A03(this, 72), new C6606NOd(11, r45, r44, r43, r46, r42), L7H.A02(this, 47), L7H.A02(this, 48), L7H.A02(this, 45), L7H.A02(this, 46), new L95(13, r41, r47, this), new C6635NPg(this, 2), 1.0f, true, false, this.A0L, z2, false));
                r0 = new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            }
            arrayListA0z2.add(r0);
            C2519LdU c2519LdU3 = this.A07;
            List list2 = c2519LdU3.A0A;
            if (!list2.isEmpty()) {
                float fA03 = C3620Lw1.A03(this.A00, this.A01);
                C6611NOi c6611NOiA04 = C6611NOi.A03(this, 83);
                boolean z21 = c2519LdU3.A0K;
                boolean zA05 = A05(this.A07);
                C3383LsB c3383LsB = new C3383LsB();
                c3383LsB.A02 = list2;
                c3383LsB.A01 = fA03;
                c3383LsB.A03 = c6611NOiA04;
                c3383LsB.A00 = 350.0f;
                c3383LsB.A04 = z21;
                c3383LsB.A05 = zA05;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3383LsB);
            }
            arrayListA0z.add(new 2IP(r85, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r90, (5tT) null, (String) null, arrayListA0z2, false));
            if (z2) {
                2JS r51 = 2JS.A04;
                1Rt r9 = 2QL.A06(r5);
                long jA07 = ANS.A07();
                1Rt r48 = 20Y.A0c(AbstractC1601L6u.A0S(r47, 2QL.A0L(r9, 1S9.A06(jA07), 1S9.A06(jA07), Fv6.A0u(160))), false);
                ArrayList arrayListA0z4 = 001.A0z();
                FbUserSession fbUserSession3 = this.A00;
                C6616NOn c6616NOnA02 = C6616NOn.A02(r42, r43, 159);
                C6559NMh c6559NMhA09 = C6559NMh.A02(r43, 123);
                csz.A0q(fbUserSession3, 0);
                csz.A0q(r45, 1);
                csz.A0q(r46, 2);
                csz.A0q(r44, 3);
                C3001Lm1 c3001Lm1 = new C3001Lm1();
                c3001Lm1.A00 = fbUserSession3;
                c3001Lm1.A01 = r45;
                c3001Lm1.A02 = r46;
                c3001Lm1.A03 = r44;
                c3001Lm1.A05 = c6616NOnA02;
                c3001Lm1.A04 = c6559NMhA09;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z4.add(c3001Lm1);
                arrayListA0z.add(new 2IP(r48, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            }
            if (list != null) {
                z3 = list.isEmpty();
            }
            if (zBooleanValue) {
                z4 = this.A07.A0O ? false : true;
            }
            C2519LdU c2519LdU4 = this.A07;
            boolean z22 = c2519LdU4.A0T;
            if (z22 && !c2519LdU4.A0G) {
                z5 = z4 ? false : true;
            }
            boolean z23 = c2519LdU4.A0V;
            boolean z24 = z23 && !zBooleanValue;
            boolean z25 = c2519LdU4.A0H;
            boolean z26 = false;
            if (c2519LdU4.A0h && !c2519LdU4.A0K && !z25 && !z23 && !c2519LdU4.A0G && z22 && !zBooleanValue) {
                z26 = true;
            }
            1Rt r75 = 20Y.A0c(2QL.A0Q(r5, (1S9) null, Float.valueOf(AbstractC1602L6v.A01(A05(c2519LdU4) ? 1 : 0)), (Float) null, (Float) null), false);
            if (z24 || z25) {
                r80 = 2JR.A05;
            } else {
                r80 = z26 ? 2JR.A06 : 2JR.A03;
            }
            2JS r69 = 2JS.A04;
            ArrayList arrayListA0z5 = 001.A0z();
            if (z5) {
                if (!z3) {
                    r41 = r28;
                }
                1Rt r11 = Fv6.A0S(AbstractC1601L6u.A0S(r41, r5), z25 ? 2J6.A0G() : ANS.A07());
                Function0 function0 = this.A0B;
                if (function0 != null) {
                    r11 = 2QR.A01(r11, C6611NOi.A03(function0, 88));
                }
                ArrayList arrayListA0z6 = 001.A0z();
                if (!z25 && !c2519LdU4.A0F) {
                    1Rt r58 = 2H1.A0R(r5, Fv5.A0m());
                    ArrayList arrayListA0z7 = 001.A0z();
                    arrayListA0z7.add(new LHX(Layout.Alignment.ALIGN_NORMAL, null, null, null, null, C5072MgU.A00(r106, 2132038380), null, null, MBF.ON_SURFACE, null, null, null, 0Rv.A0C, 0Rv.A00, false, true));
                    arrayListA0z6.add(new 2JV(r58, (1S9) null, (1S9) null, r61, r62, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                }
                arrayListA0z6.add(A03(c2519LdU4, this, !z3 ? L82.A01(23) : this.A0E));
                arrayListA0z5.add(new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, r69, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            }
            if (z24) {
                1Rt r49 = 2H1.A0L(r5, Fv5.A0t());
                ArrayList arrayListA0z8 = 001.A0z();
                2JR r70 = 2JR.A03;
                1Rt r65 = Fv4.A0S(r5, 2J6.A0L());
                ArrayList arrayListA0z9 = 001.A0z();
                arrayListA0z9.add(new LHK(ady.AM4, EnumC4250MHz.FILLED, MDS.A07, EnumC4104MBy.DEFAULT, null, new C5087Mgl("", C6611NOi.A03(this, 76)), 0Rv.A00, false));
                arrayListA0z8.add(new 2IP(r65, (1S9) null, (1S9) null, (2JS) null, r69, r70, (5tT) null, (String) null, arrayListA0z9, false));
                arrayListA0z5.add(new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, r69, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
            }
            arrayListA0z.add(new 2IP(r75, (1S9) null, (1S9) null, (2JS) null, r69, r80, (5tT) null, (String) null, arrayListA0z5, false));
            C2519LdU c2519LdU5 = this.A07;
            boolean z27 = true;
            boolean z28 = c2519LdU5.A0N && !c2519LdU5.A0H && (!c2519LdU5.A0G || c2519LdU5.A0B);
            if (c2519LdU5.A0L) {
                z6 = c2519LdU5.A0G ? false : true;
            }
            if (list != null && !list.isEmpty()) {
                z27 = false;
            }
            if (z28 || z6) {
                ArrayList arrayListA0z10 = 001.A0z();
                if (z28) {
                    1Rt r410 = 2H1.A0l(20Y.A0c(r5, false), Fv5.A0l(), 1S9.A06(2J6.A0F()));
                    2JS r411 = 2JS.A06;
                    ArrayList arrayListA0z11 = 001.A0z();
                    int i = c2519LdU5.A00;
                    int i2 = c2519LdU5.A01;
                    C2684Lgu c2684Lgu = new C2684Lgu();
                    c2684Lgu.A01 = i;
                    c2684Lgu.A00 = i2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z11.add(c2684Lgu);
                    arrayListA0z10.add(new 2IP(r410, (1S9) null, (1S9) null, (2JS) null, r411, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false));
                }
                if (z6) {
                    if (this.A0H || !z27) {
                        c3278LqU = new 2JV(Fv6.A0J(r5, this.A0I ? 60.0f : 89.0f), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                    } else {
                        c3278LqU = new C3278LqU(C6611NOi.A03(this, 71), this.A0F, this.A0I);
                    }
                    arrayListA0z10.add(c3278LqU);
                }
                arrayListA0z.add(new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
            }
            C2519LdU c2519LdU6 = this.A07;
            if (c2519LdU6.A0G && (list == null || list.isEmpty())) {
                1Rt r52 = 20Y.A0c(Fv5.A0R(r5, 76.0f), false);
                ArrayList arrayListA0z12 = 001.A0z();
                2JR r412 = 2JR.A05;
                1Rt r19 = 2QL.A06(r5);
                long jA08 = ANS.A07();
                1Rt r413 = 20Y.A0b(5H5.A06(r22, 5H5.A00(r20, 2QL.A0O(r19, 1S9.A06(jA08), 1S9.A06(jA08), 1S9.A06(jA08), Fv5.A0m()))), false);
                ArrayList arrayListA0z13 = 001.A0z();
                arrayListA0z13.add(A03(c2519LdU6, this, this.A0E));
                1Rt r414 = 20Y.A0b(5H5.A06(r27, 5H5.A00(r24, 2QL.A0O(AbstractC1601L6u.A0X(r5, new 2IP(r413, (1S9) null, (1S9) null, (2JS) null, r69, r412, (5tT) null, (String) null, arrayListA0z13, false), arrayListA0z12), 1S9.A06(jA08), 1S9.A06(jA08), 1S9.A06(jA08), Fv5.A0r()))), false);
                ArrayList arrayListA0z14 = 001.A0z();
                arrayListA0z14.add(new C3278LqU(C6611NOi.A03(this, 77), this.A0F, this.A0I));
                arrayListA0z12.add(new 2IP(r414, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r412, (5tT) null, (String) null, arrayListA0z14, false));
                arrayListA0z.add(new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false));
            }
            C2519LdU c2519LdU7 = this.A07;
            if (c2519LdU7.A0M && (!zBooleanValue || c2519LdU7.A0O)) {
                if (list != null) {
                    z8 = list.isEmpty();
                }
                boolean z29 = !z8;
                C6565NMn c6565NMnA00 = C6565NMn.A00(this, 24, z29);
                C2422Lbj c2422Lbj = this.A04.A02;
                boolean z30 = c2422Lbj.A01 == NotesAudienceControlType.CLOSE_FRIENDS;
                Function1 function1 = this.A0D;
                if (function1 == null || !c2519LdU7.A0X) {
                    C2380Lb3 c2380Lb3 = this.A06;
                    if (c2380Lb3 != null) {
                        List list3 = c2380Lb3.A01;
                        NotesAudienceControlType notesAudienceControlType = c2380Lb3.A00;
                        C6559NMh c6559NMhA010 = z8 ? C6559NMh.A02(this, 121) : null;
                        C6604NOb c6604NOb = new C6604NOb(8, this, z29);
                        C6565NMn c6565NMnA01 = C6565NMn.A00(this, 25, z29);
                        csz.A0q(list3, 0);
                        c2683Lgt = new C2944Ll6();
                        c2683Lgt.A01 = list3;
                        c2683Lgt.A00 = notesAudienceControlType;
                        c2683Lgt.A04 = c6604NOb;
                        c2683Lgt.A03 = c6565NMnA01;
                        c2683Lgt.A02 = c6559NMhA010;
                    } else {
                        if (c2519LdU7.A0X) {
                            1Rt r415 = Fv6.A0M(r5, 2J6.A0J());
                            ArrayList arrayListA0z15 = 001.A0z();
                            MigColorScheme migColorScheme2 = this.A02;
                            AudienceType audienceType = c2519LdU7.A03;
                            C2379Lb2 c2379Lb2 = c2519LdU7.A04;
                            boolean z31 = this.A0K;
                            C6565NMn c6565NMnA02 = C6565NMn.A00(this, 26, z29);
                            csz.A0q(migColorScheme2, 0);
                            csz.A0q(audienceType, 1);
                            C2942Ll4 c2942Ll4 = new C2942Ll4();
                            c2942Ll4.A01 = migColorScheme2;
                            c2942Ll4.A00 = audienceType;
                            c2942Ll4.A02 = c2379Lb2;
                            c2942Ll4.A04 = z31;
                            c2942Ll4.A03 = c6565NMnA02;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z15.add(c2942Ll4);
                            c2683Lgt = new 2IP(r415, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z15, false);
                        } else if (c2519LdU7.A0e) {
                            String str2 = c2422Lbj.A02;
                            csz.A0q(str2, 0);
                            c2683Lgt = new C2779LiR();
                            c2683Lgt.A00 = str2;
                            c2683Lgt.A02 = z30;
                            c2683Lgt.A01 = c6565NMnA00;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            c2683Lgt = new C2683Lgt();
                            c2683Lgt.A00 = c2422Lbj;
                            c2683Lgt.A01 = c6565NMnA00;
                        }
                        if (r17 != null) {
                            ((1Jx) c2683Lgt).mHandle = r17;
                        }
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    1Rt r416 = Fv6.A0M(r5, 2J6.A0J());
                    ArrayList arrayListA0z16 = 001.A0z();
                    Object objInvoke = function1.invoke(Boolean.valueOf(z8));
                    if (objInvoke != null) {
                        arrayListA0z16.add(objInvoke);
                    }
                    c2683Lgt = new 2IP(r416, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z16, false);
                }
                1Rt r3 = 2QL.A0Q(r5, (1S9) null, (Float) null, fValueOf, (Float) null);
                if (z8) {
                    if (this.A06 == null) {
                        r3 = 2QR.A04(r3, C6611NOi.A03(this, 78));
                    }
                    r2 = new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(c2683Lgt), false);
                } else {
                    r2 = new 2IP(AbstractC1601L6u.A0S(r28, r3), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(c2683Lgt), false);
                }
                arrayListA0z.add(r2);
            }
            C2519LdU c2519LdU8 = this.A07;
            if (c2519LdU8.A0S && !zBooleanValue) {
                if (list != null) {
                    z7 = list.isEmpty();
                }
                boolean z32 = !z7;
                boolean z33 = c2519LdU8.A0J;
                boolean z34 = c2519LdU8.A0Y;
                C6565NMn c6565NMnA03 = C6565NMn.A00(this, 27, z32);
                C6565NMn c6565NMnA04 = C6565NMn.A00(this, 28, z32);
                C6565NMn c6565NMnA05 = C6565NMn.A00(this, 29, z32);
                2IP c2945Ll7 = new C2945Ll7();
                c2945Ll7.A03 = z33;
                c2945Ll7.A04 = z34;
                c2945Ll7.A02 = c6565NMnA03;
                c2945Ll7.A00 = c6565NMnA04;
                c2945Ll7.A01 = c6565NMnA05;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (!z7) {
                    c2945Ll7 = new 2IP(AbstractC1601L6u.A0S(r28, r5), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(c2945Ll7), false);
                }
                arrayListA0z.add(c2945Ll7);
            }
            if (this.A07.A0R && !zBooleanValue) {
                FbUserSession fbUserSession4 = this.A00;
                MigColorScheme migColorScheme3 = this.A02;
                C6611NOi c6611NOiA05 = C6611NOi.A03(this, 81);
                boolean zA1X = 4HX.A1X(r30);
                C6611NOi c6611NOiA06 = C6611NOi.A03(r30, 82);
                C2524Lds c2524Lds = this.A04;
                csz.A0q(fbUserSession4, 0);
                csz.A0q(migColorScheme3, 1);
                csz.A0l(c2524Lds);
                GSP gsp = new GSP();
                gsp.A00 = fbUserSession4;
                gsp.A03 = migColorScheme3;
                gsp.A06 = c6611NOiA05;
                gsp.A01 = r31;
                gsp.A08 = zA1X;
                gsp.A07 = c6611NOiA06;
                gsp.A02 = r29;
                gsp.A05 = fy1;
                gsp.A04 = c2524Lds;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(gsp);
            }
            if (4HX.A1X(r35)) {
                boolean zA03 = 1k7.A03(context);
                List list4 = this.A07.A09;
                1js r21 = (this.A01 == 0ry.A05 && zA03) ? 1js.A0M : 1js.A0K;
                C6559NMh c6559NMhA011 = C6559NMh.A02(this, 122);
                C6611NOi c6611NOiA07 = C6611NOi.A03(this, 79);
                C6611NOi c6611NOiA08 = C6611NOi.A03(this, 80);
                csz.A0q(listA13, 0);
                csz.A0q(list4, 1);
                csz.A0q(r39, 2);
                csz.A0q(r40, 3);
                C3416Lsi c3416Lsi = new C3416Lsi();
                c3416Lsi.A03 = listA13;
                c3416Lsi.A04 = list4;
                c3416Lsi.A02 = r39;
                c3416Lsi.A01 = r40;
                c3416Lsi.A00 = r21;
                c3416Lsi.A05 = c6559NMhA011;
                c3416Lsi.A07 = c6611NOiA07;
                c3416Lsi.A06 = c6611NOiA08;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3416Lsi);
            }
            float fA04 = Fv7.A02(r96);
            if (list != null && !list.isEmpty()) {
                1Rt r110 = 20Y.A0c(2H1.A0R(AbstractC1603L6w.A0I(2QL.A06(r5), ANS.A07()), Fv7.A0w(fA04)), false);
                ArrayList arrayListA0z17 = 001.A0z();
                FbUserSession fbUserSession5 = this.A00;
                MigColorScheme migColorScheme4 = this.A02;
                C6611NOi c6611NOiA09 = C6611NOi.A03(this, 84);
                C6611NOi c6611NOiA010 = C6611NOi.A03(this, 85);
                csz.A0q(fbUserSession5, 0);
                csz.A0q(migColorScheme4, 1);
                C3000Lm0 c3000Lm0 = new C3000Lm0();
                c3000Lm0.A00 = fbUserSession5;
                c3000Lm0.A01 = migColorScheme4;
                c3000Lm0.A03 = list;
                c3000Lm0.A05 = c6611NOiA09;
                c3000Lm0.A04 = c6611NOiA010;
                c3000Lm0.A02 = 0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z17.add(c3000Lm0);
                arrayListA0z.add(new 2IP(r110, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z17, false));
            }
            C2519LdU c2519LdU9 = this.A07;
            if (c2519LdU9.A0N && (c2519LdU9.A0H || (c2519LdU9.A0G && !c2519LdU9.A0B))) {
                2JR r210 = 2JR.A05;
                2JS r211 = 2JS.A06;
                1Rt r23 = 2QL.A06(r5);
                long jA09 = ANS.A07();
                1Rt r25 = 20Y.A0c(20Y.A0b(2QL.A0O(r23, 1S9.A06(jA09), 1S9.A06(jA09), 1S9.A06(2J6.A0E()), 1S9.A06(jA09)), false), false);
                ArrayList arrayListA0z18 = 001.A0z();
                1Rt r111 = 2H1.A0R(r5, Fv5.A0m());
                ArrayList arrayListA0z19 = 001.A0z();
                int i3 = c2519LdU9.A00;
                int i4 = c2519LdU9.A01;
                C2684Lgu c2684Lgu2 = new C2684Lgu();
                c2684Lgu2.A01 = i3;
                c2684Lgu2.A00 = i4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z19.add(new C3677Lwx(c2684Lgu2, null, 1.3f));
                arrayListA0z18.add(new 2IP(r111, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z19, false));
                arrayListA0z.add(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, r211, r210, (5tT) null, (String) null, arrayListA0z18, false));
            }
            return new 2IP(r95, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r100, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r106.A07();
            throw th;
        }
    }
}
