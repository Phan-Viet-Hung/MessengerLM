package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.models.shared.MentionData;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.presence.status.data.model.StatusElementType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LwK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3638LwK extends 1NX {
    public static final A0z A0J;
    public static final List A0K;
    public static final List A0L;
    public static final List A0M;
    public static final 0V3 A0N;
    public static final 0V3 A0O;
    public final float A00;
    public final int A01;
    public final FbUserSession A02;
    public final 20V A03;
    public final C2474Lci A04;
    public final MigColorScheme A05;
    public final MDN A06;
    public final Float A07;
    public final Float A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final StatusElementModel A0G;
    public final boolean A0H;
    public final boolean A0I;

    static {
        A0z a0z = new A0z();
        A0J = a0z;
        A0L = Arrays.asList(new 3iL(2132036548, 1, true), new 3iL(2132038429, 1, true), new 3iL(2132038440, 1, false), new 3iL(2132038434, 2, false), new 3iL(2132038432, 2, false));
        A0K = Arrays.asList(new 3iL(2132036548, 1, true), new 3iL(2132038429, 1, true), new 3iL(2132038434, 2, false), new 3iL(2132038432, 2, false), new 3iL(2132038435, 2, false), new 3iL(2132038431, 2, false), new 3iL(2132038430, 2, false), new 3iL(2132038428, 2, false), new 3iL(2132038437, 2, false), new 3iL(2132038433, 2, false), new 3iL(2132038438, 2, false));
        NIY niyA13 = AbstractC1600L6t.A13(a0z, 17);
        C4316MKn c4316MKn = new C4316MKn();
        c4316MKn.A01 = 2132038439;
        c4316MKn.A00 = 2;
        c4316MKn.A02 = niyA13;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        NIY niyA14 = AbstractC1600L6t.A13(a0z, 18);
        C4316MKn c4316MKn2 = new C4316MKn();
        c4316MKn2.A01 = 2132038436;
        c4316MKn2.A00 = 2;
        c4316MKn2.A02 = niyA14;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0M = Arrays.asList(c4316MKn, c4316MKn2);
        A0N = 0Uz.A01(L75.A04(124));
        A0O = 0Uz.A01(new QJN(42));
    }

    public C3638LwK(FbUserSession fbUserSession, 20V r3, C2474Lci c2474Lci, MigColorScheme migColorScheme, MDN mdn, StatusElementModel statusElementModel, Float f, Float f2, String str, float f3, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        csz.A0n(fbUserSession);
        csz.A0o(migColorScheme);
        this.A02 = fbUserSession;
        this.A05 = migColorScheme;
        this.A0G = statusElementModel;
        this.A0H = z;
        this.A0I = z2;
        this.A0A = z3;
        this.A09 = str;
        this.A01 = i;
        this.A0B = z4;
        this.A00 = f3;
        this.A0E = z5;
        this.A03 = r3;
        this.A07 = f;
        this.A08 = f2;
        this.A0D = z6;
        this.A0C = z7;
        this.A0F = z8;
        this.A04 = c2474Lci;
        this.A06 = mdn;
    }

    private final 1NX A03(1Jx r26, 65P r27, StatusElementModel statusElementModel, String str, float f) {
        if (!this.A0F) {
            1Rt r0 = C3601Lvi.A0C;
            return new C3601Lvi(this.A02, this.A05, this.A06, EnumC4146MDp.A02, null, null, null, null, null, L89.A00(r26, this, r27, 49), false, true);
        }
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A05;
        Integer num = 0Rv.A01;
        boolean z = this.A0I;
        1Rt r6 = 1Rt.A02;
        if (z) {
            r6 = 2H1.A0B(r6, 2ZT.A0C(r27, 2Q3.A05(Fv3.A05(r27)) ? 2132410672 : 2132410383));
        }
        1Rt r1 = 4an.A0E;
        return new 4an(fbUserSession, r6, migColorScheme, (5LN) null, (NoteBubbleStyle) null, (2JS) null, (2JR) null, false, num, (Long) null, L89.A00(r26, this, r27, 48), new Fge(this, r27, statusElementModel, str, f, 0), false, false);
    }

    private final 1Rt A04(65P r8) {
        Context contextA05 = Fv3.A05(r8);
        boolean zA05 = 2Q3.A05(contextA05);
        float f = zA05 ? -4.0f : -14.0f;
        float fA00 = 2oR.A00(contextA05, this.A02);
        1Rt r2 = 20Y.A0c(2QL.A0J(2QL.A06(2H1.A0B(1Rt.A02, 2ZT.A0C(r8, zA05 ? 2132410672 : 2132410383))), 1S9.A05(-8.0f), 1S9.A06(2oR.A02(r8, f, fA00))), false);
        return !zA05 ? 2H1.A09(r2, 2oR.A01(r8, fA00)) : r2;
    }

    private final 5bU A05(1Jx r13, 65P r14, float f, boolean z, boolean z2, boolean z3) {
        long jA07;
        20X r0;
        if (this.A0F && this.A0I) {
            return new 2JV(z3 ? A04(r14) : 1Rt.A02, (1S9) null, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(r13), false);
        }
        if (this.A0I) {
            1Rt r5 = AbstractC1600L6t.A0S();
            long jA0c = 2J6.A0c(50.0f);
            if (z2) {
                jA07 = 2J6.A0c(-16.0f);
            } else {
                jA07 = ANS.A07();
                if (z) {
                    r0 = 2QL.A0H(r5, 1S9.A06(jA07), 1S9.A06(jA0c));
                }
            }
            r0 = 2QL.A0L(r5, 1S9.A06(jA07), 1S9.A06(jA07), 1S9.A06(jA0c));
        } else {
            r0 = 1Rt.A02;
        }
        return new 2IP(20Y.A0D(r0, f), (1S9) null, (1S9) null, (2JS) null, z ? 2JS.A06 : 2JS.A04, (2JR) null, (5tT) null, (String) null, 18l.A0w(r13), false);
    }

    /* JADX WARN: Code duplicated, block: B:138:0x033a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x008c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    /* JADX WARN: Code duplicated, block: B:25:0x0097  */
    /* JADX WARN: Code duplicated, block: B:28:0x00af  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3 A[PHI: r27
      0x00c3: PHI (r27v12 java.lang.Integer) = (r27v10 java.lang.Integer), (r27v13 java.lang.Integer) binds: [B:38:0x00e8, B:32:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0183 A[PHI: r11
      0x0183: PHI (r11v6 java.lang.String) = (r11v3 java.lang.String), (r11v7 java.lang.String) binds: [B:74:0x0181, B:92:0x01c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x0187  */
    /* JADX WARN: Code duplicated, block: B:79:0x018d  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ae  */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x008c, please report this as an issue */
    public static final 5bU A06(65P r76, 2tQ r77, C3638LwK c3638LwK, boolean z) {
        CharSequence charSequenceA08;
        1Jx r45;
        CharSequence charSequence;
        List<MentionData> list;
        2QO r1;
        boolean z2;
        float fFloatValue;
        Float f;
        String strA0j;
        String str;
        StringBuilder sbA0u;
        int i;
        20X r7;
        MigColorScheme migColorScheme;
        float fFloatValue2;
        Float f2;
        float fFloatValue3;
        1Jx r3;
        String str2;
        float f3;
        Integer numValueOf;
        1NX c3601Lvi;
        StatusElementModel statusElementModel = c3638LwK.A0G;
        if (statusElementModel == null) {
            if (c3638LwK.A0H) {
                String strA0i = c3638LwK.A09;
                boolean zA1U = 001.A1U(strA0i);
                Resources resourcesA0A = 18l.A0A(Fv3.A05(r76));
                if (strA0i == null) {
                    strA0i = 18l.A0i(resourcesA0A, 2132036548);
                }
                if (!zA1U) {
                    i = c3638LwK.A01;
                    if (!c3638LwK.A0B) {
                        r7 = 2H1.A0B(1Rt.A02, 2J6.A0c(80.0f));
                    }
                    migColorScheme = c3638LwK.A05;
                    20V r4 = c3638LwK.A03;
                    2QF r24 = 2QF.A0D;
                    2Qs r22 = 2Qs.A02;
                    Float f4 = c3638LwK.A07;
                    fFloatValue2 = f4 != null ? f4.floatValue() : 4.0f;
                    1S9 r6 = Fv7.A0w(fFloatValue2);
                    f2 = c3638LwK.A08;
                    if (f2 != null) {
                        fFloatValue3 = f2.floatValue();
                    } else {
                        fFloatValue3 = 4.0f;
                    }
                    str2 = null;
                    r3 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0m(r7, r6, Fv7.A0w(fFloatValue3)), r22, 2QN.A04, r24, (5Dq) null, r4, migColorScheme, (4Yd) null, (4Yc) null, strA0i, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, i, 0, -1, true, false, true, false, false, false, false);
                    if (zA1U) {
                        f3 = c3638LwK.A0A ? 4.0f : 0.0f;
                    }
                    if (c3638LwK.A0F) {
                        c3601Lvi = c3638LwK.A03(r3, r76, null, strA0i, fFloatValue2);
                    } else {
                        FbUserSession fbUserSession = c3638LwK.A02;
                        MDN mdn = c3638LwK.A06;
                        EnumC4146MDp enumC4146MDp = EnumC4146MDp.A02;
                        if (zA1U && c3638LwK.A0C) {
                            numValueOf = Integer.valueOf(migColorScheme.C41());
                        } else {
                            numValueOf = null;
                            if (!zA1U) {
                            }
                            1Rt r2 = C3601Lvi.A0C;
                            c3601Lvi = new C3601Lvi(fbUserSession, migColorScheme, mdn, enumC4146MDp, null, numValueOf, str2, null, null, L89.A00(r3, c3638LwK, r76, 50), false, true);
                        }
                        if (c3638LwK.A0C) {
                            str2 = "status_entrypoint_placeholder";
                        }
                        1Rt r5 = C3601Lvi.A0C;
                        c3601Lvi = new C3601Lvi(fbUserSession, migColorScheme, mdn, enumC4146MDp, null, numValueOf, str2, null, null, L89.A00(r3, c3638LwK, r76, 50), false, true);
                    }
                    return c3638LwK.A05(c3601Lvi, r76, f3, false, true, true);
                }
                i = 1;
                r7 = 1Rt.A02;
                migColorScheme = c3638LwK.A05;
                20V r8 = c3638LwK.A03;
                2QF r25 = 2QF.A0D;
                2Qs r23 = 2Qs.A02;
                Float f5 = c3638LwK.A07;
                if (f5 != null) {
                }
                1S9 r9 = Fv7.A0w(fFloatValue2);
                f2 = c3638LwK.A08;
                if (f2 != null) {
                    fFloatValue3 = f2.floatValue();
                } else {
                    fFloatValue3 = 4.0f;
                }
                str2 = null;
                r3 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A0m(r7, r9, Fv7.A0w(fFloatValue3)), r23, 2QN.A04, r25, (5Dq) null, r8, migColorScheme, (4Yd) null, (4Yc) null, strA0i, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, i, 0, -1, true, false, true, false, false, false, false);
                if (zA1U) {
                    if (c3638LwK.A0A) {
                    }
                }
                if (c3638LwK.A0F) {
                    c3601Lvi = c3638LwK.A03(r3, r76, null, strA0i, fFloatValue2);
                } else {
                    FbUserSession fbUserSession2 = c3638LwK.A02;
                    MDN mdn2 = c3638LwK.A06;
                    EnumC4146MDp enumC4146MDp2 = EnumC4146MDp.A02;
                    if (zA1U) {
                        numValueOf = null;
                        if (!zA1U) {
                            if (c3638LwK.A0C) {
                                str2 = "status_entrypoint_placeholder";
                            }
                        }
                    } else {
                        numValueOf = null;
                        if (!zA1U) {
                            if (c3638LwK.A0C) {
                                str2 = "status_entrypoint_placeholder";
                            }
                        }
                    }
                    1Rt r10 = C3601Lvi.A0C;
                    c3601Lvi = new C3601Lvi(fbUserSession2, migColorScheme, mdn2, enumC4146MDp2, null, numValueOf, str2, null, null, L89.A00(r3, c3638LwK, r76, 50), false, true);
                }
                return c3638LwK.A05(c3601Lvi, r76, f3, false, true, true);
            }
        } else if (A0z.A00(statusElementModel)) {
            boolean z3 = statusElementModel instanceof StatusElementModel.StatusPhotoElementModel;
            if (z3) {
                StatusElementModel.StatusPhotoElementModel statusPhotoElementModel = (StatusElementModel.StatusPhotoElementModel) statusElementModel;
                C2474Lci c2474Lci = c3638LwK.A04;
                if (c2474Lci == null) {
                    c2474Lci = c3638LwK.A0F ? C2474Lci.A03 : C2474Lci.A04;
                }
                1Rt r17 = 2H1.A0W(1Rt.A02, Fv7.A0w(c2474Lci.A01));
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(new C3591LvY(c3638LwK.A02, statusPhotoElementModel, null, c2474Lci.A02, c2474Lci.A00, 1.0f));
                r45 = new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            } else if (statusElementModel instanceof StatusElementModel.StatusGifElementModel) {
                StatusElementModel.StatusGifElementModel statusGifElementModel = (StatusElementModel.StatusGifElementModel) statusElementModel;
                C2474Lci c2474Lci2 = c3638LwK.A04;
                if (c2474Lci2 == null) {
                    c2474Lci2 = c3638LwK.A0F ? C2474Lci.A03 : C2474Lci.A04;
                }
                1Rt r18 = 2H1.A0W(1Rt.A02, Fv7.A0w(c2474Lci2.A01));
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(new C3520LuP(statusGifElementModel, null, c2474Lci2.A02, c2474Lci2.A00, 1.0f));
                r45 = new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            } else if (statusElementModel instanceof StatusElementModel.StatusMusicElementModel) {
                StatusElementModel.StatusMusicElementModel statusMusicElementModel = (StatusElementModel.StatusMusicElementModel) statusElementModel;
                String str3 = statusMusicElementModel.A0G;
                if (str3 != null && str3.length() != 0) {
                    if (c3638LwK.A0D) {
                        2JS r50 = 2JS.A04;
                        2JR r51 = 2JR.A03;
                        1Rt r11 = 2H1.A0B(1Rt.A02, Fv3.A03(c3638LwK.A00 * 80.0f));
                        Float f6 = c3638LwK.A07;
                        1S9 r12 = Fv7.A0w(f6 != null ? f6.floatValue() : 6.0f);
                        Float f7 = c3638LwK.A08;
                        1Rt r46 = 2H1.A0m(r11, r12, Fv7.A0w(f7 != null ? f7.floatValue() : 4.0f));
                        ArrayList arrayListA0z3 = 001.A0z();
                        FbUserSession fbUserSession3 = c3638LwK.A02;
                        MigColorScheme migColorScheme2 = c3638LwK.A05;
                        0V3[] r13 = StatusElementModel.StatusActivityElementModel.A0B;
                        List listSingletonList = Collections.singletonList(new StatusElementModel.StatusActivityElementModel((StatusElementType) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, 18l.A0f(), (List) null, false, false));
                        QJa qJa = QJa.A00;
                        arrayListA0z3.add(new C3576LvJ(fbUserSession3, migColorScheme2, new C2518LdT(null, null, null, null, null, listSingletonList, qJa, qJa, 50, false, true, false, false, false, false, false, true, false), null, statusMusicElementModel, null, null, null, null, null, null, null, false, false));
                        r45 = new 2IP(r46, (1S9) null, (1S9) null, (2JS) null, r50, r51, (5tT) null, (String) null, arrayListA0z3, false);
                    } else if (A0A(c3638LwK, statusMusicElementModel)) {
                        FbUserSession fbUserSession4 = c3638LwK.A02;
                        MigColorScheme migColorScheme3 = c3638LwK.A05;
                        String str4 = statusMusicElementModel.A0D;
                        if (str4 == null) {
                            str4 = "";
                        }
                        boolean zA1V = 18m.A1V(statusMusicElementModel.A02, true);
                        String str5 = statusMusicElementModel.A0F;
                        if (str5 != null && str5.length() != 0) {
                            z2 = statusMusicElementModel.A0K;
                        }
                        r45 = new 5Fb(fbUserSession4, migColorScheme3, (Integer) null, str3, str4, zA1V, z2);
                    } else {
                        20V r14 = 20V.A0A;
                        String str6 = statusMusicElementModel.A0D;
                        float f8 = c3638LwK.A00;
                        float f9 = 6.0f * f8;
                        int iA02 = Fv4.A02(r76, (f8 * 80.0f) - ((2.0f * f9) + 18.0f));
                        int iFzs = r76.Fzs(2J6.A0W());
                        int iFzs2 = r76.Fzs(2J6.A0V());
                        2JS r47 = 2JS.A04;
                        2JR r57 = 2JR.A03;
                        20X r15 = 1Rt.A02;
                        1S9 r16 = Fv7.A0w(f9);
                        long jA0O = 2J6.A0O();
                        1Rt r52 = Fv6.A0e(r15, r16, jA0O);
                        ArrayList arrayListA0z4 = 001.A0z();
                        ArrayList arrayListA0z5 = 001.A0z();
                        1Rt r19 = Fv6.A0X(r15, jA0O);
                        ArrayList arrayListA0z6 = 001.A0z();
                        FbUserSession fbUserSession5 = c3638LwK.A02;
                        MigColorScheme migColorScheme4 = c3638LwK.A05;
                        long jA07 = ANS.A07();
                        arrayListA0z6.add(new 8g4(fbUserSession5, migColorScheme4, (Integer) null, iFzs2, jA07, jA07, true));
                        arrayListA0z5.add(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                        Context contextA05 = Fv3.A05(r76);
                        arrayListA0z5.add(new 8g5(c3638LwK.A0E ? (Typeface) A0N.getValue() : Fv5.A07(contextA05, r14), (1Rt) null, migColorScheme4, 8g3.A00(contextA05, migColorScheme4, (Integer) null, str3, 2R4.A04(r14).textSizeSp, 18m.A1V(statusMusicElementModel.A02, true), false), (Integer) null, AbstractC1600L6t.A04(r14), iA02, iFzs, -1, true));
                        arrayListA0z4.add(new 2JV(r15, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r47, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                        if (str6 != null && str6.length() != 0) {
                            arrayListA0z4.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A02, 2QN.A04, 2QF.A0D, (5Dq) null, r14, migColorScheme4, (4Yd) null, (4Yc) null, str6, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                        }
                        r45 = new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, r47, r57, (5tT) null, (String) null, arrayListA0z4, false);
                    }
                }
            } else if (statusElementModel instanceof StatusElementModel.StatusLocationElementModel) {
                StatusElementModel.StatusLocationElementModel statusLocationElementModel = (StatusElementModel.StatusLocationElementModel) statusElementModel;
                String str7 = statusLocationElementModel.A04;
                String strA0b = 0SF.A0b("📍 ", str7);
                if (A0A(c3638LwK, statusLocationElementModel)) {
                    FbUserSession fbUserSession6 = c3638LwK.A02;
                    MigColorScheme migColorScheme5 = c3638LwK.A05;
                    if (r77 == null) {
                        throw 001.A0P();
                    }
                    2QF r20 = 2QF.A0A;
                    r45 = new 4am(fbUserSession6, r20, migColorScheme5, (Boolean) null, strA0b, (Integer) null, strA0b, 4ak.A01(r77, r20, migColorScheme5, strA0b, false), false);
                } else {
                    int iA0O = QJX.A0O(str7, ',', 0);
                    20X r21 = 1Rt.A02;
                    Float f10 = c3638LwK.A07;
                    1S9 r26 = Fv7.A0w(f10 != null ? f10.floatValue() : 6.0f);
                    Float f11 = c3638LwK.A08;
                    1Rt r27 = 2H1.A0m(r21, r26, Fv7.A0w(f11 != null ? f11.floatValue() : 4.0f));
                    float f12 = c3638LwK.A00;
                    if (f12 > 1.0f) {
                        r27 = 2H1.A0B(r27, Fv3.A03(f12 * 80.0f));
                    }
                    2JS r67 = 2JS.A04;
                    2JR r74 = 2JR.A03;
                    ArrayList arrayListA0z7 = 001.A0z();
                    if (iA0O != -1) {
                        int i2 = iA0O + 1;
                        String strA12 = 4HW.A12(str7.substring(0, i2));
                        CharSequence charSequenceA12 = 4HW.A12(str7.substring(i2));
                        ArrayList arrayListA0z8 = 001.A0z();
                        MigColorScheme migColorScheme6 = c3638LwK.A05;
                        20V r110 = c3638LwK.A03;
                        2QF r28 = 2QF.A0B;
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        5dD r111 = 1VA.A03;
                        2QN r29 = 2QN.A04;
                        arrayListA0z8.add(new 2QO(alignment, truncateAt, r111, (5nA) null, (1Rt) null, (2Qs) null, r29, r28, (5Dq) null, r110, migColorScheme6, (4Yd) null, (4Yc) null, "📍", (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                        arrayListA0z8.add(new 2QO(alignment, truncateAt, r111, (5nA) null, (1Rt) null, (2Qs) null, r29, r28, (5Dq) null, r110, migColorScheme6, (4Yd) null, (4Yc) null, c3638LwK.A08(0SF.A0b(" ", strA12)), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false));
                        arrayListA0z7.add(new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r67, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                        r1 = new 2QO(alignment, truncateAt, r111, (5nA) null, (1Rt) null, 2Qs.A02, r29, r28, (5Dq) null, r110, migColorScheme6, (4Yd) null, (4Yc) null, c3638LwK.A08(charSequenceA12), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                    } else {
                        r1 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A02, 2QN.A04, 2QF.A0B, (5Dq) null, c3638LwK.A03, c3638LwK.A05, (4Yd) null, (4Yc) null, TextUtils.concat("📍 ", c3638LwK.A08(str7)), (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 2, 0, -1, true, false, true, false, false, false, false);
                    }
                    arrayListA0z7.add(r1);
                    r45 = new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, r67, r74, (5tT) null, (String) null, arrayListA0z7, false);
                }
            } else if (statusElementModel instanceof StatusElementModel$StatusAudioElementModel) {
                StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = (StatusElementModel$StatusAudioElementModel) statusElementModel;
                Float f13 = c3638LwK.A07;
                float fFloatValue4 = f13 != null ? f13.floatValue() : 6.0f;
                Float f14 = c3638LwK.A08;
                float fFloatValue5 = f14 != null ? f14.floatValue() : 4.0f;
                2JS r210 = 2JS.A04;
                1Rt r112 = 2H1.A0m(1Rt.A02, Fv7.A0w(fFloatValue4), Fv7.A0w(fFloatValue5));
                ArrayList arrayListA0z9 = 001.A0z();
                arrayListA0z9.add(new C3530LuZ(statusElementModel$StatusAudioElementModel, null, 0.0f, false, false, true));
                r45 = new 2IP(r112, (1S9) null, (1S9) null, (2JS) null, r210, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false);
            } else {
                02y r30 = c3638LwK.A09(statusElementModel);
                ArrayList arrayListA02 = null;
                if (r30 != null) {
                    String strA0b2 = (String) r30.first;
                    String str8 = (String) r30.second;
                    int length = strA0b2.length();
                    if (length == 0 && str8.length() == 0) {
                        return null;
                    }
                    String strA0b3 = (length <= 0 || str8.length() <= 0) ? "" : 0SF.A0b(strA0b2, " ");
                    int length2 = str8.length();
                    if (length2 > 0) {
                        strA0b2 = 0SF.A0b(strA0b3, str8);
                    }
                    if ((statusElementModel instanceof StatusElementModel.StatusActivityElementModel) && (list = ((StatusElementModel.StatusActivityElementModel) statusElementModel).A08) != null && length2 > 0 && !list.isEmpty()) {
                        arrayListA02 = 39B.A02(list);
                        for (MentionData mentionData : list) {
                            int length3 = mentionData.A00 + strA0b3.length();
                            String str9 = mentionData.A04;
                            String str10 = mentionData.A03;
                            csz.A0n(str9);
                            csz.A0o(str10);
                            arrayListA02.add(new MentionData(str9, str10, length3));
                        }
                    }
                    if (A0A(c3638LwK, statusElementModel)) {
                        FbUserSession fbUserSession7 = c3638LwK.A02;
                        MigColorScheme migColorScheme7 = c3638LwK.A05;
                        if (arrayListA02 == null || arrayListA02.isEmpty()) {
                            charSequence = strA0b2;
                        } else {
                            SpannableString spannableStringA0I = AbstractC1600L6t.A0I(strA0b2);
                            4aj.A06((Typeface) null, spannableStringA0I, fbUserSession7, (4aj) 195.A02(147469), arrayListA02, (Function0) null, false);
                            charSequence = spannableStringA0I;
                        }
                        if (r77 == null) {
                            throw 001.A0P();
                        }
                        2QF r31 = 2QF.A0A;
                        r45 = new 4am(fbUserSession7, r31, migColorScheme7, false, charSequence, (Integer) null, strA0b2, 4ak.A01(r77, r31, migColorScheme7, strA0b2, false), false);
                    } else {
                        1Rt r32 = 2H1.A0B(1Rt.A02, Fv3.A03(c3638LwK.A00 * 80.0f));
                        Float f15 = c3638LwK.A07;
                        1S9 r33 = Fv7.A0w(f15 != null ? f15.floatValue() : 6.0f);
                        Float f16 = c3638LwK.A08;
                        1Rt r48 = 2H1.A0m(r32, r33, Fv7.A0w(f16 != null ? f16.floatValue() : 4.0f));
                        ArrayList arrayListA0z10 = 001.A0z();
                        if (arrayListA02 == null || arrayListA02.isEmpty()) {
                            charSequenceA08 = c3638LwK.A08(strA0b2);
                        } else {
                            SpannableString spannableStringA0I2 = AbstractC1600L6t.A0I(strA0b2);
                            Typeface typeface = (Typeface) A0N.getValue();
                            csz.A0q(typeface, 0);
                            LB8 lb8 = new LB8();
                            lb8.A00 = typeface;
                            AbstractC1603L6w.A13(spannableStringA0I2, lb8);
                            4aj.A06((Typeface) A0O.getValue(), spannableStringA0I2, c3638LwK.A02, (4aj) 195.A02(147469), arrayListA02, (Function0) null, false);
                            charSequenceA08 = spannableStringA0I2;
                        }
                        arrayListA0z10.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, 2Qs.A02, 2QN.A04, 2QF.A0B, (5Dq) null, c3638LwK.A03, c3638LwK.A05, (4Yd) null, (4Yc) null, charSequenceA08, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 2, 0, -1, true, false, true, false, false, false, false));
                        r45 = new 2JV(r48, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false);
                    }
                }
            }
            boolean z4 = c3638LwK.A0I && (z3 || (statusElementModel instanceof StatusElementModel.StatusGifElementModel));
            float f17 = c3638LwK.A0A ? 4.0f : 0.0f;
            String str11 = "";
            if (z3 || (statusElementModel instanceof StatusElementModel.StatusGifElementModel)) {
                if (!z3) {
                    if (!(statusElementModel instanceof StatusElementModel.StatusGifElementModel)) {
                        if ((statusElementModel instanceof StatusElementModel.StatusMusicElementModel) || c3638LwK.A0D) {
                            fFloatValue = 6.0f;
                            f = c3638LwK.A07;
                            if (f != null) {
                                fFloatValue = f.floatValue();
                            }
                        } else {
                            fFloatValue = c3638LwK.A00 * 6.0f;
                        }
                    }
                }
                return c3638LwK.A05(c3638LwK.A03(r45, r76, statusElementModel, str11, fFloatValue), r76, f17, z4, false, z);
            }
            if (!(statusElementModel instanceof StatusElementModel.StatusMusicElementModel)) {
                if (statusElementModel instanceof StatusElementModel.StatusLocationElementModel) {
                    str = ((StatusElementModel.StatusLocationElementModel) statusElementModel).A04;
                    sbA0u = 001.A0v("📍 ");
                } else {
                    02y r34 = c3638LwK.A09(statusElementModel);
                    if (r34 != null) {
                        strA0j = (String) r34.first;
                        str = (String) r34.second;
                        if (strA0j.length() == 0) {
                            strA0j = str;
                            if (str != null) {
                                if (!z3) {
                                }
                            }
                            if (!(statusElementModel instanceof StatusElementModel.StatusGifElementModel)) {
                                if (statusElementModel instanceof StatusElementModel.StatusMusicElementModel) {
                                    fFloatValue = 6.0f;
                                    f = c3638LwK.A07;
                                    if (f != null) {
                                        fFloatValue = f.floatValue();
                                    }
                                } else {
                                    fFloatValue = 6.0f;
                                    f = c3638LwK.A07;
                                    if (f != null) {
                                        fFloatValue = f.floatValue();
                                    }
                                }
                            }
                        } else if (str.length() != 0) {
                            sbA0u = 001.A0u(strA0j);
                            sbA0u.append(" ");
                        }
                        str11 = strA0j;
                        if (!(statusElementModel instanceof StatusElementModel.StatusGifElementModel)) {
                            if (statusElementModel instanceof StatusElementModel.StatusMusicElementModel) {
                                fFloatValue = 6.0f;
                                f = c3638LwK.A07;
                                if (f != null) {
                                    fFloatValue = f.floatValue();
                                }
                            } else {
                                fFloatValue = 6.0f;
                                f = c3638LwK.A07;
                                if (f != null) {
                                    fFloatValue = f.floatValue();
                                }
                            }
                        }
                    } else if (!z3) {
                        if (!(statusElementModel instanceof StatusElementModel.StatusGifElementModel)) {
                            if (statusElementModel instanceof StatusElementModel.StatusMusicElementModel) {
                                fFloatValue = 6.0f;
                                f = c3638LwK.A07;
                                if (f != null) {
                                    fFloatValue = f.floatValue();
                                }
                            } else {
                                fFloatValue = 6.0f;
                                f = c3638LwK.A07;
                                if (f != null) {
                                    fFloatValue = f.floatValue();
                                }
                            }
                        }
                    }
                }
                strA0j = 001.A0j(str, sbA0u);
                str11 = strA0j;
                if (!(statusElementModel instanceof StatusElementModel.StatusGifElementModel)) {
                    if (statusElementModel instanceof StatusElementModel.StatusMusicElementModel) {
                        fFloatValue = 6.0f;
                        f = c3638LwK.A07;
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        }
                    } else {
                        fFloatValue = 6.0f;
                        f = c3638LwK.A07;
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        }
                    }
                }
            } else if (!A0A(c3638LwK, statusElementModel)) {
                str = ((StatusElementModel.StatusMusicElementModel) statusElementModel).A0G;
                strA0j = str;
                if (str != null) {
                    str11 = strA0j;
                } else if (!z3) {
                }
                if (!(statusElementModel instanceof StatusElementModel.StatusGifElementModel)) {
                    if (statusElementModel instanceof StatusElementModel.StatusMusicElementModel) {
                        fFloatValue = 6.0f;
                        f = c3638LwK.A07;
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        }
                    } else {
                        fFloatValue = 6.0f;
                        f = c3638LwK.A07;
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        }
                    }
                }
            } else if (!z3) {
                if (!(statusElementModel instanceof StatusElementModel.StatusGifElementModel)) {
                    if (statusElementModel instanceof StatusElementModel.StatusMusicElementModel) {
                        fFloatValue = 6.0f;
                        f = c3638LwK.A07;
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        }
                    } else {
                        fFloatValue = 6.0f;
                        f = c3638LwK.A07;
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        }
                    }
                }
            }
            return c3638LwK.A05(c3638LwK.A03(r45, r76, statusElementModel, str11, fFloatValue), r76, f17, z4, false, z);
            fFloatValue = 0.0f;
            return c3638LwK.A05(c3638LwK.A03(r45, r76, statusElementModel, str11, fFloatValue), r76, f17, z4, false, z);
        }
        return null;
    }

    public static final 2IP A07(1Jx r10) {
        return new 2IP(1Rt.A02, (1S9) null, (1S9) null, (2JS) null, 2JS.A04, 2JR.A03, (5tT) null, (String) null, ANS.A0v(r10), false);
    }

    private final CharSequence A08(CharSequence charSequence) {
        if (!this.A0E || charSequence.length() <= 0) {
            return charSequence;
        }
        SpannableString spannableStringA0I = AbstractC1600L6t.A0I(charSequence);
        Typeface typeface = (Typeface) A0N.getValue();
        csz.A0q(typeface, 0);
        LB8 lb8 = new LB8();
        lb8.A00 = typeface;
        AbstractC1603L6w.A13(spannableStringA0I, lb8);
        return spannableStringA0I;
    }

    private final 02y A09(StatusElementModel statusElementModel) {
        if (!(statusElementModel instanceof StatusElementModel.StatusActivityElementModel)) {
            if (statusElementModel instanceof StatusElementModel.StatusEmojiElementModel) {
                return 02y.A00(((StatusElementModel.StatusEmojiElementModel) statusElementModel).A01, "");
            }
            return null;
        }
        StatusElementModel.StatusActivityElementModel statusActivityElementModel = (StatusElementModel.StatusActivityElementModel) statusElementModel;
        String str = statusActivityElementModel.A07;
        if (str == null) {
            str = "";
        }
        String str2 = statusActivityElementModel.A05;
        String str3 = str2 != null ? str2 : "";
        if (str.length() > 0) {
            str3 = str;
        }
        String str4 = statusActivityElementModel.A03;
        return 02y.A00(str4 != null ? str4 : "", str3);
    }

    public static final boolean A0A(C3638LwK c3638LwK, StatusElementModel statusElementModel) {
        if (!c3638LwK.A0F || !c3638LwK.A0I || statusElementModel == null || (statusElementModel instanceof StatusElementModel.StatusPhotoElementModel) || (statusElementModel instanceof StatusElementModel.StatusGifElementModel) || (statusElementModel instanceof StatusElementModel$StatusAudioElementModel)) {
            return false;
        }
        return ((statusElementModel instanceof StatusElementModel.StatusMusicElementModel) && c3638LwK.A0D) ? false : true;
    }

    public 1Jx render(2Gk r4) {
        csz.A0n(r4);
        StatusElementModel statusElementModel = this.A0G;
        return (!A0A(this, statusElementModel) || (statusElementModel instanceof StatusElementModel.StatusMusicElementModel)) ? A06(r4, null, this, true) : new 2tA(A04(r4), L7H.A02(this, 35));
    }
}
