package X;

import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.PathShape;
import android.text.TextUtils;
import android.widget.ImageView;
import com.meta.metaai.shared.soccerrefresh.SoccerRefreshSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LwD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3631LwD extends 1NX {
    public static final 0MK A07 = 18v.A00(16562);
    public 1Rt A00;
    public C6182N5m A01;
    public C6176N5g A02;
    public SoccerRefreshSource A03;
    public java.util.Map A04;
    public boolean A05;
    public boolean A06;

    private final 2IP A03(65P r39, C4785Mbc c4785Mbc, String str) {
        2JS r32 = 2JS.A04;
        20X r0 = 1Rt.A02;
        Float fA0d = 7Bs.A0d();
        1Rt r28 = 2QL.A0Q(r0, (1S9) null, fA0d, fA0d, (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(A04(r39, c4785Mbc, false));
        String str2 = c4785Mbc.A01;
        MGV mgv = MGV.A05;
        MGY mgy = MGY.A2p;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        1QN r9 = 1QN.A01;
        1Rt r8 = ANS.A0P(r0, 2J6.A0T());
        1RT r11 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z.add(new C3489Ltt(truncateAt, null, r8, r9, null, r11, mgy, mgv, gqK, str2, null, null, null, null, null, 2, 0, 0, false, false, false, false));
        if (str != null && str.length() != 0) {
            arrayListA0z.add(new C3489Ltt(truncateAt, null, ANS.A0P(r0, 2J6.A0O()), r9, null, r11, mgy, mgv, gqK, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        }
        return new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, r32, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    private final 2IP A04(65P r44, C4785Mbc c4785Mbc, boolean z) {
        float fA02;
        float f;
        String str;
        1S9 r34;
        GZk c3489Ltt;
        String strA0i;
        int length;
        if (z) {
            fA02 = AbstractC5346Mmq.A02(r44, MGW.A25);
            f = fA02;
        } else {
            fA02 = 56.0f;
            f = 40.0f;
        }
        C4393MNu c4393MNu = c4785Mbc.A00;
        if (c4393MNu == null || (str = c4393MNu.A01) == null || str.length() <= 0) {
            str = null;
        }
        boolean z2 = this.A06;
        1Rt r5 = 1Rt.A02;
        if (!z2) {
            MGY mgy = MGY.A0B;
            GradientDrawable gradientDrawableA09 = Fv7.A09();
            long jA0O = 2J6.A0O();
            1PW r11 = r44.Ctt();
            gradientDrawableA09.setCornerRadius(AbstractC1601L6u.A00(r11, jA0O));
            gradientDrawableA09.setStroke(Math.max(1, AbstractC1600L6t.A08(r11, 1, Fv3.A03(1.0f))), AbstractC5346Mmq.A05(r44, mgy));
            r5 = 20Y.A02(gradientDrawableA09, r5);
        } else if (str != null) {
            MGY mgy2 = MGY.A1N;
            GradientDrawable gradientDrawableA010 = Fv7.A09();
            long jA0O2 = 2J6.A0O();
            1PW r12 = r44.Ctt();
            gradientDrawableA010.setCornerRadius(AbstractC1601L6u.A00(r12, jA0O2));
            gradientDrawableA010.setStroke(Math.max(1, AbstractC1600L6t.A08(r12, 1, Fv3.A03(0.5f))), AbstractC5346Mmq.A05(r44, mgy2));
            r5 = 20Y.A03(gradientDrawableA010, r5);
        }
        2JS r37 = 2JS.A04;
        2JR r38 = 2JR.A03;
        long jA03 = Fv3.A03(fA02);
        1Rt r13 = 2H1.A0E(r5, jA03);
        long jA04 = Fv3.A03(f);
        1Rt r33 = 2H1.A09(r13, jA04).A00(r5);
        ArrayList arrayListA0z = 001.A0z();
        if (str != null) {
            r34 = null;
            c3489Ltt = new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A00(AbstractC1600L6t.A08(r44.Ctt(), 1, 2J6.A0O())), 8f3.A04(str, this.A04), (1Jx) null, 2H1.A09(2H1.A0E(r5, jA03), jA04), MC9.PHOTO, (CharSequence) null, (Object) null, "MetaAISportsWidgetComponent", C6607NOe.A02(43), 0, AbstractC5346Mmq.A0P(r44, MGU.A0X), false, true, false, false);
        } else {
            String str2 = c4393MNu != null ? c4393MNu.A00 : null;
            String string = "";
            if (str2 != null && (length = (strA0i = Dhg.A0i(str2)).length()) == 2) {
                StringBuilder sbA0q = 001.A0q();
                int i = 0;
                while (true) {
                    char cCharAt = strA0i.charAt(i);
                    if (cCharAt < 'A' || cCharAt > 'Z') {
                        break;
                    }
                    sbA0q.appendCodePoint(cCharAt - 3675);
                    i++;
                    if (i >= length) {
                        string = sbA0q.toString();
                        break;
                    }
                }
            }
            r34 = null;
            c3489Ltt = new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A02, GqK.A00, string, null, null, null, null, null, 1, 0, z ? (int) f : 28, false, false, false, false);
        }
        arrayListA0z.add(c3489Ltt);
        return new 2IP(r33, r34, r34, r34, r37, r38, r34, r34, arrayListA0z, false);
    }

    private final 2JV A05(65P r72, C4785Mbc c4785Mbc, Integer num, float f, boolean z, boolean z2) {
        float fA03 = z2 ? AbstractC5346Mmq.A03(r72, MGX.A27) : 16.0f;
        MGV mgv = z ? MGV.A03 : MGV.A02;
        MGV mgv2 = z ? MGV.A1Y : MGV.A1X;
        2JS r54 = 2JS.A04;
        20X r0 = 1Rt.A02;
        1Rt r60 = 2H1.A0N(r0, Fv7.A0w(f));
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(A04(r72, c4785Mbc, z2));
        String str = c4785Mbc.A01;
        MGY mgy = MGY.A2d;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Float fA0d = 7Bs.A0d();
        1Rt r11 = 2H1.A0I(2QL.A0Q(r0, (1S9) null, fA0d, fA0d, (Float) null), Fv7.A0w(fA03));
        1QN r12 = 1QN.A07;
        1RT r14 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z.add(new C3489Ltt(truncateAt, null, r11, r12, null, r14, mgy, mgv, gqK, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        if (num != null) {
            1Rt r49 = Fv6.A0V(r0, 2J6.A0W());
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new C3489Ltt(null, null, null, r12, null, r14, mgy, mgv2, gqK, 4HW.A13(num), null, null, null, null, null, 1, 0, 0, false, false, false, false));
            1Rt r2 = 20Y.A0C(Fv6.A0V(2H1.A09(2H1.A0E(r0, 2J6.A0S()), 2J6.A0U()), 2J6.A0T()), Dhh.A01(z ? 1 : 0));
            int iA06 = AbstractC5346Mmq.A06(r72, mgy, null);
            Path pathA0G = AbstractC1600L6t.A0G();
            pathA0G.moveTo(6.0f, 0.0f);
            pathA0G.lineTo(0.0f, 6.0f);
            pathA0G.lineTo(6.0f, 12.0f);
            pathA0G.close();
            ShapeDrawable shapeDrawable = new ShapeDrawable(new PathShape(pathA0G, 6.0f, 12.0f));
            AbstractC1600L6t.A1M(shapeDrawable, iA06);
            AbstractC1600L6t.A1K(shapeDrawable.getPaint());
            shapeDrawable.getPaint().setAntiAlias(true);
            arrayListA0z2.add(new 2IP(20Y.A02(shapeDrawable, r2), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            arrayListA0z.add(new 2JV(r49, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return new 2JV(r60, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final C3489Ltt A06(String str) {
        MGV mgv = MGV.A03;
        return new C3489Ltt(TextUtils.TruncateAt.END, null, 2H1.A0L(1Rt.A02, Fv6.A0p()), 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, GqK.A00, str, null, null, null, null, null, 2, 0, 0, false, false, false, false);
    }

    public static final String A07(65P r4, MOV mov) {
        int i;
        Object[] objArrA1Z;
        if (mov == null) {
            return null;
        }
        Integer num = mov.A02;
        if (num == null) {
            i = 2132029798;
            objArrA1Z = 001.A1Z(Integer.valueOf(mov.A01), mov.A00);
        } else {
            i = 2132029799;
            objArrA1Z = new Object[]{Integer.valueOf(mov.A01), Integer.valueOf(mov.A00), num};
        }
        return 2ZT.A0K(r4, objArrA1Z, i);
    }

    public static final String A08(65P r1, Integer num, Integer num2) {
        int i;
        int i2;
        if (num == 0Rv.A00) {
            if (num2 != null) {
                i = 2132029795;
                return 2ZT.A0J(r1, num2, i);
            }
            i2 = 2132029794;
            return 2ZT.A0I(r1, i2);
        }
        if (num == 0Rv.A0C) {
            i2 = 2132029793;
            return 2ZT.A0I(r1, i2);
        }
        if (num2 == null) {
            return null;
        }
        i = 2132029796;
        return 2ZT.A0J(r1, num2, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:123:0x02d0 A[PHI: r4
      0x02d0: PHI (r4v30 java.lang.Integer) = (r4v20 java.lang.Integer), (r4v31 java.lang.Integer) binds: [B:122:0x02ce, B:120:0x02ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:125:0x02d4 A[PHI: r4
      0x02d4: PHI (r4v29 java.lang.Integer) = (r4v20 java.lang.Integer), (r4v30 java.lang.Integer) binds: [B:122:0x02ce, B:124:0x02d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:133:0x02ec A[PHI: r27
      0x02ec: PHI (r27v5 boolean) = (r27v4 boolean), (r27v9 boolean) binds: [B:127:0x02da, B:132:0x02ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:225:0x0689  */
    /* JADX WARN: Code duplicated, block: B:24:0x0078 A[PHI: r7
      0x0078: PHI (r7v1 X.1Rt) = (r7v0 X.1Rt), (r7v22 X.1Rt), (r7v22 X.1Rt), (r7v22 X.1Rt) binds: [B:9:0x0023, B:15:0x0062, B:17:0x0068, B:19:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0138  */
    /* JADX WARN: Code duplicated, block: B:57:0x0141  */
    /* JADX WARN: Code duplicated, block: B:59:0x0146 A[PHI: r15
      0x0146: PHI (r15v3 boolean) = (r15v1 boolean), (r15v4 boolean) binds: [B:58:0x0144, B:56:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x015c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0187  */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x0141, please report this as an issue */
    public 1Jx render(2Gk r79) throws 0S4, 0Up {
        MPW mpw;
        String strA0I;
        String strA0y;
        1QN r29;
        1RT r31;
        GqK gqK;
        2IP r2;
        String strA01;
        C3489Ltt c3489Ltt;
        Integer num;
        Integer num2;
        List<MPA> list;
        boolean z;
        String strA0J;
        C4785Mbc c4785Mbc;
        C4785Mbc c4785Mbc2;
        Integer num3;
        Integer num4;
        boolean z2;
        boolean z3;
        Integer num5;
        boolean z4;
        boolean z5;
        csz.A0q(r79, 0);
        C6176N5g c6176N5g = this.A02;
        String strA00 = c6176N5g == null ? MUI.A00(this.A01, this.A04) : null;
        SoccerRefreshSource soccerRefreshSource = this.A03;
        if (soccerRefreshSource == null || strA00 == null) {
            soccerRefreshSource = null;
        }
        1Rt r7 = 1Rt.A02;
        if (soccerRefreshSource != null) {
            C1655L8w c1655L8wA01 = C1655L8w.A01(11);
            C5922Mxj c5922Mxj = new C5922Mxj(soccerRefreshSource);
            8fz r4 = 8fz.A02;
            C4310MKh c4310MKh = new C4310MKh();
            c4310MKh.A01 = c1655L8wA01;
            c4310MKh.A02 = new Object[]{soccerRefreshSource};
            c4310MKh.A00 = c5922Mxj;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r7 = r7.A01(new 38p(r4, c4310MKh));
            r79.A08(-30864417);
            try {
                Fuk fuk = soccerRefreshSource.A04;
                mpw = (MPW) 4a9.A01(r79, fuk);
                r79.A07();
                if (mpw == null || mpw != fuk.getValue() || !csz.areEqual(mpw.A03, strA00)) {
                    mpw = null;
                }
            } catch (Throwable th) {
                r79.A07();
                throw th;
            }
        } else {
            mpw = null;
        }
        GradientDrawable gradientDrawableA08 = Fv4.A08(0);
        AbstractC5346Mmq.A0O(gradientDrawableA08, r79, MGY.A0N);
        long jA0T = 2J6.A0T();
        1PW r9 = r79.A0D.A0E;
        gradientDrawableA08.setCornerRadius(AbstractC1601L6u.A00(r9, jA0T));
        long jA0c = 2J6.A0c(1.0f);
        int iMax = Math.max(1, AbstractC1600L6t.A08(r9, 1, jA0c));
        MGY mgy = MGY.A1N;
        gradientDrawableA08.setStroke(iMax, AbstractC5346Mmq.A06(r79, mgy, null));
        float f = this.A05 ? 0.0f : 16.0f;
        1Rt r8 = this.A00;
        long jA0c2 = 2J6.A0c(16.0f);
        1Rt r68 = Fv6.A0X(20Y.A02(gradientDrawableA08, 2H1.A0a(r8, 1S9.A06(jA0c2), Fv7.A0w(f))), jA0c2).A00(r7);
        1Rz r20 = Fv3.A0a();
        if (c6176N5g != null) {
            ArrayList arrayListA0z = 001.A0z();
            String strA08 = A08(r79, c6176N5g.A01, c6176N5g.A02);
            if (strA08 != null) {
                arrayListA0z.add(A06(strA08));
            }
            List list2 = c6176N5g.A03;
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                C6182N5m c6182N5m = (C6182N5m) obj;
                InterfaceC6688NRi interfaceC6688NRi = c6182N5m.A01;
                boolean z6 = interfaceC6688NRi instanceof N5O;
                if (z6) {
                    MP3 mp3 = ((N5O) interfaceC6688NRi).A00;
                    c4785Mbc = mp3.A01;
                    c4785Mbc2 = mp3.A00;
                } else {
                    if (!(interfaceC6688NRi instanceof N5N)) {
                        throw 18k.A1A();
                    }
                    C4448MPy c4448MPy = ((N5N) interfaceC6688NRi).A00;
                    c4785Mbc = c4448MPy.A01;
                    c4785Mbc2 = c4448MPy.A00;
                }
                if (z6) {
                    MP3 mp4 = ((N5O) interfaceC6688NRi).A00;
                    num3 = mp4.A03;
                    num4 = mp4.A02;
                } else {
                    if (!(interfaceC6688NRi instanceof N5N)) {
                        throw 18k.A1A();
                    }
                    C4448MPy c4448MPy2 = ((N5N) interfaceC6688NRi).A00;
                    num3 = c4448MPy2.A05;
                    num4 = c4448MPy2.A04;
                }
                Integer num6 = c6182N5m.A03;
                if ((num6 == 0Rv.A01 || num6 == 0Rv.A0C) && num3 != null) {
                    z2 = num4 != null;
                }
                if (num6 == 0Rv.A0C) {
                    z3 = true;
                    if (!z2) {
                        z3 = false;
                        num5 = z2 ? num3 : null;
                    }
                } else {
                    z3 = false;
                    if (z2) {
                    }
                }
                if (z3) {
                    if (num3 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    int iIntValue = num3.intValue();
                    if (num4 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    z4 = iIntValue > num4.intValue();
                }
                arrayListA0z.add(A05(r79, c4785Mbc, num5, 0.0f, z4, true));
                Integer num7 = z2 ? num4 : null;
                if (z3) {
                    if (num4 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    int iIntValue2 = num4.intValue();
                    if (num3 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    z5 = iIntValue2 > num3.intValue();
                }
                arrayListA0z.add(A05(r79, c4785Mbc2, num7, AbstractC5346Mmq.A03(r79, MGX.A29), z5, true));
                Long l = c6182N5m.A04;
                if (l != null) {
                    arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0N(r7, AbstractC5346Mmq.A0K(r79, MGX.A27)), 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A05, GqK.A00, MU8.A00("EEEMMMdjmm", l.longValue()), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                }
                if (i < 18k.A0C(list2)) {
                    arrayListA0z.add(new 2IP(AbstractC5346Mmq.A0H(r79, 2H1.A09(2H1.A0F(r7, AbstractC5346Mmq.A0K(r79, MGX.A28)), jA0c), mgy, null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                }
                i = i2;
            }
            r2 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } else {
            C6182N5m c6182N5m2 = this.A01;
            InterfaceC6688NRi interfaceC6688NRi2 = c6182N5m2.A01;
            if (interfaceC6688NRi2 instanceof N5O) {
                MP3 mp5 = ((N5O) interfaceC6688NRi2).A00;
                if (mpw != null) {
                    Integer numValueOf = Integer.valueOf(mpw.A01);
                    Integer numValueOf2 = Integer.valueOf(mpw.A00);
                    C4785Mbc c4785Mbc3 = mp5.A01;
                    C4785Mbc c4785Mbc4 = mp5.A00;
                    csz.A0q(c4785Mbc3, 0);
                    csz.A0q(c4785Mbc4, 1);
                    mp5 = new MP3();
                    mp5.A01 = c4785Mbc3;
                    mp5.A00 = c4785Mbc4;
                    mp5.A03 = numValueOf;
                    mp5.A02 = numValueOf2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                String str = c6182N5m2.A07;
                if (str != null && str.length() > 0) {
                    r20.A00(A06(2ZT.A0J(r79, str, 2132029792)));
                }
                Integer num8 = mp5.A03;
                if (num8 == null || (num = mp5.A02) == null) {
                    MP4 mp6 = this.A01.A00;
                    if (mp6 != null) {
                        List listA0x = Dhk.A0x(mp6.A02, mp6.A00);
                        ArrayList arrayListA0z2 = 001.A0z();
                        Iterator it = listA0x.iterator();
                        while (it.hasNext()) {
                            7Bu.A1A(arrayListA0z2, it);
                        }
                        if (arrayListA0z2.isEmpty()) {
                            strA01 = null;
                        } else {
                            strA01 = 39B.A01(", ", arrayListA0z2);
                        }
                    } else {
                        strA01 = null;
                    }
                    ArrayList arrayListA0z3 = 001.A0z();
                    2JS r55 = 2JS.A04;
                    2JR r56 = 2JR.A08;
                    ArrayList arrayListA0z4 = 001.A0z();
                    arrayListA0z4.add(A03(r79, mp5.A01, null));
                    C6182N5m c6182N5m3 = this.A01;
                    Long l2 = c6182N5m3.A04;
                    2JR r63 = 2JR.A03;
                    ArrayList arrayListA0z5 = 001.A0z();
                    if (l2 != null) {
                        long jLongValue = l2.longValue();
                        String strA02 = MU8.A00("MMMd", jLongValue);
                        MGV mgv = MGV.A02;
                        MGY mgy2 = MGY.A2d;
                        1QN r210 = 1QN.A07;
                        1RT r32 = 1RT.A03;
                        GqK gqK2 = GqK.A00;
                        arrayListA0z5.add(new C3489Ltt(null, null, null, r210, null, r32, mgy2, mgv, gqK2, strA02, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                        c3489Ltt = new C3489Ltt(null, null, ANS.A0P(r7, 2J6.A0O()), r210, null, r32, MGY.A2p, MGV.A05, gqK2, MU8.A00("jmz", jLongValue), null, null, null, null, null, 1, 0, 0, false, false, false, false);
                    } else {
                        String str2 = c6182N5m3.A09;
                        if (str2 != null && str2.length() > 0) {
                            c3489Ltt = new C3489Ltt(TextUtils.TruncateAt.END, null, null, 1QN.A01, null, 1RT.A03, MGY.A2d, MGV.A02, GqK.A00, str2, null, null, null, null, null, 2, 0, 0, false, false, false, false);
                        }
                        arrayListA0z4.add(new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, r55, r63, (5tT) null, (String) null, arrayListA0z5, false));
                        arrayListA0z4.add(A03(r79, mp5.A00, null));
                        arrayListA0z3.add(new 2JV(r7, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r55, r56, (5tT) null, (String) null, arrayListA0z4, false));
                        if (strA01 != null && strA01.length() != 0) {
                            arrayListA0z3.add(new 2IP(AbstractC5346Mmq.A0H(r79, 2H1.A09(ANS.A0P(r7, jA0c2), jA0c), mgy, null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                            arrayListA0z3.add(new C3489Ltt(TextUtils.TruncateAt.END, null, ANS.A0P(r7, jA0c2), 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A05, GqK.A00, strA01, null, null, null, null, null, 2, 0, 0, false, false, false, false));
                        }
                        r2 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                    }
                    arrayListA0z5.add(c3489Ltt);
                    arrayListA0z4.add(new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, r55, r63, (5tT) null, (String) null, arrayListA0z5, false));
                    arrayListA0z4.add(A03(r79, mp5.A00, null));
                    arrayListA0z3.add(new 2JV(r7, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r55, r56, (5tT) null, (String) null, arrayListA0z4, false));
                    if (strA01 != null) {
                        arrayListA0z3.add(new 2IP(AbstractC5346Mmq.A0H(r79, 2H1.A09(ANS.A0P(r7, jA0c2), jA0c), mgy, null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                        arrayListA0z3.add(new C3489Ltt(TextUtils.TruncateAt.END, null, ANS.A0P(r7, jA0c2), 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A05, GqK.A00, strA01, null, null, null, null, null, 2, 0, 0, false, false, false, false));
                    }
                    r2 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                } else {
                    if (mpw == null || (num2 = mpw.A02) == null) {
                        num2 = c6182N5m2.A03;
                        if (mpw != null) {
                            list = mpw.A04;
                            if (list == null) {
                                list = QJa.A00;
                            }
                        } else {
                            list = QJa.A00;
                        }
                    } else {
                        list = mpw.A04;
                        if (list == null) {
                            list = QJa.A00;
                        }
                    }
                    Integer num9 = 0Rv.A0C;
                    boolean z7 = false;
                    if (num2 == num9) {
                        int iIntValue3 = num8.intValue();
                        int iIntValue4 = num.intValue();
                        z7 = iIntValue3 > iIntValue4;
                        z = iIntValue4 > iIntValue3;
                    }
                    C6182N5m c6182N5m4 = this.A01;
                    if (num2 == num9) {
                        Long l3 = c6182N5m4.A04;
                        strA0J = l3 != null ? 2ZT.A0J(r79, MU8.A00("EEEMMMd", l3.longValue()), 2132029803) : 2ZT.A0I(r79, 2132029802);
                    } else {
                        strA0J = c6182N5m4.A09;
                        if (strA0J == null || strA0J.length() <= 0) {
                            strA0J = null;
                        }
                    }
                    ArrayList arrayListA0z6 = 001.A0z();
                    arrayListA0z6.add(A05(r79, mp5.A01, num8, 0.0f, z7, false));
                    for (MPA mpa : list) {
                        if (mpa.A01 == 0Rv.A00) {
                            1Rt r6 = ANS.A0P(r7, 2J6.A0a());
                            C2725LhZ c2725LhZ = new C2725LhZ();
                            c2725LhZ.A01 = mpa;
                            c2725LhZ.A00 = r6;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z6.add(c2725LhZ);
                        }
                    }
                    arrayListA0z6.add(A05(r79, mp5.A00, num, 16.0f, z, false));
                    for (MPA mpa2 : list) {
                        if (mpa2.A01 == 0Rv.A01) {
                            1Rt r0 = ANS.A0P(r7, 2J6.A0a());
                            C2725LhZ c2725LhZ2 = new C2725LhZ();
                            c2725LhZ2.A01 = mpa2;
                            c2725LhZ2.A00 = r0;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z6.add(c2725LhZ2);
                        }
                    }
                    if (strA0J != null && strA0J.length() != 0) {
                        arrayListA0z6.add(new C3489Ltt(TextUtils.TruncateAt.END, null, ANS.A0P(r7, jA0c2), 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A05, GqK.A00, strA0J, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    }
                    r2 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false);
                }
            } else {
                if (!(interfaceC6688NRi2 instanceof N5N)) {
                    throw 18k.A1A();
                }
                C4448MPy c4448MPy3 = ((N5N) interfaceC6688NRi2).A00;
                String strA09 = A08(r79, c4448MPy3.A06, c4448MPy3.A07);
                if (strA09 != null && strA09.length() > 0) {
                    r20.A00(A06(strA09));
                }
                Long l4 = this.A01.A04;
                ArrayList arrayListA0z7 = 001.A0z();
                2JS r48 = 2JS.A07;
                2JR r49 = 2JR.A08;
                ArrayList arrayListA0z8 = 001.A0z();
                arrayListA0z8.add(A03(r79, c4448MPy3.A01, A07(r79, c4448MPy3.A03)));
                C6182N5m c6182N5m5 = this.A01;
                int iIntValue5 = c6182N5m5.A03.intValue();
                if (iIntValue5 == 1) {
                    strA0I = c6182N5m5.A09;
                    if (strA0I == null || strA0I.length() <= 0) {
                        strA0I = null;
                    }
                } else if (iIntValue5 != 2) {
                    if (iIntValue5 != 0 && iIntValue5 != 3) {
                        throw 18k.A1A();
                    }
                    strA0I = null;
                } else {
                    strA0I = 2ZT.A0I(r79, 2132029801);
                }
                2JS r57 = 2JS.A04;
                2JR r58 = 2JR.A03;
                1Rt r51 = 2QL.A0Q(r7, (1S9) null, (Float) null, ANR.A0i(), (Float) null);
                ArrayList arrayListA0z9 = 001.A0z();
                Integer num10 = c4448MPy3.A05;
                Integer num11 = c4448MPy3.A04;
                int iIntValue6 = this.A01.A03.intValue();
                if (iIntValue6 == 1 || iIntValue6 == 2) {
                    if (num10 != null && num11 != null) {
                        strA0y = Fv5.A0y(r79, num10, num11, 2132029800);
                    }
                    MGV mgv2 = MGV.A1X;
                    MGY mgy3 = MGY.A2d;
                    r29 = 1QN.A07;
                    r31 = 1RT.A03;
                    gqK = GqK.A00;
                    arrayListA0z9.add(new C3489Ltt(null, null, null, r29, null, r31, mgy3, mgv2, gqK, strA0y, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    if (strA0I != null && strA0I.length() != 0) {
                        arrayListA0z9.add(new C3489Ltt(TextUtils.TruncateAt.END, null, ANS.A0P(r7, 2J6.A0a()), r29, null, r31, MGY.A2p, MGV.A05, gqK, strA0I, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    }
                    arrayListA0z8.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, r57, r58, (5tT) null, (String) null, arrayListA0z9, false));
                    arrayListA0z8.add(A03(r79, c4448MPy3.A00, A07(r79, c4448MPy3.A02)));
                    arrayListA0z7.add(new 2JV(r7, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r48, r49, (5tT) null, (String) null, arrayListA0z8, false));
                    if (l4 != null) {
                        arrayListA0z7.add(new 2IP(AbstractC5346Mmq.A0H(r79, 2H1.A09(ANS.A0P(r7, jA0c2), jA0c), mgy, null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                        arrayListA0z7.add(new C3489Ltt(TextUtils.TruncateAt.END, null, ANS.A0P(r7, jA0c2), r29, null, r31, MGY.A2p, MGV.A05, gqK, MU8.A00("EEEEMMMMdjmm", l4.longValue()), null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    }
                    r2 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false);
                } else if (iIntValue6 != 0 && iIntValue6 != 3) {
                    throw 18k.A1A();
                }
                strA0y = 2ZT.A0I(r79, 2132029797);
                MGV mgv3 = MGV.A1X;
                MGY mgy4 = MGY.A2d;
                r29 = 1QN.A07;
                r31 = 1RT.A03;
                gqK = GqK.A00;
                arrayListA0z9.add(new C3489Ltt(null, null, null, r29, null, r31, mgy4, mgv3, gqK, strA0y, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                if (strA0I != null) {
                    arrayListA0z9.add(new C3489Ltt(TextUtils.TruncateAt.END, null, ANS.A0P(r7, 2J6.A0a()), r29, null, r31, MGY.A2p, MGV.A05, gqK, strA0I, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                }
                arrayListA0z8.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, r57, r58, (5tT) null, (String) null, arrayListA0z9, false));
                arrayListA0z8.add(A03(r79, c4448MPy3.A00, A07(r79, c4448MPy3.A02)));
                arrayListA0z7.add(new 2JV(r7, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r48, r49, (5tT) null, (String) null, arrayListA0z8, false));
                if (l4 != null) {
                    arrayListA0z7.add(new 2IP(AbstractC5346Mmq.A0H(r79, 2H1.A09(ANS.A0P(r7, jA0c2), jA0c), mgy, null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    arrayListA0z7.add(new C3489Ltt(TextUtils.TruncateAt.END, null, ANS.A0P(r7, jA0c2), r29, null, r31, MGY.A2p, MGV.A05, gqK, MU8.A00("EEEEMMMMdjmm", l4.longValue()), null, null, null, null, null, 1, 0, 0, false, false, false, false));
                }
                r2 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false);
            }
        }
        return new 2IP(r68, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(r2, r20), false);
    }
}
