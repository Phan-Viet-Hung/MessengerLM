package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOA extends Vuw implements Function1 {
    public final /* synthetic */ boolean $atEnd;
    public final /* synthetic */ 1PX $behindCardAlpha;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ C2439Lc0 $data;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ 1PX $flyAlpha;
    public final /* synthetic */ 1PX $flyOffsetX;
    public final /* synthetic */ 1PX $flyOffsetY;
    public final /* synthetic */ Integer $flyingIndex;
    public final /* synthetic */ float $frontRotation;
    public final /* synthetic */ C4335MLg $inFeedInstantNux;
    public final /* synthetic */ boolean $isNativeUnicardEnabled;
    public final /* synthetic */ boolean $isStackedInstantsLayoutEnabled;
    public final /* synthetic */ 1Jx $itemVpvTracker;
    public final /* synthetic */ boolean $keepMediaExpandedForNux;
    public final /* synthetic */ Long $nativeOwnerId;
    public final /* synthetic */ int $nuxCardCount;
    public final /* synthetic */ Function0 $onCreateQuicksnap;
    public final /* synthetic */ C4629MXd $ringController;
    public final /* synthetic */ int $startIndex;
    public final /* synthetic */ int $tileLengthDp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOA(FbUserSession fbUserSession, 1Jx r3, 1PX r4, 1PX r5, 1PX r6, 1PX r7, C4335MLg c4335MLg, C2439Lc0 c2439Lc0, C4629MXd c4629MXd, MigColorScheme migColorScheme, Integer num, Long l, Function0 function0, float f, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4) {
        super(1);
        this.$atEnd = z;
        this.$colorScheme = migColorScheme;
        this.$tileLengthDp = i;
        this.$onCreateQuicksnap = function0;
        this.$isNativeUnicardEnabled = z2;
        this.$nativeOwnerId = l;
        this.$data = c2439Lc0;
        this.$fbUserSession = fbUserSession;
        this.$behindCardAlpha = r4;
        this.$startIndex = i2;
        this.$nuxCardCount = i3;
        this.$keepMediaExpandedForNux = z3;
        this.$isStackedInstantsLayoutEnabled = z4;
        this.$inFeedInstantNux = c4335MLg;
        this.$itemVpvTracker = r3;
        this.$ringController = c4629MXd;
        this.$frontRotation = f;
        this.$flyingIndex = num;
        this.$flyOffsetX = r5;
        this.$flyAlpha = r6;
        this.$flyOffsetY = r7;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        20X r2;
        String str;
        float f;
        2J3 r1 = (2J3) obj;
        csz.A0q(r1, 0);
        if (this.$atEnd) {
            MigColorScheme migColorScheme = this.$colorScheme;
            int i2 = this.$tileLengthDp;
            Function0 function0 = this.$onCreateQuicksnap;
            r2 = 1Rt.A02;
            boolean z = this.$isNativeUnicardEnabled;
            Long l = this.$nativeOwnerId;
            if (z) {
                f = l == null ? 2.55f : 0.0f;
            }
            1Rt r4 = 20Y.A0D(r2, f);
            csz.A0q(migColorScheme, 0);
            C2845LjV c2845LjV = new C2845LjV();
            c2845LjV.A02 = migColorScheme;
            c2845LjV.A00 = i2;
            c2845LjV.A03 = function0;
            c2845LjV.A01 = r4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            str = null;
            Fv4.A1E(c2845LjV, r1, (String) null, r1.A01);
        } else {
            C2439Lc0 c2439Lc0 = this.$data;
            FbUserSession fbUserSession = this.$fbUserSession;
            MigColorScheme migColorScheme2 = this.$colorScheme;
            1PX r7 = this.$behindCardAlpha;
            int i3 = this.$startIndex;
            int i4 = this.$tileLengthDp;
            int i5 = this.$nuxCardCount;
            boolean z2 = this.$keepMediaExpandedForNux;
            boolean z3 = this.$isStackedInstantsLayoutEnabled;
            boolean zA1T = 001.A1T(this.$inFeedInstantNux);
            int iA0C = AbstractC1600L6t.A0C(c2439Lc0.A06, i3);
            if (z2) {
                i = z3 ? 3 : 2;
            }
            int iMin = Math.min(i - i5, iA0C);
            r2 = 1Rt.A02;
            1Rt r5 = 20Y.A0c(Fv7.A0X(r2, i4), false);
            C6597NNu c6597NNu = new C6597NNu(fbUserSession, r7, c2439Lc0, migColorScheme2, iMin, i3, i5, i4, z2, z3, zA1T);
            str = null;
            2IM r6 = new 2IM(r5, (2JS) null, (2JR) null, c6597NNu);
            List list = r1.A01;
            Fv4.A1E(r6, r1, (String) null, list);
            1Jx r8 = this.$itemVpvTracker;
            if (r8 != null) {
                Fv4.A1E(r8, r1, (String) null, list);
            }
        }
        if (!this.$atEnd && this.$inFeedInstantNux == null) {
            int iCh4 = this.$colorScheme.Ch4();
            int iA06 = 1xk.A06(iCh4, 153);
            int iA07 = 1xk.A06(iCh4, 38);
            int i6 = this.$tileLengthDp;
            C4629MXd c4629MXd = this.$ringController;
            1Rt r9 = 20Y.A0D(r2, this.$frontRotation);
            csz.A0h(c4629MXd);
            C3661Lwh c3661Lwh = new C3661Lwh();
            c3661Lwh.A00 = iA06;
            c3661Lwh.A03 = iA07;
            c3661Lwh.A01 = 5;
            c3661Lwh.A02 = i6;
            c3661Lwh.A05 = c4629MXd;
            c3661Lwh.A04 = r9;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r1.A00(c3661Lwh, str, 50);
        }
        Integer num = this.$flyingIndex;
        if (num != null) {
            if (num.intValue() < this.$data.A06.size()) {
                C2439Lc0 c2439Lc1 = this.$data;
                boolean z4 = this.$keepMediaExpandedForNux;
                boolean z5 = this.$isStackedInstantsLayoutEnabled;
                float f2 = this.$frontRotation;
                int i7 = this.$tileLengthDp;
                MigColorScheme migColorScheme3 = this.$colorScheme;
                1PX r11 = this.$flyOffsetX;
                1PX r12 = this.$flyAlpha;
                1PX r13 = this.$flyOffsetY;
                int iIntValue = num.intValue();
                String str2 = ((Lc5) c2439Lc1.A06.get(iIntValue)).A07;
                if (!z4 || !z5) {
                    f2 = C3583LvQ.A0l[iIntValue % 2];
                }
                r1.A00(new C3479Ltj(str, r11, r12, r13, migColorScheme3, str, str2, "close_friends_qs_flying", str, f2, 0.0f, 0.0f, 1.0f, i7, false), str, 100);
            }
        }
        return Unit.INSTANCE;
    }
}
