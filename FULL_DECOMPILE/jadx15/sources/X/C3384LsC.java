package X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.meta.arenafoa.market.models.ArenaEvent;
import com.meta.arenafoa.market.models.ArenaMarket;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LsC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3384LsC extends 1NX {
    public static final CallerContext A06 = CallerContext.A0A("MarketDetailCategoryIcon");
    public ArenaMarket A00;
    public Float A01;
    public Float A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    /* JADX WARN: Code duplicated, block: B:41:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:46:0x01cf  */
    public 1Jx render(2Gk r42) {
        Object c6606NOd;
        String str;
        String str2;
        ArenaEvent arenaEvent;
        csz.A0q(r42, 0);
        MCS mcs = MCS.TEXT_SECONDARY;
        MCS mcs2 = MCS.TEXT_PRIMARY;
        r42.A09(-501186892, 0);
        try {
            AbstractC4939Me9.A01(r42, MGS.A0I);
            r42.A07();
            r42.A09(-501186891, 0);
            AbstractC4939Me9.A01(r42, MGS.A0N);
            r42.A07();
            r42.A09(-501186890, 0);
            Function1 function1A02 = C1612L7f.A02(r42, this, 40);
            20X r8 = 1Rt.A02;
            C6567NMp c6567NMpA08 = C6567NMp.A08(5);
            1Rt r28 = Fv8.A0X(r8, 8fz.A04, new HNI(function1A02), new Object[]{function1A02}, c6567NMpA08);
            NTV ntv = (NTV) AbstractC1601L6u.A0y(r42, AbstractC4597MVw.A01);
            r42.A09(-501186889, 0);
            NTV ntv2 = (NTV) C1664L9f.A01(r42, ntv, this, new Object[]{ntv, false}, 107);
            r42.A07();
            r42.A09(-501186888, 0);
            2Vu r20 = C6567NMp.A03(r42, 6);
            r42.A09(-501186887, 0);
            Function0 function0A11 = Fv3.A11(r42, L7G.A03(r20, 101));
            EnumC4211MGe enumC4211MGe = EnumC4211MGe.A0I;
            Integer num = 0Rv.A00;
            C5288MlZ c5288MlZA00 = C5288MlZ.A00(enumC4211MGe, num, C5288MlZ.A01(enumC4211MGe));
            csz.A0g(function0A11);
            C1612L7f c1612L7fA03 = C1612L7f.A03(function0A11, 37);
            1PS r1 = r42.BMg();
            Context context = r1.A0B;
            if (r1.A0J(AbstractC4596MVv.A01) != null) {
                c6606NOd = L89.A00(context, c5288MlZA00, c1612L7fA03, 71);
            } else {
                AbstractC1601L6u.A0y(r42, AbstractC4596MVv.A00);
                c6606NOd = new C6606NOd(context, null, c5288MlZA00, c1612L7fA03);
            }
            L7G l7gA03 = L7G.A03(c6606NOd, 93);
            ArenaMarket arenaMarket = this.A00;
            boolean z = this.A05;
            if (z) {
                num = 0Rv.A01;
            }
            csz.A0q(arenaMarket, 0);
            if (num.intValue() != 0) {
                str = arenaMarket.A0W;
                if (QJX.A19(str)) {
                    str = arenaMarket.A0T;
                    if (str != null || QJX.A19(str)) {
                        str = arenaMarket.A0W;
                    }
                }
            } else {
                str = arenaMarket.A0T;
                if (str != null) {
                    str = arenaMarket.A0W;
                } else {
                    str = arenaMarket.A0W;
                }
            }
            if (!z || (arenaEvent = arenaMarket.A03) == null || (str2 = arenaEvent.A0E) == null || QJX.A19(str2)) {
                str2 = null;
            }
            18l.A09(r42.A0D.A0B).getLayoutDirection();
            long jA0E = 2J6.A0E();
            int iFzs = r42.Fzs(jA0E);
            2JR r23 = 2JR.A06;
            1Rt r13 = 2H1.A0C(r8, ANS.A07());
            long jA06 = Fv5.A06(iFzs);
            long jA03 = Fv3.A03(0.0f + 0.0f);
            Float f = this.A01;
            if (f != null) {
                jA0E = Fv3.A03(f.floatValue());
            }
            1Rt r18 = 2H1.A0w(r13, 1S9.A06(jA06), 1S9.A06(jA03), 1S9.A06(jA06), 1S9.A06(jA0E));
            ArrayList arrayListA0z = 001.A0z();
            if (str2 != null) {
                arrayListA0z.add(AbstractC5293Mln.A02(TextUtils.TruncateAt.END, 2H1.A0L(r8, Fv5.A0t()), null, mcs, str2, 0Rv.A0u, 1, true));
            } else {
                String str3 = this.A03;
                Float f2 = this.A02;
                boolean z2 = this.A04;
                csz.A0q(str3, 1);
                C3012LmC c3012LmC = new C3012LmC();
                c3012LmC.A02 = arenaMarket;
                c3012LmC.A04 = str3;
                c3012LmC.A00 = mcs2;
                c3012LmC.A01 = mcs;
                c3012LmC.A03 = f2;
                c3012LmC.A05 = z2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3012LmC);
            }
            YTH yth = new YTH(mcs2, r20, r42, l7gA03, this, str, 3);
            csz.A0q(ntv2, 0);
            C2695Lh5 c2695Lh5 = new C2695Lh5();
            c2695Lh5.A00 = ntv2;
            c2695Lh5.A01 = yth;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2695Lh5);
            return new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r23, (5tT) null, (String) null, arrayListA0z, false)), false);
        } catch (Throwable th) {
            r42.A07();
            throw th;
        }
    }
}
