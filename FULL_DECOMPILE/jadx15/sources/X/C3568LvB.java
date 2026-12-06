package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3568LvB extends 1NX {
    public static final Integer A0B = 0Rv.A07;
    public InterfaceC6707NSb A00;
    public C5167Mi6 A01;
    public C6403NEb A02;
    public C4814Mc6 A03;
    public List A04;
    public List A05;
    public List A06;
    public Function0 A07;
    public NEU A08;
    public C5309Mm7 A09;
    public NTK A0A;

    public C3568LvB() {
        C5309Mm7 c5309Mm7A17 = Fv8.A17();
        this.A06 = null;
        this.A05 = null;
        this.A09 = c5309Mm7A17;
        this.A08 = null;
        this.A03 = null;
        this.A04 = null;
        this.A01 = null;
        this.A00 = null;
        this.A07 = null;
        this.A0A = null;
        this.A02 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:100:0x0262  */
    /* JADX WARN: Code duplicated, block: B:102:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:104:0x0306 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0308  */
    /* JADX WARN: Code duplicated, block: B:106:0x0316  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9 A[PHI: r7
      0x00c9: PHI (r7v11 java.lang.String) = (r7v5 java.lang.String), (r7v12 java.lang.String) binds: [B:69:0x01b0, B:36:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd A[DONT_INVERT, PHI: r7
      0x00cd: PHI (r7v10 java.lang.String) = (r7v5 java.lang.String), (r7v11 java.lang.String) binds: [B:69:0x01b0, B:38:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3 A[PHI: r6 r7
      0x00d3: PHI (r6v1 X.MGV) = (r6v6 X.MGV), (r6v8 X.MGV) binds: [B:41:0x00d1, B:38:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x00d3: PHI (r7v6 java.lang.String) = (r7v10 java.lang.String), (r7v11 java.lang.String) binds: [B:41:0x00d1, B:38:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7 A[DONT_INVERT, PHI: r6 r7
      0x00d7: PHI (r6v4 X.MGV) = (r6v1 X.MGV), (r6v6 X.MGV) binds: [B:43:0x00d5, B:41:0x00d1] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r7v9 java.lang.String) = (r7v6 java.lang.String), (r7v10 java.lang.String) binds: [B:43:0x00d5, B:41:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x014d  */
    /* JADX WARN: Code duplicated, block: B:55:0x017f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0183  */
    /* JADX WARN: Code duplicated, block: B:59:0x018a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0192  */
    /* JADX WARN: Code duplicated, block: B:62:0x0198  */
    /* JADX WARN: Code duplicated, block: B:63:0x019c  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:88:0x0226  */
    /* JADX WARN: Code duplicated, block: B:90:0x022a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0248  */
    /* JADX WARN: Code duplicated, block: B:95:0x024c  */
    /* JADX WARN: Code duplicated, block: B:98:0x025e  */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x0183, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01a2, please report this as an issue */
    public 1Jx render(2Gk r74) throws 0S4 {
        boolean z;
        boolean z2;
        C4814Mc6 c4814Mc6;
        1Rt r12;
        ArrayList arrayListA0z;
        boolean z3;
        C4814Mc6 c4814Mc7;
        float fFloatValue;
        float f;
        ArrayList arrayListA0z2;
        int i;
        int i2;
        C6403NEb c6403NEb;
        java.util.Map mapA0N;
        C4814Mc6 c4814Mc8;
        MGY mgy;
        C4814Mc6 c4814Mc9;
        MGY mgy2;
        Float f2;
        int i3;
        MGV mgv;
        MGY mgy3;
        long jA07;
        C4814Mc6 c4814Mc10;
        C5167Mi6 c5167Mi6;
        int i4;
        String strA0I;
        csz.A0q(r74, 0);
        float fA00 = AbstractC5346Mmq.A00(r74, MGT.A0P);
        r74.A09(114440062, 0);
        try {
            Drawable drawableA02 = AbstractC5189MiZ.A02(r74, new NMG(r74, this, fA00, 14), new Object[]{Float.valueOf(fA00)});
            r74.A07();
            QJa qJa = this.A04;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            1PS r0 = r74.A0D;
            Object objA0L = r0.A0L(0YG.class);
            r74.A09(114440063, 0);
            2Vw.A00(r74, C6562NMk.A04(this, 36), new Object[]{this.A08, this.A02});
            20X r1 = Fv3.A0R(r74);
            1Rt r63 = C6615NOm.A00(r1, r74, this, 143);
            ArrayList arrayListA0z3 = 001.A0z();
            int size = qJa.size();
            if (size > 3) {
                size = 3;
            }
            C5167Mi6 c5167Mi7 = this.A01;
            if (c5167Mi7 != null && c5167Mi7.A01) {
                z = true;
                C6403NEb c6403NEb2 = this.A02;
                if (c6403NEb2 != null) {
                    boolean z4 = c6403NEb2.A0o;
                    z2 = true;
                    if (!z4) {
                    }
                }
                c4814Mc6 = this.A03;
                if (c4814Mc6 != null || (r12 = c4814Mc6.A00) == null) {
                    if (z2) {
                        r12 = ANS.A0P(2H1.A0m(r1, Fv8.A0o(), Fv5.A0r()), 2J6.A0T());
                    } else if (z) {
                        r12 = 2H1.A0m(r1, Fv5.A0m(), Fv5.A0t());
                    } else {
                        r12 = 2H1.A0h(AbstractC5346Mmq.A0J(r74, r1, MGW.A17), Fv5.A0r(), Fv5.A0m());
                    }
                }
                if (drawableA02 != null) {
                    r12 = 20Y.A02(drawableA02, r12);
                }
                1Rt r50 = AbstractC1601L6u.A0V(20Y.A0S(2H1.A0B(r1, AbstractC5346Mmq.A08(r74, MGW.A18)), "meta_ai_sources"), r12, r1);
                arrayListA0z = 001.A0z();
                if ((c5167Mi7 != null || c5167Mi7.A0C) && size > 0) {
                    z3 = true;
                    c4814Mc7 = this.A03;
                    if (c4814Mc7 != null || (f2 = c4814Mc7.A04) == null) {
                        fFloatValue = 20.0f;
                    } else {
                        fFloatValue = f2.floatValue();
                    }
                    f = fFloatValue - 6.0f;
                    1Rt r19 = Fv5.A0P(2QL.A0U(r1, 2ZX.A03), (f * size) + 6.0f);
                    arrayListA0z2 = 001.A0z();
                    i = 0;
                    for (Object obj : QJb.A1S(qJa, size)) {
                        i2 = i + 1;
                        if (i < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        String str = (String) obj;
                        1Rt r52 = 2H1.A0I(20Y.A0K(Fv5.A0O(r1), 1S9.A04(2J6.A0d(1), -i)), Fv7.A0w(f * i));
                        ArrayList arrayListA0z4 = 001.A0z();
                        Uri uriA04 = null;
                        try {
                            uriA04 = 09E.A04(str);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        c6403NEb = this.A02;
                        if (c6403NEb != null || (mapA0N = c6403NEb.A0V) == null) {
                            mapA0N = 4NS.A0N();
                        }
                        Fqo fqoA03 = 8f3.A03(uriA04, mapA0N);
                        MC9 mc9 = MC9.ICON;
                        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
                        8f6 r32 = 8f6.A05;
                        1Rt r4 = Fv5.A0W(2QL.A05(r1), Fv3.A03(fFloatValue));
                        c4814Mc8 = this.A03;
                        if (c4814Mc8 != null || (mgy = c4814Mc8.A01) == null) {
                            mgy = MGY.A0G;
                        }
                        1Rt r13 = 2QL.A04(AbstractC5346Mmq.A0H(r74, r4, mgy, null));
                        9BM r8 = 1Oi.A01(r0);
                        c4814Mc9 = this.A03;
                        if (c4814Mc9 != null || (mgy2 = c4814Mc9.A01) == null) {
                            mgy2 = MGY.A0G;
                        }
                        int iA06 = AbstractC5346Mmq.A06(r74, mgy2, null);
                        2J8 r9 = 2J8.A09;
                        r8.A06(r9, 2.0f);
                        r8.A07(r9, iA06);
                        2J8 r10 = 2J8.A03;
                        r8.A06(r10, 2.0f);
                        r8.A07(r10, iA06);
                        2J8 r11 = 2J8.A08;
                        r8.A06(r11, 2.0f);
                        r8.A07(r11, iA06);
                        2J8 r14 = 2J8.A04;
                        r8.A06(r14, 2.0f);
                        r8.A07(r14, iA06);
                        r8.A02(fFloatValue / 2.0f);
                        arrayListA0z4.add(new GZk((ColorFilter) null, (Drawable) null, scaleType, new C5639Mt9(i, 2, r74, this), r32, fqoA03, (1Jx) null, r13.A00(2QL.A00(r8.A01(), AbstractC1601L6u.A0R(new L7W(13), r1))), mc9, (CharSequence) null, (Object) null, "MetaAISearchSourceComponent", (Function1) null, 0, true, false, true, false, false));
                        arrayListA0z2.add(new 2JV(r52, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                        i = i2;
                    }
                    arrayListA0z.add(7Bs.A0L(r19, arrayListA0z2, false));
                } else {
                    z3 = false;
                }
                if (c4814Mc6 == null && (strA0I = c4814Mc6.A05) != null) {
                    mgv = c4814Mc6.A03;
                    if (mgv == null) {
                        if (z) {
                            mgv = MGV.A0G;
                        } else {
                            mgv = MGV.A05;
                        }
                        if (c4814Mc6 == null) {
                            if (z) {
                                mgy3 = MGY.A0I;
                            } else {
                                mgy3 = MGY.A2p;
                            }
                        }
                    }
                    1QN r31 = 1QN.A01;
                    1Rt r15 = 2QL.A04(r1);
                    if (z3) {
                        jA07 = 2J6.A07();
                    } else {
                        jA07 = ANS.A07();
                    }
                    arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0T(r15, 1S9.A06(jA07)), r31, null, 1RT.A03, mgy3, mgv, GqK.A00, strA0I, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    2JV r6 = new 2JV(r50, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    Y8J y8jA0m = AbstractC1601L6u.A0m();
                    1Rt r5 = 20Y.A0f(Fv3.A0U(r1), true);
                    c4814Mc10 = this.A03;
                    if (c4814Mc10 != null) {
                        c5167Mi6 = this.A01;
                        if (c5167Mi6 != null) {
                            if (!c5167Mi6.A0H) {
                            }
                        }
                        strA0I = 2ZT.A0I(r74, i4);
                    } else {
                        c5167Mi6 = this.A01;
                        if (c5167Mi6 != null) {
                            if (!c5167Mi6.A0H) {
                            }
                        }
                        strA0I = 2ZT.A0I(r74, i4);
                    }
                    arrayListA0z3.add(AbstractC1600L6t.A0c(r6, 2Jv.A07(r5, strA0I), y8jA0m, new C6605NOc(28, objA0L, this, r74), null));
                    return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                }
                if (c5167Mi7 != null) {
                    i3 = !c5167Mi7.A0H ? 2132029701 : 2132029781;
                }
                String strA0I2 = 2ZT.A0I(r74, i3);
                if (c4814Mc6 != null) {
                    mgv = c4814Mc6.A03;
                    if (mgv == null) {
                        if (z) {
                            mgv = MGV.A0G;
                        } else {
                            mgv = MGV.A05;
                        }
                        if (c4814Mc6 == null) {
                        }
                    }
                    1QN r33 = 1QN.A01;
                    1Rt r16 = 2QL.A04(r1);
                    if (z3) {
                        jA07 = 2J6.A07();
                    } else {
                        jA07 = ANS.A07();
                    }
                    arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0T(r16, 1S9.A06(jA07)), r33, null, 1RT.A03, mgy3, mgv, GqK.A00, strA0I2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    2JV r7 = new 2JV(r50, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    Y8J y8jA0m2 = AbstractC1601L6u.A0m();
                    1Rt r17 = 20Y.A0f(Fv3.A0U(r1), true);
                    c4814Mc10 = this.A03;
                    if (c4814Mc10 != null || (strA0I = c4814Mc10.A05) == null) {
                        c5167Mi6 = this.A01;
                        if (c5167Mi6 != null) {
                            i4 = !c5167Mi6.A0H ? 2132029701 : 2132029781;
                        }
                        strA0I = 2ZT.A0I(r74, i4);
                    }
                    arrayListA0z3.add(AbstractC1600L6t.A0c(r7, 2Jv.A07(r17, strA0I), y8jA0m2, new C6605NOc(28, objA0L, this, r74), null));
                    return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                }
                if (z) {
                    mgv = MGV.A0G;
                } else {
                    mgv = MGV.A05;
                }
                if (c4814Mc6 == null) {
                }
                1QN r34 = 1QN.A01;
                1Rt r18 = 2QL.A04(r1);
                if (z3) {
                    jA07 = 2J6.A07();
                } else {
                    jA07 = ANS.A07();
                }
                arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0T(r18, 1S9.A06(jA07)), r34, null, 1RT.A03, mgy3, mgv, GqK.A00, strA0I2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                2JV r20 = new 2JV(r50, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                Y8J y8jA0m3 = AbstractC1601L6u.A0m();
                1Rt r110 = 20Y.A0f(Fv3.A0U(r1), true);
                c4814Mc10 = this.A03;
                if (c4814Mc10 != null) {
                    c5167Mi6 = this.A01;
                    if (c5167Mi6 != null) {
                        if (!c5167Mi6.A0H) {
                        }
                    }
                    strA0I = 2ZT.A0I(r74, i4);
                } else {
                    c5167Mi6 = this.A01;
                    if (c5167Mi6 != null) {
                        if (!c5167Mi6.A0H) {
                        }
                    }
                    strA0I = 2ZT.A0I(r74, i4);
                }
                arrayListA0z3.add(AbstractC1600L6t.A0c(r20, 2Jv.A07(r110, strA0I), y8jA0m3, new C6605NOc(28, objA0L, this, r74), null));
                return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                if (z) {
                    mgy3 = MGY.A0I;
                } else {
                    mgy3 = MGY.A2p;
                }
                1QN r35 = 1QN.A01;
                1Rt r111 = 2QL.A04(r1);
                if (z3) {
                    jA07 = 2J6.A07();
                } else {
                    jA07 = ANS.A07();
                }
                arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0T(r111, 1S9.A06(jA07)), r35, null, 1RT.A03, mgy3, mgv, GqK.A00, strA0I2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                2JV r21 = new 2JV(r50, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                Y8J y8jA0m4 = AbstractC1601L6u.A0m();
                1Rt r112 = 20Y.A0f(Fv3.A0U(r1), true);
                c4814Mc10 = this.A03;
                if (c4814Mc10 != null) {
                    c5167Mi6 = this.A01;
                    if (c5167Mi6 != null) {
                        if (!c5167Mi6.A0H) {
                        }
                    }
                    strA0I = 2ZT.A0I(r74, i4);
                } else {
                    c5167Mi6 = this.A01;
                    if (c5167Mi6 != null) {
                        if (!c5167Mi6.A0H) {
                        }
                    }
                    strA0I = 2ZT.A0I(r74, i4);
                }
                arrayListA0z3.add(AbstractC1600L6t.A0c(r21, 2Jv.A07(r112, strA0I), y8jA0m4, new C6605NOc(28, objA0L, this, r74), null));
                return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                mgy3 = c4814Mc6.A02;
                if (mgy3 == null) {
                    if (z) {
                        mgy3 = MGY.A0I;
                    } else {
                        mgy3 = MGY.A2p;
                    }
                }
                1QN r36 = 1QN.A01;
                1Rt r113 = 2QL.A04(r1);
                if (z3) {
                    jA07 = 2J6.A07();
                } else {
                    jA07 = ANS.A07();
                }
                arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0T(r113, 1S9.A06(jA07)), r36, null, 1RT.A03, mgy3, mgv, GqK.A00, strA0I2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                2JV r22 = new 2JV(r50, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                Y8J y8jA0m5 = AbstractC1601L6u.A0m();
                1Rt r114 = 20Y.A0f(Fv3.A0U(r1), true);
                c4814Mc10 = this.A03;
                if (c4814Mc10 != null) {
                    c5167Mi6 = this.A01;
                    if (c5167Mi6 != null) {
                        if (!c5167Mi6.A0H) {
                        }
                    }
                    strA0I = 2ZT.A0I(r74, i4);
                } else {
                    c5167Mi6 = this.A01;
                    if (c5167Mi6 != null) {
                        if (!c5167Mi6.A0H) {
                        }
                    }
                    strA0I = 2ZT.A0I(r74, i4);
                }
                arrayListA0z3.add(AbstractC1600L6t.A0c(r22, 2Jv.A07(r114, strA0I), y8jA0m5, new C6605NOc(28, objA0L, this, r74), null));
                return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            }
            z = false;
            z2 = false;
            c4814Mc6 = this.A03;
            if (c4814Mc6 != null) {
                if (z2) {
                    r12 = ANS.A0P(2H1.A0m(r1, Fv8.A0o(), Fv5.A0r()), 2J6.A0T());
                } else if (z) {
                    r12 = 2H1.A0m(r1, Fv5.A0m(), Fv5.A0t());
                } else {
                    r12 = 2H1.A0h(AbstractC5346Mmq.A0J(r74, r1, MGW.A17), Fv5.A0r(), Fv5.A0m());
                }
            } else if (z2) {
                r12 = ANS.A0P(2H1.A0m(r1, Fv8.A0o(), Fv5.A0r()), 2J6.A0T());
            } else if (z) {
                r12 = 2H1.A0m(r1, Fv5.A0m(), Fv5.A0t());
            } else {
                r12 = 2H1.A0h(AbstractC5346Mmq.A0J(r74, r1, MGW.A17), Fv5.A0r(), Fv5.A0m());
            }
            if (drawableA02 != null) {
                r12 = 20Y.A02(drawableA02, r12);
            }
            1Rt r51 = AbstractC1601L6u.A0V(20Y.A0S(2H1.A0B(r1, AbstractC5346Mmq.A08(r74, MGW.A18)), "meta_ai_sources"), r12, r1);
            arrayListA0z = 001.A0z();
            if (c5167Mi7 != null) {
                z3 = true;
                c4814Mc7 = this.A03;
                if (c4814Mc7 != null) {
                    fFloatValue = 20.0f;
                } else {
                    fFloatValue = 20.0f;
                }
                f = fFloatValue - 6.0f;
                1Rt r115 = Fv5.A0P(2QL.A0U(r1, 2ZX.A03), (f * size) + 6.0f);
                arrayListA0z2 = 001.A0z();
                i = 0;
                while (r18.hasNext()) {
                    i2 = i + 1;
                    if (i < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    String str2 = (String) obj;
                    1Rt r53 = 2H1.A0I(20Y.A0K(Fv5.A0O(r1), 1S9.A04(2J6.A0d(1), -i)), Fv7.A0w(f * i));
                    ArrayList arrayListA0z5 = 001.A0z();
                    Uri uriA05 = null;
                    uriA05 = 09E.A04(str2);
                    c6403NEb = this.A02;
                    if (c6403NEb != null) {
                        mapA0N = 4NS.A0N();
                    } else {
                        mapA0N = 4NS.A0N();
                    }
                    Fqo fqoA04 = 8f3.A03(uriA05, mapA0N);
                    MC9 mc10 = MC9.ICON;
                    ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER_CROP;
                    8f6 r37 = 8f6.A05;
                    1Rt r23 = Fv5.A0W(2QL.A05(r1), Fv3.A03(fFloatValue));
                    c4814Mc8 = this.A03;
                    if (c4814Mc8 != null) {
                        mgy = MGY.A0G;
                    } else {
                        mgy = MGY.A0G;
                    }
                    1Rt r116 = 2QL.A04(AbstractC5346Mmq.A0H(r74, r23, mgy, null));
                    9BM r24 = 1Oi.A01(r0);
                    c4814Mc9 = this.A03;
                    if (c4814Mc9 != null) {
                        mgy2 = MGY.A0G;
                    } else {
                        mgy2 = MGY.A0G;
                    }
                    int iA07 = AbstractC5346Mmq.A06(r74, mgy2, null);
                    2J8 r25 = 2J8.A09;
                    r24.A06(r25, 2.0f);
                    r24.A07(r25, iA07);
                    2J8 r117 = 2J8.A03;
                    r24.A06(r117, 2.0f);
                    r24.A07(r117, iA07);
                    2J8 r118 = 2J8.A08;
                    r24.A06(r118, 2.0f);
                    r24.A07(r118, iA07);
                    2J8 r119 = 2J8.A04;
                    r24.A06(r119, 2.0f);
                    r24.A07(r119, iA07);
                    r24.A02(fFloatValue / 2.0f);
                    arrayListA0z5.add(new GZk((ColorFilter) null, (Drawable) null, scaleType2, new C5639Mt9(i, 2, r74, this), r37, fqoA04, (1Jx) null, r116.A00(2QL.A00(r24.A01(), AbstractC1601L6u.A0R(new L7W(13), r1))), mc10, (CharSequence) null, (Object) null, "MetaAISearchSourceComponent", (Function1) null, 0, true, false, true, false, false));
                    arrayListA0z2.add(new 2JV(r53, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                    i = i2;
                }
                arrayListA0z.add(7Bs.A0L(r115, arrayListA0z2, false));
            } else {
                z3 = true;
                c4814Mc7 = this.A03;
                if (c4814Mc7 != null) {
                    fFloatValue = 20.0f;
                } else {
                    fFloatValue = 20.0f;
                }
                f = fFloatValue - 6.0f;
                1Rt r1110 = Fv5.A0P(2QL.A0U(r1, 2ZX.A03), (f * size) + 6.0f);
                arrayListA0z2 = 001.A0z();
                i = 0;
                while (r18.hasNext()) {
                    i2 = i + 1;
                    if (i < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    String str3 = (String) obj;
                    1Rt r54 = 2H1.A0I(20Y.A0K(Fv5.A0O(r1), 1S9.A04(2J6.A0d(1), -i)), Fv7.A0w(f * i));
                    ArrayList arrayListA0z6 = 001.A0z();
                    Uri uriA06 = null;
                    uriA06 = 09E.A04(str3);
                    c6403NEb = this.A02;
                    if (c6403NEb != null) {
                        mapA0N = 4NS.A0N();
                    } else {
                        mapA0N = 4NS.A0N();
                    }
                    Fqo fqoA05 = 8f3.A03(uriA06, mapA0N);
                    MC9 mc11 = MC9.ICON;
                    ImageView.ScaleType scaleType3 = ImageView.ScaleType.CENTER_CROP;
                    8f6 r38 = 8f6.A05;
                    1Rt r26 = Fv5.A0W(2QL.A05(r1), Fv3.A03(fFloatValue));
                    c4814Mc8 = this.A03;
                    if (c4814Mc8 != null) {
                        mgy = MGY.A0G;
                    } else {
                        mgy = MGY.A0G;
                    }
                    1Rt r1111 = 2QL.A04(AbstractC5346Mmq.A0H(r74, r26, mgy, null));
                    9BM r27 = 1Oi.A01(r0);
                    c4814Mc9 = this.A03;
                    if (c4814Mc9 != null) {
                        mgy2 = MGY.A0G;
                    } else {
                        mgy2 = MGY.A0G;
                    }
                    int iA08 = AbstractC5346Mmq.A06(r74, mgy2, null);
                    2J8 r28 = 2J8.A09;
                    r27.A06(r28, 2.0f);
                    r27.A07(r28, iA08);
                    2J8 r1112 = 2J8.A03;
                    r27.A06(r1112, 2.0f);
                    r27.A07(r1112, iA08);
                    2J8 r1113 = 2J8.A08;
                    r27.A06(r1113, 2.0f);
                    r27.A07(r1113, iA08);
                    2J8 r1114 = 2J8.A04;
                    r27.A06(r1114, 2.0f);
                    r27.A07(r1114, iA08);
                    r27.A02(fFloatValue / 2.0f);
                    arrayListA0z6.add(new GZk((ColorFilter) null, (Drawable) null, scaleType3, new C5639Mt9(i, 2, r74, this), r38, fqoA05, (1Jx) null, r1111.A00(2QL.A00(r27.A01(), AbstractC1601L6u.A0R(new L7W(13), r1))), mc11, (CharSequence) null, (Object) null, "MetaAISearchSourceComponent", (Function1) null, 0, true, false, true, false, false));
                    arrayListA0z2.add(new 2JV(r54, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                    i = i2;
                }
                arrayListA0z.add(7Bs.A0L(r1110, arrayListA0z2, false));
            }
            if (c4814Mc6 == null) {
                if (c5167Mi7 != null) {
                    if (!c5167Mi7.A0H) {
                    }
                }
                String strA0I3 = 2ZT.A0I(r74, i3);
                if (c4814Mc6 != null) {
                    mgv = c4814Mc6.A03;
                    if (mgv == null) {
                        mgy3 = c4814Mc6.A02;
                        if (mgy3 == null) {
                        }
                    }
                    1QN r39 = 1QN.A01;
                    1Rt r1115 = 2QL.A04(r1);
                    if (z3) {
                        jA07 = 2J6.A07();
                    } else {
                        jA07 = ANS.A07();
                    }
                    arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0T(r1115, 1S9.A06(jA07)), r39, null, 1RT.A03, mgy3, mgv, GqK.A00, strA0I3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                    2JV r29 = new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    Y8J y8jA0m6 = AbstractC1601L6u.A0m();
                    1Rt r1116 = 20Y.A0f(Fv3.A0U(r1), true);
                    c4814Mc10 = this.A03;
                    if (c4814Mc10 != null) {
                        c5167Mi6 = this.A01;
                        if (c5167Mi6 != null) {
                            if (!c5167Mi6.A0H) {
                            }
                        }
                        strA0I = 2ZT.A0I(r74, i4);
                    } else {
                        c5167Mi6 = this.A01;
                        if (c5167Mi6 != null) {
                            if (!c5167Mi6.A0H) {
                            }
                        }
                        strA0I = 2ZT.A0I(r74, i4);
                    }
                    arrayListA0z3.add(AbstractC1600L6t.A0c(r29, 2Jv.A07(r1116, strA0I), y8jA0m6, new C6605NOc(28, objA0L, this, r74), null));
                    return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                }
                if (z) {
                    mgy3 = MGY.A0I;
                } else {
                    mgy3 = MGY.A2p;
                }
                1QN r310 = 1QN.A01;
                1Rt r1117 = 2QL.A04(r1);
                if (z3) {
                    jA07 = 2J6.A07();
                } else {
                    jA07 = ANS.A07();
                }
                arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0T(r1117, 1S9.A06(jA07)), r310, null, 1RT.A03, mgy3, mgv, GqK.A00, strA0I3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                2JV r210 = new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                Y8J y8jA0m7 = AbstractC1601L6u.A0m();
                1Rt r1118 = 20Y.A0f(Fv3.A0U(r1), true);
                c4814Mc10 = this.A03;
                if (c4814Mc10 != null) {
                    c5167Mi6 = this.A01;
                    if (c5167Mi6 != null) {
                        if (!c5167Mi6.A0H) {
                        }
                    }
                    strA0I = 2ZT.A0I(r74, i4);
                } else {
                    c5167Mi6 = this.A01;
                    if (c5167Mi6 != null) {
                        if (!c5167Mi6.A0H) {
                        }
                    }
                    strA0I = 2ZT.A0I(r74, i4);
                }
                arrayListA0z3.add(AbstractC1600L6t.A0c(r210, 2Jv.A07(r1118, strA0I), y8jA0m7, new C6605NOc(28, objA0L, this, r74), null));
                return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            }
            if (c5167Mi7 != null) {
                if (!c5167Mi7.A0H) {
                }
            }
            String strA0I4 = 2ZT.A0I(r74, i3);
            if (c4814Mc6 != null) {
                mgv = c4814Mc6.A03;
                if (mgv == null) {
                    mgy3 = c4814Mc6.A02;
                    if (mgy3 == null) {
                    }
                }
                1QN r311 = 1QN.A01;
                1Rt r1119 = 2QL.A04(r1);
                if (z3) {
                    jA07 = 2J6.A07();
                } else {
                    jA07 = ANS.A07();
                }
                arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0T(r1119, 1S9.A06(jA07)), r311, null, 1RT.A03, mgy3, mgv, GqK.A00, strA0I4, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                2JV r211 = new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                Y8J y8jA0m8 = AbstractC1601L6u.A0m();
                1Rt r11110 = 20Y.A0f(Fv3.A0U(r1), true);
                c4814Mc10 = this.A03;
                if (c4814Mc10 != null) {
                    c5167Mi6 = this.A01;
                    if (c5167Mi6 != null) {
                        if (!c5167Mi6.A0H) {
                        }
                    }
                    strA0I = 2ZT.A0I(r74, i4);
                } else {
                    c5167Mi6 = this.A01;
                    if (c5167Mi6 != null) {
                        if (!c5167Mi6.A0H) {
                        }
                    }
                    strA0I = 2ZT.A0I(r74, i4);
                }
                arrayListA0z3.add(AbstractC1600L6t.A0c(r211, 2Jv.A07(r11110, strA0I), y8jA0m8, new C6605NOc(28, objA0L, this, r74), null));
                return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            }
            if (z) {
                mgy3 = MGY.A0I;
            } else {
                mgy3 = MGY.A2p;
            }
            1QN r312 = 1QN.A01;
            1Rt r11111 = 2QL.A04(r1);
            if (z3) {
                jA07 = 2J6.A07();
            } else {
                jA07 = ANS.A07();
            }
            arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0T(r11111, 1S9.A06(jA07)), r312, null, 1RT.A03, mgy3, mgv, GqK.A00, strA0I4, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            2JV r212 = new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            Y8J y8jA0m9 = AbstractC1601L6u.A0m();
            1Rt r11112 = 20Y.A0f(Fv3.A0U(r1), true);
            c4814Mc10 = this.A03;
            if (c4814Mc10 != null) {
                c5167Mi6 = this.A01;
                if (c5167Mi6 != null) {
                    if (!c5167Mi6.A0H) {
                    }
                }
                strA0I = 2ZT.A0I(r74, i4);
            } else {
                c5167Mi6 = this.A01;
                if (c5167Mi6 != null) {
                    if (!c5167Mi6.A0H) {
                    }
                }
                strA0I = 2ZT.A0I(r74, i4);
            }
            arrayListA0z3.add(AbstractC1600L6t.A0c(r212, 2Jv.A07(r11112, strA0I), y8jA0m9, new C6605NOc(28, objA0L, this, r74), null));
            return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            if (z) {
                mgv = MGV.A0G;
            } else {
                mgv = MGV.A05;
            }
            if (c4814Mc6 == null) {
                mgy3 = c4814Mc6.A02;
                if (mgy3 == null) {
                    if (z) {
                        mgy3 = MGY.A0I;
                    } else {
                        mgy3 = MGY.A2p;
                    }
                }
            } else if (z) {
                mgy3 = MGY.A0I;
            } else {
                mgy3 = MGY.A2p;
            }
            1QN r313 = 1QN.A01;
            1Rt r11113 = 2QL.A04(r1);
            if (z3) {
                jA07 = 2J6.A07();
            } else {
                jA07 = ANS.A07();
            }
            arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0T(r11113, 1S9.A06(jA07)), r313, null, 1RT.A03, mgy3, mgv, GqK.A00, strA0I4, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            2JV r213 = new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            Y8J y8jA0m10 = AbstractC1601L6u.A0m();
            1Rt r11114 = 20Y.A0f(Fv3.A0U(r1), true);
            c4814Mc10 = this.A03;
            if (c4814Mc10 != null) {
                c5167Mi6 = this.A01;
                if (c5167Mi6 != null) {
                    if (!c5167Mi6.A0H) {
                    }
                }
                strA0I = 2ZT.A0I(r74, i4);
            } else {
                c5167Mi6 = this.A01;
                if (c5167Mi6 != null) {
                    if (!c5167Mi6.A0H) {
                    }
                }
                strA0I = 2ZT.A0I(r74, i4);
            }
            arrayListA0z3.add(AbstractC1600L6t.A0c(r213, 2Jv.A07(r11114, strA0I), y8jA0m10, new C6605NOc(28, objA0L, this, r74), null));
            return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
        } catch (Throwable th) {
            r74.A07();
            throw th;
        }
    }
}
