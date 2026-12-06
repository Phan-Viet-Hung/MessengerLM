package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N1e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6081N1e implements InterfaceC6750NTu {
    public long A00;
    public InterfaceC6707NSb A01;
    public C6403NEb A02;

    @Override // X.InterfaceC6750NTu
    public long C0p() {
        return this.A00;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0013  */
    @Override // X.InterfaceC6750NTu
    public long C0z(C5307Mm5 c5307Mm5) {
        int i;
        csz.A0f(c5307Mm5);
        InterfaceC6732NTa interfaceC6732NTa = c5307Mm5.A00;
        if (!(interfaceC6732NTa instanceof C6178N5i) && !(interfaceC6732NTa instanceof N6L)) {
            i = interfaceC6732NTa instanceof N6H ? 4 : 16;
        }
        return Fv3.A04(i);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0107  */
    @Override // X.InterfaceC6750NTu
    public 1Jx Din(65P r40, Integer num, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        long jA0d;
        MGY mgy;
        7HS r9;
        boolean zA0P = AbstractC5346Mmq.A0P(r40, MGU.A0B);
        if (zA0P) {
            jA0d = 2J6.A06();
            mgy = MGY.A1M;
        } else {
            jA0d = 2J6.A0d(1);
            mgy = MGY.A1N;
        }
        int iA06 = AbstractC5346Mmq.A06(r40, mgy, null);
        int iFzs = z3 ? 0 : r40.Fzs(2J6.A09());
        int iFzs2 = z5 ? iFzs : r40.Fzs(j);
        20X r3 = 1Rt.A02;
        1Rt r4 = 2H1.A0E(r3, zA0P ? 2J6.A0G() : 2J6.A0J());
        long jA0G = 2J6.A0G();
        1Rt r29 = Fv6.A0Q(r4, jA0G);
        2JS r12 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        if (z5) {
            1Rt r10 = 2H1.A0E(r3, jA0d);
            int iFzs3 = r40.Fzs(j) - iFzs;
            if (iFzs3 < 0) {
                iFzs3 = 0;
            }
            arrayListA0z.add(new 2IP(2QL.A0R(20Y.A0G(4HX.A0L(r10, iFzs3), iA06), r12), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        }
        if (!z3) {
            if (!zA0P) {
                EnumC4101MBv enumC4101MBv = (z && z2) ? EnumC4101MBv.IN_PROGRESS : EnumC4101MBv.COMPLETED;
                Integer num2 = 0Rv.A00;
                1Rt r0 = 2H1.A0N(r3, ANT.A0U(iFzs2));
                csz.A0o(num2);
                C2899LkN c2899LkN = new C2899LkN();
                c2899LkN.A01 = enumC4101MBv;
                c2899LkN.A02 = num2;
                c2899LkN.A03 = true;
                c2899LkN.A00 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2899LkN);
            } else if (this.A02.A19 || num == null) {
                1Rt r8 = 2H1.A0N(Fv4.A0S(r3, 2J6.A09()), ANT.A0U(iFzs2 + r40.Fzs(2J6.A08())));
                GradientDrawable gradientDrawableA08 = Fv4.A08(1);
                AbstractC5346Mmq.A0O(gradientDrawableA08, r40, MGY.A1M);
                arrayListA0z.add(new 2IP(20Y.A02(gradientDrawableA08, r8), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            } else {
                int iIntValue = num.intValue();
                if (iIntValue == 1) {
                    r9 = 7HS.A0V;
                } else if (iIntValue == 2) {
                    r9 = 7HS.A07;
                } else {
                    1Rt r11 = 2H1.A0N(Fv4.A0S(r3, 2J6.A09()), ANT.A0U(iFzs2 + r40.Fzs(2J6.A08())));
                    GradientDrawable gradientDrawableA09 = Fv4.A08(1);
                    AbstractC5346Mmq.A0O(gradientDrawableA09, r40, MGY.A1M);
                    arrayListA0z.add(new 2IP(20Y.A02(gradientDrawableA09, r11), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                }
                AbstractC1601L6u.A1R(2H1.A0N(Fv4.A0S(r3, jA0G), ANT.A0U(iFzs2 + r40.Fzs(2J6.A0d(2)))), r9, AbstractC5346Mmq.A0N(r40, MGY.A1M, null), arrayListA0z);
            }
        }
        if (z4) {
            arrayListA0z.add(new 2IP(2QL.A0R(20Y.A0G(ANS.A0P(2QL.A0Q(2H1.A0E(r3, jA0d), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), z3 ? ANS.A07() : 2J6.A09()), iA06), r12), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        }
        return new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, r12, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:47:0x0184  */
    @Override // X.InterfaceC6750NTu
    public C4777MbU FZB(Context context, List list, C5309Mm7 c5309Mm7, NTK ntk, int i, boolean z) {
        String str;
        String str2;
        String str3;
        N6C n6c;
        1Jx c3425Lsr;
        1Jx metaAIRichTextComponentV2;
        boolean z2;
        int i2 = i;
        csz.A0n(context);
        csz.A0q(c5309Mm7, 3);
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        C6403NEb c6403NEb = this.A02;
        csz.A0o(interfaceC6707NSb);
        csz.A0f(c6403NEb);
        MYJ myj = new MYJ();
        myj.A02 = ntk;
        myj.A00 = interfaceC6707NSb;
        myj.A01 = c6403NEb;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC6732NTa interfaceC6732NTa = ((C5307Mm5) list.get(i2)).A00;
        int iA05 = 0;
        if ((interfaceC6732NTa instanceof N6L) || (interfaceC6732NTa instanceof N6H)) {
            ArrayList arrayListA0z = 001.A0z();
            int size = list.size();
            while (i2 < size) {
                InterfaceC6732NTa interfaceC6732NTa2 = ((C5307Mm5) list.get(i2)).A00;
                if (!(interfaceC6732NTa2 instanceof N6L)) {
                    if (!(interfaceC6732NTa2 instanceof N6H)) {
                        break;
                    }
                    N6H n6h = (N6H) interfaceC6732NTa2;
                    str = n6h.A01;
                    str2 = n6h.A04;
                    str3 = n6h.A03;
                } else {
                    N6L n6l = (N6L) interfaceC6732NTa2;
                    str = n6l.A0H;
                    str2 = n6l.A0O;
                    str3 = n6l.A0G;
                }
                iN5 in5 = new iN5();
                in5.A01 = str;
                in5.A02 = str2;
                in5.A00 = str3;
                iA05 = 7Bs.A05(in5, arrayListA0z, iA05);
                i2++;
            }
            java.util.Map map = myj.A01.A0V;
            L95 l95 = new L95(25, context, c5309Mm7, myj);
            csz.A0f(map);
            C2878Lk2 c2878Lk2 = new C2878Lk2();
            c2878Lk2.A01 = arrayListA0z;
            c2878Lk2.A00 = 3;
            c2878Lk2.A02 = map;
            c2878Lk2.A03 = l95;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new C4777MbU(c2878Lk2, iA05, false);
        }
        int i3 = 1;
        if (((C5307Mm5) list.get(i2)).A00 instanceof N5Z) {
            int i4 = i + 1;
            C5307Mm5 c5307Mm5 = (C5307Mm5) QJb.A13(list, i4);
            if ((c5307Mm5 != null ? c5307Mm5.A00 : null) instanceof N6C) {
                i3 = 2;
                n6c = (N6C) ((C5307Mm5) list.get(i4)).A00;
            } else {
                n6c = null;
            }
        } else {
            n6c = null;
        }
        boolean zA1R = ANS.A1R(i + i3, list.size());
        boolean z3 = interfaceC6732NTa instanceof N5Z;
        if (!z3) {
            if (interfaceC6732NTa instanceof N6C) {
                String strA0o = 0SF.A0o("*", ((N6C) interfaceC6732NTa).A01, "*");
                InterfaceC6707NSb interfaceC6707NSb2 = myj.A00;
                C6403NEb c6403NEb2 = myj.A01;
                MGY mgy = MGY.A0R;
                C5309Mm7 c5309Mm7A17 = Fv8.A17();
                MGV mgv = MGV.A0l;
                csz.A0n(interfaceC6707NSb2);
                metaAIRichTextComponentV2 = new MetaAIRichTextComponentV2(interfaceC6707NSb2, c6403NEb2, mgy, mgv, strA0o, null, c5309Mm7A17);
                c3425Lsr = (z && zA1R) ? new C3247Lpz(metaAIRichTextComponentV2, null) : metaAIRichTextComponentV2;
            } else if (interfaceC6732NTa instanceof N6B) {
                C4853Mck c4853Mck = ((N6B) interfaceC6732NTa).A00;
                String str4 = c4853Mck.A00;
                List list2 = c4853Mck.A01;
                C6403NEb c6403NEb3 = myj.A01;
                InterfaceC6707NSb interfaceC6707NSb3 = myj.A00;
                MGY mgy2 = MGY.A0R;
                C5309Mm7 c5309Mm7A18 = Fv8.A17();
                MGV mgv2 = MGV.A0l;
                csz.A0n(interfaceC6707NSb3);
                c3425Lsr = new MetaAIRichTextComponentV2(interfaceC6707NSb3, c6403NEb3, mgy2, mgv2, str4, list2, c5309Mm7A18);
            } else {
                if (interfaceC6732NTa instanceof C6178N5i) {
                    List list3 = ((C6178N5i) interfaceC6732NTa).A04;
                    if (!list3.isEmpty()) {
                        long j = C3425Lsr.A08;
                        java.util.Map map2 = myj.A01.A0V;
                        L95 l96 = new L95(24, context, c5309Mm7, myj);
                        20X r11 = 1Rt.A02;
                        long j2 = C3425Lsr.A08;
                        MGY mgy3 = MGY.A0r;
                        csz.A0j(map2);
                        c3425Lsr = new C3425Lsr();
                        c3425Lsr.A05 = list3;
                        c3425Lsr.A00 = 3;
                        c3425Lsr.A02 = r11;
                        c3425Lsr.A01 = j2;
                        c3425Lsr.A04 = mgy3;
                        c3425Lsr.A03 = null;
                        c3425Lsr.A06 = map2;
                        c3425Lsr.A07 = l96;
                    }
                }
                NTK ntk2 = myj.A02;
                if (ntk2 != null) {
                    metaAIRichTextComponentV2 = ntk2.Fzc(context, null, interfaceC6732NTa, c5309Mm7, i2, 0, 0, zA1R, false, true, false, false);
                } else {
                    c3425Lsr = null;
                }
            }
            if (!z3 || ((interfaceC6732NTa instanceof N6C) && MYJ.A00(i2, list))) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new C4777MbU(c3425Lsr, i3, z2);
        }
        long j3 = C3435Lt1.A09;
        N5Z n5z = (N5Z) interfaceC6732NTa;
        N6B n6b = n5z.A00;
        N6B n6b2 = n5z.A01;
        InterfaceC6707NSb interfaceC6707NSb4 = myj.A00;
        C6403NEb c6403NEb4 = myj.A01;
        List list4 = n5z.A02;
        List list5 = n5z.A03;
        L95 l97 = new L95(23, context, c5309Mm7, myj);
        csz.A0q(interfaceC6707NSb4, 3);
        csz.A0h(c6403NEb4);
        c3425Lsr = new C3435Lt1();
        c3425Lsr.A02 = n6b;
        c3425Lsr.A03 = n6b2;
        c3425Lsr.A04 = n6c;
        c3425Lsr.A00 = interfaceC6707NSb4;
        c3425Lsr.A01 = c6403NEb4;
        c3425Lsr.A08 = z;
        c3425Lsr.A05 = list4;
        c3425Lsr.A06 = list5;
        c3425Lsr.A07 = l97;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z3) {
            z2 = true;
        } else {
            z2 = true;
        }
        return new C4777MbU(c3425Lsr, i3, z2);
    }
}
