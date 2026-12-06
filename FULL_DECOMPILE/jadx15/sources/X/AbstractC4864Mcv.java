package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mcv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4864Mcv {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:60:0x010f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0117  */
    /* JADX WARN: Code duplicated, block: B:65:0x012e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0132  */
    /* JADX WARN: Code duplicated, block: B:69:0x0137  */
    /* JADX WARN: Code duplicated, block: B:71:0x013b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0153  */
    public static final 1Jx A00(MMQ mmq, C5208Mjk c5208Mjk, C5087Mgl c5087Mgl, NQQ nqq, C5022MfV c5022MfV, 1Jx r14, 65P r15, String str, List list, Function1 function1, boolean z) throws 0Up {
        2LP r0;
        LGO lgoA0E;
        MDT mdt;
        EnumC4056MAb enumC4056MAb;
        C4701MaC c4701MaC;
        MDE mde;
        C5237MkH c5237MkHA00;
        csz.A0n(r15);
        csz.A0o(r14);
        1PS r5 = r15.BMg();
        csz.A0q(r5, 0);
        AbstractC1820LGm abstractC1820LGmA0V = new C1839LHr(r5, 0Rv.A01).A0V(r14);
        if (c5087Mgl != null) {
            r0 = new 2LP((1PS) null, (Function0) null, L89.A00(c5087Mgl.A03, c5087Mgl.A00, 18v.A00(65598), 10));
        } else {
            r0 = null;
        }
        abstractC1820LGmA0V.A06 = r0;
        abstractC1820LGmA0V.A0A = c5087Mgl != null ? c5087Mgl.A01 : null;
        if (c5208Mjk == null) {
            lgoA0E = null;
        } else {
            switch (c5208Mjk.A00.ordinal()) {
                case 0:
                    lgoA0E = AbstractC5347Mmr.A0E(r5);
                    if (nqq.equals(C5620Msq.A00)) {
                        enumC4056MAb = EnumC4056MAb.CIRCULAR;
                    } else {
                        if (nqq instanceof C5621Msr) {
                            throw 18k.A1A();
                        }
                        enumC4056MAb = EnumC4056MAb.RECTANGLE;
                    }
                    lgoA0E.A01 = enumC4056MAb;
                    if (nqq instanceof C5621Msr) {
                        long j = ((C5621Msr) nqq).A00;
                        1PW r8 = r5.A0E;
                        lgoA0E.A01(r8.A01(AbstractC1600L6t.A08(r8, 1, j)));
                    } else if (!(nqq instanceof C5620Msq)) {
                        throw 18k.A1A();
                    }
                    lgoA0E.A03 = 0Rv.A00;
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    mdt = MDT.A05;
                    lgoA0E = new LGO(mdt, r5);
                    if (nqq.equals(C5620Msq.A00)) {
                        enumC4056MAb = EnumC4056MAb.CIRCULAR;
                    } else {
                        if (nqq instanceof C5621Msr) {
                            throw 18k.A1A();
                        }
                        enumC4056MAb = EnumC4056MAb.RECTANGLE;
                    }
                    lgoA0E.A01 = enumC4056MAb;
                    if (nqq instanceof C5621Msr) {
                        long j2 = ((C5621Msr) nqq).A00;
                        1PW r9 = r5.A0E;
                        lgoA0E.A01(r9.A01(AbstractC1600L6t.A08(r9, 1, j2)));
                    } else if (!(nqq instanceof C5620Msq)) {
                        throw 18k.A1A();
                    }
                    lgoA0E.A03 = 0Rv.A00;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    mdt = MDT.A07;
                    lgoA0E = new LGO(mdt, r5);
                    if (nqq.equals(C5620Msq.A00)) {
                        enumC4056MAb = EnumC4056MAb.CIRCULAR;
                    } else {
                        if (nqq instanceof C5621Msr) {
                            throw 18k.A1A();
                        }
                        enumC4056MAb = EnumC4056MAb.RECTANGLE;
                    }
                    lgoA0E.A01 = enumC4056MAb;
                    if (nqq instanceof C5621Msr) {
                        long j3 = ((C5621Msr) nqq).A00;
                        1PW r10 = r5.A0E;
                        lgoA0E.A01(r10.A01(AbstractC1600L6t.A08(r10, 1, j3)));
                    } else if (!(nqq instanceof C5620Msq)) {
                        throw 18k.A1A();
                    }
                    lgoA0E.A03 = 0Rv.A00;
                    break;
                case 3:
                    mdt = MDT.A04;
                    lgoA0E = new LGO(mdt, r5);
                    if (nqq.equals(C5620Msq.A00)) {
                        enumC4056MAb = EnumC4056MAb.CIRCULAR;
                    } else {
                        if (nqq instanceof C5621Msr) {
                            throw 18k.A1A();
                        }
                        enumC4056MAb = EnumC4056MAb.RECTANGLE;
                    }
                    lgoA0E.A01 = enumC4056MAb;
                    if (nqq instanceof C5621Msr) {
                        long j4 = ((C5621Msr) nqq).A00;
                        1PW r11 = r5.A0E;
                        lgoA0E.A01(r11.A01(AbstractC1600L6t.A08(r11, 1, j4)));
                    } else if (!(nqq instanceof C5620Msq)) {
                        throw 18k.A1A();
                    }
                    lgoA0E.A03 = 0Rv.A00;
                    break;
                case 4:
                    mdt = MDT.A02;
                    lgoA0E = new LGO(mdt, r5);
                    if (nqq.equals(C5620Msq.A00)) {
                        enumC4056MAb = EnumC4056MAb.CIRCULAR;
                    } else {
                        if (nqq instanceof C5621Msr) {
                            throw 18k.A1A();
                        }
                        enumC4056MAb = EnumC4056MAb.RECTANGLE;
                    }
                    lgoA0E.A01 = enumC4056MAb;
                    if (nqq instanceof C5621Msr) {
                        long j5 = ((C5621Msr) nqq).A00;
                        1PW r12 = r5.A0E;
                        lgoA0E.A01(r12.A01(AbstractC1600L6t.A08(r12, 1, j5)));
                    } else if (!(nqq instanceof C5620Msq)) {
                        throw 18k.A1A();
                    }
                    lgoA0E.A03 = 0Rv.A00;
                    break;
                case 5:
                    MDT mdt2 = MDT.A03;
                    lgoA0E = new LGO(mdt2, r5);
                    lgoA0E.A02 = mdt2;
                    if (nqq.equals(C5620Msq.A00)) {
                        enumC4056MAb = EnumC4056MAb.CIRCULAR;
                    } else {
                        if (nqq instanceof C5621Msr) {
                            throw 18k.A1A();
                        }
                        enumC4056MAb = EnumC4056MAb.RECTANGLE;
                    }
                    lgoA0E.A01 = enumC4056MAb;
                    if (nqq instanceof C5621Msr) {
                        long j6 = ((C5621Msr) nqq).A00;
                        1PW r13 = r5.A0E;
                        lgoA0E.A01(r13.A01(AbstractC1600L6t.A08(r13, 1, j6)));
                    } else if (!(nqq instanceof C5620Msq)) {
                        throw 18k.A1A();
                    }
                    lgoA0E.A03 = 0Rv.A00;
                    break;
                default:
                    throw 18k.A1A();
            }
        }
        abstractC1820LGmA0V.A0X(lgoA0E);
        if (c5022MfV == null) {
            c5237MkHA00 = null;
        } else {
            NQR nqr = c5022MfV.A00;
            if (nqr.equals(C5623Mst.A00)) {
                c4701MaC = new C4701MaC(0Rv.A00);
            } else {
                if (!(nqr instanceof C5622Mss)) {
                    throw 18k.A1A();
                }
                c4701MaC = new C4701MaC(0Rv.A0C);
                long j7 = ((C5622Mss) nqr).A00;
                1PW r6 = r5.A0E;
                c4701MaC.A02 = r6.A01(AbstractC1600L6t.A08(r6, 1, j7));
            }
            Integer num = c5022MfV.A01;
            if (num == null) {
                c4701MaC.A09 = true;
                c4701MaC.A0A = false;
            } else {
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    mde = MDE.LARGE;
                } else if (iIntValue == 1) {
                    mde = MDE.MEDIUM;
                } else {
                    if (iIntValue != 2) {
                        throw 18k.A1A();
                    }
                    mde = MDE.SMALL;
                }
                c4701MaC.A07 = mde;
                c4701MaC.A09 = false;
                c4701MaC.A0A = true;
            }
            c5237MkHA00 = c4701MaC.A00();
        }
        abstractC1820LGmA0V.A02 = c5237MkHA00;
        abstractC1820LGmA0V.A0C = c5087Mgl != null ? c5087Mgl.A02 : null;
        abstractC1820LGmA0V.A0G = z;
        abstractC1820LGmA0V.A08 = function1 == null ? null : new 2LP((1PS) null, (Function0) null, function1);
        abstractC1820LGmA0V.A0D = str;
        abstractC1820LGmA0V.A0E = list;
        if (mmq != null) {
            2LP r1 = new 2LP((1PS) null, (Function0) null, mmq.A01);
            String str2 = mmq.A00;
            csz.A0q(str2, 1);
            abstractC1820LGmA0V.A07 = r1;
            abstractC1820LGmA0V.A0B = str2;
        }
        1Jx r2 = abstractC1820LGmA0V.A0D(CallerContext.A0A("FDSPressedState"));
        if (r2 != null) {
            return r2;
        }
        throw 001.A0P();
    }

    public static final 1Jx A01(C5208Mjk c5208Mjk, C5087Mgl c5087Mgl, NQQ nqq, 1Jx r14, 65P r15, String str, List list) {
        return A00(null, c5208Mjk, c5087Mgl, nqq, null, r14, r15, str, list, null, false);
    }
}
