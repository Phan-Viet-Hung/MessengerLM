package X;

import android.graphics.drawable.GradientDrawable;
import com.meta.metaai.task.topicsubscriptions.viewmodel.TopicSubscriptionsViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LjC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2826LjC extends 1NX {
    public MO0 A00;
    public Function1 A01;
    public boolean A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r66) throws 0Up {
        csz.A0q(r66, 0);
        MO0 mo0 = this.A00;
        C4821McD c4821McD = mo0.A00;
        String str = c4821McD.A01;
        if (str == null) {
            str = "📰";
        }
        String strA00 = TopicSubscriptionsViewModel.A00(mo0.A01);
        20X r4 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        2JS r53 = 2JS.A04;
        1Rt r48 = 2H1.A0m(r4, Fv5.A0m(), Fv5.A0u());
        ArrayList arrayListA0z2 = 001.A0z();
        2JR r42 = 2JR.A03;
        1Rt r10 = 2H1.A0M(2QL.A0Q(Fv7.A0U(r4), (1S9) null, (Float) null, ANR.A0i(), (Float) null), Fv5.A0l());
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        gradientDrawableA09.setShape(1);
        AbstractC5346Mmq.A0O(gradientDrawableA09, r66, MGY.A07);
        1Rt r37 = 20Y.A02(gradientDrawableA09, r10);
        ArrayList arrayListA0z3 = 001.A0z();
        MGV mgv = MGV.A02;
        MGY mgy = MGY.A2d;
        1QN r16 = 1QN.A01;
        1RT r18 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z3.add(new C3489Ltt(null, null, null, r16, null, r18, mgy, mgv, gqK, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        1Rt r55 = 2QL.A0Q(r4, (1S9) null, AbstractC1604L6x.A0a(new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, r53, r42, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z2), (Float) null, (Float) null);
        ArrayList arrayListA0z4 = 001.A0z();
        String str2 = c4821McD.A05;
        MGV mgv2 = MGV.A03;
        1QN r17 = 1QN.A07;
        arrayListA0z4.add(new C3489Ltt(null, null, null, r17, null, r18, mgy, mgv2, gqK, str2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        arrayListA0z4.add(new C3489Ltt(null, null, null, r17, null, r18, MGY.A2p, MGV.A05, gqK, strA00, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        arrayListA0z2.add(new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        String strA0I = 2ZT.A0I(r66, 2132039784);
        Integer num = 0Rv.A00;
        Integer num2 = 0Rv.A0N;
        C6562NMk c6562NMkA04 = C6562NMk.A04(this, 153);
        Integer numA0w = AbstractC1600L6t.A0w();
        arrayListA0z2.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0I, num, num2, num, numA0w, numA0w, c6562NMkA04, true, false));
        arrayListA0z.add(new 2JV(r48, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r53, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        if (this.A02) {
            1Rt r2 = 2H1.A0I(Fv5.A0U(r4, 1), Fv6.A0u(68));
            GradientDrawable gradientDrawableA010 = Fv3.A09();
            AbstractC5346Mmq.A0O(gradientDrawableA010, r66, MGY.A1N);
            arrayListA0z.add(new 2IP(20Y.A02(gradientDrawableA010, r2), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        }
        return new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
