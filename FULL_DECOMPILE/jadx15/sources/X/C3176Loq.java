package X;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Loq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3176Loq extends 1NX {
    public int A00;
    public 1Jx A01;
    public 1Rt A02;
    public L9P A03;
    public CharSequence A04;
    public CharSequence A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function1 A0D;
    public boolean A0E;
    public boolean A0F;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r64) throws 0Up {
        1Jx r4;
        csz.A0q(r64, 0);
        r64.A09(507406053, 0);
        try {
            C6564NMm c6564NMmA05 = C6564NMm.A05(47);
            Object[] objArr = 1OA.A00;
            2Vu r3 = Fv5.A0I(r64, c6564NMmA05, objArr);
            r64.A09(507406054, 0);
            2Vu r9 = C6564NMm.A02(r64, objArr, 50);
            boolean zA0P = AbstractC5346Mmq.A0P(r64, MGU.A0r);
            r64.A09(507406055, 0);
            2Vu r59 = Fv5.A0I(r64, C6565NMn.A00(this, 39, zA0P), objArr);
            r64.A09(507406056, 0);
            2Vu r61 = Fv5.A0I(r64, C6558NMg.A02(this, 112), objArr);
            r64.A09(507406057, 0);
            2Vu r11 = C6564NMm.A02(r64, objArr, 48);
            r64.A09(507406058, 0);
            2Vu r17 = C6564NMm.A02(r64, objArr, 53);
            r64.A09(507406059, 0);
            2Vu r16 = 2Vk.A01(r64, C6564NMm.A05(51), objArr);
            r64.A07();
            r64.A09(507406060, 0);
            2Vu r8 = C6564NMm.A03(r64, objArr, 52);
            r64.A09(507406061, 0);
            2nn.A00(r64, C6564NMm.A05(54));
            r64.A07();
            r64.A09(507406062, 0);
            2Gp.A00(r64, C6564NMm.A05(49), new Object[0]);
            r64.A07();
            r64.A09(-1450281462, 0);
            2np r6 = C6564NMm.A00(r64, 55);
            r64.A09(-1450281461, 0);
            2Vw.A00(r64, C6558NMg.A02(r6, 109), new Object[]{Unit.INSTANCE});
            r64.A07();
            r64.A09(-1450281460, 0);
            AbstractC4917Mdm.A01(r64, "android.permission.RECORD_AUDIO", null);
            r64.A07();
            r64.A09(-1450281459, 0);
            MEJ mej = (MEJ) 2Gp.A00(r64, C6558NMg.A02(this, 111), new Object[]{false});
            r64.A07();
            int iA04 = AbstractC5346Mmq.A04(r64, mej, MGY.A0M);
            r64.A09(-1450281458, 0);
            2nS.A00(r64, new FbJ(r11, r16, r17, (5Bx) null, 49), new Object[]{r11.getValue()});
            r64.A07();
            r64.A09(-1450281457, 0);
            2Vw.A00(r64, C6558NMg.A02(r11, 110), new Object[]{Integer.valueOf(this.A00)});
            r64.A07();
            r64.A09(-1450281456, 0);
            int iA03 = Fv8.A03(r64, C6558NMg.A02(r3, 113), new Object[]{r3.getValue()});
            r64.A09(-1450281455, 0);
            MGW mgw = (MGW) 2Gp.A00(r64, C6570NMs.A00(r3, this, 110), new Object[]{r3.getValue(), false});
            r64.A07();
            Integer num = AbstractC5346Mmq.A0P(r64, MGU.A0q) ? 0Rv.A00 : 0Rv.A0u;
            long jA0G = 2J6.A0G();
            float fA00 = Fv3.A00(r64, jA0G);
            float fA02 = Fv7.A02(r8);
            if (fA02 < 0.0f) {
                fA02 = 0.0f;
            }
            long jA06 = Fv5.A06((int) (fA00 + fA02));
            2JS r54 = 2JS.A04;
            2JR r56 = 2JR.A06;
            1S9 r51 = Fv5.A0t();
            1Rt r50 = Fv6.A0d(this.A02, 1S9.A06(jA0G), jA06);
            ArrayList arrayListA0z = 001.A0z();
            if (!4HX.A1X(r11) && !this.A0E && !4HX.A1X(r3) && (r4 = this.A01) != null) {
                arrayListA0z.add(r4);
            }
            if (4HX.A1X(r11)) {
                long jA04 = 001.A04(r16.getValue());
                1Rt r0 = AbstractC5346Mmq.A0J(r64, 2QL.A0Q(1Rt.A02, (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null), MGW.A0D);
                C2805Lir c2805Lir = new C2805Lir();
                c2805Lir.A01 = jA04;
                c2805Lir.A00 = iA04;
                c2805Lir.A02 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2805Lir);
            } else {
                CharSequence charSequence = this.A05;
                MGT mgt = MGT.A08;
                CharSequence charSequence2 = this.A04;
                L9P l9p = this.A03;
                MGY mgy = MGY.A3c;
                boolean z = this.A0F;
                1Rt r15 = C6607NOe.A00(20Y.A0R(1Rt.A02, "CanvasPromptInput"));
                T1F t1f = T1F.A06;
                C5469MqO c5469MqO = new C5469MqO(r3, r9, this);
                7HS r36 = 7HS.A1K;
                MGW mgw2 = MGW.A2C;
                String strA0I = 2ZT.A0I(r64, 2132029807);
                r3.getValue();
                Integer num2 = 0Rv.A01;
                boolean zA1X = 4HX.A1X(r59);
                C6571NMt c6571NMt = new C6571NMt(r3, r9, this, 120);
                MGY mgy2 = MGY.A3Y;
                MGY mgy3 = MGY.A3Z;
                MGT mgt2 = MGT.A0m;
                MGX mgx = MGX.A2N;
                C4036M9h c4036M9h = new C4036M9h(r36, mgy2, mgy3, mgt2, MGU.A1D, mgw2, MGW.A2B, mgx, mgx, num, num2, strA0I, c6571NMt, zA1X);
                MGV mgv = MGV.A0I;
                MGY mgy4 = MGY.A2d;
                arrayListA0z.add(new C3490Ltu(c5469MqO, r15, l9p, t1f, mgy, mgy, mgy, mgy, mgt, mgw, new C6046Mzu(mgy4, mgv, null, null, false, false), new C6046Mzu(mgy4, mgv, null, null, false, false), c4036M9h, null, charSequence2, charSequence, null, new C1643L8k(15, r59, this, r61, zA0P), new C6571NMt(r9, r3, this, 121), new C6571NMt(r3, r9, this, 122), iA03, z));
            }
            return new 2JV(r50, r51, (1S9) null, (1S9) null, r54, r54, r56, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r64.A07();
            throw th;
        }
    }
}
