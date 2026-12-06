package X;

import android.text.Layout;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3754LyD extends 1Nm {
    public static final Layout.Alignment A03 = Layout.Alignment.ALIGN_CENTER;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Layout.Alignment A00;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Runnable A02;

    public C3754LyD() {
        super("DefaultEmptyComponent");
        this.A00 = A03;
    }

    public static C2579LfC A04(1PS r3) {
        C3754LyD c3754LyD = new C3754LyD();
        C2579LfC c2579LfC = new C2579LfC(c3754LyD, r3, 0);
        c2579LfC.A03 = new String[]{"message"};
        BitSet bitSetA11 = Fv5.A11();
        c2579LfC.A02 = bitSetA11;
        c2579LfC.A01 = c3754LyD;
        c2579LfC.A00 = r3;
        bitSetA11.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2579LfC;
    }

    public 1Jx A0w(1PS r7) {
        CharSequence charSequence = this.A01;
        Layout.Alignment alignment = this.A00;
        2pS r3 = 2pQ.A00(r7, 0);
        r3.A0I();
        ((2Ik) r3).A02 = 2JS.A07;
        ((2Ik) r3).A04 = 2JR.A03;
        2RU r2 = 1Rq.A04(r7, 0);
        r2.A2L(false);
        r2.A2K(charSequence);
        r2.A2G(2132410483);
        r2.A2C(0);
        r2.A23(alignment);
        r2.A0I();
        r2.A0E();
        r2.A1g(2J8.A02, 2132410382);
        r3.A26(r2);
        return r3.A22();
    }

    public Object A11(5nA r4, Object obj) {
        int i = r4.A01;
        if (i == -1351902487) {
            Runnable runnable = r4.A00.A01.A02;
            if (runnable != null) {
                runnable.run();
                return null;
            }
        } else if (i == -1048037474) {
            7Bs.A1G(r4, obj);
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, false, this.A00, 0};
    }
}
