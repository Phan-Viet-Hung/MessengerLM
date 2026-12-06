package X;

import android.graphics.drawable.GradientDrawable;
import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X.Lj7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2821Lj7 extends 1NX {
    public InterfaceC6707NSb A00;
    public C6403NEb A01;
    public N5Z A02;

    public 1Jx render(2Gk r42) {
        csz.A0q(r42, 0);
        float fA00 = Fv8.A00(r42);
        MGY mgy = MGY.A07;
        String str = this.A01.A0S;
        int iA06 = AbstractC5346Mmq.A06(r42, mgy, str);
        float fA01 = AbstractC5346Mmq.A00(r42, MGT.A0P) * fA00;
        r42.A09(613454485, 0);
        try {
            GradientDrawable gradientDrawableA09 = Fv6.A09(r42, new C6513NKn(fA01, iA06, 12), new Object[]{Integer.valueOf(iA06), Float.valueOf(fA01)});
            20X r14 = 1Rt.A02;
            1Rt r31 = 2H1.A0W(20Y.A02(gradientDrawableA09, 2QL.A03(r14)), Fv5.A0l());
            ArrayList arrayListA0z = 001.A0z();
            2JS r19 = 2JS.A04;
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r21 = 2QL.A0Q(r14, (1S9) null, (Float) null, 7Bs.A0d(), (Float) null);
            ArrayList arrayListA0z3 = 001.A0z();
            N5Z n5z = this.A02;
            N6B n6b = n5z.A00;
            MGY mgy2 = MGY.A2d;
            MGV mgv = MGV.A0m;
            C4853Mck c4853Mck = n6b.A00;
            String str2 = c4853Mck.A00;
            List list = c4853Mck.A01;
            C6403NEb c6403NEb = this.A01;
            InterfaceC6707NSb interfaceC6707NSb = this.A00;
            C5309Mm7 c5309Mm7A17 = Fv8.A17();
            csz.A0n(interfaceC6707NSb);
            arrayListA0z3.add(new MetaAIRichTextComponentV2(interfaceC6707NSb, c6403NEb, mgy2, mgv, str2, list, c5309Mm7A17));
            C3247Lpz c3247Lpz = new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            arrayListA0z2.add(this.A01.A1R ? new C3247Lpz(c3247Lpz, null) : c3247Lpz);
            AbstractC1601L6u.A1R(Fv6.A0V(Fv4.A0S(r14, 2J6.A0G()), 2J6.A07()), 7HS.A0y, AbstractC5346Mmq.A0N(r42, mgy2, str), arrayListA0z2);
            arrayListA0z.add(new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r19, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            N6B n6b2 = n5z.A01;
            if (n6b2 != null) {
                MGY mgy3 = MGY.A2p;
                MGV mgv2 = MGV.A0S;
                C4853Mck c4853Mck2 = n6b2.A00;
                String str3 = c4853Mck2.A00;
                List list2 = c4853Mck2.A01;
                C6403NEb c6403NEb2 = this.A01;
                InterfaceC6707NSb interfaceC6707NSb2 = this.A00;
                C5309Mm7 c5309Mm7A18 = Fv8.A17();
                csz.A0n(interfaceC6707NSb2);
                1NX metaAIRichTextComponentV2 = new MetaAIRichTextComponentV2(interfaceC6707NSb2, c6403NEb2, mgy3, mgv2, str3, list2, c5309Mm7A18);
                arrayListA0z.add(this.A01.A1R ? new C3247Lpz(metaAIRichTextComponentV2, null) : metaAIRichTextComponentV2);
            }
            return new 2IP(r31, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r42.A07();
            throw th;
        }
    }
}
