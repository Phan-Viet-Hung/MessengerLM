package X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPM extends Vuw implements fum {
    public final /* synthetic */ Integer $activeDotIndex;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ 62i $controller;
    public final /* synthetic */ 2np $displayedStatusId;
    public final /* synthetic */ C5525MrI $interactionLockListener;
    public final /* synthetic */ Function1 $isCardFocused;
    public final /* synthetic */ 2np $isDataBound;
    public final /* synthetic */ Function0 $isLocked;
    public final /* synthetic */ 2np $isUserDragging;
    public final /* synthetic */ List $items;
    public final /* synthetic */ Function0 $lockedTap;
    public final /* synthetic */ Function1 $onCardTap;
    public final /* synthetic */ Function0 $onDataBound;
    public final /* synthetic */ Function0 $onDragStarted;
    public final /* synthetic */ Function1 $onScrollSettled;
    public final /* synthetic */ String $profileImageUri = null;
    public final /* synthetic */ ConcurrentHashMap $scaleValues;
    public final /* synthetic */ WEv $snapHelper;
    public final /* synthetic */ 2np $tappedScrollTargetId;
    public final /* synthetic */ User $user;
    public final /* synthetic */ C3170Lok this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPM(2np r3, 2np r4, 2np r5, 2np r6, 62i r7, MigColorScheme migColorScheme, C5525MrI c5525MrI, WEv wEv, C3170Lok c3170Lok, User user, Integer num, List list, ConcurrentHashMap concurrentHashMap, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, Function1 function5, Function1 function6) {
        super(2);
        this.$items = list;
        this.$isLocked = function0;
        this.$isDataBound = r3;
        this.$isUserDragging = r4;
        this.$tappedScrollTargetId = r5;
        this.$displayedStatusId = r6;
        this.$controller = r7;
        this.$onDragStarted = function1;
        this.$onScrollSettled = function4;
        this.$snapHelper = wEv;
        this.$interactionLockListener = c5525MrI;
        this.$onDataBound = function2;
        this.this$0 = c3170Lok;
        this.$colorScheme = migColorScheme;
        this.$user = user;
        this.$onCardTap = function5;
        this.$isCardFocused = function6;
        this.$lockedTap = function3;
        this.$scaleValues = concurrentHashMap;
        this.$activeDotIndex = num;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0027 A[PHI: r22
      0x0027: PHI (r22v3 java.lang.Integer) = (r22v1 java.lang.Integer), (r22v1 java.lang.Integer), (r22v0 java.lang.Integer) binds: [B:13:0x00fb, B:15:0x010c, B:5:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int iA02;
        2tQ r12 = (2tQ) obj;
        long j = ((2Zc) obj2).A00;
        csz.A0q(r12, 0);
        int iA01 = 2Zc.A01(j);
        Integer numValueOf = Integer.valueOf(iA01);
        if (this.$items.size() == 1 && 2Zc.A07(j)) {
            iA02 = 0;
        } else {
            numValueOf = null;
            if (2Zc.A07(j)) {
                long j2 = MW9.A00;
                iA02 = (iA01 - Dhg.A02(Fv8.A00(r12), 264.0f)) / 2;
                if (iA02 < 0) {
                    iA02 = 0;
                }
            } else {
                iA02 = 0;
            }
        }
        20X r10 = 1Rt.A02;
        1Rt r9 = 2H1.A09(r10, MW9.A06);
        L7B l7bA06 = L7B.A06(101);
        Object[] objArrA1Y = 001.A1Y(iA02);
        2np r6 = this.$isDataBound;
        2np r5 = this.$isUserDragging;
        2np r4 = this.$tappedScrollTargetId;
        List list = this.$items;
        C5929Mxq c5929Mxq = new C5929Mxq(r6, r5, r4, this.$displayedStatusId, this.$controller, list);
        8fz r7 = 8fz.A04;
        1Rt r14 = Fv8.A0X(r9, r7, c5929Mxq, objArrA1Y, l7bA06);
        if (list.size() >= 2) {
            Context context = ((2Gk) r12).A0D.A0B;
            int iA03 = Dhg.A02(18m.A00(context), 300.0f);
            int iA04 = Dhg.A02(18m.A00(context), 200.0f);
            L7B l7bA07 = L7B.A06(100);
            Integer numValueOf2 = Integer.valueOf(iA03);
            Integer numValueOf3 = Integer.valueOf(iA04);
            Function0 function0 = this.$isLocked;
            r14 = Fv8.A0X(r14, r7, new Y4f(function0, iA03, iA04), new Object[]{numValueOf2, numValueOf3, function0}, l7bA07);
        }
        List list2 = this.$items;
        62i r0 = this.$controller;
        Function0 function1 = this.$onDragStarted;
        Function1 function2 = this.$onScrollSettled;
        WEv wEv = this.$snapHelper;
        C5525MrI c5525MrI = this.$interactionLockListener;
        Function0 function3 = this.$onDataBound;
        C3170Lok c3170Lok = this.this$0;
        MigColorScheme migColorScheme = this.$colorScheme;
        User user = this.$user;
        String str = this.$profileImageUri;
        Function1 function4 = this.$onCardTap;
        Function1 function5 = this.$isCardFocused;
        Function0 function6 = this.$isLocked;
        Function0 function7 = this.$lockedTap;
        return new 2IM(r10, (2JS) null, (2JR) null, new NOB(r14, r12, r0, migColorScheme, c5525MrI, wEv, c3170Lok, user, numValueOf, this.$activeDotIndex, str, list2, this.$scaleValues, function1, function3, function6, function7, function2, function4, function5, iA02));
    }
}
