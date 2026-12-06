package X;

import android.content.Context;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3600Lvh extends 1NX {
    public static final CallerContext A0C = CallerContext.A0A("InboxTrayStoryPreviewPog");
    public final FbUserSession A00;
    public final 2Bl A01;
    public final 62p A02;
    public final 7Gy A03;
    public final 4sN A04;
    public final 2UQ A05;
    public final 2ow A06;
    public final 2lF A07;
    public final MigColorScheme A08;
    public final 23E A09;
    public final UserKey A0A;
    public final boolean A0B;

    public C3600Lvh(FbUserSession fbUserSession, 2Bl r2, 62p r3, 7Gy r4, 4sN r5, 2UQ r6, 2ow r7, 2lF r8, MigColorScheme migColorScheme, 23E r10, UserKey userKey, boolean z) {
        csz.A0i(r10);
        this.A00 = fbUserSession;
        this.A03 = r4;
        this.A05 = r6;
        this.A0A = userKey;
        this.A08 = migColorScheme;
        this.A09 = r10;
        this.A04 = r5;
        this.A02 = r3;
        this.A07 = r8;
        this.A01 = r2;
        this.A06 = r7;
        this.A0B = z;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    public static final void A03(FbUserSession fbUserSession, C3600Lvh c3600Lvh, 2lF r8, Integer num) {
        User userA08;
        2UQ r0;
        MontageBucketPreview montageBucketPreview;
        String str;
        7Gy r1 = c3600Lvh.A03;
        Long lA0A = null;
        if (r1 != null) {
            userA08 = r1.A08();
            if (userA08 != null) {
                str = userA08.A18;
                if (str != null) {
                    lA0A = 39F.A0A(str);
                }
            }
        } else {
            2UQ r2 = c3600Lvh.A05;
            if (r2 != null) {
                userA08 = r2.A05;
                str = userA08.A18;
                if (str != null) {
                    lA0A = 39F.A0A(str);
                }
            }
        }
        7J0 r4 = null;
        if ((r1 != null && (montageBucketPreview = r1.A08) != null) || ((r0 = c3600Lvh.A05) != null && (montageBucketPreview = r0.A03) != null)) {
            r4 = new 7J0(montageBucketPreview);
        }
        4HX.A0t().execute(new NC0(fbUserSession, c3600Lvh, r4, r8, num, lA0A));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032 A[Catch: Exception -> 0x0389, TryCatch #1 {Exception -> 0x0389, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0015, B:11:0x0024, B:13:0x002c, B:33:0x0060, B:35:0x0064, B:36:0x0066, B:38:0x0078, B:43:0x0086, B:45:0x008c, B:47:0x0090, B:49:0x00a2, B:51:0x00c1, B:54:0x00fd, B:56:0x016b, B:57:0x0173, B:59:0x021c, B:60:0x029f, B:65:0x0322, B:66:0x034b, B:64:0x02eb, B:69:0x0385, B:70:0x0388, B:27:0x0053, B:29:0x0057, B:31:0x005b, B:15:0x0032, B:17:0x0038, B:19:0x003e, B:21:0x0044, B:22:0x0049, B:8:0x001e, B:10:0x0022, B:37:0x006d, B:48:0x0096, B:50:0x00ab), top: B:76:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0038 A[Catch: Exception -> 0x0389, TryCatch #1 {Exception -> 0x0389, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0015, B:11:0x0024, B:13:0x002c, B:33:0x0060, B:35:0x0064, B:36:0x0066, B:38:0x0078, B:43:0x0086, B:45:0x008c, B:47:0x0090, B:49:0x00a2, B:51:0x00c1, B:54:0x00fd, B:56:0x016b, B:57:0x0173, B:59:0x021c, B:60:0x029f, B:65:0x0322, B:66:0x034b, B:64:0x02eb, B:69:0x0385, B:70:0x0388, B:27:0x0053, B:29:0x0057, B:31:0x005b, B:15:0x0032, B:17:0x0038, B:19:0x003e, B:21:0x0044, B:22:0x0049, B:8:0x001e, B:10:0x0022, B:37:0x006d, B:48:0x0096, B:50:0x00ab), top: B:76:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0049 A[Catch: Exception -> 0x0389, TryCatch #1 {Exception -> 0x0389, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0015, B:11:0x0024, B:13:0x002c, B:33:0x0060, B:35:0x0064, B:36:0x0066, B:38:0x0078, B:43:0x0086, B:45:0x008c, B:47:0x0090, B:49:0x00a2, B:51:0x00c1, B:54:0x00fd, B:56:0x016b, B:57:0x0173, B:59:0x021c, B:60:0x029f, B:65:0x0322, B:66:0x034b, B:64:0x02eb, B:69:0x0385, B:70:0x0388, B:27:0x0053, B:29:0x0057, B:31:0x005b, B:15:0x0032, B:17:0x0038, B:19:0x003e, B:21:0x0044, B:22:0x0049, B:8:0x001e, B:10:0x0022, B:37:0x006d, B:48:0x0096, B:50:0x00ab), top: B:76:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053 A[Catch: Exception -> 0x0389, TryCatch #1 {Exception -> 0x0389, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0015, B:11:0x0024, B:13:0x002c, B:33:0x0060, B:35:0x0064, B:36:0x0066, B:38:0x0078, B:43:0x0086, B:45:0x008c, B:47:0x0090, B:49:0x00a2, B:51:0x00c1, B:54:0x00fd, B:56:0x016b, B:57:0x0173, B:59:0x021c, B:60:0x029f, B:65:0x0322, B:66:0x034b, B:64:0x02eb, B:69:0x0385, B:70:0x0388, B:27:0x0053, B:29:0x0057, B:31:0x005b, B:15:0x0032, B:17:0x0038, B:19:0x003e, B:21:0x0044, B:22:0x0049, B:8:0x001e, B:10:0x0022, B:37:0x006d, B:48:0x0096, B:50:0x00ab), top: B:76:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0057 A[Catch: Exception -> 0x0389, TryCatch #1 {Exception -> 0x0389, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0015, B:11:0x0024, B:13:0x002c, B:33:0x0060, B:35:0x0064, B:36:0x0066, B:38:0x0078, B:43:0x0086, B:45:0x008c, B:47:0x0090, B:49:0x00a2, B:51:0x00c1, B:54:0x00fd, B:56:0x016b, B:57:0x0173, B:59:0x021c, B:60:0x029f, B:65:0x0322, B:66:0x034b, B:64:0x02eb, B:69:0x0385, B:70:0x0388, B:27:0x0053, B:29:0x0057, B:31:0x005b, B:15:0x0032, B:17:0x0038, B:19:0x003e, B:21:0x0044, B:22:0x0049, B:8:0x001e, B:10:0x0022, B:37:0x006d, B:48:0x0096, B:50:0x00ab), top: B:76:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:56:0x016b A[Catch: Exception -> 0x0389, TryCatch #1 {Exception -> 0x0389, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0015, B:11:0x0024, B:13:0x002c, B:33:0x0060, B:35:0x0064, B:36:0x0066, B:38:0x0078, B:43:0x0086, B:45:0x008c, B:47:0x0090, B:49:0x00a2, B:51:0x00c1, B:54:0x00fd, B:56:0x016b, B:57:0x0173, B:59:0x021c, B:60:0x029f, B:65:0x0322, B:66:0x034b, B:64:0x02eb, B:69:0x0385, B:70:0x0388, B:27:0x0053, B:29:0x0057, B:31:0x005b, B:15:0x0032, B:17:0x0038, B:19:0x003e, B:21:0x0044, B:22:0x0049, B:8:0x001e, B:10:0x0022, B:37:0x006d, B:48:0x0096, B:50:0x00ab), top: B:76:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x021c A[Catch: Exception -> 0x0389, TryCatch #1 {Exception -> 0x0389, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0015, B:11:0x0024, B:13:0x002c, B:33:0x0060, B:35:0x0064, B:36:0x0066, B:38:0x0078, B:43:0x0086, B:45:0x008c, B:47:0x0090, B:49:0x00a2, B:51:0x00c1, B:54:0x00fd, B:56:0x016b, B:57:0x0173, B:59:0x021c, B:60:0x029f, B:65:0x0322, B:66:0x034b, B:64:0x02eb, B:69:0x0385, B:70:0x0388, B:27:0x0053, B:29:0x0057, B:31:0x005b, B:15:0x0032, B:17:0x0038, B:19:0x003e, B:21:0x0044, B:22:0x0049, B:8:0x001e, B:10:0x0022, B:37:0x006d, B:48:0x0096, B:50:0x00ab), top: B:76:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x02eb A[Catch: Exception -> 0x0389, TryCatch #1 {Exception -> 0x0389, blocks: (B:3:0x0009, B:5:0x000f, B:7:0x0015, B:11:0x0024, B:13:0x002c, B:33:0x0060, B:35:0x0064, B:36:0x0066, B:38:0x0078, B:43:0x0086, B:45:0x008c, B:47:0x0090, B:49:0x00a2, B:51:0x00c1, B:54:0x00fd, B:56:0x016b, B:57:0x0173, B:59:0x021c, B:60:0x029f, B:65:0x0322, B:66:0x034b, B:64:0x02eb, B:69:0x0385, B:70:0x0388, B:27:0x0053, B:29:0x0057, B:31:0x005b, B:15:0x0032, B:17:0x0038, B:19:0x003e, B:21:0x0044, B:22:0x0049, B:8:0x001e, B:10:0x0022, B:37:0x006d, B:48:0x0096, B:50:0x00ab), top: B:76:0x0009, inners: #0 }] */
    public 1Jx render(2Gk r101) {
        User userA08;
        Name name;
        String str;
        String strA00;
        String strA01;
        2UQ r2;
        MontageCard montageCard;
        MontageBucketPreview montageBucketPreview;
        boolean z;
        Uri uri;
        boolean z2;
        20X r14;
        ArrayList arrayListA0z;
        MigColorScheme migColorScheme;
        long jA0G;
        long jA07;
        5nA r27;
        1Rt r1;
        2ow r8;
        L86 l86;
        MontageBucketPreview montageBucketPreview2;
        csz.A0q(r101, 0);
        try {
            7Gy r6 = this.A03;
            if (r6 != null) {
                userA08 = r6.A08();
                if (userA08 != null) {
                    name = userA08.A0b;
                    str = name.firstName;
                    strA00 = str;
                    if (str != null || strA00.length() == 0) {
                        if (userA08.A0C() || !((strA01 = name.A00()) == null || strA01.length() == 0)) {
                            strA00 = name.A00();
                        } else {
                            strA00 = userA08.A1T;
                        }
                    }
                    if (strA00 != null) {
                        if (r6 != null || (montageBucketPreview2 = r6.A08) == null) {
                            r2 = this.A05;
                            if (r2 != null || (montageBucketPreview = r2.A03) == null) {
                                montageCard = null;
                            } else {
                                montageCard = montageBucketPreview.A07;
                            }
                        } else {
                            montageCard = montageBucketPreview2.A07;
                        }
                        r101.A09(-1506658132, 0);
                        z = true;
                        try {
                            uri = (Uri) C1664L9f.A01(r101, montageCard, this, new Object[]{montageCard}, 3);
                            r101.A07();
                            z2 = this.A0B;
                            if (z2 || r6 == null || (!r6.A0A() && !r6.A0F)) {
                                z = false;
                            }
                            r101.A09(-1506658131, 0);
                            2Vu r13 = 2Vk.A01(r101, L75.A04(123), 1OA.A00);
                            r101.A07();
                            r101.A09(-1506658130, 0);
                            2mN r7 = Fv3.A0X("press");
                            r7.A04(2ae.A05);
                            Fv3.A1F(7Ic.A00, r7, 150);
                            2mc.A00(r101, r7);
                            r14 = Fv3.A0R(r101);
                            Float fValueOf = Float.valueOf(0.0f);
                            1Rt r53 = 20Y.A0c(2QL.A0Q(r14, (1S9) null, (Float) null, fValueOf, (Float) null), false);
                            2JS r58 = 2JS.A06;
                            ArrayList arrayListA0z2 = 001.A0z();
                            1Rt r10 = 2QL.A0Q(r14, (1S9) null, (Float) null, fValueOf, (Float) null);
                            FbUserSession fbUserSession = this.A00;
                            1PS r9 = r101.A0D;
                            Context context = r9.A0B;
                            23E r3 = this.A09;
                            1Rt r90 = 2QR.A06(2QR.A07(20Y.A0W(20Y.A0V(L8W.A00(4bK.A01(r9, 20Y.A0E(20Y.A0c(Fv5.A0P(r10, 2Q3.A00(context, fbUserSession, r3)), false), 4HX.A1X(r13) ? 0.9f : 1.0f), "press"), this, 85), C6616NOn.A02(r101, this, 114)), L8W.A03(r13, 86)), L8W.A03(this, 87), 0.0f, 0.0f), L8W.A03(this, 88), 0.0f, 0.0f);
                            2JS r84 = 2JS.A04;
                            ArrayList arrayListA0z3 = 001.A0z();
                            float fA00 = 2Q3.A00(context, fbUserSession, r3);
                            1Rt r80 = 2H1.A0E(r14, Fv3.A03(fA00));
                            2JR r85 = 2JR.A03;
                            ArrayList arrayListA0z4 = 001.A0z();
                            1Rt r70 = 2QL.A0U(Fv7.A0X(r14, fA00 - 16.0f), 2ZX.A03);
                            arrayListA0z = 001.A0z();
                            float fA01 = 2Q3.A00(context, fbUserSession, r3) - 16.0f;
                            int iA02 = Fv5.A02(r101, fA01);
                            if (uri == null) {
                                0sS.A0E("InboxTrayStoryPreviewPog", "createStoryPreviewImage imageUri null");
                            }
                            8f2 r11 = Fv4.A0D(uri, r9);
                            r11.A28(A0C);
                            2Qr r12 = new 2Qr(2Qp.A0i);
                            migColorScheme = this.A08;
                            r12.A02(migColorScheme.C41());
                            r12.A0a = true;
                            r12.A00(migColorScheme.C41());
                            r12.A0Y = true;
                            Fv8.A1I(r12, iA02);
                            jA0G = 2J6.A0G();
                            Fv3.A1M(r12, Fv3.A00(r101, jA0G));
                            r12.A01 = 0;
                            ANS.A1A(r11, r12);
                            r11.A0f(fA01);
                            r11.A0S(fA01);
                            Fv7.A1I(r11, arrayListA0z);
                            1Rt r4 = 2QL.A06(r14);
                            jA07 = 2J6.A07();
                            1Rt r60 = Fv8.A0V(r4, jA07);
                            ArrayList arrayListA0z5 = 001.A0z();
                            UserKey userKey = this.A0A;
                            2sW r28 = 2sV.A04;
                            2qm r30 = 2qm.A09;
                            r27 = null;
                            arrayListA0z5.add(new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, r28, 2sZ.A02, r30, r30, 2sY.A05, migColorScheme, userKey, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, migColorScheme.BU8(), false, false, false));
                            arrayListA0z.add(new 2IP(r60, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                            if (z) {
                                1Rt r34 = Fv4.A0S(Fv8.A0U(2QL.A06(r14), jA07), jA0G);
                                ArrayList arrayListA0z6 = 001.A0z();
                                1Rt r24 = Fv4.A0S(Fv8.A0V(AbstractC1601L6u.A0X(r14, new 33t(r14, AbstractC1601L6u.A04(r101, 16.0f), migColorScheme.AzA(), 0, 0), arrayListA0z6), 2J6.A06()), 2J6.A0E());
                                ArrayList arrayListA0z7 = 001.A0z();
                                arrayListA0z7.add(new 33t(r14, r101.Fzs(2J6.A0U()), migColorScheme.BpM(), 0, 0));
                                r27 = null;
                                arrayListA0z6.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                                arrayListA0z.add(new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                            }
                            arrayListA0z4.add(new 2IP(r70, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                            arrayListA0z3.add(new 2IP(r80, (1S9) null, (1S9) null, (2JS) null, r84, r85, (5tT) null, (String) null, arrayListA0z4, false));
                            r1 = ANS.A0P(Fv5.A0P(r14, 75.0d), jA07);
                            r8 = this.A06;
                            if (r8 != null || z2) {
                                l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, r27, r1, 2Qs.A02, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                            } else {
                                2QF r15 = 2QF.A0B;
                                2QF r16 = 2QF.A0D;
                                20V r5 = 20V.A0A;
                                l86 = new L86();
                                l86.A08 = strA00;
                                l86.A07 = migColorScheme;
                                l86.A06 = r8;
                                l86.A01 = 0;
                                l86.A0B = false;
                                l86.A0A = true;
                                l86.A04 = r15;
                                l86.A03 = r16;
                                l86.A09 = false;
                                l86.A02 = r1;
                                l86.A05 = r5;
                                l86.A00 = 1;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            arrayListA0z3.add(l86);
                            arrayListA0z2.add(new 2IP(r90, (1S9) null, (1S9) null, (2JS) null, r84, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                            return new 2JV(r53, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r58, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                        } catch (Throwable th) {
                            r101.A07();
                            throw th;
                        }
                    }
                }
            } else {
                2UQ r17 = this.A05;
                if (r17 != null) {
                    userA08 = r17.A05;
                    name = userA08.A0b;
                    str = name.firstName;
                    strA00 = str;
                    if (str != null) {
                        if (userA08.A0C()) {
                            strA00 = name.A00();
                        } else {
                            strA00 = name.A00();
                        }
                    } else if (userA08.A0C()) {
                        strA00 = name.A00();
                    } else {
                        strA00 = name.A00();
                    }
                    if (strA00 != null) {
                        if (r6 != null) {
                            r2 = this.A05;
                            if (r2 != null) {
                                montageCard = null;
                            } else {
                                montageCard = null;
                            }
                        } else {
                            r2 = this.A05;
                            if (r2 != null) {
                                montageCard = null;
                            } else {
                                montageCard = null;
                            }
                        }
                        r101.A09(-1506658132, 0);
                        z = true;
                        uri = (Uri) C1664L9f.A01(r101, montageCard, this, new Object[]{montageCard}, 3);
                        r101.A07();
                        z2 = this.A0B;
                        if (z2) {
                            z = false;
                        } else {
                            z = false;
                        }
                        r101.A09(-1506658131, 0);
                        2Vu r18 = 2Vk.A01(r101, L75.A04(123), 1OA.A00);
                        r101.A07();
                        r101.A09(-1506658130, 0);
                        2mN r19 = Fv3.A0X("press");
                        r19.A04(2ae.A05);
                        Fv3.A1F(7Ic.A00, r19, 150);
                        2mc.A00(r101, r19);
                        r14 = Fv3.A0R(r101);
                        Float fValueOf2 = Float.valueOf(0.0f);
                        1Rt r54 = 20Y.A0c(2QL.A0Q(r14, (1S9) null, (Float) null, fValueOf2, (Float) null), false);
                        2JS r59 = 2JS.A06;
                        ArrayList arrayListA0z8 = 001.A0z();
                        1Rt r110 = 2QL.A0Q(r14, (1S9) null, (Float) null, fValueOf2, (Float) null);
                        FbUserSession fbUserSession2 = this.A00;
                        1PS r20 = r101.A0D;
                        Context context2 = r20.A0B;
                        23E r21 = this.A09;
                        1Rt r91 = 2QR.A06(2QR.A07(20Y.A0W(20Y.A0V(L8W.A00(4bK.A01(r20, 20Y.A0E(20Y.A0c(Fv5.A0P(r110, 2Q3.A00(context2, fbUserSession2, r21)), false), 4HX.A1X(r18) ? 0.9f : 1.0f), "press"), this, 85), C6616NOn.A02(r101, this, 114)), L8W.A03(r18, 86)), L8W.A03(this, 87), 0.0f, 0.0f), L8W.A03(this, 88), 0.0f, 0.0f);
                        2JS r86 = 2JS.A04;
                        ArrayList arrayListA0z9 = 001.A0z();
                        float fA02 = 2Q3.A00(context2, fbUserSession2, r21);
                        1Rt r81 = 2H1.A0E(r14, Fv3.A03(fA02));
                        2JR r87 = 2JR.A03;
                        ArrayList arrayListA0z10 = 001.A0z();
                        1Rt r71 = 2QL.A0U(Fv7.A0X(r14, fA02 - 16.0f), 2ZX.A03);
                        arrayListA0z = 001.A0z();
                        float fA03 = 2Q3.A00(context2, fbUserSession2, r21) - 16.0f;
                        int iA03 = Fv5.A02(r101, fA03);
                        if (uri == null) {
                            0sS.A0E("InboxTrayStoryPreviewPog", "createStoryPreviewImage imageUri null");
                        }
                        8f2 r111 = Fv4.A0D(uri, r20);
                        r111.A28(A0C);
                        2Qr r112 = new 2Qr(2Qp.A0i);
                        migColorScheme = this.A08;
                        r112.A02(migColorScheme.C41());
                        r112.A0a = true;
                        r112.A00(migColorScheme.C41());
                        r112.A0Y = true;
                        Fv8.A1I(r112, iA03);
                        jA0G = 2J6.A0G();
                        Fv3.A1M(r112, Fv3.A00(r101, jA0G));
                        r112.A01 = 0;
                        ANS.A1A(r111, r112);
                        r111.A0f(fA03);
                        r111.A0S(fA03);
                        Fv7.A1I(r111, arrayListA0z);
                        1Rt r22 = 2QL.A06(r14);
                        jA07 = 2J6.A07();
                        1Rt r61 = Fv8.A0V(r22, jA07);
                        ArrayList arrayListA0z11 = 001.A0z();
                        UserKey userKey2 = this.A0A;
                        2sW r29 = 2sV.A04;
                        2qm r31 = 2qm.A09;
                        r27 = null;
                        arrayListA0z11.add(new 3HB(fbUserSession2, (5nA) null, (1Rt) null, (5bq) null, r29, 2sZ.A02, r31, r31, 2sY.A05, migColorScheme, userKey2, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, migColorScheme.BU8(), false, false, false));
                        arrayListA0z.add(new 2IP(r61, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false));
                        if (z) {
                            1Rt r35 = Fv4.A0S(Fv8.A0U(2QL.A06(r14), jA07), jA0G);
                            ArrayList arrayListA0z12 = 001.A0z();
                            1Rt r25 = Fv4.A0S(Fv8.A0V(AbstractC1601L6u.A0X(r14, new 33t(r14, AbstractC1601L6u.A04(r101, 16.0f), migColorScheme.AzA(), 0, 0), arrayListA0z12), 2J6.A06()), 2J6.A0E());
                            ArrayList arrayListA0z13 = 001.A0z();
                            arrayListA0z13.add(new 33t(r14, r101.Fzs(2J6.A0U()), migColorScheme.BpM(), 0, 0));
                            r27 = null;
                            arrayListA0z12.add(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z13, false));
                            arrayListA0z.add(new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false));
                        }
                        arrayListA0z10.add(new 2IP(r71, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                        arrayListA0z9.add(new 2IP(r81, (1S9) null, (1S9) null, (2JS) null, r86, r87, (5tT) null, (String) null, arrayListA0z10, false));
                        r1 = ANS.A0P(Fv5.A0P(r14, 75.0d), jA07);
                        r8 = this.A06;
                        if (r8 != null) {
                            l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, r27, r1, 2Qs.A02, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                        } else {
                            l86 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, r27, r1, 2Qs.A02, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0A, migColorScheme, (4Yd) null, (4Yc) null, strA00, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                        }
                        arrayListA0z9.add(l86);
                        arrayListA0z8.add(new 2IP(r91, (1S9) null, (1S9) null, (2JS) null, r86, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false));
                        return new 2JV(r54, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r59, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false);
                    }
                }
            }
            0sS.A0E("InboxTrayStoryPreviewPog", "getUserDisplayName returned null, cannot render component");
            return null;
        } catch (Exception e) {
            0sS.A0N("InboxTrayStoryPreviewPog", e, "Error rendering InboxTrayStoryPreviewPog component");
            return null;
        }
    }
}
