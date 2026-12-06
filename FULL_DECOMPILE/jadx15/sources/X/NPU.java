package X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPU extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPU(C3691LxB c3691LxB, String str, int i) {
        super(2);
        this.$t = i;
        if (4 - i != 0) {
            this.A00 = c3691LxB;
            this.A01 = str;
        } else {
            this.A01 = str;
            this.A00 = c3691LxB;
        }
    }

    public static final 2QO A00(C3257Lq9 c3257Lq9, String str, float f) {
        long j = C3257Lq9.A02;
        SpannableString spannableStringA0I = AbstractC1600L6t.A0I(str);
        20V r11 = 20V.A06;
        spannableStringA0I.setSpan(new RelativeSizeSpan((f * 48.0f) / AbstractC1600L6t.A04(r11)), 0, spannableStringA0I.length(), 33);
        2QF r9 = 2QF.A0I;
        MigColorScheme migColorScheme = c3257Lq9.A01;
        2Qs r7 = 2Qs.A05;
        return new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, r7, 2QN.A04, r9, (5Dq) null, r11, migColorScheme, (4Yd) null, (4Yc) null, spannableStringA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, false, false, false, false, false);
    }

    public static void A01(View view, String str, boolean z) {
        fqa fqaVar;
        foR forDNA;
        if (!str.equals("IMPLEMENTATION")) {
            throw AbstractC1603L6w.A0j(str);
        }
        C4331MLc c4331MLc = (C4331MLc) M91.A00.A00.get(view);
        if (c4331MLc == null || (fqaVar = c4331MLc.A00) == null || (forDNA = fqaVar.DNA()) == null) {
            return;
        }
        forDNA.Fnf(z);
        forDNA.Fqa(z);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x014e  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d9  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i;
        boolean z;
        String str;
        switch (this.$t) {
            case 0:
                37n r6 = (37n) obj2;
                if (r6 != null && (str = r6.A03) != null) {
                    String str2 = this.A01;
                    if (!str.equals(str2)) {
                        1wE r2 = (1wE) this.A00;
                        Function0 function0A01 = r6.A01(new NON(r2, r6, str2, 7), true);
                        List list = 1wE.A0j;
                        r2.A01 = function0A01;
                    }
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                long jA04 = 001.A04(obj);
                int iA00 = 001.A00(obj2);
                OLn oLn = (OLn) this.A00;
                NeX neX = oLn.A02;
                if (neX != null) {
                    NeX.A02((OdN) null, Odm.A0x, neX, Integer.valueOf(iA00), this.A01, jA04);
                }
                oLn.A07.invoke(Long.valueOf(jA04), "call_tab_qa_fav", OdN.A04);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                02y r7 = (02y) obj2;
                csz.A0o(r7);
                Function1 function1 = (Function1) r7.second;
                if (((C3461LtR) this.A00).A05) {
                    z = csz.areEqual(r7.first, this.A01);
                }
                return function1.invoke(Boolean.valueOf(z));
            case 3:
                2Gk r5 = (2Gk) obj;
                long j = ((2Zc) obj2).A00;
                csz.A0q(r5, 0);
                String str3 = this.A01;
                C3257Lq9 c3257Lq9 = (C3257Lq9) this.A00;
                float fMin = 1.0f;
                2QO r10 = A00(c3257Lq9, str3, 1.0f);
                int iA01 = 2Zc.A01(j);
                if (iA01 <= 0 || !2Zc.A07(j)) {
                    return r10;
                }
                int iA02 = 2Zc.A00(j);
                if (iA02 <= 0) {
                    iA02 = Integer.MAX_VALUE;
                }
                long jA05 = 2Zd.A04(0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
                csz.A0n(r10);
                5y9 r12 = 9GH.A00(r10, r5, jA05);
                int i2 = 0;
                while (r12 != null) {
                    if (r12.getWidth() <= iA01 && r12.getHeight() <= iA02) {
                        return r10;
                    }
                    int i3 = i2 + 1;
                    if (i2 >= 4) {
                        return r10;
                    }
                    fMin *= Math.min(iA01 / r12.getWidth(), iA02 / r12.getHeight());
                    r10 = A00(c3257Lq9, str3, fMin);
                    long jA06 = 2Zd.A04(0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
                    csz.A0n(r10);
                    r12 = 9GH.A00(r10, r5, jA06);
                    i2 = i3;
                }
                return r10;
            case 4:
                View view = (View) obj2;
                boolean zA1Q = 18m.A1Q(obj, view);
                String str4 = this.A01;
                View viewFindViewWithTag = view.findViewWithTag(str4);
                if (((C3691LxB) this.A00).A0D) {
                    ViewOnTouchListenerC5457MqC viewOnTouchListenerC5457MqC = ViewOnTouchListenerC5457MqC.A00;
                    view.setOnTouchListener(viewOnTouchListenerC5457MqC);
                    if (viewFindViewWithTag != null) {
                        viewFindViewWithTag.setOnTouchListener(viewOnTouchListenerC5457MqC);
                        A01(viewFindViewWithTag, str4, zA1Q);
                    }
                } else {
                    view.setOnTouchListener(null);
                    if (viewFindViewWithTag != null) {
                        viewFindViewWithTag.setOnTouchListener(null);
                        A01(viewFindViewWithTag, str4, false);
                    }
                }
                return AbstractC1600L6t.A0a(C6568NMq.A01(viewFindViewWithTag, view, 21));
            case 5:
                View view2 = (View) obj2;
                csz.A0n(obj);
                csz.A0q(view2, 1);
                C3691LxB c3691LxB = (C3691LxB) this.A00;
                Integer num = c3691LxB.A03;
                if (num != null) {
                    int iIntValue = num.intValue();
                    List list2 = c3691LxB.A07;
                    if (iIntValue < list2.size()) {
                        String str5 = this.A01;
                        View viewFindViewWithTag2 = view2.findViewWithTag(str5);
                        if (viewFindViewWithTag2 != null) {
                            C4843Mca c4843Mca = (C4843Mca) list2.get(num.intValue());
                            if (!str5.equals("IMPLEMENTATION")) {
                                throw AbstractC1603L6w.A0j(str5);
                            }
                            M91.A00.A00(viewFindViewWithTag2, c4843Mca);
                        }
                        i = 134;
                    } else {
                        i = 133;
                    }
                } else {
                    i = 133;
                }
                return AbstractC1600L6t.A0a(C6564NMm.A05(i));
            default:
                2Gk r8 = (2Gk) obj;
                long j2 = ((2Zc) obj2).A00;
                csz.A0q(r8, 0);
                long jA09 = AbstractC5346Mmq.A09(r8, MGX.A1d);
                1Rt r11 = 2H1.A0k(1Rt.A02, 1S9.A06(jA09), 1S9.A06(jA09));
                String str6 = this.A01;
                C2900LkO c2900LkO = (C2900LkO) this.A00;
                ArrayList arrayListA0z = 001.A0z();
                C6403NEb c6403NEb = c2900LkO.A01;
                int iA03 = 2Zc.A01(j2) - (r8.Fzs(jA09) * 2);
                if (iA03 < 1) {
                    iA03 = 1;
                }
                csz.A0q(str6, 0);
                csz.A0q(c6403NEb, 1);
                C2818Lj4 c2818Lj4 = new C2818Lj4();
                c2818Lj4.A02 = str6;
                c2818Lj4.A01 = c6403NEb;
                c2818Lj4.A00 = iA03;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2818Lj4);
                return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPU(String str, Object obj, int i) {
        super(2);
        this.$t = i;
        this.A01 = str;
        this.A00 = obj;
    }
}
