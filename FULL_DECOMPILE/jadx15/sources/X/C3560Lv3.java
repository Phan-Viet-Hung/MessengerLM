package X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lv3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3560Lv3 extends 1NX {
    public final String A00;
    public final String A01;
    public final java.util.Map A02;
    public final boolean A03;
    public final C5135MhZ A04;
    public final MGY A05;
    public final Function0 A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;

    public C3560Lv3(C5135MhZ c5135MhZ, MGY mgy, String str, String str2, java.util.Map map, Function0 function0, boolean z, boolean z2, boolean z3, boolean z4) {
        csz.A0n(str);
        csz.A0h(map);
        csz.A0l(mgy);
        this.A01 = str;
        this.A06 = function0;
        this.A07 = z;
        this.A00 = str2;
        this.A02 = map;
        this.A03 = z2;
        this.A09 = z3;
        this.A08 = z4;
        this.A05 = mgy;
        this.A04 = c5135MhZ;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[PHI: r1 r8 r9
      0x0020: PHI (r1v6 float) = (r1v0 float), (r1v7 float) binds: [B:53:0x011e, B:12:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x0020: PHI (r8v6 float) = (r8v1 float), (r8v7 float) binds: [B:53:0x011e, B:12:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x0020: PHI (r9v7 float) = (r9v2 float), (r9v8 float) binds: [B:53:0x011e, B:12:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x0024  */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:45:0x0107 A[PHI: r9
      0x0107: PHI (r9v1 float) = (r9v0 float), (r9v9 float) binds: [B:42:0x0100, B:8:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0115  */
    /* JADX WARN: Code duplicated, block: B:52:0x0118 A[PHI: r8 r9
      0x0118: PHI (r8v1 float) = (r8v0 float), (r8v7 float) binds: [B:49:0x0111, B:11:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x0118: PHI (r9v2 float) = (r9v1 float), (r9v8 float) binds: [B:49:0x0111, B:11:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0122 A[PHI: r1 r8 r9
      0x0122: PHI (r1v1 float) = (r1v0 float), (r1v6 float) binds: [B:53:0x011e, B:14:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r8v2 float) = (r8v1 float), (r8v6 float) binds: [B:53:0x011e, B:14:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r9v3 float) = (r9v2 float), (r9v7 float) binds: [B:53:0x011e, B:14:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x012f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0148  */
    /* JADX WARN: Code duplicated, block: B:65:0x018e  */
    private final 2JV A03(65P r45) {
        float fA03;
        MGX mgx;
        float fA04;
        float fA05;
        float fA00;
        20X r6;
        float fFloatValue;
        GradientDrawable gradientDrawableA09;
        int iA03;
        1Rt r2;
        2JS r1;
        ArrayList arrayListA0z;
        MGY mgy;
        TextUtils.TruncateAt truncateAt;
        2Qr r10;
        7HS r9;
        String str;
        Fqo fqoA0G;
        Float f;
        Float f2;
        Float f3;
        Float f4;
        C5135MhZ c5135MhZ = this.A04;
        if (c5135MhZ == null || (f4 = c5135MhZ.A03) == null) {
            fA03 = AbstractC5346Mmq.A03(r45, this.A03 ? MGX.A0Q : MGX.A0W);
            if (c5135MhZ == null) {
                if (this.A03) {
                    mgx = MGX.A0P;
                } else {
                    mgx = MGX.A0U;
                }
                fA04 = AbstractC5346Mmq.A03(r45, mgx);
                if (c5135MhZ == null) {
                    f3 = c5135MhZ.A04;
                    if (f3 == null) {
                        fA05 = f3.floatValue();
                    }
                    f2 = c5135MhZ.A00;
                    if (f2 != null) {
                        fA00 = f2.floatValue();
                    }
                    r6 = 1Rt.A02;
                    1Rt r3 = 2H1.A0t(r6, Fv7.A0w(fA05), Fv7.A0w(fA03), Fv7.A0w(fA04));
                    if (c5135MhZ != null || (f = c5135MhZ.A02) == null) {
                        fFloatValue = 32.0f;
                    } else {
                        fFloatValue = f.floatValue();
                    }
                    1Rt r8 = AbstractC1601L6u.A0T(r3, fFloatValue);
                    int iA06 = AbstractC5346Mmq.A06(r45, this.A05, null);
                    long jA03 = Fv3.A03(fA00);
                    gradientDrawableA09 = Fv3.A09();
                    iA03 = r45.Ctt().A03(AbstractC5346Mmq.A02(r45, MGW.A0W));
                    if (iA03 > 0) {
                        gradientDrawableA09.setStroke(iA03, AbstractC5346Mmq.A06(r45, MGY.A0B, null));
                    }
                    gradientDrawableA09.setShape(0);
                    gradientDrawableA09.setColor(iA06);
                    gradientDrawableA09.setCornerRadius(r45.Fzs(jA03));
                    r2 = 4bK.A01(r45.BMg(), 20Y.A02(gradientDrawableA09, r8), "TRANSITION_ALPHA");
                    if (this.A09) {
                        r2 = r2.A00(2H1.A0B(r6, AbstractC5346Mmq.A08(r45, MGW.A1E)));
                    }
                    2JR r39 = 2JR.A06;
                    r1 = 2JS.A04;
                    1S9 r34 = AbstractC5346Mmq.A0K(r45, MGX.A0T);
                    arrayListA0z = 001.A0z();
                    if (this.A08 && !this.A03) {
                        float fA02 = AbstractC5346Mmq.A02(r45, MGW.A0V);
                        float fA06 = AbstractC5346Mmq.A03(r45, MGX.A0V);
                        r10 = AbstractC1601L6u.A0K();
                        r9 = 7HS.A0V;
                        r10.A04(AbstractC5346Mmq.A0E(r45, r9, null));
                        str = this.A00;
                        if (str != null) {
                            r10.A06(AbstractC5346Mmq.A0E(r45, r9, null));
                        }
                        8f2 r7 = AbstractC1601L6u.A0J(r45);
                        Fv6.A1B(r7, "MetaAIPlannerBadgeComponent", fA02);
                        r7.A1Z(2J8.A02, fA06);
                        r7.A1X(r1);
                        ANS.A1A(r7, r10);
                        if (str != null) {
                            Uri uriA04 = null;
                            try {
                                uriA04 = 09E.A04(str);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            fqoA0G = 8f3.A03(uriA04, this.A02);
                        } else {
                            fqoA0G = AbstractC5346Mmq.A0G(r45, r9, null);
                        }
                        r7.A27(fqoA0G);
                        ANS.A1B(r7, arrayListA0z);
                    }
                    String str2 = this.A01;
                    MGV mgv = MGV.A0P;
                    if (this.A03) {
                        mgy = MGY.A0s;
                        truncateAt = null;
                    } else {
                        mgy = MGY.A0t;
                        truncateAt = TextUtils.TruncateAt.END;
                    }
                    arrayListA0z.add(new C3489Ltt(truncateAt, null, null, 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, str2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    return new 2JV(r2, r34, (1S9) null, (1S9) null, (2JS) null, r1, r39, (5tT) null, (String) null, arrayListA0z, false);
                }
                fA00 = AbstractC5346Mmq.A00(r45, MGT.A0E);
                r6 = 1Rt.A02;
                1Rt r4 = 2H1.A0t(r6, Fv7.A0w(fA05), Fv7.A0w(fA03), Fv7.A0w(fA04));
                if (c5135MhZ != null) {
                    fFloatValue = 32.0f;
                } else {
                    fFloatValue = 32.0f;
                }
                1Rt r11 = AbstractC1601L6u.A0T(r4, fFloatValue);
                int iA07 = AbstractC5346Mmq.A06(r45, this.A05, null);
                long jA04 = Fv3.A03(fA00);
                gradientDrawableA09 = Fv3.A09();
                iA03 = r45.Ctt().A03(AbstractC5346Mmq.A02(r45, MGW.A0W));
                if (iA03 > 0) {
                    gradientDrawableA09.setStroke(iA03, AbstractC5346Mmq.A06(r45, MGY.A0B, null));
                }
                gradientDrawableA09.setShape(0);
                gradientDrawableA09.setColor(iA07);
                gradientDrawableA09.setCornerRadius(r45.Fzs(jA04));
                r2 = 4bK.A01(r45.BMg(), 20Y.A02(gradientDrawableA09, r11), "TRANSITION_ALPHA");
                if (this.A09) {
                    r2 = r2.A00(2H1.A0B(r6, AbstractC5346Mmq.A08(r45, MGW.A1E)));
                }
                2JR r310 = 2JR.A06;
                r1 = 2JS.A04;
                1S9 r35 = AbstractC5346Mmq.A0K(r45, MGX.A0T);
                arrayListA0z = 001.A0z();
                if (this.A08) {
                    float fA07 = AbstractC5346Mmq.A02(r45, MGW.A0V);
                    float fA08 = AbstractC5346Mmq.A03(r45, MGX.A0V);
                    r10 = AbstractC1601L6u.A0K();
                    r9 = 7HS.A0V;
                    r10.A04(AbstractC5346Mmq.A0E(r45, r9, null));
                    str = this.A00;
                    if (str != null) {
                        r10.A06(AbstractC5346Mmq.A0E(r45, r9, null));
                    }
                    8f2 r12 = AbstractC1601L6u.A0J(r45);
                    Fv6.A1B(r12, "MetaAIPlannerBadgeComponent", fA07);
                    r12.A1Z(2J8.A02, fA08);
                    r12.A1X(r1);
                    ANS.A1A(r12, r10);
                    if (str != null) {
                        Uri uriA05 = null;
                        uriA05 = 09E.A04(str);
                        fqoA0G = 8f3.A03(uriA05, this.A02);
                    } else {
                        fqoA0G = AbstractC5346Mmq.A0G(r45, r9, null);
                    }
                    r12.A27(fqoA0G);
                    ANS.A1B(r12, arrayListA0z);
                }
                String str3 = this.A01;
                MGV mgv2 = MGV.A0P;
                if (this.A03) {
                    mgy = MGY.A0s;
                    truncateAt = null;
                } else {
                    mgy = MGY.A0t;
                    truncateAt = TextUtils.TruncateAt.END;
                }
                arrayListA0z.add(new C3489Ltt(truncateAt, null, null, 1QN.A07, null, 1RT.A03, mgy, mgv2, GqK.A00, str3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                return new 2JV(r2, r35, (1S9) null, (1S9) null, (2JS) null, r1, r310, (5tT) null, (String) null, arrayListA0z, false);
            }
            fA05 = AbstractC5346Mmq.A03(r45, MGX.A0X);
            if (c5135MhZ == null) {
                f2 = c5135MhZ.A00;
                if (f2 != null) {
                    fA00 = f2.floatValue();
                } else {
                    fA00 = AbstractC5346Mmq.A00(r45, MGT.A0E);
                }
            } else {
                fA00 = AbstractC5346Mmq.A00(r45, MGT.A0E);
            }
            r6 = 1Rt.A02;
            1Rt r5 = 2H1.A0t(r6, Fv7.A0w(fA05), Fv7.A0w(fA03), Fv7.A0w(fA04));
            if (c5135MhZ != null) {
                fFloatValue = 32.0f;
            } else {
                fFloatValue = 32.0f;
            }
            1Rt r13 = AbstractC1601L6u.A0T(r5, fFloatValue);
            int iA08 = AbstractC5346Mmq.A06(r45, this.A05, null);
            long jA05 = Fv3.A03(fA00);
            gradientDrawableA09 = Fv3.A09();
            iA03 = r45.Ctt().A03(AbstractC5346Mmq.A02(r45, MGW.A0W));
            if (iA03 > 0) {
                gradientDrawableA09.setStroke(iA03, AbstractC5346Mmq.A06(r45, MGY.A0B, null));
            }
            gradientDrawableA09.setShape(0);
            gradientDrawableA09.setColor(iA08);
            gradientDrawableA09.setCornerRadius(r45.Fzs(jA05));
            r2 = 4bK.A01(r45.BMg(), 20Y.A02(gradientDrawableA09, r13), "TRANSITION_ALPHA");
            if (this.A09) {
                r2 = r2.A00(2H1.A0B(r6, AbstractC5346Mmq.A08(r45, MGW.A1E)));
            }
            2JR r311 = 2JR.A06;
            r1 = 2JS.A04;
            1S9 r36 = AbstractC5346Mmq.A0K(r45, MGX.A0T);
            arrayListA0z = 001.A0z();
            if (this.A08) {
                float fA09 = AbstractC5346Mmq.A02(r45, MGW.A0V);
                float fA010 = AbstractC5346Mmq.A03(r45, MGX.A0V);
                r10 = AbstractC1601L6u.A0K();
                r9 = 7HS.A0V;
                r10.A04(AbstractC5346Mmq.A0E(r45, r9, null));
                str = this.A00;
                if (str != null) {
                    r10.A06(AbstractC5346Mmq.A0E(r45, r9, null));
                }
                8f2 r14 = AbstractC1601L6u.A0J(r45);
                Fv6.A1B(r14, "MetaAIPlannerBadgeComponent", fA09);
                r14.A1Z(2J8.A02, fA010);
                r14.A1X(r1);
                ANS.A1A(r14, r10);
                if (str != null) {
                    Uri uriA06 = null;
                    uriA06 = 09E.A04(str);
                    fqoA0G = 8f3.A03(uriA06, this.A02);
                } else {
                    fqoA0G = AbstractC5346Mmq.A0G(r45, r9, null);
                }
                r14.A27(fqoA0G);
                ANS.A1B(r14, arrayListA0z);
            }
            String str4 = this.A01;
            MGV mgv3 = MGV.A0P;
            if (this.A03) {
                mgy = MGY.A0s;
                truncateAt = null;
            } else {
                mgy = MGY.A0t;
                truncateAt = TextUtils.TruncateAt.END;
            }
            arrayListA0z.add(new C3489Ltt(truncateAt, null, null, 1QN.A07, null, 1RT.A03, mgy, mgv3, GqK.A00, str4, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            return new 2JV(r2, r36, (1S9) null, (1S9) null, (2JS) null, r1, r311, (5tT) null, (String) null, arrayListA0z, false);
        }
        fA03 = f4.floatValue();
        Float f5 = c5135MhZ.A01;
        if (f5 == null) {
            if (this.A03) {
                mgx = MGX.A0P;
            } else {
                mgx = MGX.A0U;
            }
            fA04 = AbstractC5346Mmq.A03(r45, mgx);
            if (c5135MhZ == null) {
                fA05 = AbstractC5346Mmq.A03(r45, MGX.A0X);
                if (c5135MhZ == null) {
                    f2 = c5135MhZ.A00;
                    if (f2 != null) {
                        fA00 = f2.floatValue();
                    }
                }
                r6 = 1Rt.A02;
                1Rt r15 = 2H1.A0t(r6, Fv7.A0w(fA05), Fv7.A0w(fA03), Fv7.A0w(fA04));
                if (c5135MhZ != null) {
                    fFloatValue = 32.0f;
                } else {
                    fFloatValue = 32.0f;
                }
                1Rt r16 = AbstractC1601L6u.A0T(r15, fFloatValue);
                int iA09 = AbstractC5346Mmq.A06(r45, this.A05, null);
                long jA06 = Fv3.A03(fA00);
                gradientDrawableA09 = Fv3.A09();
                iA03 = r45.Ctt().A03(AbstractC5346Mmq.A02(r45, MGW.A0W));
                if (iA03 > 0) {
                    gradientDrawableA09.setStroke(iA03, AbstractC5346Mmq.A06(r45, MGY.A0B, null));
                }
                gradientDrawableA09.setShape(0);
                gradientDrawableA09.setColor(iA09);
                gradientDrawableA09.setCornerRadius(r45.Fzs(jA06));
                r2 = 4bK.A01(r45.BMg(), 20Y.A02(gradientDrawableA09, r16), "TRANSITION_ALPHA");
                if (this.A09) {
                    r2 = r2.A00(2H1.A0B(r6, AbstractC5346Mmq.A08(r45, MGW.A1E)));
                }
                2JR r312 = 2JR.A06;
                r1 = 2JS.A04;
                1S9 r37 = AbstractC5346Mmq.A0K(r45, MGX.A0T);
                arrayListA0z = 001.A0z();
                if (this.A08) {
                    float fA011 = AbstractC5346Mmq.A02(r45, MGW.A0V);
                    float fA012 = AbstractC5346Mmq.A03(r45, MGX.A0V);
                    r10 = AbstractC1601L6u.A0K();
                    r9 = 7HS.A0V;
                    r10.A04(AbstractC5346Mmq.A0E(r45, r9, null));
                    str = this.A00;
                    if (str != null) {
                        r10.A06(AbstractC5346Mmq.A0E(r45, r9, null));
                    }
                    8f2 r17 = AbstractC1601L6u.A0J(r45);
                    Fv6.A1B(r17, "MetaAIPlannerBadgeComponent", fA011);
                    r17.A1Z(2J8.A02, fA012);
                    r17.A1X(r1);
                    ANS.A1A(r17, r10);
                    if (str != null) {
                        Uri uriA07 = null;
                        uriA07 = 09E.A04(str);
                        fqoA0G = 8f3.A03(uriA07, this.A02);
                    } else {
                        fqoA0G = AbstractC5346Mmq.A0G(r45, r9, null);
                    }
                    r17.A27(fqoA0G);
                    ANS.A1B(r17, arrayListA0z);
                }
                String str5 = this.A01;
                MGV mgv4 = MGV.A0P;
                if (this.A03) {
                    mgy = MGY.A0s;
                    truncateAt = null;
                } else {
                    mgy = MGY.A0t;
                    truncateAt = TextUtils.TruncateAt.END;
                }
                arrayListA0z.add(new C3489Ltt(truncateAt, null, null, 1QN.A07, null, 1RT.A03, mgy, mgv4, GqK.A00, str5, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                return new 2JV(r2, r37, (1S9) null, (1S9) null, (2JS) null, r1, r312, (5tT) null, (String) null, arrayListA0z, false);
            }
            fA00 = AbstractC5346Mmq.A00(r45, MGT.A0E);
            r6 = 1Rt.A02;
            1Rt r18 = 2H1.A0t(r6, Fv7.A0w(fA05), Fv7.A0w(fA03), Fv7.A0w(fA04));
            if (c5135MhZ != null) {
                fFloatValue = 32.0f;
            } else {
                fFloatValue = 32.0f;
            }
            1Rt r19 = AbstractC1601L6u.A0T(r18, fFloatValue);
            int iA010 = AbstractC5346Mmq.A06(r45, this.A05, null);
            long jA07 = Fv3.A03(fA00);
            gradientDrawableA09 = Fv3.A09();
            iA03 = r45.Ctt().A03(AbstractC5346Mmq.A02(r45, MGW.A0W));
            if (iA03 > 0) {
                gradientDrawableA09.setStroke(iA03, AbstractC5346Mmq.A06(r45, MGY.A0B, null));
            }
            gradientDrawableA09.setShape(0);
            gradientDrawableA09.setColor(iA010);
            gradientDrawableA09.setCornerRadius(r45.Fzs(jA07));
            r2 = 4bK.A01(r45.BMg(), 20Y.A02(gradientDrawableA09, r19), "TRANSITION_ALPHA");
            if (this.A09) {
                r2 = r2.A00(2H1.A0B(r6, AbstractC5346Mmq.A08(r45, MGW.A1E)));
            }
            2JR r313 = 2JR.A06;
            r1 = 2JS.A04;
            1S9 r38 = AbstractC5346Mmq.A0K(r45, MGX.A0T);
            arrayListA0z = 001.A0z();
            if (this.A08) {
                float fA013 = AbstractC5346Mmq.A02(r45, MGW.A0V);
                float fA014 = AbstractC5346Mmq.A03(r45, MGX.A0V);
                r10 = AbstractC1601L6u.A0K();
                r9 = 7HS.A0V;
                r10.A04(AbstractC5346Mmq.A0E(r45, r9, null));
                str = this.A00;
                if (str != null) {
                    r10.A06(AbstractC5346Mmq.A0E(r45, r9, null));
                }
                8f2 r110 = AbstractC1601L6u.A0J(r45);
                Fv6.A1B(r110, "MetaAIPlannerBadgeComponent", fA013);
                r110.A1Z(2J8.A02, fA014);
                r110.A1X(r1);
                ANS.A1A(r110, r10);
                if (str != null) {
                    Uri uriA08 = null;
                    uriA08 = 09E.A04(str);
                    fqoA0G = 8f3.A03(uriA08, this.A02);
                } else {
                    fqoA0G = AbstractC5346Mmq.A0G(r45, r9, null);
                }
                r110.A27(fqoA0G);
                ANS.A1B(r110, arrayListA0z);
            }
            String str6 = this.A01;
            MGV mgv5 = MGV.A0P;
            if (this.A03) {
                mgy = MGY.A0s;
                truncateAt = null;
            } else {
                mgy = MGY.A0t;
                truncateAt = TextUtils.TruncateAt.END;
            }
            arrayListA0z.add(new C3489Ltt(truncateAt, null, null, 1QN.A07, null, 1RT.A03, mgy, mgv5, GqK.A00, str6, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            return new 2JV(r2, r38, (1S9) null, (1S9) null, (2JS) null, r1, r313, (5tT) null, (String) null, arrayListA0z, false);
        }
        fA04 = f5.floatValue();
        f3 = c5135MhZ.A04;
        if (f3 == null) {
            fA05 = AbstractC5346Mmq.A03(r45, MGX.A0X);
            if (c5135MhZ == null) {
                fA00 = AbstractC5346Mmq.A00(r45, MGT.A0E);
            }
            r6 = 1Rt.A02;
            1Rt r111 = 2H1.A0t(r6, Fv7.A0w(fA05), Fv7.A0w(fA03), Fv7.A0w(fA04));
            if (c5135MhZ != null) {
                fFloatValue = 32.0f;
            } else {
                fFloatValue = 32.0f;
            }
            1Rt r112 = AbstractC1601L6u.A0T(r111, fFloatValue);
            int iA011 = AbstractC5346Mmq.A06(r45, this.A05, null);
            long jA08 = Fv3.A03(fA00);
            gradientDrawableA09 = Fv3.A09();
            iA03 = r45.Ctt().A03(AbstractC5346Mmq.A02(r45, MGW.A0W));
            if (iA03 > 0) {
                gradientDrawableA09.setStroke(iA03, AbstractC5346Mmq.A06(r45, MGY.A0B, null));
            }
            gradientDrawableA09.setShape(0);
            gradientDrawableA09.setColor(iA011);
            gradientDrawableA09.setCornerRadius(r45.Fzs(jA08));
            r2 = 4bK.A01(r45.BMg(), 20Y.A02(gradientDrawableA09, r112), "TRANSITION_ALPHA");
            if (this.A09) {
                r2 = r2.A00(2H1.A0B(r6, AbstractC5346Mmq.A08(r45, MGW.A1E)));
            }
            2JR r314 = 2JR.A06;
            r1 = 2JS.A04;
            1S9 r315 = AbstractC5346Mmq.A0K(r45, MGX.A0T);
            arrayListA0z = 001.A0z();
            if (this.A08) {
                float fA015 = AbstractC5346Mmq.A02(r45, MGW.A0V);
                float fA016 = AbstractC5346Mmq.A03(r45, MGX.A0V);
                r10 = AbstractC1601L6u.A0K();
                r9 = 7HS.A0V;
                r10.A04(AbstractC5346Mmq.A0E(r45, r9, null));
                str = this.A00;
                if (str != null) {
                    r10.A06(AbstractC5346Mmq.A0E(r45, r9, null));
                }
                8f2 r113 = AbstractC1601L6u.A0J(r45);
                Fv6.A1B(r113, "MetaAIPlannerBadgeComponent", fA015);
                r113.A1Z(2J8.A02, fA016);
                r113.A1X(r1);
                ANS.A1A(r113, r10);
                if (str != null) {
                    Uri uriA09 = null;
                    uriA09 = 09E.A04(str);
                    fqoA0G = 8f3.A03(uriA09, this.A02);
                } else {
                    fqoA0G = AbstractC5346Mmq.A0G(r45, r9, null);
                }
                r113.A27(fqoA0G);
                ANS.A1B(r113, arrayListA0z);
            }
            String str7 = this.A01;
            MGV mgv6 = MGV.A0P;
            if (this.A03) {
                mgy = MGY.A0s;
                truncateAt = null;
            } else {
                mgy = MGY.A0t;
                truncateAt = TextUtils.TruncateAt.END;
            }
            arrayListA0z.add(new C3489Ltt(truncateAt, null, null, 1QN.A07, null, 1RT.A03, mgy, mgv6, GqK.A00, str7, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            return new 2JV(r2, r315, (1S9) null, (1S9) null, (2JS) null, r1, r314, (5tT) null, (String) null, arrayListA0z, false);
        }
        fA05 = f3.floatValue();
        f2 = c5135MhZ.A00;
        if (f2 != null) {
            fA00 = f2.floatValue();
        } else {
            fA00 = AbstractC5346Mmq.A00(r45, MGT.A0E);
        }
        r6 = 1Rt.A02;
        1Rt r114 = 2H1.A0t(r6, Fv7.A0w(fA05), Fv7.A0w(fA03), Fv7.A0w(fA04));
        if (c5135MhZ != null) {
            fFloatValue = 32.0f;
        } else {
            fFloatValue = 32.0f;
        }
        1Rt r115 = AbstractC1601L6u.A0T(r114, fFloatValue);
        int iA012 = AbstractC5346Mmq.A06(r45, this.A05, null);
        long jA09 = Fv3.A03(fA00);
        gradientDrawableA09 = Fv3.A09();
        iA03 = r45.Ctt().A03(AbstractC5346Mmq.A02(r45, MGW.A0W));
        if (iA03 > 0) {
            gradientDrawableA09.setStroke(iA03, AbstractC5346Mmq.A06(r45, MGY.A0B, null));
        }
        gradientDrawableA09.setShape(0);
        gradientDrawableA09.setColor(iA012);
        gradientDrawableA09.setCornerRadius(r45.Fzs(jA09));
        r2 = 4bK.A01(r45.BMg(), 20Y.A02(gradientDrawableA09, r115), "TRANSITION_ALPHA");
        if (this.A09) {
            r2 = r2.A00(2H1.A0B(r6, AbstractC5346Mmq.A08(r45, MGW.A1E)));
        }
        2JR r316 = 2JR.A06;
        r1 = 2JS.A04;
        1S9 r317 = AbstractC5346Mmq.A0K(r45, MGX.A0T);
        arrayListA0z = 001.A0z();
        if (this.A08) {
            float fA017 = AbstractC5346Mmq.A02(r45, MGW.A0V);
            float fA018 = AbstractC5346Mmq.A03(r45, MGX.A0V);
            r10 = AbstractC1601L6u.A0K();
            r9 = 7HS.A0V;
            r10.A04(AbstractC5346Mmq.A0E(r45, r9, null));
            str = this.A00;
            if (str != null) {
                r10.A06(AbstractC5346Mmq.A0E(r45, r9, null));
            }
            8f2 r116 = AbstractC1601L6u.A0J(r45);
            Fv6.A1B(r116, "MetaAIPlannerBadgeComponent", fA017);
            r116.A1Z(2J8.A02, fA018);
            r116.A1X(r1);
            ANS.A1A(r116, r10);
            if (str != null) {
                Uri uriA010 = null;
                uriA010 = 09E.A04(str);
                fqoA0G = 8f3.A03(uriA010, this.A02);
            } else {
                fqoA0G = AbstractC5346Mmq.A0G(r45, r9, null);
            }
            r116.A27(fqoA0G);
            ANS.A1B(r116, arrayListA0z);
        }
        String str8 = this.A01;
        MGV mgv7 = MGV.A0P;
        if (this.A03) {
            mgy = MGY.A0s;
            truncateAt = null;
        } else {
            mgy = MGY.A0t;
            truncateAt = TextUtils.TruncateAt.END;
        }
        arrayListA0z.add(new C3489Ltt(truncateAt, null, null, 1QN.A07, null, 1RT.A03, mgy, mgv7, GqK.A00, str8, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        return new 2JV(r2, r317, (1S9) null, (1S9) null, (2JS) null, r1, r316, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r5) {
        csz.A0q(r5, 0);
        r5.A09(-1896819150, 0);
        try {
            2mN r2 = Fv3.A0X("TRANSITION_ALPHA");
            Fv6.A1G(r2, 2ae.A00);
            Fv3.A1F(new AccelerateDecelerateInterpolator(), r2, 350);
            2mc.A00(r5, r2);
            r5.A07();
            Function0 function0 = this.A06;
            return (function0 == null || !this.A07) ? A03(r5) : MU6.A00(A03(r5), this.A01, function0, null);
        } catch (Throwable th) {
            r5.A07();
            throw th;
        }
    }
}
