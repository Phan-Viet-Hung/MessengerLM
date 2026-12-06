package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.profilephoto.FDSProfilePhoto;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LwC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3630LwC extends 1NX {
    public static final Set A0J = 18r.A0O(new 4kX[]{4kX.A08, 4kX.A03});
    public static final CallerContext A0K = CallerContext.A0A("StatusViewerHeaderComponent");
    public FbUserSession A00;
    public MontageBucketPreview A01;
    public MontageBucketPreview A02;
    public MigColorScheme A03;
    public User A04;
    public Long A05;
    public String A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    private final FDSProfilePhoto A03(MontageBucketPreview montageBucketPreview, boolean z) {
        Integer num;
        if (montageBucketPreview == null) {
            num = null;
        } else {
            int iOrdinal = A06(montageBucketPreview).ordinal();
            if (iOrdinal == 1) {
                num = 0Rv.A00;
            } else if (iOrdinal == 3) {
                num = 0Rv.A01;
            } else if (iOrdinal == 2) {
                num = 0Rv.A0N;
            } else {
                num = null;
            }
        }
        String strA05 = this.A04.A05();
        if (strA05 == null) {
            strA05 = "";
        }
        CallerContext callerContext = A0K;
        EnumC4057MAc enumC4057MAc = EnumC4057MAc.ACTOR;
        MI2 mi2 = MI2.SIZE_32;
        String strA18 = HqC.A18(this.A04);
        Function0 function0 = this.A0C;
        return new FDSProfilePhoto(null, callerContext, 1js.A2N, (C1836LHj) AbstractC1610L7d.A09(C1836LHj.A00, 1S9.A06(z ? 2J6.A0T() : ANS.A07())), null, mi2, enumC4057MAc, null, num, strA05, strA18, function0 != null ? C6611NOi.A03(function0, 121) : null, false);
    }

    public static C5072MgU A04(Integer num, Number number) {
        return new C5072MgU(4Xp.A0N((4Xp) 195.A02(65605), number.longValue(), true), num);
    }

    private final 1Jx A05(65P r17, Function0 function0) {
        Drawable drawable = Fv3.A05(r17).getDrawable(2132476140);
        if (drawable == null) {
            return AbstractC1600L6t.A0P();
        }
        String strA0b = 0SF.A0b("close_friends_star_", this.A06);
        2JS r10 = 2JS.A04;
        20X r4 = 1Rt.A02;
        1Rt r5 = C6611NOi.A01(2QR.A04(Fv4.A0V(2H1.A0E(r4, 2J6.A0D()), r17, 2132020405), C6611NOi.A03(this, 114)), function0, 115);
        ArrayList arrayListA0z = 001.A0z();
        ANT.A0t(drawable, 2H1.A0I(Fv4.A0S(r4, 2J6.A0G()), Fv5.A0t()), arrayListA0z);
        2JV r6 = new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        AjZ.A00(r6, strA0b);
        return r6;
    }

    private final 4kX A06(MontageBucketPreview montageBucketPreview) {
        FbUserSession fbUserSession = this.A00;
        4kX r2 = montageBucketPreview.A00(fbUserSession, true);
        if (r2 == 4kX.A08) {
            MontageBucketPreview montageBucketPreview2 = this.A02;
            4kX r1 = montageBucketPreview2 != null ? montageBucketPreview2.A00(fbUserSession, true) : null;
            4kX r0 = 4kX.A03;
            if (r1 == r0) {
                return r0;
            }
        }
        return r2;
    }

    private final CharSequence A07(65P r6) {
        CharSequence charSequenceA18;
        Context contextA05 = Fv3.A05(r6);
        Drawable drawable = contextA05.getDrawable(2132476140);
        if (drawable == null) {
            charSequenceA18 = HqC.A18(this.A04);
        } else {
            int iA04 = 0AL.A04(18l.A0A(contextA05), AbstractC1600L6t.A04(20V.A08));
            drawable.setBounds(0, 0, iA04, iA04);
            SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(0SF.A0b(HqC.A18(this.A04), " \u200b"));
            spannableStringBuilderA0A.setSpan(new BqV(drawable, 2), HqC.A18(this.A04).length() + 1, HqC.A18(this.A04).length() + 2, 33);
            charSequenceA18 = spannableStringBuilderA0A;
        }
        return charSequenceA18;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x025d A[Catch: NullPointerException -> 0x0266, TRY_ENTER, TryCatch #4 {NullPointerException -> 0x0266, blocks: (B:65:0x01ea, B:67:0x01ee, B:70:0x01f5, B:83:0x0217, B:86:0x0225, B:88:0x0229, B:90:0x022d, B:92:0x0235, B:94:0x023d, B:96:0x0245, B:98:0x024d, B:100:0x0251, B:103:0x0258, B:104:0x025d, B:106:0x0261), top: B:206:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0261 A[Catch: NullPointerException -> 0x0266, TryCatch #4 {NullPointerException -> 0x0266, blocks: (B:65:0x01ea, B:67:0x01ee, B:70:0x01f5, B:83:0x0217, B:86:0x0225, B:88:0x0229, B:90:0x022d, B:92:0x0235, B:94:0x023d, B:96:0x0245, B:98:0x024d, B:100:0x0251, B:103:0x0258, B:104:0x025d, B:106:0x0261), top: B:206:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0264  */
    /* JADX WARN: Code duplicated, block: B:116:0x0299  */
    /* JADX WARN: Code duplicated, block: B:118:0x02df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:133:0x036c  */
    /* JADX WARN: Code duplicated, block: B:136:0x039e  */
    /* JADX WARN: Code duplicated, block: B:138:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:144:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:146:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:149:0x0430  */
    /* JADX WARN: Code duplicated, block: B:151:0x043c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0456 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x047f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0487  */
    /* JADX WARN: Code duplicated, block: B:159:0x048b  */
    /* JADX WARN: Code duplicated, block: B:160:0x048f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x0491  */
    /* JADX WARN: Code duplicated, block: B:162:0x0497  */
    /* JADX WARN: Code duplicated, block: B:163:0x049d  */
    /* JADX WARN: Code duplicated, block: B:176:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:180:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:182:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:185:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:188:0x0632  */
    /* JADX WARN: Code duplicated, block: B:190:0x0689  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b8 A[PHI: r6
      0x01b8: PHI (r6v36 com.facebook.messaging.montage.model.MontageBucketPreview) = 
      (r6v16 com.facebook.messaging.montage.model.MontageBucketPreview)
      (r6v37 com.facebook.messaging.montage.model.MontageBucketPreview)
     binds: [B:51:0x01b6, B:49:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x0217 A[Catch: NullPointerException -> 0x0266, TRY_ENTER, TryCatch #4 {NullPointerException -> 0x0266, blocks: (B:65:0x01ea, B:67:0x01ee, B:70:0x01f5, B:83:0x0217, B:86:0x0225, B:88:0x0229, B:90:0x022d, B:92:0x0235, B:94:0x023d, B:96:0x0245, B:98:0x024d, B:100:0x0251, B:103:0x0258, B:104:0x025d, B:106:0x0261), top: B:206:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0223  */
    /* JADX WARN: Code duplicated, block: B:86:0x0225 A[Catch: NullPointerException -> 0x0266, TryCatch #4 {NullPointerException -> 0x0266, blocks: (B:65:0x01ea, B:67:0x01ee, B:70:0x01f5, B:83:0x0217, B:86:0x0225, B:88:0x0229, B:90:0x022d, B:92:0x0235, B:94:0x023d, B:96:0x0245, B:98:0x024d, B:100:0x0251, B:103:0x0258, B:104:0x025d, B:106:0x0261), top: B:206:0x01ea }] */
    /* JADX WARN: Instruction removed from duplicated block: B:136:0x039e, please report this as an issue */
    public 1Jx render(2Gk r72) {
        2JV gw0;
        boolean z;
        Uri uriA04;
        boolean z2;
        20X r13;
        Float fA0i;
        2JS r55;
        Float fA0d;
        boolean z3;
        ArrayList arrayListA0z;
        Integer num;
        CharSequence charSequenceA18;
        L79 l79;
        L78 l78A03;
        Function0 function0;
        Layout.Alignment alignment;
        MBF mbf;
        Integer num2;
        Long l;
        2IP r0;
        Function0 function1;
        20X r7;
        long jA09;
        2JS r42;
        2QA c3360Lro;
        ArrayList arrayListA0z2;
        Integer num3;
        boolean z4;
        CharSequence charSequenceA19;
        L78 l78A04;
        Function0 function2;
        Layout.Alignment alignment2;
        MBF mbf2;
        Integer num4;
        boolean z5;
        Long l2;
        ArrayList arrayListA0z3;
        Function0 function3;
        ArrayList arrayListA0z4;
        4kX r12;
        Function0 c1664L9f;
        MontageCard montageCard;
        Attachment attachment;
        ImageData imageData;
        VideoData videoData;
        AttachmentImageMap attachmentImageMap;
        ImageUrl imageUrlA00;
        String str;
        csz.A0q(r72, 0);
        String str2 = this.A04.A18;
        boolean z6 = this.A0I;
        if (!z6) {
            str2 = null;
        }
        r72.A09(45667844, 0);
        try {
            FbUserSession fbUserSession = this.A00;
            csz.A0q(fbUserSession, 1);
            r72.A09(-1707798058, 0);
            try {
                L7B l7bA06 = L7B.A06(94);
                Object[] objArr = 1OA.A00;
                2Vu r15 = 2Vk.A01(r72, l7bA06, objArr);
                r72.A07();
                r72.A09(-1707798057, 0);
                Handler handler = (Handler) L7B.A04(r72, new Object[0], 93);
                r72.A07();
                r72.A09(-1707798056, 0);
                2Vw.A00(r72, new Q2i(7, fbUserSession, r15, handler, z6), new Object[]{fbUserSession, Boolean.valueOf(z6)});
                r72.A07();
                int iA04 = Fv7.A04(r15);
                r72.A07();
                r72.A09(45667845, 0);
                r72.A09(1240932855, 0);
                2Vu r10 = 2Vk.A01(r72, L7B.A06(96), objArr);
                r72.A07();
                r72.A09(1240932856, 0);
                Handler handler2 = (Handler) L7B.A04(r72, new Object[0], 95);
                r72.A07();
                r72.A09(1240932857, 0);
                Integer numValueOf = Integer.valueOf(iA04);
                2Vw.A00(r72, new NMP(fbUserSession, r10, handler2, str2, iA04, 3), new Object[]{str2, fbUserSession, numValueOf});
                C2381Lb4 c2381Lb4 = (C2381Lb4) Fv4.A0i(r72, r10);
                MontageBucketPreview montageBucketPreview = null;
                if (c2381Lb4 != null && str2 != null) {
                    long j = c2381Lb4.A00;
                    Long lA0A = 39F.A0A(str2);
                    if (lA0A != null && j == lA0A.longValue()) {
                        montageBucketPreview = c2381Lb4.A01;
                    }
                }
                r72.A07();
                r72.A09(45667846, 0);
                r72.A09(1202882453, 0);
                2Vu r11 = 2Vk.A01(r72, L7B.A06(98), objArr);
                r72.A07();
                r72.A09(1202882454, 0);
                Handler handler3 = (Handler) L7B.A04(r72, new Object[0], 97);
                r72.A07();
                r72.A09(1202882455, 0);
                2Vw.A00(r72, new NMQ(handler3, fbUserSession, r72, r11, str2, 2), new Object[]{str2, fbUserSession, numValueOf});
                C2382Lb5 c2382Lb5 = (C2382Lb5) Fv4.A0i(r72, r11);
                C2360Laj c2360Laj = (c2382Lb5 == null || !csz.areEqual(c2382Lb5.A01, str2)) ? null : c2382Lb5.A00;
                r72.A07();
                r72.A09(45667847, 0);
                C2383Lb6 c2383Lb6 = (C2383Lb6) L7G.A01(r72, this, new Object[]{this.A03, Boolean.valueOf(this.A0H)}, 2);
                r72.A07();
                Function0 function4 = this.A0B;
                if (function4 == null) {
                    gw0 = null;
                } else if (c2383Lb6 != null) {
                    2JS r31 = 2JS.A04;
                    2JR r32 = 2JR.A03;
                    20X r8 = 1Rt.A02;
                    1Rt r26 = C6611NOi.A01(Fv7.A0a(20Y.A02(c2383Lb6.A01, Fv7.A0U(r8)), 2ZT.A0I(r72, 2132038489)), function4, 120);
                    ArrayList arrayListA0z5 = 001.A0z();
                    Fv5.A19(c2383Lb6.A00, ImageView.ScaleType.FIT_CENTER, Fv8.A0S(r8, 30), arrayListA0z5, true);
                    gw0 = new 2JV(r26, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r31, r32, (5tT) null, (String) null, arrayListA0z5, false);
                } else {
                    gw0 = new GW0(1i4.A5R, C6611NOi.A01(1Rt.A02, function4, 119), this.A03, 2ZT.A0I(r72, 2132038489));
                }
                if (montageBucketPreview != null || (montageBucketPreview = this.A01) != null) {
                    z = A0J.contains(A06(montageBucketPreview));
                }
                if (c2360Laj == null || (montageCard = c2360Laj.A00) == null || !z6 || montageBucketPreview == null || !montageCard.A0V || montageCard.A0U) {
                    uriA04 = null;
                    if (z6 && c2360Laj == null && (montageBucketPreview == null || z)) {
                        z2 = true;
                    }
                    r72.A09(45667848, 0);
                    2Vw.A00(r72, new C6525NKz(this, str, 3, z2), new Object[]{str, Boolean.valueOf(z2)});
                    r72.A07();
                    if (z6) {
                        r13 = 1Rt.A02;
                        fA0i = ANR.A0i();
                        1Rt r9 = 2QL.A0Q(r13, (1S9) null, (Float) null, fA0i, (Float) null);
                        long jA0G = 2J6.A0G();
                        1Rt r16 = Fv6.A0Y(r9, 1S9.A06(jA0G), jA0G);
                        2JS r48 = 2JS.A04;
                        1Rz r14 = Fv3.A0a();
                        r14.A00(A03(this.A01, true));
                        r55 = 2JS.A07;
                        fA0d = 7Bs.A0d();
                        1Rt r61 = 2QL.A0Q(r13, (1S9) null, fA0d, fA0d, (Float) null);
                        ArrayList arrayListA0z6 = 001.A0z();
                        z3 = this.A0F;
                        if (z3 || (function1 = this.A07) == null) {
                            arrayListA0z = 001.A0z();
                            num = 0Rv.A0C;
                            if (z3) {
                                charSequenceA18 = A07(r72);
                            } else {
                                charSequenceA18 = HqC.A18(this.A04);
                            }
                            C5078Mgb c5078MgbA00 = C5078Mgb.A00(charSequenceA18, 1, num);
                            1js r27 = 1js.A1h;
                            l79 = L78.A00;
                            l78A03 = L78.A03(l79, null, fA0d);
                            function0 = this.A0A;
                            if (function0 != null) {
                                l78A03 = l78A03.A0R(C6611NOi.A03(function0, 118));
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            mbf = MBF.ON_SURFACE;
                            num2 = 0Rv.A00;
                            arrayListA0z.add(new LHX(alignment, r27, null, null, l78A03, null, c5078MgbA00, null, mbf, null, null, null, num, num2, false, true));
                            l = this.A05;
                            if (l != null) {
                                C5072MgU c5072MgU = new C5072MgU("·", null);
                                1js r28 = 1js.A2C;
                                arrayListA0z.add(new LHX(alignment, null, r28, null, L78.A03((L78) AbstractC1610L7d.A05(l79, Fv6.A0o()), null, fA0i), c5072MgU, null, null, mbf, null, null, null, num, num2, false, true));
                                arrayListA0z.add(new LHX(alignment, null, r28, null, L78.A03(l79, null, fA0d), A04(1, l), null, null, mbf, null, null, null, num, num2, false, true));
                            }
                            r0 = new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r55, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                        } else {
                            ArrayList arrayListA0z7 = 001.A0z();
                            Integer num5 = 0Rv.A0C;
                            C5078Mgb c5078MgbA01 = C5078Mgb.A00(HqC.A18(this.A04), 1, num5);
                            1js r29 = 1js.A1h;
                            Function0 function5 = this.A0A;
                            L78 l78A0R = function5 != null ? L78.A00.A0R(C6611NOi.A03(function5, 117)) : null;
                            Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                            MBF mbf3 = MBF.ON_SURFACE;
                            Integer num6 = 0Rv.A00;
                            arrayListA0z7.add(new LHX(alignment3, r29, null, null, l78A0R, null, c5078MgbA01, null, mbf3, null, null, null, num5, num6, false, true));
                            1Rt r43 = AbstractC1603L6w.A0G(r13);
                            ArrayList arrayListA0z8 = 001.A0z();
                            Long l3 = this.A05;
                            if (l3 != null) {
                                arrayListA0z8.add(new LHX(alignment3, null, 1js.A2C, null, null, A04(1, l3), null, null, mbf3, null, null, null, num5, num6, false, true));
                            }
                            arrayListA0z8.add(A05(r72, function1));
                            arrayListA0z7.add(new 2JV(r43, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r48, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                            r0 = new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, r55, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false);
                        }
                        arrayListA0z6.add(r0);
                        r14.A00(new 2IP(r61, (1S9) null, (1S9) null, (2JS) null, r55, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                        r14.A00(this.A0G ? new GW0(1i4.A2d, C6611NOi.A01(r13, this, 116), this.A03, 2ZT.A0I(r72, 2132038490)) : null);
                        return new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r48, (2JR) null, (5tT) null, (String) null, Fv3.A10(gw0, r14), false);
                    }
                    r7 = 1Rt.A02;
                    Float fA0i2 = ANR.A0i();
                    1Rt r17 = Fv5.A0V(2QL.A0Q(r7, (1S9) null, (Float) null, fA0i2, (Float) null), 46);
                    jA09 = 2J6.A09();
                    1Rt r49 = Fv6.A0Y(r17, Fv5.A0m(), jA09);
                    r42 = 2JS.A04;
                    ArrayList arrayListA0z9 = 001.A0z();
                    Float fA0d2 = 7Bs.A0d();
                    long jA07 = ANS.A07();
                    1Rt r18 = 2QL.A0Q(r7, 1S9.A06(jA07), fA0d2, fA0i2, (Float) null);
                    long jA0d = 2J6.A0d(80);
                    1Rt r37 = 2H1.A0D(r18, jA0d);
                    ArrayList arrayListA0z10 = 001.A0z();
                    if (uriA04 != null) {
                        if (montageBucketPreview != null) {
                            r12 = A06(montageBucketPreview);
                            if (!A0J.contains(r12)) {
                                r12 = 4kX.A08;
                            }
                        } else {
                            r12 = 4kX.A08;
                        }
                        Function1 function6 = this.A0E;
                        MigColorScheme migColorScheme = this.A03;
                        String strA0x = 4HW.A0x(r72.A0D.A0B, HqC.A18(this.A04), 2132038491);
                        if (montageBucketPreview != null || function6 == null) {
                            c1664L9f = this.A0C;
                        } else {
                            c1664L9f = new C1664L9f(montageBucketPreview, function6, 65);
                        }
                        csz.A0q(migColorScheme, 0);
                        c3360Lro = new C3360Lro();
                        c3360Lro.A02 = migColorScheme;
                        c3360Lro.A00 = uriA04;
                        c3360Lro.A01 = r12;
                        c3360Lro.A03 = strA0x;
                        c3360Lro.A04 = c1664L9f;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else if (z2) {
                        c3360Lro = AbstractC1600L6t.A0P();
                    } else {
                        c3360Lro = A03(montageBucketPreview, false);
                    }
                    arrayListA0z10.add(c3360Lro);
                    arrayListA0z9.add(new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
                    1Rt r62 = 2QL.A0Q(r7, (1S9) null, (Float) null, fA0d2, (Float) null);
                    arrayListA0z2 = 001.A0z();
                    num3 = 0Rv.A0C;
                    z4 = this.A0F;
                    if (z4 || this.A07 != null) {
                        charSequenceA19 = HqC.A18(this.A04);
                    } else {
                        charSequenceA19 = A07(r72);
                    }
                    C5078Mgb c5078MgbA02 = C5078Mgb.A00(charSequenceA19, 1, num3);
                    1js r210 = 1js.A1h;
                    l78A04 = L78.A03(L78.A00, null, fA0d2);
                    function2 = this.A0A;
                    if (function2 != null) {
                        l78A04 = l78A04.A0R(C6611NOi.A03(function2, 113));
                    }
                    alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    mbf2 = MBF.ON_SURFACE;
                    num4 = 0Rv.A00;
                    arrayListA0z2.add(new LHX(alignment2, r210, null, null, l78A04, null, c5078MgbA02, null, mbf2, null, null, null, num3, num4, false, true));
                    if (z4) {
                        z5 = this.A07 != null;
                    }
                    l2 = this.A05;
                    if (l2 == null || z5) {
                        1Rt r50 = ANS.A0P(r7, jA09);
                        arrayListA0z3 = 001.A0z();
                        if (l2 != null) {
                            arrayListA0z3.add(new LHX(alignment2, null, 1js.A2C, null, null, A04(1, l2), null, null, mbf2, null, null, null, num3, num4, false, true));
                        }
                        function3 = this.A07;
                        if (function3 != null && z4) {
                            arrayListA0z3.add(A05(r72, function3));
                        }
                        arrayListA0z2.add(new 2JV(r50, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                    }
                    arrayListA0z9.add(new 2IP(r62, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    2JR r44 = 2JR.A05;
                    1Rt r38 = 2H1.A0D(2QL.A0Q(r7, 1S9.A06(jA07), fA0d2, fA0i2, (Float) null), jA0d);
                    arrayListA0z4 = 001.A0z();
                    if (this.A0G) {
                        arrayListA0z4.add(new GW0(1i4.A2d, C6611NOi.A01(r7, this, 116), this.A03, 2ZT.A0I(r72, 2132038490)));
                    }
                    if (gw0 != null) {
                        arrayListA0z4.add(gw0);
                    }
                    arrayListA0z9.add(new 2JV(r38, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, r44, (5tT) null, (String) null, arrayListA0z4, false));
                    return new 2JV(r49, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false);
                }
                try {
                    String str3 = montageCard.A0L;
                    if (str3 == null || str3.length() == 0) {
                        attachment = (Attachment) QJb.A0y(montageCard.A01());
                        if (attachment == null) {
                            uriA04 = null;
                        } else {
                            imageData = attachment.A07;
                            if (imageData != null || (attachmentImageMap = imageData.A03) == null || (((imageUrlA00 = attachmentImageMap.A00(337.A05)) == null && (imageUrlA00 = attachmentImageMap.A00(337.A04)) == null && (imageUrlA00 = attachmentImageMap.A00(337.A03)) == null && (imageUrlA00 = attachmentImageMap.A00(337.A02)) == null) || (str = imageUrlA00.A02) == null || str.length() == 0)) {
                                videoData = attachment.A08;
                                if (videoData != null) {
                                    uriA04 = videoData.A0C;
                                } else {
                                    uriA04 = null;
                                }
                            } else {
                                uriA04 = null;
                                try {
                                    uriA04 = 09E.A04(str);
                                } catch (SecurityException | UnsupportedOperationException unused) {
                                }
                            }
                        }
                    } else {
                        uriA04 = null;
                        try {
                            uriA04 = 09E.A04(str3);
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                        }
                        if (uriA04 == null) {
                            attachment = (Attachment) QJb.A0y(montageCard.A01());
                            if (attachment == null) {
                                uriA04 = null;
                            } else {
                                imageData = attachment.A07;
                                if (imageData != null) {
                                    videoData = attachment.A08;
                                    if (videoData != null) {
                                        uriA04 = videoData.A0C;
                                    } else {
                                        uriA04 = null;
                                    }
                                } else {
                                    videoData = attachment.A08;
                                    if (videoData != null) {
                                        uriA04 = videoData.A0C;
                                    } else {
                                        uriA04 = null;
                                    }
                                }
                            }
                        }
                    }
                } catch (NullPointerException e) {
                    0I6 r1 = ((Rmz) 195.A02(82143)).A01("story_preview_uri_extraction_failed", "StatusViewerStoryThumbnailComponent", (String) null, e.getMessage());
                    if (r1 != null) {
                        r1.report();
                    }
                    uriA04 = null;
                }
                z2 = false;
                String str4 = uriA04 != null ? "thumbnail" : "avatar";
                r72.A09(45667848, 0);
                2Vw.A00(r72, new C6525NKz(this, str4, 3, z2), new Object[]{str4, Boolean.valueOf(z2)});
                r72.A07();
                if (z6) {
                    r13 = 1Rt.A02;
                    fA0i = ANR.A0i();
                    1Rt r19 = 2QL.A0Q(r13, (1S9) null, (Float) null, fA0i, (Float) null);
                    long jA0G2 = 2J6.A0G();
                    1Rt r110 = Fv6.A0Y(r19, 1S9.A06(jA0G2), jA0G2);
                    2JS r410 = 2JS.A04;
                    1Rz r111 = Fv3.A0a();
                    r111.A00(A03(this.A01, true));
                    r55 = 2JS.A07;
                    fA0d = 7Bs.A0d();
                    1Rt r63 = 2QL.A0Q(r13, (1S9) null, fA0d, fA0d, (Float) null);
                    ArrayList arrayListA0z11 = 001.A0z();
                    z3 = this.A0F;
                    if (z3) {
                        arrayListA0z = 001.A0z();
                        num = 0Rv.A0C;
                        if (z3) {
                            charSequenceA18 = A07(r72);
                        } else {
                            charSequenceA18 = HqC.A18(this.A04);
                        }
                        C5078Mgb c5078MgbA03 = C5078Mgb.A00(charSequenceA18, 1, num);
                        1js r211 = 1js.A1h;
                        l79 = L78.A00;
                        l78A03 = L78.A03(l79, null, fA0d);
                        function0 = this.A0A;
                        if (function0 != null) {
                            l78A03 = l78A03.A0R(C6611NOi.A03(function0, 118));
                        }
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        mbf = MBF.ON_SURFACE;
                        num2 = 0Rv.A00;
                        arrayListA0z.add(new LHX(alignment, r211, null, null, l78A03, null, c5078MgbA03, null, mbf, null, null, null, num, num2, false, true));
                        l = this.A05;
                        if (l != null) {
                            C5072MgU c5072MgU2 = new C5072MgU("·", null);
                            1js r212 = 1js.A2C;
                            arrayListA0z.add(new LHX(alignment, null, r212, null, L78.A03((L78) AbstractC1610L7d.A05(l79, Fv6.A0o()), null, fA0i), c5072MgU2, null, null, mbf, null, null, null, num, num2, false, true));
                            arrayListA0z.add(new LHX(alignment, null, r212, null, L78.A03(l79, null, fA0d), A04(1, l), null, null, mbf, null, null, null, num, num2, false, true));
                        }
                        r0 = new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r55, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    } else {
                        arrayListA0z = 001.A0z();
                        num = 0Rv.A0C;
                        if (z3) {
                            charSequenceA18 = A07(r72);
                        } else {
                            charSequenceA18 = HqC.A18(this.A04);
                        }
                        C5078Mgb c5078MgbA04 = C5078Mgb.A00(charSequenceA18, 1, num);
                        1js r213 = 1js.A1h;
                        l79 = L78.A00;
                        l78A03 = L78.A03(l79, null, fA0d);
                        function0 = this.A0A;
                        if (function0 != null) {
                            l78A03 = l78A03.A0R(C6611NOi.A03(function0, 118));
                        }
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        mbf = MBF.ON_SURFACE;
                        num2 = 0Rv.A00;
                        arrayListA0z.add(new LHX(alignment, r213, null, null, l78A03, null, c5078MgbA04, null, mbf, null, null, null, num, num2, false, true));
                        l = this.A05;
                        if (l != null) {
                            C5072MgU c5072MgU3 = new C5072MgU("·", null);
                            1js r214 = 1js.A2C;
                            arrayListA0z.add(new LHX(alignment, null, r214, null, L78.A03((L78) AbstractC1610L7d.A05(l79, Fv6.A0o()), null, fA0i), c5072MgU3, null, null, mbf, null, null, null, num, num2, false, true));
                            arrayListA0z.add(new LHX(alignment, null, r214, null, L78.A03(l79, null, fA0d), A04(1, l), null, null, mbf, null, null, null, num, num2, false, true));
                        }
                        r0 = new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r55, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    arrayListA0z11.add(r0);
                    r111.A00(new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, r55, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false));
                    r111.A00(this.A0G ? new GW0(1i4.A2d, C6611NOi.A01(r13, this, 116), this.A03, 2ZT.A0I(r72, 2132038490)) : null);
                    return new 2JV(r110, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r410, (2JR) null, (5tT) null, (String) null, Fv3.A10(gw0, r111), false);
                }
                r7 = 1Rt.A02;
                Float fA0i3 = ANR.A0i();
                1Rt r112 = Fv5.A0V(2QL.A0Q(r7, (1S9) null, (Float) null, fA0i3, (Float) null), 46);
                jA09 = 2J6.A09();
                1Rt r411 = Fv6.A0Y(r112, Fv5.A0m(), jA09);
                r42 = 2JS.A04;
                ArrayList arrayListA0z12 = 001.A0z();
                Float fA0d3 = 7Bs.A0d();
                long jA08 = ANS.A07();
                1Rt r113 = 2QL.A0Q(r7, 1S9.A06(jA08), fA0d3, fA0i3, (Float) null);
                long jA0d2 = 2J6.A0d(80);
                1Rt r39 = 2H1.A0D(r113, jA0d2);
                ArrayList arrayListA0z13 = 001.A0z();
                if (uriA04 != null) {
                    if (montageBucketPreview != null) {
                        r12 = A06(montageBucketPreview);
                        if (!A0J.contains(r12)) {
                            r12 = 4kX.A08;
                        }
                    } else {
                        r12 = 4kX.A08;
                    }
                    Function1 function7 = this.A0E;
                    MigColorScheme migColorScheme2 = this.A03;
                    String strA0x2 = 4HW.A0x(r72.A0D.A0B, HqC.A18(this.A04), 2132038491);
                    if (montageBucketPreview != null) {
                        c1664L9f = this.A0C;
                    } else {
                        c1664L9f = this.A0C;
                    }
                    csz.A0q(migColorScheme2, 0);
                    c3360Lro = new C3360Lro();
                    c3360Lro.A02 = migColorScheme2;
                    c3360Lro.A00 = uriA04;
                    c3360Lro.A01 = r12;
                    c3360Lro.A03 = strA0x2;
                    c3360Lro.A04 = c1664L9f;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else if (z2) {
                    c3360Lro = AbstractC1600L6t.A0P();
                } else {
                    c3360Lro = A03(montageBucketPreview, false);
                }
                arrayListA0z13.add(c3360Lro);
                arrayListA0z12.add(new 2JV(r39, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z13, false));
                1Rt r64 = 2QL.A0Q(r7, (1S9) null, (Float) null, fA0d3, (Float) null);
                arrayListA0z2 = 001.A0z();
                num3 = 0Rv.A0C;
                z4 = this.A0F;
                if (z4) {
                    charSequenceA19 = HqC.A18(this.A04);
                } else {
                    charSequenceA19 = HqC.A18(this.A04);
                }
                C5078Mgb c5078MgbA05 = C5078Mgb.A00(charSequenceA19, 1, num3);
                1js r215 = 1js.A1h;
                l78A04 = L78.A03(L78.A00, null, fA0d3);
                function2 = this.A0A;
                if (function2 != null) {
                    l78A04 = l78A04.A0R(C6611NOi.A03(function2, 113));
                }
                alignment2 = Layout.Alignment.ALIGN_NORMAL;
                mbf2 = MBF.ON_SURFACE;
                num4 = 0Rv.A00;
                arrayListA0z2.add(new LHX(alignment2, r215, null, null, l78A04, null, c5078MgbA05, null, mbf2, null, null, null, num3, num4, false, true));
                if (z4) {
                    if (this.A07 != null) {
                    }
                }
                l2 = this.A05;
                if (l2 == null) {
                    1Rt r51 = ANS.A0P(r7, jA09);
                    arrayListA0z3 = 001.A0z();
                    if (l2 != null) {
                        arrayListA0z3.add(new LHX(alignment2, null, 1js.A2C, null, null, A04(1, l2), null, null, mbf2, null, null, null, num3, num4, false, true));
                    }
                    function3 = this.A07;
                    if (function3 != null) {
                        arrayListA0z3.add(A05(r72, function3));
                    }
                    arrayListA0z2.add(new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                } else {
                    1Rt r52 = ANS.A0P(r7, jA09);
                    arrayListA0z3 = 001.A0z();
                    if (l2 != null) {
                        arrayListA0z3.add(new LHX(alignment2, null, 1js.A2C, null, null, A04(1, l2), null, null, mbf2, null, null, null, num3, num4, false, true));
                    }
                    function3 = this.A07;
                    if (function3 != null) {
                        arrayListA0z3.add(A05(r72, function3));
                    }
                    arrayListA0z2.add(new 2JV(r52, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                }
                arrayListA0z12.add(new 2IP(r64, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                2JR r45 = 2JR.A05;
                1Rt r310 = 2H1.A0D(2QL.A0Q(r7, 1S9.A06(jA08), fA0d3, fA0i3, (Float) null), jA0d2);
                arrayListA0z4 = 001.A0z();
                if (this.A0G) {
                    arrayListA0z4.add(new GW0(1i4.A2d, C6611NOi.A01(r7, this, 116), this.A03, 2ZT.A0I(r72, 2132038490)));
                }
                if (gw0 != null) {
                    arrayListA0z4.add(gw0);
                }
                arrayListA0z12.add(new 2JV(r310, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, r45, (5tT) null, (String) null, arrayListA0z4, false));
                return new 2JV(r411, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false);
            } catch (Throwable th) {
                r72.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r72.A07();
            throw th2;
        }
    }
}
