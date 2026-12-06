package X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.style.AlignmentSpan;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseLatexInlineEntitySpanHandler;
import java.util.Iterator;
import java.util.LinkedHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mkz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5273Mkz {
    public static final Integer A00 = 0Rv.A05;
    public static final AlignmentSpan.Standard A01 = new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL);

    public static final RichResponseLatexInlineEntitySpanHandler A00(65P r9, C4658MYg c4658MYg, C6403NEb c6403NEb, MGV mgv) {
        csz.A0f(mgv);
        int iA06 = AbstractC5346Mmq.A06(r9, MGY.A2d, c6403NEb.A0S);
        float f = AbstractC5346Mmq.A0F(r9, mgv).A00;
        int i = (int) (Fv5.A0A(r9.BMg()).scaledDensity * f);
        float f2 = c6403NEb.A02;
        float f3 = c6403NEb.A01;
        if (AbstractC5253Mkf.A03(r9)) {
            f2 = f3;
        }
        Float fValueOf = c6403NEb.A14 ? Float.valueOf(r9.Ctt().A04(f)) : null;
        java.util.Map map = c6403NEb.A0V;
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            if (!"should_load_placeholder_image".equals(entryA1A.getKey())) {
                002.A0j(linkedHashMapA13, entryA1A);
            }
        }
        RichResponseLatexInlineEntitySpanHandler richResponseLatexInlineEntitySpanHandler = new RichResponseLatexInlineEntitySpanHandler();
        richResponseLatexInlineEntitySpanHandler.A02 = iA06;
        richResponseLatexInlineEntitySpanHandler.A01 = i;
        richResponseLatexInlineEntitySpanHandler.A05 = linkedHashMapA13;
        richResponseLatexInlineEntitySpanHandler.A04 = fValueOf;
        richResponseLatexInlineEntitySpanHandler.A03 = c4658MYg;
        richResponseLatexInlineEntitySpanHandler.A00 = f2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return richResponseLatexInlineEntitySpanHandler;
    }

    public static final CharSequence A01(65P r13, InterfaceC6707NSb interfaceC6707NSb, MGV mgv, CharSequence charSequence, MGN mgn, float f, boolean z) {
        Fv7.A1X(r13, charSequence, mgv, interfaceC6707NSb);
        csz.A0n(interfaceC6707NSb);
        csz.A0n(interfaceC6707NSb);
        19H.A02(98868);
        boolean zA1Y = 18k.A1Y(18k.A0Z(interfaceC6707NSb), 36319677977213990L);
        csz.A0n(interfaceC6707NSb);
        csz.A0n(interfaceC6707NSb);
        csz.A0n(interfaceC6707NSb);
        csz.A0n(interfaceC6707NSb);
        csz.A0n(interfaceC6707NSb);
        return AbstractC5258Mkk.A01(r13, interfaceC6707NSb, null, mgv, charSequence, mgn, f, zA1Y, AbstractC5346Mmq.A0P(r13, MGU.A0n), false, z);
    }

    public static final CharSequence A02(CharSequence charSequence, MGN mgn, boolean z) {
        boolean zA1U = 18m.A1U(charSequence, mgn);
        TextDirectionHeuristic textDirectionHeuristic = z ? TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR;
        if (mgn == MGN.A0A) {
            if (textDirectionHeuristic.isRtl(charSequence, zA1U ? 1 : 0, charSequence.length()) != z) {
                SpannableString spannableStringA0I = AbstractC1600L6t.A0I(charSequence);
                spannableStringA0I.setSpan(A01, zA1U ? 1 : 0, spannableStringA0I.length(), 18);
                return spannableStringA0I;
            }
        }
        return charSequence;
    }
}
