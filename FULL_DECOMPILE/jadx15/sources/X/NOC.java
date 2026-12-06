package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOC extends Vuw implements Function1 {
    public final /* synthetic */ boolean $atEnd;
    public final /* synthetic */ 1PX $behindCardAlpha;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ C2439Lc0 $data;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ 1PX $flyAlpha;
    public final /* synthetic */ 1PX $flyOffsetX;
    public final /* synthetic */ 1PX $flyOffsetY;
    public final /* synthetic */ Integer $flyingIndex;
    public final /* synthetic */ C4335MLg $inFeedInstantNux;
    public final /* synthetic */ boolean $isNativeUnicardEnabled;
    public final /* synthetic */ boolean $isStackedInstantsLayoutEnabled;
    public final /* synthetic */ 1Jx $itemVpvTracker;
    public final /* synthetic */ boolean $keepMediaExpandedForNux;
    public final /* synthetic */ Long $nativeOwnerId;
    public final /* synthetic */ Function0 $onCreateQuicksnap;
    public final /* synthetic */ Function1 $onTap;
    public final /* synthetic */ C5306Mm3 $onTapGate;
    public final /* synthetic */ C4629MXd $ringController;
    public final /* synthetic */ int $startIndex;
    public final /* synthetic */ 65P $this_renderMediaArea;
    public final /* synthetic */ int $tileLengthDp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOC(FbUserSession fbUserSession, 1Jx r3, 1PX r4, 1PX r5, 1PX r6, 1PX r7, 65P r8, C5306Mm3 c5306Mm3, C4335MLg c4335MLg, C2439Lc0 c2439Lc0, C4629MXd c4629MXd, MigColorScheme migColorScheme, Integer num, Long l, Function0 function0, Function1 function1, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        super(1);
        this.$keepMediaExpandedForNux = z;
        this.$isStackedInstantsLayoutEnabled = z2;
        this.$tileLengthDp = i;
        this.$startIndex = i2;
        this.$atEnd = z3;
        this.$inFeedInstantNux = c4335MLg;
        this.$this_renderMediaArea = r8;
        this.$data = c2439Lc0;
        this.$onTap = function1;
        this.$onTapGate = c5306Mm3;
        this.$colorScheme = migColorScheme;
        this.$onCreateQuicksnap = function0;
        this.$isNativeUnicardEnabled = z4;
        this.$nativeOwnerId = l;
        this.$fbUserSession = fbUserSession;
        this.$behindCardAlpha = r4;
        this.$itemVpvTracker = r3;
        this.$ringController = c4629MXd;
        this.$flyingIndex = num;
        this.$flyOffsetX = r5;
        this.$flyAlpha = r6;
        this.$flyOffsetY = r7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        float f;
        int iA00 = 001.A00(obj);
        if (this.$keepMediaExpandedForNux && this.$isStackedInstantsLayoutEnabled) {
            f = AbstractC5014MfN.A00(0, this.$tileLengthDp, true, true).A00;
        } else {
            f = C3583LvQ.A0l[this.$startIndex % 2];
        }
        1Rt r13 = 20Y.A0c(2QL.A04(Fv6.A0K(Fv5.A0P(1Rt.A02, this.$tileLengthDp), this.$tileLengthDp)), false);
        if (!this.$atEnd && this.$inFeedInstantNux == null) {
            65P r6 = this.$this_renderMediaArea;
            C2439Lc0 c2439Lc0 = this.$data;
            String str = c2439Lc0.A03;
            int size = c2439Lc0.A06.size() - this.$startIndex;
            18n.A19(r6, str);
            Integer numValueOf = Integer.valueOf(size);
            String strA0L = null;
            if (numValueOf.intValue() > 0) {
                strA0L = 2ZT.A0L(r6, new Object[]{str, numValueOf}, 2131886147, numValueOf.intValue());
            }
            r13 = 20Y.A0T(r13, this.$onTap);
            if (strA0L != null) {
                r13 = 2Jv.A07(r13, strA0L);
            }
            C5306Mm3 c5306Mm3 = this.$onTapGate;
            if (c5306Mm3 != null) {
                r13 = 20Y.A0W(r13, C6614NOl.A03(c5306Mm3, 64));
            }
        }
        boolean z = this.$atEnd;
        MigColorScheme migColorScheme = this.$colorScheme;
        int i = this.$tileLengthDp;
        Function0 function0 = this.$onCreateQuicksnap;
        boolean z2 = this.$isNativeUnicardEnabled;
        Long l = this.$nativeOwnerId;
        C2439Lc0 c2439Lc1 = this.$data;
        FbUserSession fbUserSession = this.$fbUserSession;
        1PX r11 = this.$behindCardAlpha;
        int i2 = this.$startIndex;
        boolean z3 = this.$keepMediaExpandedForNux;
        boolean z4 = this.$isStackedInstantsLayoutEnabled;
        return new 2IM(r13, (2JS) null, (2JR) null, new NOA(fbUserSession, this.$itemVpvTracker, r11, this.$flyOffsetX, this.$flyAlpha, this.$flyOffsetY, this.$inFeedInstantNux, c2439Lc1, this.$ringController, migColorScheme, this.$flyingIndex, l, function0, f, i, i2, iA00, z, z2, z3, z4));
    }
}
