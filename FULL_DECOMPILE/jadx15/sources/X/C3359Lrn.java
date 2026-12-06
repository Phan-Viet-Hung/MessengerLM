package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lrn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3359Lrn extends 1NX {
    public static final CallerContext A05 = CallerContext.A0A("StatusColorPickerGridWidget");
    public int A00;
    public List A01;
    public List A02;
    public Function1 A03;
    public Function1 A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r72) throws 0S4 {
        csz.A0q(r72, 0);
        r72.A09(1596630181, 0);
        try {
            Set set = (Set) 2Gp.A00(r72, C6559NMh.A02(this, 97), new Object[]{this.A02});
            r72.A07();
            r72.A09(1596630182, 0);
            List listA13 = Fv7.A13(r72, C6559NMh.A02(this, 98), new Object[]{this.A01, Integer.valueOf(this.A00)});
            20X r0 = 1Rt.A02;
            long jA07 = ANS.A07();
            1Rt r61 = 2H1.A0j(r0, 1S9.A06(jA07), Fv5.A0n());
            2JS r34 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            1Rt r29 = Fv5.A0V(Fv6.A0h(r0, 1S9.A06(jA07), 1S9.A06(jA07), 2J6.A09()), 26);
            2JR r35 = 2JR.A03;
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new FDSText(1js.A2C, null, 5Hc.A08, null, null, 2ZT.A0I(r72, 2132038371)));
            arrayListA0z.add(new 2JV(r29, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r34, r35, (5tT) null, (String) null, arrayListA0z2, false));
            Function1 function1 = this.A04;
            Function1 function2 = this.A03;
            long jA0E = 2J6.A0E();
            1Rt r51 = Fv6.A0h(r0, Fv5.A0o(), 1S9.A06(jA0E), jA0E);
            ArrayList arrayListA0z3 = 001.A0z();
            int i = 0;
            for (Object obj : listA13) {
                int i2 = i + 1;
                if (i >= 0) {
                    List list = (List) obj;
                    1Rt r40 = Fv6.A0M(r0, i == 18k.A0C(listA13) ? jA07 : jA0E);
                    ArrayList arrayListA0z4 = 001.A0z();
                    int i3 = 0;
                    for (Object obj2 : list) {
                        int i4 = i3 + 1;
                        if (i3 >= 0) {
                            int iA00 = 001.A00(obj2);
                            boolean zA1Y = 18m.A1Y(set, iA00);
                            boolean zA0q = 002.A0q(i3, 18k.A0C(list));
                            1PS r6 = r72.A0D;
                            Context context = r6.A0B;
                            float fA00 = 18m.A00(context);
                            int i5 = 1k7.A02.A07(context) ? 419430400 : -1;
                            float f = fA00 * 12.0f;
                            int i6 = (int) (2.0f * fA00);
                            GradientDrawable gradientDrawableA08 = Fv4.A08(0);
                            gradientDrawableA08.setCornerRadius(f);
                            gradientDrawableA08.setColor(iA00);
                            GradientDrawable gradientDrawableA09 = Fv4.A08(0);
                            float f2 = f - (i6 / 2.0f);
                            if (f2 < 0.0f) {
                                f2 = 0.0f;
                            }
                            gradientDrawableA09.setCornerRadius(f2);
                            gradientDrawableA09.setStroke(i6, i5);
                            1Rt r210 = Fv4.A0V(20Y.A0T(AbstractC5181MiQ.A01(5eT.A02, r6, 20Y.A02(new LayerDrawable(new GradientDrawable[]{gradientDrawableA08, gradientDrawableA09}), Fv6.A0Q(Fv5.A0W(r0, 2J6.A0c(44.5f)), zA0q ? jA07 : jA0E)), 12.0f), new KlW(iA00, 2, function2, function1, zA1Y)), r72, zA1Y ? 2132038372 : 2132038373);
                            ArrayList arrayListA0z5 = 001.A0z();
                            if (zA1Y) {
                                C1840LHs c1840LHs = new C1840LHs(r6);
                                c1840LHs.A0V(ady.A5g);
                                c1840LHs.A0W(EnumC4250MHz.FILLED);
                                ((AbstractC1819LGl) c1840LHs).A03 = EnumC4248MHx.SIZE_12;
                                ((AbstractC1819LGl) c1840LHs).A01 = 16;
                                c1840LHs.A0Y(1js.A06);
                                c1840LHs.A0X(1js.A09);
                                LH3.A09(A05, c1840LHs, arrayListA0z5);
                            }
                            arrayListA0z4.add(new 2JV(r210, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r34, r35, (5tT) null, (String) null, arrayListA0z5, false));
                            i3 = i4;
                        }
                    }
                    arrayListA0z3.add(new 2JV(r40, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r34, r35, (5tT) null, (String) null, arrayListA0z4, false));
                    i = i2;
                }
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            arrayListA0z.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, r34, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r61, (1S9) null, (1S9) null, (2JS) null, r34, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r72.A07();
            throw th;
        }
    }
}
