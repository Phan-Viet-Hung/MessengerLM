package X;

import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCY extends NestedScrollView {
    public int A00;
    public FrameLayout A01;
    public 1PS A02;
    public LithoView A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;
    public List A07;
    public Function1 A08;
    public Function1 A09;
    public boolean A0A;

    public static final void A00(LCY lcy) {
        MigColorScheme migColorScheme = lcy.A04;
        String str = lcy.A06;
        String str2 = lcy.A05;
        List list = lcy.A07;
        Function1 function1 = lcy.A08;
        Function1 function2 = lcy.A09;
        boolean z = lcy.A0A;
        int i = lcy.A00;
        7Bs.A1N(migColorScheme, list, function1);
        C3076LnE c3076LnE = new C3076LnE();
        c3076LnE.A01 = migColorScheme;
        c3076LnE.A03 = str;
        c3076LnE.A02 = str2;
        c3076LnE.A04 = list;
        c3076LnE.A05 = function1;
        c3076LnE.A06 = function2;
        c3076LnE.A07 = z;
        c3076LnE.A00 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lcy.A03.A11(c3076LnE);
    }

    public final void A0P(boolean z, int i) {
        if (this.A0A == z && this.A00 == i) {
            return;
        }
        this.A0A = z;
        this.A00 = i;
        A00(this);
    }
}
