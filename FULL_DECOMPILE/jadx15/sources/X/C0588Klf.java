package X;

import android.app.Activity;
import android.content.Context;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Klf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0588Klf extends Vuw implements Function1 {
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isProfileSelected;
    public final /* synthetic */ String $selectedPrivacyOption;
    public final /* synthetic */ 2Vu $selectedPrivacyOptionState;
    public final /* synthetic */ List $selectedToggles;
    public final /* synthetic */ 65P $this_getAppVisibilityRow;
    public final /* synthetic */ IzS this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0588Klf(FbUserSession fbUserSession, 65P r3, 2Vu r4, IzS izS, MigColorScheme migColorScheme, String str, List list, boolean z) {
        super(1);
        this.this$0 = izS;
        this.$this_getAppVisibilityRow = r3;
        this.$selectedPrivacyOption = str;
        this.$fbUserSession = fbUserSession;
        this.$colorScheme = migColorScheme;
        this.$isProfileSelected = z;
        this.$selectedToggles = list;
        this.$selectedPrivacyOptionState = r4;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        IzS izS = this.this$0;
        65P r9 = this.$this_getAppVisibilityRow;
        String str = this.$selectedPrivacyOption;
        FbUserSession fbUserSession = this.$fbUserSession;
        VtS vtS = izS.A01;
        MigColorScheme migColorScheme = this.$colorScheme;
        boolean z = this.$isProfileSelected;
        List list = this.$selectedToggles;
        2Vu r2 = this.$selectedPrivacyOptionState;
        Context contextA05 = Fv3.A05(r9);
        Activity activityA00 = 09Y.A00(contextA05);
        if (activityA00 != null && vtS != null && vtS.getName() != null) {
            1PS r10 = new 1PS(1k7.A02(contextA05), (1uG) null, (1Pk) null);
            C5170Mi9 c5170Mi9A00 = C5125MhP.A00(r10);
            c5170Mi9A00.A02 = activityA00;
            2JR r19 = 2JR.A03;
            1Rt r13 = 2QL.A04(2H1.A0W(1Rt.A02, Fv6.A0t()));
            ArrayList arrayListA0z = 001.A0z();
            2Qm r12 = Fv3.A0h(r10, migColorScheme, 0);
            r12.A2T(vtS.getName());
            r12.A28();
            r12.A2C();
            r12.A2L(Layout.Alignment.ALIGN_NORMAL);
            7Bt.A1M(r12, arrayListA0z);
            c5170Mi9A00.A0G = new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r19, (5tT) null, (String) null, arrayListA0z, false);
            2LP r11 = new 2LP((1PS) null, (Function0) null, new C0586Kld(0, vtS, r2, list, izS, r9, z));
            2LP r14 = new 2LP((1PS) null, (Function0) null, new C0586Kld(1, vtS, r2, list, izS, r9, z));
            2LP r15 = new 2LP((1PS) null, (Function0) null, new C0586Kld(2, vtS, r2, list, izS, r9, z));
            2LP r3 = new 2LP((1PS) null, (Function0) null, new C0586Kld(3, vtS, r2, list, izS, r9, z));
            csz.A0q(fbUserSession, 0);
            IyN iyN = new IyN();
            iyN.A00 = fbUserSession;
            iyN.A05 = vtS;
            iyN.A06 = str;
            iyN.A03 = r14;
            iyN.A02 = r15;
            iyN.A01 = r11;
            iyN.A04 = r3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c5170Mi9A00.A0F = iyN;
            c5170Mi9A00.A07 = KGR.A00;
            c5170Mi9A00.A02(CallerContext.A0A(000.A00(402))).A04();
        }
        return Unit.INSTANCE;
    }
}
