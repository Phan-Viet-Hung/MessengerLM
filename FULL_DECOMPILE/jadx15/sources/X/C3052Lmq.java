package X;

import android.content.res.Resources;
import java.util.ArrayList;
import java.util.Locale;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lmq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3052Lmq extends 1NX {
    public Integer A00;
    public Long A01;
    public Long A02;
    public Long A03;
    public Locale A04;
    public boolean A05;
    public boolean A06;

    /* JADX WARN: Code duplicated, block: B:15:0x006e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0077  */
    /* JADX WARN: Code duplicated, block: B:20:0x0088  */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX WARN: Code duplicated, block: B:46:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x013b  */
    /* JADX WARN: Code duplicated, block: B:55:0x017a A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:15:0x006e, please report this as an issue */
    public 1Jx render(2Gk r41) {
        long jLongValue;
        Integer num;
        boolean z;
        Long l;
        String strA15;
        20X r11;
        ArrayList arrayListA0z;
        ArrayList arrayListA0z2;
        long j;
        int i;
        int i2;
        String strA0i;
        String strA0o = null;
        String strA0o2 = null;
        csz.A0q(r41, 0);
        r41.A09(1639845948, 0);
        try {
            int iA00 = AbstractC5293Mln.A00(r41, MCS.ICON_SECONDARY);
            r41.A09(1639845949, 0);
            6W6 r2 = 6W6.A02;
            4z0 r1 = AbstractC4597MVw.A01;
            NTV ntv = (NTV) AbstractC1601L6u.A0y(r41, r1);
            csz.A0q(ntv, 2);
            long jA03 = Fv3.A03(ntv.FuT(r2));
            r41.A07();
            r41.A09(1639845950, 0);
            csz.A0q((NTV) AbstractC1601L6u.A0y(r41, r1), 2);
            r41.A07();
            long jA07 = 2J6.A07();
            Long l2 = this.A02;
            Long l3 = this.A01;
            Resources resourcesA08 = Fv7.A08(r41);
            long jA08 = 002.A08();
            if (l2 != null) {
                jLongValue = l2.longValue();
                if (jLongValue > jA08) {
                    num = 0Rv.A00;
                } else if (l3 != null) {
                    jLongValue = l3.longValue();
                    if (jLongValue > jA08) {
                        num = 0Rv.A01;
                    }
                    r41.A09(1639845951, 0);
                    l = this.A03;
                    Locale locale = this.A04;
                    strA15 = AbstractC1602L6v.A15(r41, C1664L9f.A03(r41, this, 108), new Object[]{l, false, locale});
                    if (strA15 != null) {
                        strA15 = null;
                    } else if (this.A06) {
                        strA15 = 2ZT.A0J(r41, strA15, 2132019143);
                    }
                    r41.A09(1639845952, 0);
                    2Gp.A00(r41, L7G.A03(this, 102), new Object[]{null, locale});
                    r41.A07();
                    2JS r23 = 2JS.A04;
                    2JR r35 = 2JR.A08;
                    r11 = 1Rt.A02;
                    1Rt r29 = 2H1.A0U(r11, Fv5.A0l());
                    arrayListA0z = 001.A0z();
                    arrayListA0z2 = 001.A0z();
                    if (l != null) {
                        arrayListA0z2.add(C5136Mhb.A00(MWB.A08, 0Rv.A00, iA00, jA03));
                        Integer num2 = this.A00;
                        MCS mcs = MCS.TEXT_SECONDARY;
                        1Rt r0 = Fv6.A0V(r11, jA07);
                        csz.A0q(r0, 0);
                        arrayListA0z2.add(AbstractC5293Mln.A03(r0, mcs, strA15, num2));
                    }
                    arrayListA0z.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r23, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    if (this.A05 && z) {
                        arrayListA0z.add(AbstractC5293Mln.A03(2Jv.A07(r11, strA0o), MCS.TEXT_SECONDARY, strA0o2, this.A00));
                    }
                    return new 2JV(r29, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r23, r35, (5tT) null, (String) null, arrayListA0z, false);
                }
                j = jLongValue - jA08;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (j >= 60) {
                    int i3 = num.intValue() != 0 ? 2132019085 : 2132019084;
                    strA0o2 = HqD.A0o(resourcesA08, Mm1.A01(resourcesA08, j), i3);
                    if (j < 0) {
                        j = -j;
                    }
                    if (j < 60) {
                        strA0i = 18l.A0i(resourcesA08, 2132019201);
                    } else {
                        if (j < 3600) {
                            i = (int) (j / 60);
                            i2 = 2131886528;
                        } else if (j < 86400) {
                            i = (int) (j / 3600);
                            i2 = 2131886527;
                        } else if (j < 604800) {
                            i = (int) (j / 86400);
                            i2 = 2131886526;
                        } else {
                            i = (int) (j / 604800);
                            i2 = 2131886531;
                        }
                        strA0i = 4HX.A0i(resourcesA08, i, i2);
                        csz.A0p(strA0i);
                    }
                    strA0o = HqD.A0o(resourcesA08, strA0i, i3);
                    z = true;
                }
                r41.A09(1639845951, 0);
                l = this.A03;
                Locale locale2 = this.A04;
                strA15 = AbstractC1602L6v.A15(r41, C1664L9f.A03(r41, this, 108), new Object[]{l, false, locale2});
                if (strA15 != null) {
                    strA15 = null;
                } else if (this.A06) {
                    strA15 = 2ZT.A0J(r41, strA15, 2132019143);
                }
                r41.A09(1639845952, 0);
                2Gp.A00(r41, L7G.A03(this, 102), new Object[]{null, locale2});
                r41.A07();
                2JS r24 = 2JS.A04;
                2JR r36 = 2JR.A08;
                r11 = 1Rt.A02;
                1Rt r210 = 2H1.A0U(r11, Fv5.A0l());
                arrayListA0z = 001.A0z();
                arrayListA0z2 = 001.A0z();
                if (l != null) {
                    arrayListA0z2.add(C5136Mhb.A00(MWB.A08, 0Rv.A00, iA00, jA03));
                    Integer num3 = this.A00;
                    MCS mcs2 = MCS.TEXT_SECONDARY;
                    1Rt r3 = Fv6.A0V(r11, jA07);
                    csz.A0q(r3, 0);
                    arrayListA0z2.add(AbstractC5293Mln.A03(r3, mcs2, strA15, num3));
                }
                arrayListA0z.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r24, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                if (this.A05) {
                    arrayListA0z.add(AbstractC5293Mln.A03(2Jv.A07(r11, strA0o), MCS.TEXT_SECONDARY, strA0o2, this.A00));
                }
                return new 2JV(r210, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r24, r36, (5tT) null, (String) null, arrayListA0z, false);
            }
            if (l3 != null) {
                jLongValue = l3.longValue();
                if (jLongValue > jA08) {
                    num = 0Rv.A01;
                    j = jLongValue - jA08;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (j >= 60) {
                        if (num.intValue() != 0) {
                        }
                        strA0o2 = HqD.A0o(resourcesA08, Mm1.A01(resourcesA08, j), i3);
                        if (j < 0) {
                            j = -j;
                        }
                        if (j < 60) {
                            strA0i = 18l.A0i(resourcesA08, 2132019201);
                        } else {
                            if (j < 3600) {
                                i = (int) (j / 60);
                                i2 = 2131886528;
                            } else if (j < 86400) {
                                i = (int) (j / 3600);
                                i2 = 2131886527;
                            } else if (j < 604800) {
                                i = (int) (j / 86400);
                                i2 = 2131886526;
                            } else {
                                i = (int) (j / 604800);
                                i2 = 2131886531;
                            }
                            strA0i = 4HX.A0i(resourcesA08, i, i2);
                            csz.A0p(strA0i);
                        }
                        strA0o = HqD.A0o(resourcesA08, strA0i, i3);
                        z = true;
                    }
                }
                r41.A09(1639845951, 0);
                l = this.A03;
                Locale locale3 = this.A04;
                strA15 = AbstractC1602L6v.A15(r41, C1664L9f.A03(r41, this, 108), new Object[]{l, false, locale3});
                if (strA15 != null) {
                    strA15 = null;
                } else if (this.A06) {
                    strA15 = 2ZT.A0J(r41, strA15, 2132019143);
                }
                r41.A09(1639845952, 0);
                2Gp.A00(r41, L7G.A03(this, 102), new Object[]{null, locale3});
                r41.A07();
                2JS r25 = 2JS.A04;
                2JR r37 = 2JR.A08;
                r11 = 1Rt.A02;
                1Rt r211 = 2H1.A0U(r11, Fv5.A0l());
                arrayListA0z = 001.A0z();
                arrayListA0z2 = 001.A0z();
                if (l != null) {
                    arrayListA0z2.add(C5136Mhb.A00(MWB.A08, 0Rv.A00, iA00, jA03));
                    Integer num4 = this.A00;
                    MCS mcs3 = MCS.TEXT_SECONDARY;
                    1Rt r4 = Fv6.A0V(r11, jA07);
                    csz.A0q(r4, 0);
                    arrayListA0z2.add(AbstractC5293Mln.A03(r4, mcs3, strA15, num4));
                }
                arrayListA0z.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r25, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                if (this.A05) {
                    arrayListA0z.add(AbstractC5293Mln.A03(2Jv.A07(r11, strA0o), MCS.TEXT_SECONDARY, strA0o2, this.A00));
                }
                return new 2JV(r211, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r25, r37, (5tT) null, (String) null, arrayListA0z, false);
            }
            z = false;
            r41.A09(1639845951, 0);
            l = this.A03;
            Locale locale4 = this.A04;
            strA15 = AbstractC1602L6v.A15(r41, C1664L9f.A03(r41, this, 108), new Object[]{l, false, locale4});
            if (strA15 != null) {
                strA15 = null;
            } else if (this.A06) {
                strA15 = 2ZT.A0J(r41, strA15, 2132019143);
            }
            r41.A09(1639845952, 0);
            2Gp.A00(r41, L7G.A03(this, 102), new Object[]{null, locale4});
            r41.A07();
            2JS r26 = 2JS.A04;
            2JR r38 = 2JR.A08;
            r11 = 1Rt.A02;
            1Rt r212 = 2H1.A0U(r11, Fv5.A0l());
            arrayListA0z = 001.A0z();
            arrayListA0z2 = 001.A0z();
            if (l != null) {
                arrayListA0z2.add(C5136Mhb.A00(MWB.A08, 0Rv.A00, iA00, jA03));
                Integer num5 = this.A00;
                MCS mcs4 = MCS.TEXT_SECONDARY;
                1Rt r5 = Fv6.A0V(r11, jA07);
                csz.A0q(r5, 0);
                arrayListA0z2.add(AbstractC5293Mln.A03(r5, mcs4, strA15, num5));
            }
            arrayListA0z.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r26, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (this.A05) {
                arrayListA0z.add(AbstractC5293Mln.A03(2Jv.A07(r11, strA0o), MCS.TEXT_SECONDARY, strA0o2, this.A00));
            }
            return new 2JV(r212, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r26, r38, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r41.A07();
            throw th;
        }
    }
}
