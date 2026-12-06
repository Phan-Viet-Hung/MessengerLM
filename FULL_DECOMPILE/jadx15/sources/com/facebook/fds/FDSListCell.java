package com.facebook.fds;

import X.0Rv;
import X.0Up;
import X.18k;
import X.18m;
import X.1Jx;
import X.1PS;
import X.1js;
import X.2Gk;
import X.2LP;
import X.AbstractC1830LGw;
import X.AbstractC3495Ltz;
import X.AbstractC5347Mmr;
import X.C1836LHj;
import X.C2454LcL;
import X.C5072MgU;
import X.C5078Mgb;
import X.C5224Mk3;
import X.C5595MsR;
import X.C5596MsS;
import X.C5597MsT;
import X.C6610NOh;
import X.C6616NOn;
import X.EnumC4090MBk;
import X.EnumC4107MCb;
import X.EnumC4130MCz;
import X.Fv2;
import X.LGM;
import X.LH3;
import X.LI8;
import X.LI9;
import X.MD0;
import X.MM5;
import X.NS3;
import X.NS4;
import X.NS5;
import X.csz;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSListCell extends AbstractC3495Ltz {
    public final CallerContext A00;
    public final NS3 A01;
    public final EnumC4107MCb A02;
    public final NS4 A03;
    public final NS5 A04;
    public final 1js A05;
    public final C1836LHj A06;
    public final C5072MgU A07;
    public final C5078Mgb A08;
    public final C2454LcL A09;
    public final 1PS A0A;
    public final Boolean A0B;
    public final Integer A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Integer A0G;
    public final Function1 A0H;
    public final Function1 A0I;
    public final boolean A0J;

    public FDSListCell(CallerContext callerContext, NS3 ns3, EnumC4107MCb enumC4107MCb, NS4 ns4, NS5 ns5, 1js r7, C1836LHj c1836LHj, C5072MgU c5072MgU, C5078Mgb c5078Mgb, C2454LcL c2454LcL, 1PS r12, Boolean bool, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Function1 function1, Function1 function2, boolean z) {
        super("FDSListCell");
        this.A0C = num;
        this.A08 = c5078Mgb;
        this.A07 = c5072MgU;
        this.A09 = c2454LcL;
        this.A0H = function1;
        this.A0B = bool;
        this.A0I = function2;
        this.A03 = ns4;
        this.A02 = enumC4107MCb;
        this.A04 = ns5;
        this.A01 = ns3;
        this.A0G = num2;
        this.A0J = z;
        this.A0F = num3;
        this.A05 = r7;
        this.A00 = callerContext;
        this.A06 = c1836LHj;
        this.A0D = num4;
        this.A0E = num5;
        this.A0A = r12;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f0  */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r12, MM5 mm5) throws 0Up {
        Boolean bool;
        Function1 function1A03;
        String strA00;
        EnumC4090MBk enumC4090MBk;
        boolean z;
        MD0 md0;
        Integer num;
        Integer num2;
        boolean zA1Q = 18m.A1Q(r12, mm5);
        1PS r3 = this.A0A;
        if (r3 == null) {
            r3 = r12.A0D;
        }
        NS5 ns5 = this.A04;
        boolean z2 = ns5 instanceof C5596MsS;
        if (z2) {
            bool = this.A0B;
            if (18m.A1V(bool, zA1Q)) {
                function1A03 = null;
            } else {
                bool = this.A0B;
                if (bool != null || this.A0I == null) {
                    function1A03 = this.A0H;
                } else {
                    function1A03 = C6610NOh.A03(this, 88);
                }
            }
        } else {
            bool = this.A0B;
            if (bool != null) {
                function1A03 = this.A0H;
            } else {
                function1A03 = this.A0H;
            }
        }
        2LP r9 = function1A03 != null ? new 2LP((1PS) null, (Function0) null, function1A03) : null;
        if (csz.areEqual(ns5, C5597MsT.A00)) {
            strA00 = Fv2.A00(8);
        } else if (z2) {
            strA00 = "android.widget.RadioButton";
        } else {
            boolean z3 = ns5 instanceof C5595MsR;
            strA00 = Fv2.A00(7);
            if (!z3 && bool == null) {
                strA00 = r9 == null ? null : "android.widget.Button";
            }
        }
        boolean zA1V = 18m.A1V(bool, zA1Q);
        LGM lgmA0C = AbstractC5347Mmr.A0C(r3);
        int iIntValue = this.A0C.intValue();
        if (iIntValue == 0) {
            enumC4090MBk = EnumC4090MBk.LEVEL_3;
        } else {
            if (iIntValue != zA1Q) {
                throw 18k.A1A();
            }
            enumC4090MBk = EnumC4090MBk.LEVEL_4;
        }
        lgmA0C.A07 = enumC4090MBk;
        if (enumC4090MBk != EnumC4090MBk.LEVEL_3 && enumC4090MBk != EnumC4090MBk.LEVEL_4) {
            ((AbstractC5347Mmr) lgmA0C).A00 = zA1Q;
        }
        C5078Mgb c5078Mgb = this.A08;
        if (c5078Mgb != null) {
            lgmA0C.A09 = new LI8(c5078Mgb.A01());
        }
        C5072MgU c5072MgU = this.A07;
        lgmA0C.A0W(c5072MgU != null ? c5072MgU.A01() : null);
        C2454LcL c2454LcL = this.A09;
        if (c2454LcL != null) {
            lgmA0C.A0A = new LI9(c2454LcL.A00());
        }
        lgmA0C.A0B = r9;
        1PS r10 = r12.A0D;
        boolean z4 = this.A0J;
        NS4 ns4 = this.A03;
        ((AbstractC1830LGw) lgmA0C).A01 = ns4 != null ? ns4.E9D(r10, z4) : null;
        EnumC4130MCz enumC4130MCz = this.A02.alignment;
        csz.A0q(enumC4130MCz, 0);
        lgmA0C.A04 = enumC4130MCz;
        ((AbstractC1830LGw) lgmA0C).A03 = ns5 != null ? ns5.FaC(r10, z4, zA1V) : null;
        NS3 ns3 = this.A01;
        ((AbstractC1830LGw) lgmA0C).A02 = ns3 != null ? ns3.AAM(r10) : null;
        int iIntValue2 = this.A0G.intValue();
        if (iIntValue2 == 0) {
            z = false;
        } else if (iIntValue2 != zA1Q) {
            if (iIntValue2 != 2) {
                throw 18k.A1A();
            }
            z = false;
        } else {
            z = true;
        }
        lgmA0C.A0G = z;
        lgmA0C.A0F = z4;
        int iIntValue3 = this.A0F.intValue();
        if (iIntValue3 == 0) {
            md0 = MD0.A02;
        } else {
            if (iIntValue3 != zA1Q) {
                throw 18k.A1A();
            }
            md0 = MD0.A03;
        }
        lgmA0C.A05 = md0;
        1js r7 = this.A05;
        if (r7 != null) {
            lgmA0C.A06 = new C5224Mk3(r7);
        }
        int iIntValue4 = this.A0D.intValue();
        if (iIntValue4 == 0) {
            num = 0Rv.A00;
        } else {
            if (iIntValue4 != zA1Q) {
                throw 18k.A1A();
            }
            num = 0Rv.A01;
        }
        lgmA0C.A0C = num;
        int iIntValue5 = this.A0E.intValue();
        if (iIntValue5 == 0) {
            num2 = 0Rv.A00;
        } else {
            if (iIntValue5 != zA1Q) {
                throw 18k.A1A();
            }
            num2 = 0Rv.A01;
        }
        lgmA0C.A0D = num2;
        lgmA0C.A0E = strA00;
        LH3.A08(lgmA0C).A1P(bool == null ? null : new 2LP((1PS) null, (Function0) null, C6616NOn.A02(r12, this, 15)));
        C1836LHj c1836LHj = this.A06;
        lgmA0C.A0J(c1836LHj != null ? c1836LHj.A01 : null);
        return lgmA0C.A0D(this.A00);
    }
}
