package X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3616Lvx extends 1NX {
    public static final 1zw A0I = 1zw.A07;
    public static final String[] A0J = {"qs_reply_media_mic", "qs_reply_media_gif", "qs_reply_media_reply_with_instant"};
    public int A00;
    public FbUserSession A01;
    public 1PX A02;
    public 1PX A03;
    public 5nA A04;
    public C2517LdS A05;
    public hVi A06;
    public 5OT A07;
    public 66S A08;
    public Integer A09;
    public List A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function1 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x0125 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:49:0x012b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0139  */
    /* JADX WARN: Code duplicated, block: B:56:0x0173  */
    /* JADX WARN: Code duplicated, block: B:57:0x0176  */
    /* JADX WARN: Code duplicated, block: B:58:0x0179  */
    /* JADX WARN: Code duplicated, block: B:66:0x019c A[PHI: r13
      0x019c: PHI (r13v2 float) = (r13v1 float), (r13v5 float) binds: [B:64:0x0196, B:59:0x017c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b3  */
    private final 2JV A03(Drawable drawable, Drawable drawable2, Drawable drawable3, 65P r38) {
        boolean z;
        float f;
        boolean z2;
        1Rt r2;
        1S9 r9;
        1S9 r19;
        1Rt r3;
        1Rt r7;
        long jA09;
        1PX r0;
        1S9 r5;
        C2517LdS c2517LdS;
        1S9 r1;
        1Rz r4;
        List list;
        Function0 function0;
        Function0 function1;
        1Rt r28;
        Function1 function2;
        EnumC4065MAk enumC4065MAk;
        Function0 function3 = this.A0C;
        if (function3 != null && this.A0D == null && this.A0B == null) {
            z = this.A0A.isEmpty();
        }
        hVi hvi = this.A06;
        boolean z3 = hvi.A0q;
        if (z3) {
            f = 44.0f;
        } else {
            if (!hvi.A0s) {
                f = 40.0f;
                if (!z) {
                    z2 = hvi.A0s;
                    r2 = 1Rt.A02;
                    if (z2) {
                        int i = hvi.A0X;
                        int i2 = hvi.A0P;
                        r7 = 2H1.A0D(r2, ((long) (i + i2)) | 9221401712017801216L);
                        jA09 = ((long) i2) | 9221401712017801216L;
                        r9 = null;
                        r19 = null;
                        r3 = 2H1.A0O(r7, 1S9.A06(jA09));
                    } else {
                        r9 = null;
                        r19 = null;
                        r3 = 2H1.A0M(r2, ANT.A0U(hvi.A0Y));
                    }
                }
                r0 = this.A02;
                if (r0 != null) {
                    r5 = 5H5.A00(r0, r2);
                } else {
                    r5 = r9;
                }
                2JS r23 = 2JS.A04;
                2JR r24 = 2JR.A05;
                1Rt r6 = 2QL.A0Q(r2, r9, r9, ANR.A0i(), r9).A00(r3);
                c2517LdS = this.A05;
                if (c2517LdS != null) {
                    r1 = c2517LdS.A01;
                } else {
                    r1 = r9;
                }
                1Rt r18 = AbstractC1601L6u.A0V(r6, r1, r5);
                r4 = Fv3.A0a();
                list = this.A0A;
                if (!list.isEmpty() && (function2 = this.A0E) != null) {
                    FbUserSession fbUserSession = this.A01;
                    5OT r8 = this.A07;
                    66S r10 = this.A08;
                    5nA r11 = this.A04;
                    1PX r12 = this.A03;
                    boolean z4 = this.A0H;
                    boolean z5 = this.A0G;
                    if (c2517LdS != null || (enumC4065MAk = c2517LdS.A02) == null) {
                        enumC4065MAk = EnumC4065MAk.ICONS;
                    }
                    boolean z6 = this.A0F;
                    18n.A1B(fbUserSession, r8, r10, r11);
                    csz.A0k(r12);
                    C3574LvH c3574LvH = new C3574LvH();
                    c3574LvH.A00 = fbUserSession;
                    c3574LvH.A06 = r8;
                    c3574LvH.A07 = r10;
                    c3574LvH.A03 = r11;
                    c3574LvH.A08 = list;
                    c3574LvH.A09 = function2;
                    c3574LvH.A05 = hvi;
                    c3574LvH.A02 = r12;
                    c3574LvH.A0D = z4;
                    c3574LvH.A0B = z5;
                    c3574LvH.A01 = r9;
                    c3574LvH.A0A = z6;
                    c3574LvH.A04 = enumC4065MAk;
                    c3574LvH.A0C = false;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r4.A00(c3574LvH);
                }
                function0 = this.A0D;
                if (function0 != null) {
                    if (c2517LdS != null) {
                        r9 = c2517LdS.A00(r38.BMg(), "qs_reply_media_mic");
                    }
                    r4.A00(A04(drawable, r38, r9, r2, "quicksnap_reply_voice_button", function0, f, 2132036035));
                }
                function1 = this.A0B;
                if (function1 != null) {
                    if (c2517LdS != null) {
                        r28 = c2517LdS.A00(r38.BMg(), "qs_reply_media_gif");
                    } else {
                        r28 = null;
                    }
                    r4.A00(A04(drawable2, r38, r28, r2, "quicksnap_reply_gif_button", function1, f, 2132036031));
                }
                if (drawable3 != null && function3 != null) {
                    r4.A00(A04(drawable3, r38, 20Y.A0J(r2, 2131430455).A00(c2517LdS != null ? c2517LdS.A00(r38.BMg(), "qs_reply_media_reply_with_instant") : null), Fv7.A0X(r2, z ? 24.0f : 20.0f), "quicksnap_reply_with_instant_button", function3, f, 2132035998));
                }
                return new 2JV(r18, r19, r19, r19, r19, r23, r24, r19, r19, r4.A00, false);
            }
            f = 36.0f;
        }
        if (z) {
            float fA00 = AbstractC1600L6t.A00(f, 24.0f);
            r2 = 1Rt.A02;
            r7 = r2;
            jA09 = Fv3.A03(22.0f - fA00);
        } else {
            if (!z3) {
                z2 = hvi.A0s;
                r2 = 1Rt.A02;
                if (z2) {
                    int i3 = hvi.A0X;
                    int i4 = hvi.A0P;
                    r7 = 2H1.A0D(r2, ((long) (i3 + i4)) | 9221401712017801216L);
                    jA09 = ((long) i4) | 9221401712017801216L;
                } else {
                    r9 = null;
                    r19 = null;
                    r3 = 2H1.A0M(r2, ANT.A0U(hvi.A0Y));
                }
                r0 = this.A02;
                if (r0 != null) {
                    r5 = 5H5.A00(r0, r2);
                } else {
                    r5 = r9;
                }
                2JS r25 = 2JS.A04;
                2JR r26 = 2JR.A05;
                1Rt r13 = 2QL.A0Q(r2, r9, r9, ANR.A0i(), r9).A00(r3);
                c2517LdS = this.A05;
                if (c2517LdS != null) {
                    r1 = c2517LdS.A01;
                } else {
                    r1 = r9;
                }
                1Rt r110 = AbstractC1601L6u.A0V(r13, r1, r5);
                r4 = Fv3.A0a();
                list = this.A0A;
                if (!list.isEmpty()) {
                    FbUserSession fbUserSession2 = this.A01;
                    5OT r14 = this.A07;
                    66S r15 = this.A08;
                    5nA r16 = this.A04;
                    1PX r17 = this.A03;
                    boolean z7 = this.A0H;
                    boolean z8 = this.A0G;
                    if (c2517LdS != null) {
                        enumC4065MAk = EnumC4065MAk.ICONS;
                    } else {
                        enumC4065MAk = EnumC4065MAk.ICONS;
                    }
                    boolean z9 = this.A0F;
                    18n.A1B(fbUserSession2, r14, r15, r16);
                    csz.A0k(r17);
                    C3574LvH c3574LvH2 = new C3574LvH();
                    c3574LvH2.A00 = fbUserSession2;
                    c3574LvH2.A06 = r14;
                    c3574LvH2.A07 = r15;
                    c3574LvH2.A03 = r16;
                    c3574LvH2.A08 = list;
                    c3574LvH2.A09 = function2;
                    c3574LvH2.A05 = hvi;
                    c3574LvH2.A02 = r17;
                    c3574LvH2.A0D = z7;
                    c3574LvH2.A0B = z8;
                    c3574LvH2.A01 = r9;
                    c3574LvH2.A0A = z9;
                    c3574LvH2.A04 = enumC4065MAk;
                    c3574LvH2.A0C = false;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r4.A00(c3574LvH2);
                }
                function0 = this.A0D;
                if (function0 != null) {
                    if (c2517LdS != null) {
                        r9 = c2517LdS.A00(r38.BMg(), "qs_reply_media_mic");
                    }
                    r4.A00(A04(drawable, r38, r9, r2, "quicksnap_reply_voice_button", function0, f, 2132036035));
                }
                function1 = this.A0B;
                if (function1 != null) {
                    if (c2517LdS != null) {
                        r28 = c2517LdS.A00(r38.BMg(), "qs_reply_media_gif");
                    } else {
                        r28 = null;
                    }
                    r4.A00(A04(drawable2, r38, r28, r2, "quicksnap_reply_gif_button", function1, f, 2132036031));
                }
                if (drawable3 != null) {
                    if (z) {
                    }
                    r4.A00(A04(drawable3, r38, 20Y.A0J(r2, 2131430455).A00(c2517LdS != null ? c2517LdS.A00(r38.BMg(), "qs_reply_media_reply_with_instant") : null), Fv7.A0X(r2, z ? 24.0f : 20.0f), "quicksnap_reply_with_instant_button", function3, f, 2132035998));
                }
                return new 2JV(r110, r19, r19, r19, r19, r25, r26, r19, r19, r4.A00, false);
            }
            r2 = 1Rt.A02;
            r7 = 2H1.A0D(r2, 2J6.A0d(52));
            jA09 = 2J6.A09();
        }
        r9 = null;
        r19 = null;
        r3 = 2H1.A0O(r7, 1S9.A06(jA09));
        r0 = this.A02;
        if (r0 != null) {
            r5 = 5H5.A00(r0, r2);
        } else {
            r5 = r9;
        }
        2JS r27 = 2JS.A04;
        2JR r29 = 2JR.A05;
        1Rt r111 = 2QL.A0Q(r2, r9, r9, ANR.A0i(), r9).A00(r3);
        c2517LdS = this.A05;
        if (c2517LdS != null) {
            r1 = c2517LdS.A01;
        } else {
            r1 = r9;
        }
        1Rt r112 = AbstractC1601L6u.A0V(r111, r1, r5);
        r4 = Fv3.A0a();
        list = this.A0A;
        if (!list.isEmpty()) {
            FbUserSession fbUserSession3 = this.A01;
            5OT r113 = this.A07;
            66S r114 = this.A08;
            5nA r115 = this.A04;
            1PX r116 = this.A03;
            boolean z10 = this.A0H;
            boolean z11 = this.A0G;
            if (c2517LdS != null) {
                enumC4065MAk = EnumC4065MAk.ICONS;
            } else {
                enumC4065MAk = EnumC4065MAk.ICONS;
            }
            boolean z12 = this.A0F;
            18n.A1B(fbUserSession3, r113, r114, r115);
            csz.A0k(r116);
            C3574LvH c3574LvH3 = new C3574LvH();
            c3574LvH3.A00 = fbUserSession3;
            c3574LvH3.A06 = r113;
            c3574LvH3.A07 = r114;
            c3574LvH3.A03 = r115;
            c3574LvH3.A08 = list;
            c3574LvH3.A09 = function2;
            c3574LvH3.A05 = hvi;
            c3574LvH3.A02 = r116;
            c3574LvH3.A0D = z10;
            c3574LvH3.A0B = z11;
            c3574LvH3.A01 = r9;
            c3574LvH3.A0A = z12;
            c3574LvH3.A04 = enumC4065MAk;
            c3574LvH3.A0C = false;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r4.A00(c3574LvH3);
        }
        function0 = this.A0D;
        if (function0 != null) {
            if (c2517LdS != null) {
                r9 = c2517LdS.A00(r38.BMg(), "qs_reply_media_mic");
            }
            r4.A00(A04(drawable, r38, r9, r2, "quicksnap_reply_voice_button", function0, f, 2132036035));
        }
        function1 = this.A0B;
        if (function1 != null) {
            if (c2517LdS != null) {
                r28 = c2517LdS.A00(r38.BMg(), "qs_reply_media_gif");
            } else {
                r28 = null;
            }
            r4.A00(A04(drawable2, r38, r28, r2, "quicksnap_reply_gif_button", function1, f, 2132036031));
        }
        if (drawable3 != null) {
            if (z) {
            }
            r4.A00(A04(drawable3, r38, 20Y.A0J(r2, 2131430455).A00(c2517LdS != null ? c2517LdS.A00(r38.BMg(), "qs_reply_media_reply_with_instant") : null), Fv7.A0X(r2, z ? 24.0f : 20.0f), "quicksnap_reply_with_instant_button", function3, f, 2132035998));
        }
        return new 2JV(r112, r19, r19, r19, r19, r27, r29, r19, r19, r4.A00, false);
    }

    private final 2JV A04(Drawable drawable, 65P r14, 1Rt r15, 1Rt r16, String str, Function0 function0, float f, int i) {
        2JS r6 = 2JS.A04;
        2JR r7 = 2JR.A03;
        20X r2 = 1Rt.A02;
        1Rt r0 = 20Y.A0S(Fv4.A0V(Fv3.A0U(Fv7.A0X(r2, f)), r14, i), str);
        boolean z = this.A0G;
        1Rt r1 = 20Y.A0B(20Y.A0C(20Y.A0e(r0, z), z ? 1.0f : 0.5f));
        if (z && !this.A0F) {
            r1 = L8W.A00(r1, function0, 46);
        }
        if (this.A0F) {
            r1 = r1.A00(2Jv.A01(r2));
        }
        1Rt r3 = r1.A00(r15);
        ArrayList arrayListA0z = 001.A0z();
        Fv4.A0v(drawable, r16, arrayListA0z);
        return new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r6, r7, (5tT) null, (String) null, arrayListA0z, false);
    }

    private final C3627Lw9 A05(5nA r15, boolean z, boolean z2) {
        FbUserSession fbUserSession = this.A01;
        5OT r6 = this.A07;
        66S r7 = this.A08;
        return new C3627Lw9(fbUserSession, this.A03, this.A04, r15, this.A06, r6, r7, this.A09, this.A0H, this.A0G, z, z2, r6.A03);
    }

    public 1Jx render(2Gk r21) {
        csz.A0q(r21, 0);
        19I r2 = ANR.A0R();
        r21.A09(-1163769520, 0);
        try {
            Integer numValueOf = Integer.valueOf(this.A00);
            Drawable drawableA07 = Fv6.A07(r21, C6569NMr.A03(r2, this, 154), new Object[]{numValueOf});
            r21.A09(-1163769519, 0);
            Drawable drawableA08 = Fv6.A07(r21, C6569NMr.A03(r2, this, 153), new Object[]{numValueOf});
            r21.A09(-1163769518, 0);
            Function0 function0 = this.A0C;
            Drawable drawableA09 = Fv6.A07(r21, C6569NMr.A03(r21, this, 155), new Object[]{numValueOf, Boolean.valueOf(001.A1T(function0))});
            C2517LdS c2517LdS = this.A05;
            if (c2517LdS == null) {
                return (this.A07.A03 || (this.A0D == null && this.A0B == null && function0 == null)) ? A05(null, false, false) : A03(drawableA07, drawableA08, drawableA09, r21);
            }
            2JS r14 = 2JS.A04;
            2JR r15 = 2JR.A05;
            1Rt r9 = 2QL.A0Q(1Rt.A02, (1S9) null, (Float) null, ANR.A0i(), (Float) null);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(A03(drawableA07, drawableA08, drawableA09, r21));
            arrayListA0z.add(A05(c2517LdS.A00, c2517LdS.A04, c2517LdS.A05));
            return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, r15, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r21.A07();
            throw th;
        }
    }
}
