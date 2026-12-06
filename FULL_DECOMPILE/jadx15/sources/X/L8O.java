package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8O extends 1Nm {
    public static final int[] A0B = {0, 2130706432};

    @Comparable(type = TonePalette.NEUTRAL)
    @Prop(resType = iHq.A09)
    public double A00;

    @Comparable(type = TonePalette.NEUTRAL)
    @Prop(resType = iHq.A09)
    public double A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A02;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 2Bn A05;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Nmk A06;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public NTN A07;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public HashMap A09;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A0A;

    public L8O() {
        super("MontageItemComponent");
        this.A0A = false;
    }

    public static void A04(1PS r4, boolean z) {
        if (r4.A01 != null) {
            r4.A0R(new 2of(new Object[]{Boolean.valueOf(z), false}, 0), L8O.class, "updateState:MontageItemComponent.updatePressedState");
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:86:0x043c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0441  */
    /* JADX WARN: Code duplicated, block: B:90:0x044d A[PHI: r3
      0x044d: PHI (r3v5 int) = (r3v3 int), (r3v6 int) binds: [B:87:0x043f, B:85:0x043a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x0484 A[PHI: r2
      0x0484: PHI (r2v90 java.lang.String) = (r2v83 java.lang.String), (r2v89 java.lang.String), (r2v105 java.lang.String) binds: [B:95:0x046a, B:98:0x047a, B:46:0x0228] A[DONT_GENERATE, DONT_INLINE]] */
    public 1Jx A0w(1PS r50) {
        2IP r2;
        Fzl fzlA23;
        2Qk r3;
        Resources resourcesA04;
        int i;
        String strA01;
        int i2;
        String string;
        2IP r21;
        int i3;
        MontageMetadata montageMetadata;
        Float f;
        String strA11;
        2Qm r6;
        MontageBucketPreview montageBucketPreview;
        1Qq r0 = r50.A04;
        if (r0 == null) {
            r0 = r50.A0F();
        }
        L8Q l8q = (L8Q) r0.A00();
        Nmk nmk = this.A06;
        double d = this.A01;
        double d2 = this.A00;
        int i4 = this.A03;
        int i5 = this.A02;
        MigColorScheme migColorScheme = this.A08;
        FbUserSession fbUserSession = this.A04;
        boolean z = this.A0A;
        boolean z2 = l8q.A00;
        csz.A0o(nmk);
        csz.A0j(migColorScheme);
        csz.A0k(fbUserSession);
        4bI r15 = (4bI) 190.A03(131100);
        FbSharedPreferences fbSharedPreferencesA0K = 18m.A0K();
        190.A03(147901);
        195.A02(131427);
        19H.A02(114904);
        18w r23 = 18w.A00(114882);
        18w r22 = 18w.A00(213005);
        1DJ.A06(fbUserSession, 18k.A1Y(1B2.A06(), 72340520713984446L) ? 148720 : 147605);
        boolean zBA7 = fbSharedPreferencesA0K.BA7(1EM.A0Q, false);
        ArrayList arrayListA0z = 001.A0z();
        20X r12 = 1Rt.A02;
        if (nmk.A01 == MC1.MY_MONTAGE && ((1qb) 19I.A0F(((4bk) r22.get()).A03)).A01() && 18k.A1Y(1B2.A06(), 72343067629270230L)) {
            4bk r8 = (4bk) r22.get();
            2IP r1 = null;
            if ((!((C5480MqZ) 1DJ.A06(fbUserSession, 100206)).A01) && (montageBucketPreview = nmk.A02) != null) {
                5Sy r4 = montageBucketPreview.A07.A04();
                if (!r4.isEmpty()) {
                    Collection collectionAn5 = r4.An5();
                    csz.A0a(collectionAn5);
                    ArrayList arrayListA02 = 39B.A02(collectionAn5);
                    Iterator it = collectionAn5.iterator();
                    while (it.hasNext()) {
                        arrayListA02.add(((MontageMessageReaction) 18m.A0f(it)).A02);
                    }
                    if (!arrayListA02.isEmpty()) {
                        boolean zA06 = r8.A06(fbUserSession);
                        1Rt r36 = Fv5.A0O(2H1.A09(Fv5.A0P(r12, d), Double.doubleToRawLongBits(d2)));
                        ArrayList arrayListA0z2 = 001.A0z();
                        1Rt r26 = 2H1.A0N(r12, Fv7.A0w((float) (0.800000011920929d * d2)));
                        ArrayList arrayListA0z3 = 001.A0z();
                        arrayListA0z3.add(new L8R(fbUserSession, arrayListA02, true, false, true, zA06));
                        arrayListA0z2.add(new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                        r1 = new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                    }
                }
            }
            arrayListA0z.add(r1);
        }
        MontageBucketPreview montageBucketPreview2 = nmk.A02;
        2IP r5 = null;
        if (montageBucketPreview2 != null && montageBucketPreview2.A0I && !(!montageBucketPreview2.A02())) {
            C3680Lx0 c3680Lx0 = new C3680Lx0(r12, new int[]{montageBucketPreview2.A00(fbUserSession, false).A00(migColorScheme)}, (int) r50.A04().getDimension(2132410394));
            2JS r29 = 2JS.A04;
            1Rt r9 = 2H1.A09(2H1.A0E(2QL.A06(r12), 8sO.A01(r50, 2132410394)), 8sO.A01(r50, 2132410394));
            long jA03 = Fv3.A03(i4 + i5);
            r5 = new 2IP(2QL.A0J(r9, 1S9.A06(jA03), 1S9.A06(jA03)), (1S9) null, (1S9) null, r29, r29, (2JR) null, (5tT) null, (String) null, 18l.A0w(c3680Lx0), false);
        }
        arrayListA0z.add(r5);
        r23.get();
        r22.get();
        if (montageBucketPreview2 == null) {
            r2 = null;
        } else {
            4kX r7 = montageBucketPreview2.A00(fbUserSession, true);
            3HB r25 = new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, 2sV.A0B, 2sZ.A02, nmk.A08 ? 2qm.A03 : 2qm.A09, 2qm.A09, r7.ringType, migColorScheme, montageBucketPreview2.A09, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, r7.A00(migColorScheme), false, false, false);
            2JS r210 = 2JS.A04;
            r2 = new 2IP(Fv8.A0V(2QL.A06(r12), Fv3.A03(i4 + i5)), (1S9) null, (1S9) null, r210, r210, (2JR) null, (5tT) null, (String) null, 18l.A0w(r25), false);
        }
        arrayListA0z.add(r2);
        2JR r37 = 2JR.A03;
        if (18k.A1Y(1B2.A06(), 72340666743134910L)) {
            2JR r31 = 2JR.A05;
            1Rt r27 = Fv7.A0W(2QL.A06(r12));
            ArrayList arrayListA0z4 = 001.A0z();
            L8F l8fA04 = L8E.A04(r50);
            l8fA04.A24(A0B);
            l8fA04.A0S(60.0f);
            arrayListA0z4.add(l8fA04.A22());
            2IP r10 = new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r31, (5tT) null, (String) null, arrayListA0z4, false);
            Fzm fzmA04 = Fzl.A04(r50);
            fzmA04.A0E();
            fzmA04.A29(r10);
            AbstractC1603L6w.A1E(fzmA04, migColorScheme);
            fzlA23 = fzmA04.A23();
        } else {
            fzlA23 = null;
        }
        arrayListA0z.add(fzlA23);
        2Qk r11 = null;
        if (montageBucketPreview2 != null) {
            Context context = r50.A0B;
            csz.A0q(context, 0);
            if (montageBucketPreview2.A0I) {
                CharSequence text = context.getText(2132031505);
                csz.A0a(text);
                strA11 = text.toString();
                if (strA11 != null) {
                    String string2 = strA11.toString();
                    r6 = Fv3.A0h(r50, migColorScheme, 2132869671);
                    r6.A28();
                    r6.A2F();
                    r6.A0L();
                    r6.A2T(string2);
                    r6.A01.A0I = 2QN.A02;
                    r6.A0W((((float) d) - (i4 * 2)) - (i5 * 2));
                    r6.A2J(3);
                    r6.A0S(((float) d2) * 0.5f);
                    float f2 = i4 + i5;
                    r6.A0s(f2);
                    r6.A1a(2J8.A03, f2);
                    if (04s.isZeroAlphaLoggingEnabled) {
                        r6.A0B();
                    }
                    r11 = r6.A01;
                }
            } else {
                1EF r13 = new 1EF(fbUserSession, 65594);
                strA11 = montageBucketPreview2.A0B;
                if (strA11 == null) {
                    User userA00 = ((1zr) r13.get()).A00(montageBucketPreview2.A09);
                    if (userA00 != null) {
                        Name name = userA00.A0b;
                        strA11 = AbstractC1600L6t.A11(name.firstName, name.lastName);
                        String string3 = strA11.toString();
                        r6 = Fv3.A0h(r50, migColorScheme, 2132869671);
                        r6.A28();
                        r6.A2F();
                        r6.A0L();
                        r6.A2T(string3);
                        r6.A01.A0I = 2QN.A02;
                        r6.A0W((((float) d) - (i4 * 2)) - (i5 * 2));
                        r6.A2J(3);
                        r6.A0S(((float) d2) * 0.5f);
                        float f3 = i4 + i5;
                        r6.A0s(f3);
                        r6.A1a(2J8.A03, f3);
                        if (04s.isZeroAlphaLoggingEnabled) {
                            r6.A0B();
                        }
                        r11 = r6.A01;
                    }
                } else {
                    String string4 = strA11.toString();
                    r6 = Fv3.A0h(r50, migColorScheme, 2132869671);
                    r6.A28();
                    r6.A2F();
                    r6.A0L();
                    r6.A2T(string4);
                    r6.A01.A0I = 2QN.A02;
                    r6.A0W((((float) d) - (i4 * 2)) - (i5 * 2));
                    r6.A2J(3);
                    r6.A0S(((float) d2) * 0.5f);
                    float f4 = i4 + i5;
                    r6.A0s(f4);
                    r6.A1a(2J8.A03, f4);
                    if (04s.isZeroAlphaLoggingEnabled) {
                        r6.A0B();
                    }
                    r11 = r6.A01;
                }
            }
        }
        arrayListA0z.add(r11);
        2IP r14 = null;
        if (!zBA7) {
            r3 = null;
        } else if (montageBucketPreview2 == null || (montageMetadata = montageBucketPreview2.A07.A0C) == null || (f = montageMetadata.A0C) == null) {
            r3 = null;
        } else {
            String strA0T = 0SF.A0T("Bucket Score ", f.floatValue());
            2Qm r16 = Fv3.A0h(r50, migColorScheme, 2132869671);
            r16.A28();
            r16.A2F();
            r16.A1k(2ZX.A03);
            r16.A2T(strA0T);
            r16.A01.A0I = 2QN.A03;
            float f5 = i4 + i5;
            r16.A0s(f5);
            r16.A1a(2J8.A03, f5);
            r16.A0B();
            r3 = r16.A01;
        }
        arrayListA0z.add(r3);
        if (!z) {
            if (montageBucketPreview2 == null || (i3 = montageBucketPreview2.A02) == 0) {
                r21 = null;
            } else {
                4Xt r17 = new 4Xt(8, StringLocaleUtil.A00("%d", 001.A1Y(i3)), 10, migColorScheme.DYZ(), migColorScheme.B8r());
                2JS r28 = 2JS.A04;
                r21 = new 2IP(20Y.A03(r17, Fv8.A0T(2H1.A09(2H1.A0E(2QL.A06(r12), 8sO.A01(r50, i3 > 9 ? 2132410431 : 2132410382)), 8sO.A01(r50, 2132410382)), Fv3.A03(i4 + i5))), (1S9) null, (1S9) null, r28, r28, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
            }
            r14 = r21;
        }
        arrayListA0z.add(r14);
        if (montageBucketPreview2 == null || !montageBucketPreview2.A0I) {
            resourcesA04 = r50.A04();
            if (montageBucketPreview2 != null) {
                i = 2132030611;
                if (!montageBucketPreview2.A0H) {
                    i = 2132030540;
                    if (montageBucketPreview2 == null) {
                        strA01 = null;
                        i2 = 0;
                    } else {
                        strA01 = r15.A01(r50.A0B, fbUserSession, montageBucketPreview2);
                        i2 = montageBucketPreview2.A02;
                    }
                } else {
                    strA01 = r15.A01(r50.A0B, fbUserSession, montageBucketPreview2);
                    i2 = montageBucketPreview2.A02;
                }
            } else {
                i = 2132030540;
                if (montageBucketPreview2 == null) {
                    strA01 = null;
                    i2 = 0;
                } else {
                    strA01 = r15.A01(r50.A0B, fbUserSession, montageBucketPreview2);
                    i2 = montageBucketPreview2.A02;
                }
            }
            string = resourcesA04.getString(i, 001.A1Z(strA01, i2));
        } else {
            resourcesA04 = r50.A04();
            string = resourcesA04.getString(2132030539);
        }
        csz.A0a(string);
        1Rt r18 = 2H1.A0W(2QR.A06(2QR.A07(20Y.A0V(20Y.A0T(20Y.A0W(Fv7.A0a(r12, string), AbstractC1601L6u.A0P(r50, L8O.class, "MontageItemComponent", -1336101728, false)), new 4bJ(r50.A0A(L8O.class, "MontageItemComponent"), true)), AbstractC1601L6u.A0P(r50, L8O.class, "MontageItemComponent", 71235917, false)), AbstractC1601L6u.A0P(r50, L8O.class, "MontageItemComponent", 1803022739, true), 0.0f, 0.0f), AbstractC1601L6u.A0P(r50, L8O.class, "MontageItemComponent", -1932591986, true), 0.0f, 0.0f), Fv7.A0x(i4));
        float f6 = (float) d;
        float f7 = i4 * 2;
        float f8 = (float) d2;
        1Rt r32 = r12.A00(Fv6.A0J(Fv5.A0P(r18, f6 + f7), f8 + f7));
        ArrayList arrayListA0z5 = 001.A0z();
        if (montageBucketPreview2 != null) {
            MontageCard montageCard = montageBucketPreview2.A07;
            float dimensionPixelSize = resourcesA04.getDimensionPixelSize(2132410395);
            8YA r19 = new 8YA();
            r19.A00(dimensionPixelSize);
            boolean zA1Y = 18k.A1Y(1B2.A06(), 72340666742938301L);
            8Y9 r20 = new 8Y9(r50, new 8Y8());
            8Y8 r24 = r20.A01;
            r24.A00 = fbUserSession;
            BitSet bitSet = r20.A02;
            bitSet.set(0);
            r24.A02 = montageCard;
            bitSet.set(1);
            r24.A03 = !zA1Y;
            r20.A0f(f6);
            r20.A0S(f8);
            r24.A01 = r19;
            r20.A0L();
            r20.A0E();
            arrayListA0z5.add(r20.A23());
        }
        2IP r30 = new 2IP(4bK.A01(r50, 2H1.A09(Fv5.A0P(20Y.A0C(Fv5.A0O(20Y.A0G(r12, migColorScheme.B8t())), z2 ? 0.2f : 0.0f), d), Double.doubleToRawLongBits(d2)), "press"), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        Fzm fzmA05 = Fzl.A04(r50);
        fzmA05.A29(r30);
        fzmA05.A25(1.0f);
        fzmA05.A00.A00 = migColorScheme.B8t();
        AbstractC1603L6w.A1E(fzmA05, migColorScheme);
        arrayListA0z5.add(fzmA05.A23());
        Iterator itA0p = Fv4.A0p(arrayListA0z);
        while (itA0p.hasNext()) {
            Object next = itA0p.next();
            if (next != null) {
                arrayListA0z5.add(next);
            }
        }
        return new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r37, (5tT) null, (String) null, arrayListA0z5, false);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new L8Q();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    public Object A11(5nA r24, Object obj) {
        boolean zA1T;
        MontageUser montageUser;
        String str;
        Long lA0A;
        switch (r24.A01) {
            case -1932591986:
                L8O l8o = r24.A00.A01;
                FbUserSession fbUserSession = l8o.A04;
                Nmk nmk = l8o.A06;
                2Bn r1 = l8o.A05;
                csz.A0o(fbUserSession);
                csz.A0f(nmk);
                if (r1 != null) {
                    r1.A03(fbUserSession, nmk.A00);
                    return null;
                }
                return null;
            case -1351902487:
                L8O l8o2 = r24.A00.A01;
                Nmk nmk2 = l8o2.A06;
                NTN ntn = l8o2.A07;
                HashMap map = l8o2.A09;
                csz.A0o(nmk2);
                csz.A0g(map);
                MontageBucketPreview montageBucketPreview = nmk2.A02;
                if (montageBucketPreview != null && ntn != null) {
                    ntn.EqA(nmk2.A00, nmk2.A05, map, montageBucketPreview.A05.A00);
                    return null;
                }
                return null;
            case -1336101728:
                1PS r3 = r24.A00.A00;
                MotionEvent motionEvent = ((1PO) obj).A00;
                zA1T = 18m.A1T(r3, motionEvent);
                int action = motionEvent.getAction();
                if (action == 0) {
                    if (motionEvent.getAction() == 8) {
                        A04(r3, zA1T);
                    } else {
                        A04(r3, true);
                    }
                } else if (action == 1 || action == 3) {
                    A04(r3, zA1T);
                }
                break;
            case -1048037474:
                7Bs.A1G(r24, obj);
                return null;
            case 71235917:
                L8O l8o3 = r24.A00.A01;
                View view = ((MZN) obj).A00;
                L8O l8o4 = l8o3;
                FbUserSession fbUserSession2 = l8o4.A04;
                Nmk nmk3 = l8o4.A06;
                NTN ntn2 = l8o4.A07;
                zA1T = true;
                7Bs.A17(1, view, fbUserSession2, nmk3);
                MontageBucketPreview montageBucketPreview2 = nmk3.A02;
                if (montageBucketPreview2 == null || montageBucketPreview2.A0I || (montageUser = montageBucketPreview2.A07.A0A) == null || ntn2 == null) {
                    zA1T = false;
                } else {
                    boolean zA04 = ((1gy) 1DJ.A06(fbUserSession2, 98939)).A04("STORY_PREVIEW");
                    boolean zA1Y = 18k.A1Y(1B2.A06(), 72342633837506324L);
                    Object objA06 = 1DJ.A06(fbUserSession2, 115896);
                    UserKey userKey = montageUser.A01;
                    long jLongValue = (userKey == null || (str = userKey.id) == null || (lA0A = 39F.A0A(str)) == null) ? 0L : lA0A.longValue();
                    String strA0f = 18l.A0f();
                    Q2k q2k = new Q2k(objA06, strA0f, 0, jLongValue, zA04);
                    csz.A0a(userKey);
                    long j = montageBucketPreview2.A05.A00;
                    String str2 = userKey.id;
                    if (!(zA04 || zA1Y) || str2 == null) {
                        q2k.invoke();
                        ntn2.EtW(userKey, j);
                    } else {
                        ((JU6) 1DJ.A06(fbUserSession2, 115831)).A00(str2, new HqS(view, 70), new HiD(ntn2, montageBucketPreview2, objA06, q2k, strA0f, 1, jLongValue), new NMH(2, j, ntn2, userKey));
                    }
                }
                break;
            case 726133552:
                L8O l8o5 = r24.A00.A01;
                Nmk nmk4 = l8o5.A06;
                NTN ntn3 = l8o5.A07;
                csz.A0o(nmk4);
                if (ntn3 != null) {
                    ntn3.EV7(nmk4.A05);
                    return null;
                }
                return null;
            case 1803022739:
                L8O l8o6 = r24.A00.A01;
                FbUserSession fbUserSession3 = l8o6.A04;
                Nmk nmk5 = l8o6.A06;
                2Bn r2 = l8o6.A05;
                csz.A0o(fbUserSession3);
                csz.A0f(nmk5);
                if (r2 != null) {
                    r2.A02(fbUserSession3, nmk5.A00);
                    return null;
                }
                return null;
            default:
                return null;
        }
        return Boolean.valueOf(zA1T);
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A04, Boolean.valueOf(this.A0A), this.A09, this.A05, Integer.valueOf(this.A02), this.A07, this.A08, this.A06, Double.valueOf(this.A00), Integer.valueOf(this.A03), Double.valueOf(this.A01), 001.A0L()};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
