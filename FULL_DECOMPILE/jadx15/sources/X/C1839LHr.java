package X;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LHr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1839LHr extends AbstractC1820LGm {
    public final Integer A00;

    public C1839LHr(1PS r3, Integer num) {
        super(r3);
        this.A05 = r3;
        this.A0E = QJa.A00;
        this.A0F = true;
        ((AbstractC1820LGm) this).A01 = new MWS();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = num;
        this.A0F = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:12:0x0013  */
    @Override // X.AbstractC1820LGm
    public 3DF A0W() throws 0Up {
        boolean z;
        Object objG0H;
        Integer num;
        Integer num2;
        Integer num3;
        2LP r9;
        MMZ mmz;
        Integer num4;
        3DF r1;
        9A6 r0;
        boolean z2;
        2LP r3;
        if (this.A04 == null) {
            return null;
        }
        if (this.A0F && this.A06 == null) {
            z = this.A07 != null;
        }
        if (this.A00 != 0Rv.A00 || (z && 18k.A1Y(AbstractC1603L6w.A0S(), 72342719737245725L))) {
            1kA r2 = 1kA.A00();
            NTL ntl = r2.A00;
            if (ntl.E2A()) {
                3DF r5 = this.A04;
                objG0H = null;
                if (r5 != null) {
                    r5.A1m(this.A0A);
                    r5.A1y(true);
                    r5.A1o(this.A0D);
                    r5.A20(this.A0G);
                    C5237MkH c5237MkH = ((AbstractC1820LGm) this).A02;
                    if (c5237MkH != null && (num3 = c5237MkH.A09) != null && AbstractC4865Mcw.A01(num3)) {
                        1PS r4 = this.A05;
                        csz.A0n(r4);
                        float f = c5237MkH.A02;
                        5eT r6 = c5237MkH.A06;
                        csz.A0n(r6);
                        AbstractC5181MiQ.A02(r6, r5, r4, f);
                    }
                    5nA r7 = this.A06;
                    2LP r8 = r7 != null ? ANR.A0T(L89.A00(r7, ((AbstractC1820LGm) this).A01, 18v.A00(65598), 8)) : null;
                    if (this.A06 != null) {
                        3DF r10 = ((AbstractC1820LGm) this).A03;
                        LGO lgo = ((AbstractC1820LGm) this).A00;
                        float fA00 = 0.0f;
                        if (r10 == null || r10 == this.A04 || lgo == null) {
                            1PS r11 = this.A05;
                            StateListDrawable stateListDrawableA04 = C5323MmS.A04(lgo, r11);
                            r5.A1N((5nA) null);
                            r5.A1C(C5323MmS.A02(stateListDrawableA04, ((AbstractC1820LGm) this).A00, c5237MkH, r11, this.A09));
                            r5.A1E(stateListDrawableA04);
                            r5.A1G(c5237MkH != null ? c5237MkH.A03(r11) : null);
                            if (c5237MkH != null && (num = c5237MkH.A09) != null && AbstractC4865Mcw.A01(num)) {
                                fA00 = C5237MkH.A00(c5237MkH.A06, r11);
                            }
                            r5.A0d(fA00);
                        } else {
                            9A6 r12 = lgo.A00();
                            r12.setAlpha(0);
                            r10.A1E(r12);
                            r5.A1N((5nA) null);
                            1PS r13 = this.A05;
                            r5.A1C(C5323MmS.A03(lgo, c5237MkH, r13, r12, this.A09));
                            r5.A1G(c5237MkH != null ? c5237MkH.A03(r13) : null);
                            if (c5237MkH != null && (num2 = c5237MkH.A09) != null && AbstractC4865Mcw.A01(num2)) {
                                fA00 = C5237MkH.A00(c5237MkH.A06, r13);
                            }
                            r5.A0d(fA00);
                        }
                    }
                    5nA r14 = this.A07 != null ? ANR.A0T(C6610NOh.A03(this, 111)) : null;
                    if (this.A0F) {
                        if (!(this.A06 == null && this.A07 == null) && 18k.A1Y(AbstractC1603L6w.A0S(), 72339837814247674L)) {
                            AbstractC1603L6w.A1J(r5, new C5719MuR(this.A05, this.A08, 001.A1T(r8), r14 != null));
                            if (r8 != null) {
                                r5.A1I(r8);
                            }
                        } else if (r8 != null) {
                            r5.A1I(r8);
                            r5.A1Q(this.A08);
                        }
                        if (r14 != null) {
                            r5.A1O(r14);
                        }
                    } else {
                        1PS r15 = this.A05;
                        csz.A0q(r15, 0);
                        C5717MuP c5717MuP = new C5717MuP();
                        c5717MuP.A00 = r15;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC1603L6w.A1J(r5, c5717MuP);
                    }
                    if (this.A0C != null || this.A0B != null || !this.A0E.isEmpty()) {
                        r5.A1P(ANR.A0T(C6610NOh.A03(this, 110)));
                    }
                    A0Y(r5);
                    objG0H = r5;
                }
            } else {
                objG0H = ntl.G0H("fds_pressed_state_experimental_render", C6616NOn.A02(this, r2, 23));
            }
            return (3DF) objG0H;
        }
        3DF r16 = this.A04;
        2LP r17 = null;
        if (r16 != null) {
            r16.A1m(this.A0A);
            r16.A1y(true);
            String str = this.A0D;
            if (str != null) {
                r16.A1o(str);
            }
            r16.A20(this.A0G);
            C5237MkH c5237MkH2 = ((AbstractC1820LGm) this).A02;
            if (c5237MkH2 != null && AbstractC4865Mcw.A01(c5237MkH2.A09)) {
                1PS r18 = this.A05;
                csz.A0n(r18);
                3DF r19 = this.A04;
                if (r19 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                float f2 = c5237MkH2.A02;
                5eT r20 = c5237MkH2.A06;
                csz.A0n(r20);
                AbstractC5181MiQ.A02(r20, r19, r18, f2);
                this.A04 = r19;
            }
            2LP r21 = this.A04;
            if (r21 != null) {
                if (this.A0F) {
                    5nA r22 = this.A06;
                    if (r22 != null) {
                        r3 = new 2LP((1PS) null, (Function0) null, L89.A00(r22, ((AbstractC1820LGm) this).A01, 18v.A00(65598), 9));
                        3DF r23 = this.A04;
                        if (r23 != null) {
                            r23.A1I(r3);
                        }
                    } else {
                        if (this.A07 == null) {
                            return r21;
                        }
                        r3 = null;
                    }
                    5nA r24 = this.A07;
                    if (r24 != null) {
                        r9 = new 2LP((1PS) null, (Function0) null, C6610NOh.A03(r24, 113));
                        3DF r25 = this.A04;
                        if (r25 != null) {
                            r25.A1O(r9);
                        }
                    } else {
                        r9 = null;
                    }
                    3DF r26 = this.A04;
                    if (this.A0C != null || this.A0B != null || !this.A0E.isEmpty()) {
                        if (r26 != null) {
                            r26.A1P(new 2LP((1PS) null, (Function0) null, C6610NOh.A03(this, 114)));
                        } else {
                            r26 = null;
                        }
                        this.A04 = r26;
                    }
                    2LP r27 = this.A04;
                    if (r27 != null) {
                        A0Y(r27);
                        r17 = r27;
                    }
                    this.A04 = r17;
                    r21 = r17;
                    r17 = r3;
                } else {
                    r9 = null;
                }
                1PS r28 = this.A05;
                LGO lgo2 = ((AbstractC1820LGm) this).A00;
                2LP r29 = ((AbstractC1820LGm) this).A03;
                if (r21 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                if (lgo2 == null || r29 == null) {
                    mmz = null;
                } else {
                    if (r21 == r29) {
                        r0 = null;
                        z2 = true;
                    } else {
                        r0 = lgo2.A00();
                        r29.A1E(r0);
                        z2 = false;
                    }
                    mmz = new MMZ();
                    mmz.A01 = r0;
                    mmz.A00 = lgo2;
                    mmz.A02 = z2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                C5237MkH c5237MkH3 = ((AbstractC1820LGm) this).A02;
                5nA r30 = this.A08;
                Boolean bool = this.A09;
                csz.A0q(r28, 0);
                C5718MuQ c5718MuQ = new C5718MuQ();
                c5718MuQ.A0A = C6557NMf.A01(0Rv.A0C, c5718MuQ, 95);
                c5718MuQ.A04 = r28;
                c5718MuQ.A02 = mmz;
                c5718MuQ.A03 = c5237MkH3;
                c5718MuQ.A05 = r17;
                c5718MuQ.A06 = r9;
                c5718MuQ.A07 = r30;
                c5718MuQ.A08 = bool;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C5237MkH c5237MkH4 = ((AbstractC1820LGm) this).A02;
                if (c5237MkH4 != null && (r1 = this.A04) != null) {
                    r1.A0c(c5237MkH4.A02(r28));
                }
                LAY lay = null;
                5nA r31 = new 5nA(new 1K1((1PS) null, c5718MuQ), 1K0.A02, (Object[]) null, 0);
                3DF r32 = this.A04;
                if (r32 != null) {
                    r32.A1Q(r31);
                }
                if (c5237MkH4 == null || 1 - c5237MkH4.A09.intValue() != 0) {
                    return r32;
                }
                5T1 r33 = new 5T1(r28, (String) null);
                r33.A26(this.A04);
                if ((1 - c5237MkH4.A09.intValue() == 0) && (num4 = c5237MkH4.A08) != null) {
                    int iIntValue = num4.intValue();
                    if (iIntValue == 1) {
                        Context context = r28.A0B;
                        lay = new LAY(new int[]{0AL.A00(context, c5237MkH4.A03), 0AL.A00(context, c5237MkH4.A04), 0AL.A00(context, c5237MkH4.A01), 0AL.A00(context, c5237MkH4.A00)}, Fv5.A01(c5237MkH4.A05, r28));
                    } else {
                        if (iIntValue != 0) {
                            throw 18k.A1A();
                        }
                        lay = new LAY(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}, Fv5.A01(c5237MkH4.A05, r28));
                    }
                }
                r33.A1E(lay);
                r33.A1v(true);
                this.A04 = r33;
                return r33;
            }
        }
        return null;
    }
}
