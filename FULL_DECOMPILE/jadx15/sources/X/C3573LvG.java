package X;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.RadialGradient;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleRegistry;
import com.meta.metaai.voicecard.core.impl.ui.litho.VoiceCardBotTranscriptionComponentV3;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3573LvG extends 1NX {
    public 7HZ A00;
    public InterfaceC6707NSb A01;
    public MQL A02;
    public LDY A03;
    public InterfaceC6738NTg A04;
    public C4844Mcb A05;
    public Function0 A06;
    public Fuk A07;
    public Fuk A08;
    public Fuk A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public static final gO1 A03(String str, String str2) {
        2mH r7 = 1QY.A04;
        2mN r6 = 1QY.A05(r7, str2);
        61W r5 = 2ae.A00;
        r6.A04(r5);
        r6.A02(0.0f);
        Fv3.A1F(new LinearInterpolator(), r6, 100);
        61W r2 = 2ae.A05;
        r6.A04(r2);
        r6.A02(0.85f);
        Fv3.A1F(new LinearInterpolator(), r6, 200);
        2mN r3 = AbstractC1603L6w.A0P(r7, r2, str);
        r3.A01(0.85f);
        Fv3.A1F(new LinearInterpolator(), r3, 150);
        r3.A04(r5);
        r3.A01(0.0f);
        Fv3.A1F(new LinearInterpolator(), r3, 250);
        return 1QY.A03(new 2mN[]{r6, r3});
    }

    private final boolean A04(C5338Mmi c5338Mmi, boolean z) {
        if (!z) {
            C4844Mcb c4844Mcb = this.A05;
            if (((!c4844Mcb.A0I && !c4844Mcb.A0F) || !this.A03.A0G.A02) && c4844Mcb.A09) {
                AbstractC4520MSx abstractC4520MSx = c5338Mmi.A08;
                if (!(abstractC4520MSx instanceof M4Y) && !(abstractC4520MSx instanceof C3914M4e)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:100:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:104:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:111:0x0323  */
    /* JADX WARN: Code duplicated, block: B:112:0x0328  */
    /* JADX WARN: Code duplicated, block: B:114:0x032c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0334  */
    /* JADX WARN: Code duplicated, block: B:118:0x0341  */
    /* JADX WARN: Code duplicated, block: B:120:0x0350  */
    /* JADX WARN: Code duplicated, block: B:121:0x0365 A[Catch: all -> 0x0a3f, TRY_ENTER, TryCatch #0 {all -> 0x0a3f, blocks: (B:3:0x0020, B:5:0x004c, B:7:0x005e, B:9:0x0070, B:16:0x009d, B:18:0x00b0, B:20:0x00b4, B:21:0x00b6, B:24:0x00c9, B:25:0x00cb, B:27:0x00da, B:70:0x018b, B:78:0x01b8, B:80:0x01d7, B:82:0x01ee, B:84:0x01fa, B:122:0x036c, B:123:0x0372, B:121:0x0365), top: B:346:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x036c A[Catch: all -> 0x0a3f, TryCatch #0 {all -> 0x0a3f, blocks: (B:3:0x0020, B:5:0x004c, B:7:0x005e, B:9:0x0070, B:16:0x009d, B:18:0x00b0, B:20:0x00b4, B:21:0x00b6, B:24:0x00c9, B:25:0x00cb, B:27:0x00da, B:70:0x018b, B:78:0x01b8, B:80:0x01d7, B:82:0x01ee, B:84:0x01fa, B:122:0x036c, B:123:0x0372, B:121:0x0365), top: B:346:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x039f  */
    /* JADX WARN: Code duplicated, block: B:128:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:136:0x0478  */
    /* JADX WARN: Code duplicated, block: B:138:0x0480  */
    /* JADX WARN: Code duplicated, block: B:141:0x048c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0494 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x0496  */
    /* JADX WARN: Code duplicated, block: B:147:0x049c  */
    /* JADX WARN: Code duplicated, block: B:152:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:157:0x0572 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0574  */
    /* JADX WARN: Code duplicated, block: B:163:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:166:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:169:0x0634  */
    /* JADX WARN: Code duplicated, block: B:171:0x0637  */
    /* JADX WARN: Code duplicated, block: B:173:0x063a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0648  */
    /* JADX WARN: Code duplicated, block: B:192:0x0692  */
    /* JADX WARN: Code duplicated, block: B:200:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:203:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:209:0x0737  */
    /* JADX WARN: Code duplicated, block: B:210:0x0756  */
    /* JADX WARN: Code duplicated, block: B:211:0x075c  */
    /* JADX WARN: Code duplicated, block: B:213:0x0762  */
    /* JADX WARN: Code duplicated, block: B:214:0x0766  */
    /* JADX WARN: Code duplicated, block: B:216:0x076c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x076e  */
    /* JADX WARN: Code duplicated, block: B:218:0x0772  */
    /* JADX WARN: Code duplicated, block: B:219:0x0776 A[PHI: r13
      0x0776: PHI (r13v12 boolean) = (r13v11 boolean), (r13v15 boolean) binds: [B:170:0x0635, B:215:0x076a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:220:0x077a  */
    /* JADX WARN: Code duplicated, block: B:225:0x0794  */
    /* JADX WARN: Code duplicated, block: B:226:0x0797  */
    /* JADX WARN: Code duplicated, block: B:227:0x079b  */
    /* JADX WARN: Code duplicated, block: B:229:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:231:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:233:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:235:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:242:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:250:0x07da  */
    /* JADX WARN: Code duplicated, block: B:253:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:256:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:266:0x0820  */
    /* JADX WARN: Code duplicated, block: B:268:0x0824  */
    /* JADX WARN: Code duplicated, block: B:272:0x0862  */
    /* JADX WARN: Code duplicated, block: B:274:0x0868  */
    /* JADX WARN: Code duplicated, block: B:276:0x086e  */
    /* JADX WARN: Code duplicated, block: B:280:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:285:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:287:0x08e1  */
    /* JADX WARN: Code duplicated, block: B:290:0x092d  */
    /* JADX WARN: Code duplicated, block: B:291:0x0930  */
    /* JADX WARN: Code duplicated, block: B:293:0x0936  */
    /* JADX WARN: Code duplicated, block: B:295:0x093a  */
    /* JADX WARN: Code duplicated, block: B:316:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:318:0x09ca  */
    /* JADX WARN: Code duplicated, block: B:325:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:327:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:328:0x0a05  */
    /* JADX WARN: Code duplicated, block: B:329:0x0a0b  */
    /* JADX WARN: Code duplicated, block: B:331:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:337:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:338:0x0a25  */
    /* JADX WARN: Code duplicated, block: B:339:0x0a29  */
    /* JADX WARN: Code duplicated, block: B:341:0x0a31  */
    /* JADX WARN: Code duplicated, block: B:342:0x0a39  */
    /* JADX WARN: Code duplicated, block: B:45:0x0141  */
    /* JADX WARN: Code duplicated, block: B:48:0x014d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:60:0x0170  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:87:0x0211  */
    /* JADX WARN: Code duplicated, block: B:89:0x0215  */
    /* JADX WARN: Code duplicated, block: B:92:0x021d  */
    /* JADX WARN: Code duplicated, block: B:96:0x029b  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b8  */
    /* JADX WARN: Instruction removed from duplicated block: B:116:0x0334, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:229:0x07a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:329:0x0a0b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x014d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x0211, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x02b8, please report this as an issue */
    public 1Jx render(2Gk r89) throws 0Up {
        boolean z;
        Integer num;
        boolean zA04;
        boolean z2;
        boolean z3;
        boolean z4;
        float f;
        long j;
        boolean z5;
        boolean z6;
        int iA03;
        H2J h2j;
        2np r33;
        LEQ leq;
        boolean z7;
        String str;
        boolean z8;
        Fuk fuk;
        20X r6;
        long jA04;
        Float fValueOf;
        1Rt r13;
        C4844Mcb c4844Mcb;
        2JV c3646LwS;
        boolean z9;
        1Rt r8;
        gO1 go1A03;
        boolean z10;
        ArrayList arrayListA0z;
        ArrayList arrayListA0z2;
        1PS r1;
        Context context;
        6VF r7;
        6VF r29;
        boolean z11;
        boolean z12;
        long jA07;
        2JR r61;
        ArrayList arrayListA0z3;
        NRC nrc;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        CharSequence charSequence;
        float f2;
        2JR r83;
        long jA08;
        ArrayList arrayListA0v;
        C4844Mcb c4844Mcb2;
        String str2;
        Object obj;
        6VF r2;
        String str3;
        MOB mob;
        1Jx r3;
        20X r38;
        2mH r34;
        C4844Mcb c4844Mcb3;
        LDY ldy;
        NRC nrc2;
        20X r39;
        boolean z17;
        String str4;
        String str5;
        ArrayList arrayList;
        C4844Mcb c4844Mcb4;
        int i;
        boolean z18;
        MGY mgy;
        2JS r12;
        ArrayList arrayListA0z4;
        CharSequence charSequence2;
        C2830LjG c2830LjG;
        MQL mql;
        C4844Mcb c4844Mcb5;
        String str6;
        boolean z19;
        long jA09;
        Object obj2;
        C5112MhC c5112MhC;
        20X r11;
        boolean z20;
        1Rt r9;
        MEF mef;
        boolean z21;
        C4414MOp c4414MOp = null;
        List list = null;
        csz.A0q(r89, 0);
        LDY ldy2 = this.A03;
        Fuk fuk2 = ldy2.A0e;
        Fuk fuk3 = this.A08;
        boolean zA1T = 001.A1T(fuk3);
        r89.A09(1036387422, 0);
        try {
            C6565NMn c6565NMnA00 = C6565NMn.A00(fuk2, 53, zA1T);
            Boolean boolValueOf = Boolean.valueOf(zA1T);
            C4305MKc c4305MKc = (C4305MKc) 2nN.A00(r89, c6565NMnA00, new Faz(fuk2, (5Bx) null, 17, zA1T), new Object[]{fuk2, boolValueOf});
            r89.A07();
            C5338Mmi c5338Mmi = c4305MKc.A01;
            C5159Mhy c5159Mhy = c4305MKc.A00;
            r89.A09(1036387423, 0);
            NMD nmdA00 = NMD.A00(this, 11);
            Object[] objArr = 1OA.A00;
            2Vu r14 = ANR.A0U(r89, nmdA00, objArr);
            r89.A09(1036387424, 0);
            2Vu r10 = ANR.A0U(r89, NMD.A00(this, 10), objArr);
            r89.A09(1036387425, 0);
            AbstractC4520MSx abstractC4520MSx = c5338Mmi.A08;
            2Vw.A00(r89, new NMJ(11, r14, c5338Mmi, r10), new Object[]{abstractC4520MSx});
            boolean zA1W = Fv8.A1W(r89, r10);
            1Rt r0 = AbstractC5010MfJ.A02;
            boolean z22 = true;
            csz.A0q(abstractC4520MSx, 1);
            if (zA1W && abstractC4520MSx.equals(C3910M4a.A00)) {
                z22 = false;
            }
            r89.A09(1036387426, 0);
            float fA02 = 18k.A02(4a9.A01(r89, this.A09));
            r89.A07();
            r89.A09(1036387427, 0);
            Fuk fuk4 = this.A07;
            if (fuk4 == null) {
                fuk4 = AbstractC5010MfJ.A03;
            }
            List list2 = (List) 4a9.A01(r89, fuk4);
            r89.A07();
            r89.A09(1036387428, 0);
            Fuk fuk5 = fuk3;
            if (fuk3 == null) {
                fuk5 = AbstractC5010MfJ.A04;
            }
            C4414MOp c4414MOp2 = (C4414MOp) 4a9.A01(r89, fuk5);
            r89.A07();
            r89.A09(1036387429, 0);
            C4844Mcb c4844Mcb6 = this.A05;
            List listA15 = Fv6.A15(r89, new C6524NKy(30, c5159Mhy, this, zA1T), new Object[]{boolValueOf, c5159Mhy, Boolean.valueOf(c4844Mcb6.A0I), Boolean.valueOf(c4844Mcb6.A05)});
            if (c4414MOp2 == null || listA15.isEmpty()) {
                z = false;
            } else {
                list = listA15;
                c4414MOp = c4414MOp2;
                z = true;
            }
            boolean zA1Y = ANR.A1Y(list2);
            NRC nrc3 = c5338Mmi.A0A;
            if (nrc3 != null) {
                num = 0Rv.A0C;
            } else {
                num = zA1Y ? 0Rv.A01 : 0Rv.A00;
            }
            boolean zA1O = 18m.A1O(num, 0Rv.A00);
            boolean zA00 = AbstractC4521MSy.A00(nrc3, zA1Y);
            if (!zA1T) {
                zA1O = zA1Y;
            }
            boolean zA1X = 4HX.A1X(r14);
            int iOrdinal = c5338Mmi.A0B.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 3 || iOrdinal == 1) {
                    zA04 = A04(c5338Mmi, zA1X);
                }
                if (A04(c5338Mmi, 4HX.A1X(r14))) {
                    z3 = zA1O ? false : true;
                }
                z4 = c5338Mmi.A0V;
                if (!z4 || this.A0B) {
                    f = 100.0f;
                } else {
                    f = fA02 > 0.0f ? (fA02 * 52.0f) + 48.0f : 48.0f;
                }
                r89.A09(1036387430, 0);
                j = ((1S9) 2Gp.A00(r89, C6568NMq.A01(nrc3, r89, 83), new Object[]{nrc3})).A00;
                r89.A07();
                z5 = this.A0B;
                if (z5 && !z4) {
                    z6 = c5338Mmi.A0F == 0Rv.A01;
                }
                r89.A09(1036387431, 0);
                iA03 = Fv8.A03(r89, new C6523NKx(this, 3, z2, z6), new Object[]{Boolean.valueOf(z6), Boolean.valueOf(z2)});
                r89.A09(2063239089, 0);
                h2j = (H2J) 2Gp.A00(r89, C1655L8w.A01(80), new Object[0]);
                r89.A07();
                r89.A09(2063239090, 0);
                r33 = C1655L8w.A00(r89, 79);
                r89.A09(2063239091, 0);
                leq = (LEQ) 2Gp.A00(r89, NMD.A00(r33, 9), new Object[0]);
                r89.A07();
                if (this.A0A) {
                    z7 = zA00;
                }
                str = c4844Mcb6.A01;
                if (str != null) {
                    int iA02 = 4al.A02(Fv7.A08(r89), 100.0f);
                    2JS r15 = 2JS.A04;
                    r6 = 1Rt.A02;
                    1Rt r58 = 2QL.A0R(2H1.A0V(r6, Fv5.A0o()), r15);
                    ArrayList arrayListA0z5 = 001.A0z();
                    arrayListA0z5.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A00(iA02), 8f3.A04(str, (java.util.Map) null), (5Tr) null, Fv5.A0W(r6, 2J6.A0d(100)), "VoiceCardBottomSheetComponent", 0, false, true, false, false));
                    c3646LwS = new 2JV(r58, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
                } else {
                    z8 = !z2;
                    fuk = ldy2.A0d;
                    r6 = 1Rt.A02;
                    jA04 = Fv3.A04(iA03);
                    1Rt r4 = 2H1.A09(r6, jA04);
                    fValueOf = Float.valueOf(0.0f);
                    r13 = 2QL.A0Q(r4, (1S9) null, fValueOf, fValueOf, (Float) null);
                    if (z8) {
                        long jA05 = Fv3.A04(this.A05.A0A ? 12 : 24);
                        r13 = Fv6.A0c(r13, 1S9.A06(jA05), jA05);
                    }
                    c4844Mcb = this.A05;
                    if (c4844Mcb.A0G) {
                        r13 = 2QR.A03(2QL.A0Q(r13, (1S9) null, fValueOf, 7Bs.A0d(), (Float) null), C6615NOm.A04(r33, this, 158));
                    }
                    if (c4844Mcb.A02) {
                        if (z8) {
                            1Rt r16 = Fv5.A0U(Fv4.A0Q(r13, 240), 180);
                            long jA010 = ANS.A07();
                            r8 = Fv6.A0c(r16, 1S9.A06(jA010), jA010);
                        } else {
                            r8 = Fv4.A0S(r13, jA04);
                        }
                        Fuk fuk6 = this.A03.A0d;
                        c3646LwS = new C3684Lx4();
                        c3646LwS.A02 = abstractC4520MSx;
                        c3646LwS.A03 = fuk6;
                        c3646LwS.A00 = 0.0f;
                        c3646LwS.A04 = z22;
                        c3646LwS.A01 = r8;
                    } else if (c4844Mcb.A0E) {
                        Fuk fuk7 = this.A03.A0d;
                        if (c4844Mcb.A0A) {
                            z9 = ((C5338Mmi) fuk2.getValue()).A0B == 6VF.A03;
                        }
                        c3646LwS = new C3682Lx2();
                        c3646LwS.A01 = abstractC4520MSx;
                        c3646LwS.A02 = fuk7;
                        c3646LwS.A03 = z9;
                        c3646LwS.A00 = r13;
                    } else {
                        csz.A0q(fuk, 1);
                        c3646LwS = new C3646LwS();
                        c3646LwS.A01 = abstractC4520MSx;
                        c3646LwS.A02 = fuk;
                        c3646LwS.A00 = r13;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                r89.A09(2063239092, 0);
                if (z2) {
                    go1A03 = A03("FADE_LIST_LAYOUT", "FADE_SINGLE_PAGE_LAYOUT");
                } else {
                    go1A03 = A03("FADE_SINGLE_PAGE_LAYOUT", "FADE_LIST_LAYOUT");
                }
                2mN r17 = Fv3.A0X("FADE_USER_TRANSCRIPTIONS");
                Fv8.A1L(r17);
                Fv3.A1F(new LinearInterpolator(), r17, 150);
                2mc.A00(r89, 1QY.A03(new 3FG[]{go1A03, 1QY.A01(new 2mN[]{r17})}));
                r89.A07();
                z10 = z;
                if (z7) {
                    c3646LwS = null;
                }
                1Rt r76 = 20Y.A0U(2H1.A03(r6, 100.0f), C6609NOg.A01(this, 55));
                arrayListA0z = 001.A0z();
                1Rt r66 = 2H1.A03(r6, f);
                arrayListA0z2 = 001.A0z();
                r1 = r89.A0D;
                context = r1.A0B;
                r7 = c5338Mmi.A0B;
                r29 = 6VF.A04;
                if (001.A1W(r7, r29) && this.A05.A0B) {
                    LDY ldy3 = this.A03;
                    Fuk fuk8 = ldy3.A0e;
                    Fuk fuk9 = ldy3.A0d;
                    RadialGradient radialGradient = AbstractC1712LBe.A0R;
                    csz.A0q(context, 0);
                    M4T m4t = new M4T(context, null);
                    m4t.A0J = new Random();
                    m4t.A02 = 1.0f;
                    ((AbstractC1712LBe) m4t).A00 = 1.0f;
                    m4t.A03 = 1.0f;
                    m4t.A08 = AbstractC1600L6t.A0E();
                    m4t.A01 = 1.0f;
                    m4t.A04 = 1.0f;
                    m4t.A0E = AbstractC1600L6t.A0H();
                    m4t.A0D = AbstractC1600L6t.A0H();
                    m4t.A0F = AbstractC1600L6t.A0H();
                    m4t.A09 = AbstractC1600L6t.A0H();
                    m4t.A0C = AbstractC1600L6t.A0H();
                    m4t.A0B = AbstractC1600L6t.A0H();
                    m4t.A0A = AbstractC1600L6t.A0H();
                    iUD iud = new iUD();
                    iud.A00 = 18k.A10(m4t);
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    m4t.A0I = iud;
                    LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(m4t);
                    m4t.A0H = lifecycleRegistry;
                    m4t.A0G = lifecycleRegistry;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    1Rt r18 = 2QL.A06(2H1.A03(r6, 100.0f));
                    csz.A0q(fuk8, 0);
                    csz.A0q(fuk9, 1);
                    C3654Lwa c3654Lwa = new C3654Lwa();
                    c3654Lwa.A02 = fuk8;
                    c3654Lwa.A03 = fuk9;
                    c3654Lwa.A01 = m4t;
                    c3654Lwa.A00 = r18;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c3654Lwa);
                }
                1Rt r19 = 2QL.A0Q(r6, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
                if (zA1T) {
                    z21 = c4844Mcb6.A07;
                    z12 = z21;
                    if (z21) {
                        jA07 = 2J6.A0d(100);
                    } else {
                        z11 = c4844Mcb6.A07;
                        z12 = z11;
                        if (z11) {
                            jA07 = 2J6.A0d(50);
                        } else {
                            jA07 = ANS.A07();
                        }
                    }
                } else {
                    z11 = c4844Mcb6.A07;
                    z12 = z11;
                    if (z11) {
                        jA07 = 2J6.A0d(50);
                    } else {
                        jA07 = ANS.A07();
                    }
                }
                1Rt r56 = Fv6.A0M(r19, jA07);
                if (zA1T) {
                    r61 = 2JR.A06;
                } else {
                    r61 = 2JR.A03;
                }
                arrayListA0z3 = 001.A0z();
                if (z2) {
                    if (z3) {
                        c5112MhC = c5338Mmi.A0D;
                    } else {
                        c5112MhC = null;
                    }
                    if (zA1T) {
                        r11 = AbstractC5010MfJ.A00;
                    } else {
                        r11 = r6;
                    }
                    r34 = 2mH.A03;
                    1Rt r110 = 4bK.A01(r1, r6, "FADE_LIST_LAYOUT");
                    long jA0G = 2J6.A0G();
                    1Rt r310 = Fv6.A0d(r110, 1S9.A06(jA0G), jA0G).A00(r11);
                    C4844Mcb c4844Mcb7 = this.A05;
                    z20 = c4844Mcb7.A08;
                    r9 = (z20 && !c4844Mcb7.A0A) ? C3602Lvj.A0I : 2H1.A0j(r6, Fv5.A0p(), Fv8.A0o());
                    if (z20) {
                        mef = MEF.A04;
                    } else {
                        mef = MEF.A02;
                    }
                    NMD nmdA01 = NMD.A00(this, 12);
                    ArrayList arrayListA0z6 = 001.A0z();
                    InterfaceC6707NSb interfaceC6707NSb = this.A01;
                    InterfaceC6738NTg interfaceC6738NTg = this.A04;
                    7HZ r5 = this.A00;
                    csz.A0q(interfaceC6707NSb, 0);
                    csz.A0q(interfaceC6738NTg, 1);
                    NPP npp = new NPP(12, nmdA01, r5, interfaceC6738NTg, interfaceC6707NSb);
                    1Rt r20 = C3602Lvj.A0I;
                    C1655L8w c1655L8wA01 = C1655L8w.A01(81);
                    C6635NPg c6635NPg = new C6635NPg(this, 10);
                    C1655L8w c1655L8wA02 = C1655L8w.A01(74);
                    csz.A0n(interfaceC6707NSb);
                    4HX.A1N(c1655L8wA01, c6635NPg, npp);
                    csz.A0l(interfaceC6738NTg);
                    C3602Lvj c3602Lvj = new C3602Lvj();
                    c3602Lvj.A08 = interfaceC6707NSb;
                    c3602Lvj.A0B = mef;
                    c3602Lvj.A04 = c3646LwS;
                    c3602Lvj.A0A = c5112MhC;
                    c3602Lvj.A0D = c1655L8wA01;
                    c3602Lvj.A0G = c6635NPg;
                    c3602Lvj.A0F = npp;
                    c3602Lvj.A0C = nmdA01;
                    c3602Lvj.A09 = interfaceC6738NTg;
                    c3602Lvj.A0H = true;
                    c3602Lvj.A07 = null;
                    c3602Lvj.A01 = leq;
                    c3602Lvj.A02 = r5;
                    c3602Lvj.A06 = r9;
                    c3602Lvj.A0E = c1655L8wA02;
                    c3602Lvj.A05 = null;
                    c3602Lvj.A03 = null;
                    c3602Lvj.A00 = 3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z6.add(c3602Lvj);
                    arrayList = arrayListA0z3;
                    arrayList.add(new 2IP(r310, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                    if (z10) {
                    }
                    arrayListA0z2.add(new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r61, (5tT) null, (String) null, arrayList, false));
                    arrayListA0z.add(new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    if (!c5338Mmi.A0R) {
                        InterfaceC6707NSb interfaceC6707NSb2 = this.A01;
                        NMD nmdA02 = NMD.A00(this, 8);
                        csz.A0q(interfaceC6707NSb2, 0);
                        C2666Lgc c2666Lgc = new C2666Lgc();
                        c2666Lgc.A00 = interfaceC6707NSb2;
                        c2666Lgc.A01 = nmdA02;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c2666Lgc);
                    }
                    c4844Mcb4 = this.A05;
                    if (c4844Mcb4.A07) {
                        boolean z23 = c5338Mmi.A0U;
                        boolean z24 = c5338Mmi.A0Y;
                        MQL mql2 = this.A02;
                        boolean z25 = c4844Mcb4.A0J;
                        csz.A0q(mql2, 2);
                        C3356Lrk c3356Lrk = new C3356Lrk();
                        c3356Lrk.A02 = z23;
                        c3356Lrk.A04 = z24;
                        c3356Lrk.A00 = mql2;
                        c3356Lrk.A03 = true;
                        c3356Lrk.A01 = z25;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3356Lrk);
                    }
                    return new 2IP(r76, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                nrc = c5338Mmi.A0A;
                z13 = nrc instanceof N1L;
                if (z13) {
                    z14 = ((N1L) nrc).A01 ? false : true;
                }
                if (zA1T) {
                    if (num == 0Rv.A01) {
                        zA1Y = true;
                    } else {
                        zA1Y = false;
                    }
                }
                z15 = true;
                if (!001.A1W(c5338Mmi.A0B, r29) && this.A05.A0I) {
                    z16 = c5338Mmi.A0K != null;
                }
                charSequence = c5338Mmi.A0E;
                if (charSequence != null && charSequence.length() != 0) {
                    z15 = false;
                }
                f2 = 0.0f;
                if (zA1T) {
                    r83 = 2JR.A03;
                } else {
                    float f3 = this.A05.A07 ? 32.0f : 0.0f;
                    if (z13 && (z16 || !z15)) {
                        f2 = 72.0f;
                    }
                    f2 += f3;
                    r83 = 2JR.A06;
                }
                if (this.A05.A0F) {
                    jA08 = 2J6.A0c(50.0f);
                } else {
                    jA08 = ANS.A07();
                }
                1Rt r78 = 2H1.A0j(r6, 1S9.A06(jA08), Fv7.A0w(f2));
                arrayListA0v = ANS.A0v(c3646LwS);
                if (zA1Y) {
                    Fuk fuk10 = this.A07;
                    C3216LpU c3216LpU = new C3216LpU();
                    c3216LpU.A00 = fuk10;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0v.add(c3216LpU);
                    str4 = c5338Mmi.A0K;
                    if ((str4 != null || str4.length() == 0) && (str5 = c5338Mmi.A0H) != null && str5.length() != 0) {
                        if (!(c5338Mmi.A0A instanceof N1O)) {
                            if (!c5338Mmi.A0d || (r2 = c5338Mmi.A0B) == 6VF.A03 || r2 == 6VF.A05) {
                                c4844Mcb2 = this.A05;
                                if (!c4844Mcb2.A0K && (str2 = c5338Mmi.A0L) != null && str2.length() > 0 && c5338Mmi.A00 < 10) {
                                    C6568NMq c6568NMqA01 = C6568NMq.A01(c5338Mmi, this, 85);
                                    C3241Lpt c3241Lpt = new C3241Lpt();
                                    c3241Lpt.A00 = str2;
                                    c3241Lpt.A01 = c6568NMqA01;
                                    obj = c3241Lpt;
                                } else if (c4844Mcb2.A04) {
                                    AbstractC4520MSx abstractC4520MSx2 = c5338Mmi.A08;
                                    6VF r21 = c5338Mmi.A0B;
                                    csz.A0q(abstractC4520MSx2, 0);
                                    csz.A0q(r21, 1);
                                    C2732Lhg c2732Lhg = new C2732Lhg();
                                    c2732Lhg.A00 = abstractC4520MSx2;
                                    c2732Lhg.A01 = r21;
                                    obj = c2732Lhg;
                                }
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0v.add(obj);
                            } else if (this.A08 == null) {
                                C4844Mcb c4844Mcb8 = this.A05;
                                if (c4844Mcb8.A05 && (str3 = c5338Mmi.A0H) != null) {
                                    if (c4844Mcb8.A07) {
                                        MNJ mnj = c5338Mmi.A09;
                                        boolean z26 = c4844Mcb8.A0C;
                                        MGY mgy2 = MGY.A2b;
                                        C3097LnZ c3097LnZ = new C3097LnZ();
                                        c3097LnZ.A05 = str3;
                                        c3097LnZ.A06 = true;
                                        c3097LnZ.A02 = 250L;
                                        c3097LnZ.A01 = 5;
                                        c3097LnZ.A03 = mnj;
                                        c3097LnZ.A07 = z26;
                                        c3097LnZ.A00 = 20.0f;
                                        c3097LnZ.A04 = mgy2;
                                        obj = c3097LnZ;
                                    } else if (c4844Mcb8.A0F) {
                                        boolean z27 = c4844Mcb8.A0D;
                                        MNJ mnj2 = c5338Mmi.A09;
                                        if (z27) {
                                            C3300Lqq c3300Lqq = new C3300Lqq();
                                            c3300Lqq.A02 = str3;
                                            c3300Lqq.A01 = mnj2;
                                            c3300Lqq.A00 = 20L;
                                            obj = c3300Lqq;
                                        } else {
                                            VoiceCardBotTranscriptionComponentV3 voiceCardBotTranscriptionComponentV3 = new VoiceCardBotTranscriptionComponentV3();
                                            voiceCardBotTranscriptionComponentV3.A02 = str3;
                                            voiceCardBotTranscriptionComponentV3.A01 = mnj2;
                                            voiceCardBotTranscriptionComponentV3.A00 = 20L;
                                            obj = voiceCardBotTranscriptionComponentV3;
                                        }
                                    } else {
                                        MNJ mnj3 = c5338Mmi.A09;
                                        boolean z28 = c4844Mcb8.A0C;
                                        C3097LnZ c3097LnZ2 = new C3097LnZ();
                                        c3097LnZ2.A05 = str3;
                                        c3097LnZ2.A06 = true;
                                        c3097LnZ2.A02 = 250L;
                                        c3097LnZ2.A01 = 5;
                                        c3097LnZ2.A03 = mnj3;
                                        c3097LnZ2.A07 = z28;
                                        c3097LnZ2.A00 = 20.0f;
                                        c3097LnZ2.A04 = null;
                                        obj = c3097LnZ2;
                                    }
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0v.add(obj);
                                }
                            }
                        }
                    }
                } else if (!(c5338Mmi.A0A instanceof N1O)) {
                    if (c5338Mmi.A0d) {
                        c4844Mcb2 = this.A05;
                        if (!c4844Mcb2.A0K) {
                            if (c4844Mcb2.A04) {
                                AbstractC4520MSx abstractC4520MSx3 = c5338Mmi.A08;
                                6VF r22 = c5338Mmi.A0B;
                                csz.A0q(abstractC4520MSx3, 0);
                                csz.A0q(r22, 1);
                                C2732Lhg c2732Lhg2 = new C2732Lhg();
                                c2732Lhg2.A00 = abstractC4520MSx3;
                                c2732Lhg2.A01 = r22;
                                obj = c2732Lhg2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0v.add(obj);
                            }
                        } else if (c4844Mcb2.A04) {
                            AbstractC4520MSx abstractC4520MSx4 = c5338Mmi.A08;
                            6VF r23 = c5338Mmi.A0B;
                            csz.A0q(abstractC4520MSx4, 0);
                            csz.A0q(r23, 1);
                            C2732Lhg c2732Lhg3 = new C2732Lhg();
                            c2732Lhg3.A00 = abstractC4520MSx4;
                            c2732Lhg3.A01 = r23;
                            obj = c2732Lhg3;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0v.add(obj);
                        }
                    } else {
                        c4844Mcb2 = this.A05;
                        if (!c4844Mcb2.A0K) {
                            if (c4844Mcb2.A04) {
                                AbstractC4520MSx abstractC4520MSx5 = c5338Mmi.A08;
                                6VF r24 = c5338Mmi.A0B;
                                csz.A0q(abstractC4520MSx5, 0);
                                csz.A0q(r24, 1);
                                C2732Lhg c2732Lhg4 = new C2732Lhg();
                                c2732Lhg4.A00 = abstractC4520MSx5;
                                c2732Lhg4.A01 = r24;
                                obj = c2732Lhg4;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0v.add(obj);
                            }
                        } else if (c4844Mcb2.A04) {
                            AbstractC4520MSx abstractC4520MSx6 = c5338Mmi.A08;
                            6VF r25 = c5338Mmi.A0B;
                            csz.A0q(abstractC4520MSx6, 0);
                            csz.A0q(r25, 1);
                            C2732Lhg c2732Lhg5 = new C2732Lhg();
                            c2732Lhg5.A00 = abstractC4520MSx6;
                            c2732Lhg5.A01 = r25;
                            obj = c2732Lhg5;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0v.add(obj);
                        }
                    }
                }
                mob = c5338Mmi.A04;
                if (mob != null) {
                    z17 = c5338Mmi.A0T;
                    if (!z17) {
                        C6609NOg c6609NOgA01 = C6609NOg.A01(this, 57);
                        C6609NOg c6609NOgA02 = C6609NOg.A01(this, 58);
                        C3249Lq1 c3249Lq1 = new C3249Lq1();
                        c3249Lq1.A01 = c6609NOgA01;
                        c3249Lq1.A00 = c6609NOgA02;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0v.add(c3249Lq1);
                    }
                    C6609NOg c6609NOgA03 = C6609NOg.A01(this, 59);
                    C6568NMq c6568NMqA02 = C6568NMq.A01(r89, this, 84);
                    C2909LkX c2909LkX = new C2909LkX();
                    c2909LkX.A03 = z17;
                    c2909LkX.A00 = mob;
                    c2909LkX.A02 = c6609NOgA03;
                    c2909LkX.A01 = c6568NMqA02;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0v.add(c2909LkX);
                }
                if (num == 0Rv.A0C) {
                    ldy = this.A03;
                    nrc2 = c5338Mmi.A0A;
                    if (nrc2 != null) {
                        r39 = r6;
                        if (!(nrc2 instanceof N1L)) {
                            r39 = 2H1.A09(r6, j);
                        }
                        ArrayList arrayListA0z7 = 001.A0z();
                        1Rt r26 = Fv6.A0c(r6, Fv6.A0p(), 2J6.A0P());
                        csz.A0q(ldy, 0);
                        C2702LhC c2702LhC = new C2702LhC();
                        c2702LhC.A01 = ldy;
                        c2702LhC.A00 = r26;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z7.add(c2702LhC);
                        arrayListA0v.add(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                    }
                }
                r3 = new 2IP(r78, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r83, (5tT) null, (String) null, arrayListA0v, false);
                if (zA1T) {
                    Hhd hhd = new Hhd(leq, 18);
                    if (zA1T) {
                        r38 = AbstractC5010MfJ.A00;
                    } else {
                        r38 = r6;
                    }
                    C6609NOg c6609NOgA04 = C6609NOg.A01(r3, 56);
                    long jA011 = ANS.A07();
                    r3 = AbstractC5327MmX.A00(r89, r38, null, null, c6609NOgA04, hhd, null, null, 1, jA011, jA011, false, true, false, true, true, true);
                } else {
                    c4844Mcb3 = this.A05;
                    if ((c4844Mcb3.A05 && c4844Mcb3.A0F) || z14) {
                        Hhd hhd2 = new Hhd(leq, 18);
                        if (zA1T) {
                            r38 = AbstractC5010MfJ.A00;
                        } else {
                            r38 = r6;
                        }
                        C6609NOg c6609NOgA05 = C6609NOg.A01(r3, 56);
                        long jA012 = ANS.A07();
                        r3 = AbstractC5327MmX.A00(r89, r38, null, null, c6609NOgA05, hhd2, null, null, 1, jA012, jA012, false, true, false, true, true, true);
                    }
                }
                r34 = 2mH.A03;
                1Rt r27 = 4bK.A01(r1, r6, "FADE_SINGLE_PAGE_LAYOUT");
                C2832LjI c2832LjI = new C2832LjI();
                c2832LjI.A00 = r3;
                c2832LjI.A02 = zA1T;
                c2832LjI.A01 = r27;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z3.add(c2832LjI);
                i = 0;
                if (z) {
                    i = z12 ? 20 : 0;
                    csz.A0q(list, 0);
                    csz.A0q(c4414MOp, 1);
                    c2830LjG = new C2830LjG();
                    c2830LjG.A02 = list;
                    c2830LjG.A01 = c4414MOp;
                    c2830LjG.A00 = i;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    z18 = true;
                    if (fuk3 == null) {
                        z18 = false;
                        if (z12) {
                            mgy = MGY.A1t;
                        } else if (c4844Mcb6.A0F) {
                            mgy = MGY.A3c;
                        } else if (z5) {
                            mgy = MGY.A1R;
                        } else {
                            mgy = MGY.A08;
                        }
                    } else {
                        mgy = MGY.A3c;
                    }
                    1Rt r28 = 2H1.A08(2QL.A06(r6), 100.0f);
                    if (z12) {
                        i = 32;
                    } else if (c4844Mcb6.A06) {
                        i = 12;
                    }
                    1Rt r30 = 2QL.A08(r28, Fv7.A0x(i));
                    r12 = 2JS.A04;
                    1Rt r35 = AbstractC5346Mmq.A0H(r89, r30, mgy, null);
                    arrayListA0z4 = 001.A0z();
                    if (!z18 && c5338Mmi.A0B == r29) {
                        c4844Mcb5 = this.A05;
                        if (c4844Mcb5.A0I && (str6 = c5338Mmi.A0K) != null) {
                            1Rt r31 = 2QL.A0R(4bK.A00(r1, r6, r34, "FADE_USER_TRANSCRIPTIONS"), r12);
                            z19 = c4844Mcb5.A0F;
                            if (z19 || c4844Mcb5.A07) {
                                jA09 = ANS.A07();
                            } else {
                                jA09 = 2J6.A0T();
                            }
                            1Rt r111 = Fv6.A0N(r31, jA09);
                            ArrayList arrayListA0z8 = 001.A0z();
                            if (z19) {
                                csz.A0q(h2j, 1);
                                C2831LjH c2831LjH = new C2831LjH();
                                c2831LjH.A02 = str6;
                                c2831LjH.A00 = h2j;
                                c2831LjH.A01 = mgy;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                obj2 = c2831LjH;
                            } else {
                                C3097LnZ c3097LnZ3 = new C3097LnZ();
                                c3097LnZ3.A05 = str6;
                                c3097LnZ3.A06 = false;
                                c3097LnZ3.A02 = 250L;
                                c3097LnZ3.A01 = 1;
                                c3097LnZ3.A03 = null;
                                c3097LnZ3.A07 = false;
                                c3097LnZ3.A00 = 17.0f;
                                c3097LnZ3.A04 = null;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                obj2 = c3097LnZ3;
                            }
                            arrayListA0z8.add(obj2);
                            arrayListA0z4.add(new 2JV(r111, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                        }
                    }
                    charSequence2 = c5338Mmi.A0E;
                    if (charSequence2 != null && charSequence2.length() > 0) {
                        int i2 = this.A05.A06 ? 16 : 0;
                        C2733Lhh c2733Lhh = new C2733Lhh();
                        c2733Lhh.A01 = charSequence2;
                        c2733Lhh.A00 = i2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z4.add(c2733Lhh);
                    }
                    if (!z18) {
                        mql = this.A02;
                        if (c5338Mmi.A0B == r29 && this.A05.A06) {
                            boolean z29 = c5338Mmi.A0U;
                            boolean z30 = c5338Mmi.A0Y;
                            boolean z31 = c5338Mmi.A0Z;
                            boolean z32 = c5338Mmi.A0a;
                            boolean z33 = c5338Mmi.A0S;
                            long j2 = C3592LvZ.A06;
                            csz.A0i(mql);
                            C3592LvZ c3592LvZ = new C3592LvZ();
                            c3592LvZ.A02 = z29;
                            c3592LvZ.A03 = z30;
                            c3592LvZ.A04 = z31;
                            c3592LvZ.A05 = z32;
                            c3592LvZ.A01 = z33;
                            c3592LvZ.A00 = mql;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z4.add(c3592LvZ);
                        }
                    }
                    c2830LjG = new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, r12, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
                }
                arrayList = arrayListA0z3;
                arrayList.add(c2830LjG);
                arrayListA0z2.add(new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r61, (5tT) null, (String) null, arrayList, false));
                arrayListA0z.add(new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                if (!c5338Mmi.A0R) {
                    InterfaceC6707NSb interfaceC6707NSb3 = this.A01;
                    NMD nmdA03 = NMD.A00(this, 8);
                    csz.A0q(interfaceC6707NSb3, 0);
                    C2666Lgc c2666Lgc2 = new C2666Lgc();
                    c2666Lgc2.A00 = interfaceC6707NSb3;
                    c2666Lgc2.A01 = nmdA03;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2666Lgc2);
                }
                c4844Mcb4 = this.A05;
                if (c4844Mcb4.A07) {
                    boolean z210 = c5338Mmi.A0U;
                    boolean z211 = c5338Mmi.A0Y;
                    MQL mql3 = this.A02;
                    boolean z212 = c4844Mcb4.A0J;
                    csz.A0q(mql3, 2);
                    C3356Lrk c3356Lrk2 = new C3356Lrk();
                    c3356Lrk2.A02 = z210;
                    c3356Lrk2.A04 = z211;
                    c3356Lrk2.A00 = mql3;
                    c3356Lrk2.A03 = true;
                    c3356Lrk2.A01 = z212;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3356Lrk2);
                }
                return new 2IP(r76, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            zA04 = this.A05.A0A;
            if (zA04) {
                z2 = zA1O ? false : true;
            }
            if (A04(c5338Mmi, 4HX.A1X(r14))) {
                if (zA1O) {
                }
            }
            z4 = c5338Mmi.A0V;
            if (z4) {
                f = 100.0f;
            } else {
                f = 100.0f;
            }
            r89.A09(1036387430, 0);
            j = ((1S9) 2Gp.A00(r89, C6568NMq.A01(nrc3, r89, 83), new Object[]{nrc3})).A00;
            r89.A07();
            z5 = this.A0B;
            if (z5) {
            }
            r89.A09(1036387431, 0);
            iA03 = Fv8.A03(r89, new C6523NKx(this, 3, z2, z6), new Object[]{Boolean.valueOf(z6), Boolean.valueOf(z2)});
            r89.A09(2063239089, 0);
            h2j = (H2J) 2Gp.A00(r89, C1655L8w.A01(80), new Object[0]);
            r89.A07();
            r89.A09(2063239090, 0);
            r33 = C1655L8w.A00(r89, 79);
            r89.A09(2063239091, 0);
            leq = (LEQ) 2Gp.A00(r89, NMD.A00(r33, 9), new Object[0]);
            r89.A07();
            if (this.A0A) {
                if (zA00) {
                }
            }
            str = c4844Mcb6.A01;
            if (str != null) {
                int iA04 = 4al.A02(Fv7.A08(r89), 100.0f);
                2JS r112 = 2JS.A04;
                r6 = 1Rt.A02;
                1Rt r59 = 2QL.A0R(2H1.A0V(r6, Fv5.A0o()), r112);
                ArrayList arrayListA0z9 = 001.A0z();
                arrayListA0z9.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A00(iA04), 8f3.A04(str, (java.util.Map) null), (5Tr) null, Fv5.A0W(r6, 2J6.A0d(100)), "VoiceCardBottomSheetComponent", 0, false, true, false, false));
                c3646LwS = new 2JV(r59, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r112, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false);
            } else {
                z8 = !z2;
                fuk = ldy2.A0d;
                r6 = 1Rt.A02;
                jA04 = Fv3.A04(iA03);
                1Rt r32 = 2H1.A09(r6, jA04);
                fValueOf = Float.valueOf(0.0f);
                r13 = 2QL.A0Q(r32, (1S9) null, fValueOf, fValueOf, (Float) null);
                if (z8) {
                    long jA06 = Fv3.A04(this.A05.A0A ? 12 : 24);
                    r13 = Fv6.A0c(r13, 1S9.A06(jA06), jA06);
                }
                c4844Mcb = this.A05;
                if (c4844Mcb.A0G) {
                    r13 = 2QR.A03(2QL.A0Q(r13, (1S9) null, fValueOf, 7Bs.A0d(), (Float) null), C6615NOm.A04(r33, this, 158));
                }
                if (c4844Mcb.A02) {
                    if (z8) {
                        1Rt r113 = Fv5.A0U(Fv4.A0Q(r13, 240), 180);
                        long jA013 = ANS.A07();
                        r8 = Fv6.A0c(r113, 1S9.A06(jA013), jA013);
                    } else {
                        r8 = Fv4.A0S(r13, jA04);
                    }
                    Fuk fuk11 = this.A03.A0d;
                    c3646LwS = new C3684Lx4();
                    c3646LwS.A02 = abstractC4520MSx;
                    c3646LwS.A03 = fuk11;
                    c3646LwS.A00 = 0.0f;
                    c3646LwS.A04 = z22;
                    c3646LwS.A01 = r8;
                } else if (c4844Mcb.A0E) {
                    Fuk fuk12 = this.A03.A0d;
                    if (c4844Mcb.A0A) {
                        if (((C5338Mmi) fuk2.getValue()).A0B == 6VF.A03) {
                        }
                    }
                    c3646LwS = new C3682Lx2();
                    c3646LwS.A01 = abstractC4520MSx;
                    c3646LwS.A02 = fuk12;
                    c3646LwS.A03 = z9;
                    c3646LwS.A00 = r13;
                } else {
                    csz.A0q(fuk, 1);
                    c3646LwS = new C3646LwS();
                    c3646LwS.A01 = abstractC4520MSx;
                    c3646LwS.A02 = fuk;
                    c3646LwS.A00 = r13;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            r89.A09(2063239092, 0);
            if (z2) {
                go1A03 = A03("FADE_LIST_LAYOUT", "FADE_SINGLE_PAGE_LAYOUT");
            } else {
                go1A03 = A03("FADE_SINGLE_PAGE_LAYOUT", "FADE_LIST_LAYOUT");
            }
            2mN r114 = Fv3.A0X("FADE_USER_TRANSCRIPTIONS");
            Fv8.A1L(r114);
            Fv3.A1F(new LinearInterpolator(), r114, 150);
            2mc.A00(r89, 1QY.A03(new 3FG[]{go1A03, 1QY.A01(new 2mN[]{r114})}));
            r89.A07();
            if (z) {
            }
            if (z7) {
                c3646LwS = null;
            }
            1Rt r77 = 20Y.A0U(2H1.A03(r6, 100.0f), C6609NOg.A01(this, 55));
            arrayListA0z = 001.A0z();
            1Rt r67 = 2H1.A03(r6, f);
            arrayListA0z2 = 001.A0z();
            r1 = r89.A0D;
            context = r1.A0B;
            r7 = c5338Mmi.A0B;
            r29 = 6VF.A04;
            if (001.A1W(r7, r29)) {
                LDY ldy4 = this.A03;
                Fuk fuk13 = ldy4.A0e;
                Fuk fuk14 = ldy4.A0d;
                RadialGradient radialGradient2 = AbstractC1712LBe.A0R;
                csz.A0q(context, 0);
                M4T m4t2 = new M4T(context, null);
                m4t2.A0J = new Random();
                m4t2.A02 = 1.0f;
                ((AbstractC1712LBe) m4t2).A00 = 1.0f;
                m4t2.A03 = 1.0f;
                m4t2.A08 = AbstractC1600L6t.A0E();
                m4t2.A01 = 1.0f;
                m4t2.A04 = 1.0f;
                m4t2.A0E = AbstractC1600L6t.A0H();
                m4t2.A0D = AbstractC1600L6t.A0H();
                m4t2.A0F = AbstractC1600L6t.A0H();
                m4t2.A09 = AbstractC1600L6t.A0H();
                m4t2.A0C = AbstractC1600L6t.A0H();
                m4t2.A0B = AbstractC1600L6t.A0H();
                m4t2.A0A = AbstractC1600L6t.A0H();
                iUD iud2 = new iUD();
                iud2.A00 = 18k.A10(m4t2);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                m4t2.A0I = iud2;
                LifecycleRegistry lifecycleRegistry2 = new LifecycleRegistry(m4t2);
                m4t2.A0H = lifecycleRegistry2;
                m4t2.A0G = lifecycleRegistry2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                1Rt r115 = 2QL.A06(2H1.A03(r6, 100.0f));
                csz.A0q(fuk13, 0);
                csz.A0q(fuk14, 1);
                C3654Lwa c3654Lwa2 = new C3654Lwa();
                c3654Lwa2.A02 = fuk13;
                c3654Lwa2.A03 = fuk14;
                c3654Lwa2.A01 = m4t2;
                c3654Lwa2.A00 = r115;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3654Lwa2);
            }
            1Rt r116 = 2QL.A0Q(r6, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            if (zA1T) {
                z21 = c4844Mcb6.A07;
                z12 = z21;
                if (z21) {
                    jA07 = 2J6.A0d(100);
                } else {
                    z11 = c4844Mcb6.A07;
                    z12 = z11;
                    if (z11) {
                        jA07 = 2J6.A0d(50);
                    } else {
                        jA07 = ANS.A07();
                    }
                }
            } else {
                z11 = c4844Mcb6.A07;
                z12 = z11;
                if (z11) {
                    jA07 = 2J6.A0d(50);
                } else {
                    jA07 = ANS.A07();
                }
            }
            1Rt r57 = Fv6.A0M(r116, jA07);
            if (zA1T) {
                r61 = 2JR.A06;
            } else {
                r61 = 2JR.A03;
            }
            arrayListA0z3 = 001.A0z();
            if (z2) {
                if (z3) {
                    c5112MhC = c5338Mmi.A0D;
                } else {
                    c5112MhC = null;
                }
                if (zA1T) {
                    r11 = AbstractC5010MfJ.A00;
                } else {
                    r11 = r6;
                }
                r34 = 2mH.A03;
                1Rt r117 = 4bK.A01(r1, r6, "FADE_LIST_LAYOUT");
                long jA0G2 = 2J6.A0G();
                1Rt r311 = Fv6.A0d(r117, 1S9.A06(jA0G2), jA0G2).A00(r11);
                C4844Mcb c4844Mcb9 = this.A05;
                z20 = c4844Mcb9.A08;
                if (z20) {
                    r9 = 2H1.A0j(r6, Fv5.A0p(), Fv8.A0o());
                }
                if (z20) {
                    mef = MEF.A04;
                } else {
                    mef = MEF.A02;
                }
                NMD nmdA04 = NMD.A00(this, 12);
                ArrayList arrayListA0z10 = 001.A0z();
                InterfaceC6707NSb interfaceC6707NSb4 = this.A01;
                InterfaceC6738NTg interfaceC6738NTg2 = this.A04;
                7HZ r36 = this.A00;
                csz.A0q(interfaceC6707NSb4, 0);
                csz.A0q(interfaceC6738NTg2, 1);
                NPP npp2 = new NPP(12, nmdA04, r36, interfaceC6738NTg2, interfaceC6707NSb4);
                1Rt r210 = C3602Lvj.A0I;
                C1655L8w c1655L8wA03 = C1655L8w.A01(81);
                C6635NPg c6635NPg2 = new C6635NPg(this, 10);
                C1655L8w c1655L8wA04 = C1655L8w.A01(74);
                csz.A0n(interfaceC6707NSb4);
                4HX.A1N(c1655L8wA03, c6635NPg2, npp2);
                csz.A0l(interfaceC6738NTg2);
                C3602Lvj c3602Lvj2 = new C3602Lvj();
                c3602Lvj2.A08 = interfaceC6707NSb4;
                c3602Lvj2.A0B = mef;
                c3602Lvj2.A04 = c3646LwS;
                c3602Lvj2.A0A = c5112MhC;
                c3602Lvj2.A0D = c1655L8wA03;
                c3602Lvj2.A0G = c6635NPg2;
                c3602Lvj2.A0F = npp2;
                c3602Lvj2.A0C = nmdA04;
                c3602Lvj2.A09 = interfaceC6738NTg2;
                c3602Lvj2.A0H = true;
                c3602Lvj2.A07 = null;
                c3602Lvj2.A01 = leq;
                c3602Lvj2.A02 = r36;
                c3602Lvj2.A06 = r9;
                c3602Lvj2.A0E = c1655L8wA04;
                c3602Lvj2.A05 = null;
                c3602Lvj2.A03 = null;
                c3602Lvj2.A00 = 3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z10.add(c3602Lvj2);
                arrayList = arrayListA0z3;
                arrayList.add(new 2IP(r311, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
                if (z10) {
                }
                arrayListA0z2.add(new 2IP(r57, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r61, (5tT) null, (String) null, arrayList, false));
                arrayListA0z.add(new 2IP(r67, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                if (!c5338Mmi.A0R) {
                    InterfaceC6707NSb interfaceC6707NSb5 = this.A01;
                    NMD nmdA05 = NMD.A00(this, 8);
                    csz.A0q(interfaceC6707NSb5, 0);
                    C2666Lgc c2666Lgc3 = new C2666Lgc();
                    c2666Lgc3.A00 = interfaceC6707NSb5;
                    c2666Lgc3.A01 = nmdA05;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2666Lgc3);
                }
                c4844Mcb4 = this.A05;
                if (c4844Mcb4.A07) {
                    boolean z213 = c5338Mmi.A0U;
                    boolean z214 = c5338Mmi.A0Y;
                    MQL mql4 = this.A02;
                    boolean z215 = c4844Mcb4.A0J;
                    csz.A0q(mql4, 2);
                    C3356Lrk c3356Lrk3 = new C3356Lrk();
                    c3356Lrk3.A02 = z213;
                    c3356Lrk3.A04 = z214;
                    c3356Lrk3.A00 = mql4;
                    c3356Lrk3.A03 = true;
                    c3356Lrk3.A01 = z215;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3356Lrk3);
                }
                return new 2IP(r77, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            nrc = c5338Mmi.A0A;
            z13 = nrc instanceof N1L;
            if (z13) {
                if (((N1L) nrc).A01) {
                }
            }
            if (zA1T) {
                if (num == 0Rv.A01) {
                    zA1Y = true;
                } else {
                    zA1Y = false;
                }
            }
            z15 = true;
            if (!001.A1W(c5338Mmi.A0B, r29)) {
            }
            charSequence = c5338Mmi.A0E;
            if (charSequence != null) {
                z15 = false;
            }
            f2 = 0.0f;
            if (zA1T) {
                r83 = 2JR.A03;
            } else {
                if (this.A05.A07) {
                }
                if (z13) {
                    f2 = 72.0f;
                }
                f2 += f3;
                r83 = 2JR.A06;
            }
            if (this.A05.A0F) {
                jA08 = 2J6.A0c(50.0f);
            } else {
                jA08 = ANS.A07();
            }
            1Rt r79 = 2H1.A0j(r6, 1S9.A06(jA08), Fv7.A0w(f2));
            arrayListA0v = ANS.A0v(c3646LwS);
            if (zA1Y) {
                Fuk fuk15 = this.A07;
                C3216LpU c3216LpU2 = new C3216LpU();
                c3216LpU2.A00 = fuk15;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0v.add(c3216LpU2);
                str4 = c5338Mmi.A0K;
                if (str4 != null) {
                    if (!(c5338Mmi.A0A instanceof N1O)) {
                        if (c5338Mmi.A0d) {
                            c4844Mcb2 = this.A05;
                            if (!c4844Mcb2.A0K) {
                                if (c4844Mcb2.A04) {
                                    AbstractC4520MSx abstractC4520MSx7 = c5338Mmi.A08;
                                    6VF r211 = c5338Mmi.A0B;
                                    csz.A0q(abstractC4520MSx7, 0);
                                    csz.A0q(r211, 1);
                                    C2732Lhg c2732Lhg6 = new C2732Lhg();
                                    c2732Lhg6.A00 = abstractC4520MSx7;
                                    c2732Lhg6.A01 = r211;
                                    obj = c2732Lhg6;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0v.add(obj);
                                }
                            } else if (c4844Mcb2.A04) {
                                AbstractC4520MSx abstractC4520MSx8 = c5338Mmi.A08;
                                6VF r212 = c5338Mmi.A0B;
                                csz.A0q(abstractC4520MSx8, 0);
                                csz.A0q(r212, 1);
                                C2732Lhg c2732Lhg7 = new C2732Lhg();
                                c2732Lhg7.A00 = abstractC4520MSx8;
                                c2732Lhg7.A01 = r212;
                                obj = c2732Lhg7;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0v.add(obj);
                            }
                        } else {
                            c4844Mcb2 = this.A05;
                            if (!c4844Mcb2.A0K) {
                                if (c4844Mcb2.A04) {
                                    AbstractC4520MSx abstractC4520MSx9 = c5338Mmi.A08;
                                    6VF r213 = c5338Mmi.A0B;
                                    csz.A0q(abstractC4520MSx9, 0);
                                    csz.A0q(r213, 1);
                                    C2732Lhg c2732Lhg8 = new C2732Lhg();
                                    c2732Lhg8.A00 = abstractC4520MSx9;
                                    c2732Lhg8.A01 = r213;
                                    obj = c2732Lhg8;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0v.add(obj);
                                }
                            } else if (c4844Mcb2.A04) {
                                AbstractC4520MSx abstractC4520MSx10 = c5338Mmi.A08;
                                6VF r214 = c5338Mmi.A0B;
                                csz.A0q(abstractC4520MSx10, 0);
                                csz.A0q(r214, 1);
                                C2732Lhg c2732Lhg9 = new C2732Lhg();
                                c2732Lhg9.A00 = abstractC4520MSx10;
                                c2732Lhg9.A01 = r214;
                                obj = c2732Lhg9;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0v.add(obj);
                            }
                        }
                    }
                } else if (!(c5338Mmi.A0A instanceof N1O)) {
                    if (c5338Mmi.A0d) {
                        c4844Mcb2 = this.A05;
                        if (!c4844Mcb2.A0K) {
                            if (c4844Mcb2.A04) {
                                AbstractC4520MSx abstractC4520MSx11 = c5338Mmi.A08;
                                6VF r215 = c5338Mmi.A0B;
                                csz.A0q(abstractC4520MSx11, 0);
                                csz.A0q(r215, 1);
                                C2732Lhg c2732Lhg10 = new C2732Lhg();
                                c2732Lhg10.A00 = abstractC4520MSx11;
                                c2732Lhg10.A01 = r215;
                                obj = c2732Lhg10;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0v.add(obj);
                            }
                        } else if (c4844Mcb2.A04) {
                            AbstractC4520MSx abstractC4520MSx12 = c5338Mmi.A08;
                            6VF r216 = c5338Mmi.A0B;
                            csz.A0q(abstractC4520MSx12, 0);
                            csz.A0q(r216, 1);
                            C2732Lhg c2732Lhg11 = new C2732Lhg();
                            c2732Lhg11.A00 = abstractC4520MSx12;
                            c2732Lhg11.A01 = r216;
                            obj = c2732Lhg11;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0v.add(obj);
                        }
                    } else {
                        c4844Mcb2 = this.A05;
                        if (!c4844Mcb2.A0K) {
                            if (c4844Mcb2.A04) {
                                AbstractC4520MSx abstractC4520MSx13 = c5338Mmi.A08;
                                6VF r217 = c5338Mmi.A0B;
                                csz.A0q(abstractC4520MSx13, 0);
                                csz.A0q(r217, 1);
                                C2732Lhg c2732Lhg12 = new C2732Lhg();
                                c2732Lhg12.A00 = abstractC4520MSx13;
                                c2732Lhg12.A01 = r217;
                                obj = c2732Lhg12;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0v.add(obj);
                            }
                        } else if (c4844Mcb2.A04) {
                            AbstractC4520MSx abstractC4520MSx14 = c5338Mmi.A08;
                            6VF r218 = c5338Mmi.A0B;
                            csz.A0q(abstractC4520MSx14, 0);
                            csz.A0q(r218, 1);
                            C2732Lhg c2732Lhg13 = new C2732Lhg();
                            c2732Lhg13.A00 = abstractC4520MSx14;
                            c2732Lhg13.A01 = r218;
                            obj = c2732Lhg13;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0v.add(obj);
                        }
                    }
                }
            } else if (!(c5338Mmi.A0A instanceof N1O)) {
                if (c5338Mmi.A0d) {
                    c4844Mcb2 = this.A05;
                    if (!c4844Mcb2.A0K) {
                        if (c4844Mcb2.A04) {
                            AbstractC4520MSx abstractC4520MSx15 = c5338Mmi.A08;
                            6VF r219 = c5338Mmi.A0B;
                            csz.A0q(abstractC4520MSx15, 0);
                            csz.A0q(r219, 1);
                            C2732Lhg c2732Lhg14 = new C2732Lhg();
                            c2732Lhg14.A00 = abstractC4520MSx15;
                            c2732Lhg14.A01 = r219;
                            obj = c2732Lhg14;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0v.add(obj);
                        }
                    } else if (c4844Mcb2.A04) {
                        AbstractC4520MSx abstractC4520MSx16 = c5338Mmi.A08;
                        6VF r2110 = c5338Mmi.A0B;
                        csz.A0q(abstractC4520MSx16, 0);
                        csz.A0q(r2110, 1);
                        C2732Lhg c2732Lhg15 = new C2732Lhg();
                        c2732Lhg15.A00 = abstractC4520MSx16;
                        c2732Lhg15.A01 = r2110;
                        obj = c2732Lhg15;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0v.add(obj);
                    }
                } else {
                    c4844Mcb2 = this.A05;
                    if (!c4844Mcb2.A0K) {
                        if (c4844Mcb2.A04) {
                            AbstractC4520MSx abstractC4520MSx17 = c5338Mmi.A08;
                            6VF r2111 = c5338Mmi.A0B;
                            csz.A0q(abstractC4520MSx17, 0);
                            csz.A0q(r2111, 1);
                            C2732Lhg c2732Lhg16 = new C2732Lhg();
                            c2732Lhg16.A00 = abstractC4520MSx17;
                            c2732Lhg16.A01 = r2111;
                            obj = c2732Lhg16;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0v.add(obj);
                        }
                    } else if (c4844Mcb2.A04) {
                        AbstractC4520MSx abstractC4520MSx18 = c5338Mmi.A08;
                        6VF r2112 = c5338Mmi.A0B;
                        csz.A0q(abstractC4520MSx18, 0);
                        csz.A0q(r2112, 1);
                        C2732Lhg c2732Lhg17 = new C2732Lhg();
                        c2732Lhg17.A00 = abstractC4520MSx18;
                        c2732Lhg17.A01 = r2112;
                        obj = c2732Lhg17;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0v.add(obj);
                    }
                }
            }
            mob = c5338Mmi.A04;
            if (mob != null) {
                z17 = c5338Mmi.A0T;
                if (!z17) {
                    C6609NOg c6609NOgA06 = C6609NOg.A01(this, 57);
                    C6609NOg c6609NOgA07 = C6609NOg.A01(this, 58);
                    C3249Lq1 c3249Lq2 = new C3249Lq1();
                    c3249Lq2.A01 = c6609NOgA06;
                    c3249Lq2.A00 = c6609NOgA07;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0v.add(c3249Lq2);
                }
                C6609NOg c6609NOgA08 = C6609NOg.A01(this, 59);
                C6568NMq c6568NMqA03 = C6568NMq.A01(r89, this, 84);
                C2909LkX c2909LkX2 = new C2909LkX();
                c2909LkX2.A03 = z17;
                c2909LkX2.A00 = mob;
                c2909LkX2.A02 = c6609NOgA08;
                c2909LkX2.A01 = c6568NMqA03;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0v.add(c2909LkX2);
            }
            if (num == 0Rv.A0C) {
                ldy = this.A03;
                nrc2 = c5338Mmi.A0A;
                if (nrc2 != null) {
                    r39 = r6;
                    if (!(nrc2 instanceof N1L)) {
                        r39 = 2H1.A09(r6, j);
                    }
                    ArrayList arrayListA0z11 = 001.A0z();
                    1Rt r220 = Fv6.A0c(r6, Fv6.A0p(), 2J6.A0P());
                    csz.A0q(ldy, 0);
                    C2702LhC c2702LhC2 = new C2702LhC();
                    c2702LhC2.A01 = ldy;
                    c2702LhC2.A00 = r220;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z11.add(c2702LhC2);
                    arrayListA0v.add(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false));
                }
            }
            r3 = new 2IP(r79, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r83, (5tT) null, (String) null, arrayListA0v, false);
            if (zA1T) {
                c4844Mcb3 = this.A05;
                if (c4844Mcb3.A05) {
                    Hhd hhd3 = new Hhd(leq, 18);
                    if (zA1T) {
                        r38 = AbstractC5010MfJ.A00;
                    } else {
                        r38 = r6;
                    }
                    C6609NOg c6609NOgA09 = C6609NOg.A01(r3, 56);
                    long jA014 = ANS.A07();
                    r3 = AbstractC5327MmX.A00(r89, r38, null, null, c6609NOgA09, hhd3, null, null, 1, jA014, jA014, false, true, false, true, true, true);
                } else {
                    Hhd hhd4 = new Hhd(leq, 18);
                    if (zA1T) {
                        r38 = AbstractC5010MfJ.A00;
                    } else {
                        r38 = r6;
                    }
                    C6609NOg c6609NOgA010 = C6609NOg.A01(r3, 56);
                    long jA015 = ANS.A07();
                    r3 = AbstractC5327MmX.A00(r89, r38, null, null, c6609NOgA010, hhd4, null, null, 1, jA015, jA015, false, true, false, true, true, true);
                }
            } else {
                Hhd hhd5 = new Hhd(leq, 18);
                if (zA1T) {
                    r38 = AbstractC5010MfJ.A00;
                } else {
                    r38 = r6;
                }
                C6609NOg c6609NOgA011 = C6609NOg.A01(r3, 56);
                long jA016 = ANS.A07();
                r3 = AbstractC5327MmX.A00(r89, r38, null, null, c6609NOgA011, hhd5, null, null, 1, jA016, jA016, false, true, false, true, true, true);
            }
            r34 = 2mH.A03;
            1Rt r221 = 4bK.A01(r1, r6, "FADE_SINGLE_PAGE_LAYOUT");
            C2832LjI c2832LjI2 = new C2832LjI();
            c2832LjI2.A00 = r3;
            c2832LjI2.A02 = zA1T;
            c2832LjI2.A01 = r221;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(c2832LjI2);
            i = 0;
            if (z) {
                if (z12) {
                }
                csz.A0q(list, 0);
                csz.A0q(c4414MOp, 1);
                c2830LjG = new C2830LjG();
                c2830LjG.A02 = list;
                c2830LjG.A01 = c4414MOp;
                c2830LjG.A00 = i;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                z18 = true;
                if (fuk3 == null) {
                    z18 = false;
                    if (z12) {
                        mgy = MGY.A1t;
                    } else if (c4844Mcb6.A0F) {
                        mgy = MGY.A3c;
                    } else if (z5) {
                        mgy = MGY.A1R;
                    } else {
                        mgy = MGY.A08;
                    }
                } else {
                    mgy = MGY.A3c;
                }
                1Rt r222 = 2H1.A08(2QL.A06(r6), 100.0f);
                if (z12) {
                    i = 32;
                } else if (c4844Mcb6.A06) {
                    i = 12;
                }
                1Rt r37 = 2QL.A08(r222, Fv7.A0x(i));
                r12 = 2JS.A04;
                1Rt r312 = AbstractC5346Mmq.A0H(r89, r37, mgy, null);
                arrayListA0z4 = 001.A0z();
                if (!z18) {
                    c4844Mcb5 = this.A05;
                    if (c4844Mcb5.A0I) {
                        1Rt r313 = 2QL.A0R(4bK.A00(r1, r6, r34, "FADE_USER_TRANSCRIPTIONS"), r12);
                        z19 = c4844Mcb5.A0F;
                        if (z19) {
                            jA09 = ANS.A07();
                        } else {
                            jA09 = ANS.A07();
                        }
                        1Rt r118 = Fv6.A0N(r313, jA09);
                        ArrayList arrayListA0z12 = 001.A0z();
                        if (z19) {
                            csz.A0q(h2j, 1);
                            C2831LjH c2831LjH2 = new C2831LjH();
                            c2831LjH2.A02 = str6;
                            c2831LjH2.A00 = h2j;
                            c2831LjH2.A01 = mgy;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj2 = c2831LjH2;
                        } else {
                            C3097LnZ c3097LnZ4 = new C3097LnZ();
                            c3097LnZ4.A05 = str6;
                            c3097LnZ4.A06 = false;
                            c3097LnZ4.A02 = 250L;
                            c3097LnZ4.A01 = 1;
                            c3097LnZ4.A03 = null;
                            c3097LnZ4.A07 = false;
                            c3097LnZ4.A00 = 17.0f;
                            c3097LnZ4.A04 = null;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj2 = c3097LnZ4;
                        }
                        arrayListA0z12.add(obj2);
                        arrayListA0z4.add(new 2JV(r118, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false));
                    }
                }
                charSequence2 = c5338Mmi.A0E;
                if (charSequence2 != null) {
                    if (this.A05.A06) {
                    }
                    C2733Lhh c2733Lhh2 = new C2733Lhh();
                    c2733Lhh2.A01 = charSequence2;
                    c2733Lhh2.A00 = i2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z4.add(c2733Lhh2);
                }
                if (!z18) {
                    mql = this.A02;
                    if (c5338Mmi.A0B == r29) {
                        boolean z216 = c5338Mmi.A0U;
                        boolean z34 = c5338Mmi.A0Y;
                        boolean z35 = c5338Mmi.A0Z;
                        boolean z36 = c5338Mmi.A0a;
                        boolean z37 = c5338Mmi.A0S;
                        long j3 = C3592LvZ.A06;
                        csz.A0i(mql);
                        C3592LvZ c3592LvZ2 = new C3592LvZ();
                        c3592LvZ2.A02 = z216;
                        c3592LvZ2.A03 = z34;
                        c3592LvZ2.A04 = z35;
                        c3592LvZ2.A05 = z36;
                        c3592LvZ2.A01 = z37;
                        c3592LvZ2.A00 = mql;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z4.add(c3592LvZ2);
                    }
                }
                c2830LjG = new 2IP(r312, (1S9) null, (1S9) null, (2JS) null, r12, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
            }
            arrayList = arrayListA0z3;
            arrayList.add(c2830LjG);
            arrayListA0z2.add(new 2IP(r57, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r61, (5tT) null, (String) null, arrayList, false));
            arrayListA0z.add(new 2IP(r67, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (!c5338Mmi.A0R) {
                InterfaceC6707NSb interfaceC6707NSb6 = this.A01;
                NMD nmdA06 = NMD.A00(this, 8);
                csz.A0q(interfaceC6707NSb6, 0);
                C2666Lgc c2666Lgc4 = new C2666Lgc();
                c2666Lgc4.A00 = interfaceC6707NSb6;
                c2666Lgc4.A01 = nmdA06;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2666Lgc4);
            }
            c4844Mcb4 = this.A05;
            if (c4844Mcb4.A07) {
                boolean z217 = c5338Mmi.A0U;
                boolean z218 = c5338Mmi.A0Y;
                MQL mql5 = this.A02;
                boolean z219 = c4844Mcb4.A0J;
                csz.A0q(mql5, 2);
                C3356Lrk c3356Lrk4 = new C3356Lrk();
                c3356Lrk4.A02 = z217;
                c3356Lrk4.A04 = z218;
                c3356Lrk4.A00 = mql5;
                c3356Lrk4.A03 = true;
                c3356Lrk4.A01 = z219;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3356Lrk4);
            }
            return new 2IP(r77, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r89.A07();
            throw th;
        }
    }
}
