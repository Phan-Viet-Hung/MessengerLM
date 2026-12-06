package X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.profilephoto.FDSProfilePhoto;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LuA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3506LuA extends 1NX {
    public static final CallerContext A03 = CallerContext.A0A("ThreadsSocialProofMontageComponent");
    public FbUserSession A00;
    public XWI A01;
    public String A02;

    public C3506LuA(FbUserSession fbUserSession, XWI xwi, String str) {
        csz.A0n(fbUserSession);
        csz.A0o(xwi);
        this.A00 = fbUserSession;
        this.A01 = xwi;
        this.A02 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:104:0x0217  */
    /* JADX WARN: Code duplicated, block: B:107:0x0237 A[LOOP:1: B:105:0x0231->B:107:0x0237, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:65:0x0127  */
    /* JADX WARN: Code duplicated, block: B:67:0x012a  */
    /* JADX WARN: Code duplicated, block: B:68:0x012d  */
    /* JADX WARN: Code duplicated, block: B:76:0x014c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0155 A[PHI: r4
      0x0155: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v8 java.lang.String), (r4v8 java.lang.String) binds: [B:78:0x0151, B:21:0x006e, B:23:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:86:0x0192  */
    /* JADX WARN: Code duplicated, block: B:89:0x019c  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b5  */
    public 1Jx render(2Gk r50) {
        InterfaceC6958Nan interfaceC6958NanAFG;
        int iDKn;
        String strBnA;
        String strBnA2;
        1G5 r2;
        String strD4r;
        String strA0J;
        int i;
        ImmutableList.Builder builder;
        2JS r14;
        20X r9;
        long jA0E;
        ArrayList arrayListA0z;
        long jA07;
        2JR r23;
        ArrayList arrayListA0z2;
        DPY dpyA0V;
        SpannableStringBuilder spannableStringBuilderA0A;
        String str;
        int iA0V;
        String str2;
        int iA0V2;
        ImmutableList immutableListCTB;
        List<1xS> listA1S;
        MI2 mi2;
        String strCj3;
        int i2;
        NVP nvp;
        ImmutableList immutableListCTB2;
        NVP nvp2;
        csz.A0q(r50, 0);
        r50.A09(810981187, 0);
        try {
            2Vu r3 = L7B.A02(r50, 137);
            r50.A09(810981188, 0);
            2Vw.A00(r50, C6571NMt.A02(r50, r3, this, 69), new Object[]{Unit.INSTANCE});
            NVQ nvq = (NVQ) Fv4.A0i(r50, r3);
            if (nvq != null) {
                interfaceC6958NanAFG = nvq.AFG();
                iDKn = interfaceC6958NanAFG.DKn();
            } else {
                interfaceC6958NanAFG = null;
                iDKn = 0;
            }
            boolean zA1Y = 18k.A1Y(1B2.A06(), 72339545759026214L);
            if (iDKn == 0) {
                return AbstractC1600L6t.A0P();
            }
            if (interfaceC6958NanAFG == null || (immutableListCTB2 = interfaceC6958NanAFG.CTB()) == null || (nvp2 = (NVP) QJb.A13(immutableListCTB2, 0)) == null) {
                strBnA = null;
                if (interfaceC6958NanAFG == null) {
                    strBnA2 = null;
                }
                r2 = 7Br.A1D();
                strD4r = interfaceC6958NanAFG != null ? interfaceC6958NanAFG.D4r() : null;
                r2.element = strD4r;
                if (strD4r != null || strD4r.length() == 0) {
                    if (strBnA != null || strBnA.length() == 0) {
                        strA0J = "";
                    } else {
                        boolean zA1Y2 = 18k.A1Y(1B2.A06(), 72339545759157287L);
                        if (iDKn == 1) {
                            i = 2132038120;
                            if (zA1Y2) {
                                i = 2132038121;
                            }
                        } else if (iDKn == 2 || strBnA2 == null) {
                            i = 2132038122;
                            if (zA1Y2) {
                                i = 2132038123;
                            }
                        } else if (zA1Y2) {
                            i = 2132038119;
                        } else {
                            strA0J = Fv5.A0y(r50, strBnA, strBnA2, 2132038118);
                        }
                        strA0J = 2ZT.A0J(r50, strBnA, i);
                    }
                    r2.element = strA0J;
                }
                builder = ImmutableList.builder();
                if (interfaceC6958NanAFG != null && (immutableListCTB = interfaceC6958NanAFG.CTB()) != null) {
                    listA1S = QJb.A1S(QJb.A1a(immutableListCTB), zA1Y ? 5 : 4);
                    if (listA1S != null) {
                        for (1xS r10 : listA1S) {
                            if (zA1Y) {
                                i2 = r10.A00;
                                if (i2 <= 2) {
                                    mi2 = MI2.SIZE_96;
                                } else if (i2 != 3) {
                                    mi2 = MI2.SIZE_60;
                                } else {
                                    mi2 = MI2.SIZE_72;
                                }
                            } else {
                                mi2 = MI2.SIZE_72;
                            }
                            strCj3 = ((NVP) r10.A01).AFH().Cj3();
                            if (strCj3 == null) {
                                strCj3 = "";
                            }
                            builder.add(new FDSProfilePhoto(null, A03, 1js.A2N, null, null, mi2, EnumC4057MAc.ACTOR, null, null, strCj3, (String) r2.element, L89.A00(interfaceC6958NanAFG, this, r2, 59), false));
                        }
                    }
                }
                r14 = 2JS.A04;
                r9 = 1Rt.A02;
                jA0E = 2J6.A0E();
                1Rt r39 = 2H1.A02(2H1.A0W(r9, 1S9.A06(jA0E)));
                arrayListA0z = 001.A0z();
                if (zA1Y) {
                    ImmutableList immutableListA00 = 393.A00(builder);
                    C3208LpM c3208LpM = new C3208LpM();
                    c3208LpM.A00 = immutableListA00;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3208LpM);
                } else {
                    jA07 = 2J6.A07();
                    1Rt r28 = 2H1.A02(Fv8.A0W(r9, jA0E, jA07));
                    r23 = 2JR.A03;
                    arrayListA0z2 = 001.A0z();
                    dpyA0V = 18l.A0V(builder.build());
                    while (dpyA0V.hasNext()) {
                        arrayListA0z2.add(new 2JV(Fv6.A0O(r9, jA07), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r23, (5tT) null, (String) null, ANS.A0v(dpyA0V.next()), false));
                    }
                    arrayListA0z.add(new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, r23, (5tT) null, (String) null, arrayListA0z2, false));
                }
                Integer num = 0Rv.A0C;
                String str3 = (String) r2.element;
                spannableStringBuilderA0A = Fv3.A0A(str3);
                str = strBnA;
                if (strBnA == null) {
                    str = "";
                }
                iA0V = QJX.A0V(str3, str, 0, false);
                if (iA0V != -1) {
                    StyleSpan styleSpanA0J = AbstractC1600L6t.A0J(1);
                    if (strBnA == null) {
                        strBnA = "";
                    }
                    spannableStringBuilderA0A.setSpan(styleSpanA0J, iA0V, strBnA.length() + iA0V, -16777216);
                }
                str2 = strBnA2;
                if (strBnA2 == null) {
                    str2 = "";
                }
                iA0V2 = QJX.A0V(str3, str2, 0, false);
                if (iA0V2 != -1) {
                    StyleSpan styleSpanA0J2 = AbstractC1600L6t.A0J(1);
                    if (strBnA2 == null) {
                        strBnA2 = "";
                    }
                    spannableStringBuilderA0A.setSpan(styleSpanA0J2, iA0V2, strBnA2.length() + iA0V2, -16777216);
                }
                arrayListA0z.add(new LHX(Layout.Alignment.ALIGN_CENTER, null, null, null, (L78) L78.A02(L78.A00, null, null, null, 1S9.A06(jA0E), null, null).A0L(r14), new C5072MgU(spannableStringBuilderA0A, null), null, null, MBF.ON_SURFACE, null, null, null, num, 0Rv.A00, false, true));
                return new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            strBnA = nvp2.AFH().BnA();
            ImmutableList immutableListCTB3 = interfaceC6958NanAFG.CTB();
            if (immutableListCTB3 == null || (nvp = (NVP) QJb.A13(immutableListCTB3, 1)) == null) {
                strBnA2 = null;
            } else {
                strBnA2 = nvp.AFH().BnA();
            }
            r2 = 7Br.A1D();
            if (interfaceC6958NanAFG != null) {
            }
            r2.element = strD4r;
            if (strD4r != null) {
                if (strBnA != null) {
                    strA0J = "";
                } else {
                    strA0J = "";
                }
                r2.element = strA0J;
            } else {
                if (strBnA != null) {
                    strA0J = "";
                } else {
                    strA0J = "";
                }
                r2.element = strA0J;
            }
            builder = ImmutableList.builder();
            if (interfaceC6958NanAFG != null) {
                listA1S = QJb.A1S(QJb.A1a(immutableListCTB), zA1Y ? 5 : 4);
                if (listA1S != null) {
                    while (r10.hasNext()) {
                        if (zA1Y) {
                            mi2 = MI2.SIZE_72;
                        } else {
                            i2 = r10.A00;
                            if (i2 <= 2) {
                                mi2 = MI2.SIZE_96;
                            } else if (i2 != 3) {
                                mi2 = MI2.SIZE_60;
                            } else {
                                mi2 = MI2.SIZE_72;
                            }
                        }
                        strCj3 = ((NVP) r10.A01).AFH().Cj3();
                        if (strCj3 == null) {
                            strCj3 = "";
                        }
                        builder.add(new FDSProfilePhoto(null, A03, 1js.A2N, null, null, mi2, EnumC4057MAc.ACTOR, null, null, strCj3, (String) r2.element, L89.A00(interfaceC6958NanAFG, this, r2, 59), false));
                    }
                }
            }
            r14 = 2JS.A04;
            r9 = 1Rt.A02;
            jA0E = 2J6.A0E();
            1Rt r310 = 2H1.A02(2H1.A0W(r9, 1S9.A06(jA0E)));
            arrayListA0z = 001.A0z();
            if (zA1Y) {
                ImmutableList immutableListA01 = 393.A00(builder);
                C3208LpM c3208LpM2 = new C3208LpM();
                c3208LpM2.A00 = immutableListA01;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3208LpM2);
            } else {
                jA07 = 2J6.A07();
                1Rt r29 = 2H1.A02(Fv8.A0W(r9, jA0E, jA07));
                r23 = 2JR.A03;
                arrayListA0z2 = 001.A0z();
                dpyA0V = 18l.A0V(builder.build());
                while (dpyA0V.hasNext()) {
                    arrayListA0z2.add(new 2JV(Fv6.A0O(r9, jA07), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r23, (5tT) null, (String) null, ANS.A0v(dpyA0V.next()), false));
                }
                arrayListA0z.add(new 2JV(r29, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, r23, (5tT) null, (String) null, arrayListA0z2, false));
            }
            Integer num2 = 0Rv.A0C;
            String str4 = (String) r2.element;
            spannableStringBuilderA0A = Fv3.A0A(str4);
            str = strBnA;
            if (strBnA == null) {
                str = "";
            }
            iA0V = QJX.A0V(str4, str, 0, false);
            if (iA0V != -1) {
                StyleSpan styleSpanA0J3 = AbstractC1600L6t.A0J(1);
                if (strBnA == null) {
                    strBnA = "";
                }
                spannableStringBuilderA0A.setSpan(styleSpanA0J3, iA0V, strBnA.length() + iA0V, -16777216);
            }
            str2 = strBnA2;
            if (strBnA2 == null) {
                str2 = "";
            }
            iA0V2 = QJX.A0V(str4, str2, 0, false);
            if (iA0V2 != -1) {
                StyleSpan styleSpanA0J4 = AbstractC1600L6t.A0J(1);
                if (strBnA2 == null) {
                    strBnA2 = "";
                }
                spannableStringBuilderA0A.setSpan(styleSpanA0J4, iA0V2, strBnA2.length() + iA0V2, -16777216);
            }
            arrayListA0z.add(new LHX(Layout.Alignment.ALIGN_CENTER, null, null, null, (L78) L78.A02(L78.A00, null, null, null, 1S9.A06(jA0E), null, null).A0L(r14), new C5072MgU(spannableStringBuilderA0A, null), null, null, MBF.ON_SURFACE, null, null, null, num2, 0Rv.A00, false, true));
            return new 2IP(r310, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r50.A07();
            throw th;
        }
    }
}
