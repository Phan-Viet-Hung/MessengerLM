package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOB extends Vuw implements Function1 {
    public final /* synthetic */ Integer $activeDotIndex;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ 62i $controller;
    public final /* synthetic */ int $edgePaddingPx;
    public final /* synthetic */ Integer $fullWidthPx;
    public final /* synthetic */ C5525MrI $interactionLockListener;
    public final /* synthetic */ Function1 $isCardFocused;
    public final /* synthetic */ Function0 $isLocked;
    public final /* synthetic */ List $items;
    public final /* synthetic */ 1Rt $listStyle;
    public final /* synthetic */ Function0 $lockedTap;
    public final /* synthetic */ Function1 $onCardTap;
    public final /* synthetic */ Function0 $onDataBound;
    public final /* synthetic */ Function0 $onDragStarted;
    public final /* synthetic */ Function1 $onScrollSettled;
    public final /* synthetic */ String $profileImageUri;
    public final /* synthetic */ ConcurrentHashMap $scaleValues;
    public final /* synthetic */ WEv $snapHelper;
    public final /* synthetic */ 2tQ $this_RenderWithConstraints;
    public final /* synthetic */ User $user;
    public final /* synthetic */ C3170Lok this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOB(1Rt r2, 2tQ r3, 62i r4, MigColorScheme migColorScheme, C5525MrI c5525MrI, WEv wEv, C3170Lok c3170Lok, User user, Integer num, Integer num2, String str, List list, ConcurrentHashMap concurrentHashMap, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, Function1 function5, Function1 function6, int i) {
        super(1);
        this.$edgePaddingPx = i;
        this.$items = list;
        this.$controller = r4;
        this.$onDragStarted = function0;
        this.$onScrollSettled = function4;
        this.$snapHelper = wEv;
        this.$interactionLockListener = c5525MrI;
        this.$listStyle = r2;
        this.$onDataBound = function1;
        this.this$0 = c3170Lok;
        this.$colorScheme = migColorScheme;
        this.$user = user;
        this.$profileImageUri = str;
        this.$onCardTap = function5;
        this.$isCardFocused = function6;
        this.$isLocked = function2;
        this.$lockedTap = function3;
        this.$fullWidthPx = num;
        this.$this_RenderWithConstraints = r3;
        this.$scaleValues = concurrentHashMap;
        this.$activeDotIndex = num2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        2J3 r3 = (2J3) obj;
        csz.A0q(r3, 0);
        long jA06 = Fv5.A06(this.$edgePaddingPx);
        List list = this.$items;
        62i r6 = this.$controller;
        Function0 function0 = this.$onDragStarted;
        Function1 function1 = this.$onScrollSettled;
        Fv6.A1X(list, r6, function0);
        csz.A0q(function1, 3);
        LEE lee = new LEE();
        lee.A01 = list;
        lee.A00 = r6;
        lee.A02 = function0;
        lee.A03 = function1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        WEv wEv = this.$snapHelper;
        1S9 r30 = 1S9.A06(jA06);
        1S9 r31 = 1S9.A06(jA06);
        C5525MrI c5525MrI = this.$interactionLockListener;
        1Rt r0 = this.$listStyle;
        Function0 function2 = this.$onDataBound;
        62i r1 = this.$controller;
        List list2 = this.$items;
        C3170Lok c3170Lok = this.this$0;
        MigColorScheme migColorScheme = this.$colorScheme;
        User user = this.$user;
        String str = this.$profileImageUri;
        Function1 function3 = this.$onCardTap;
        Function1 function4 = this.$isCardFocused;
        Function0 function5 = this.$isLocked;
        Function0 function6 = this.$lockedTap;
        Integer num = this.$fullWidthPx;
        2tQ r4 = this.$this_RenderWithConstraints;
        ConcurrentHashMap concurrentHashMap = this.$scaleValues;
        long jA07 = ANS.A07();
        2As r22 = 2As.A04;
        6C6 r18 = 8et.A0U;
        1PS r7 = r3.A00;
        04s r8 = r7.A03.A01;
        XTE xte = r8.A06;
        boolean z = r8.A0O;
        boolean z2 = r8.A0g;
        Integer num2 = 0Rv.A00;
        8el r27 = new 8el();
        C6634NPf c6634NPf = new C6634NPf(function4, function5, num, list2, c3170Lok, function6, migColorScheme, concurrentHashMap, function3, r4, user, str, 0);
        csz.A0q(list2, 0);
        8em r10 = new 8em(r7);
        int i = 0;
        for (Object obj2 : list2) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            Integer numValueOf = Integer.valueOf(i);
            C2451LcI c2451LcI = (C2451LcI) obj2;
            csz.A0q(c2451LcI, 1);
            8el.A04(r27, 0SF.A0b("status_carousel_slot_", c2451LcI.A02), new NMO(i, 4, obj2, c6634NPf, r10), new Object[]{c2451LcI, Integer.valueOf(numValueOf.intValue()), 7Bs.A0i(list2), c3170Lok.A01, migColorScheme, user, str, Boolean.valueOf(c3170Lok.A0D), Float.valueOf(c3170Lok.A00), Boolean.valueOf(c3170Lok.A0E), function3, function4, c3170Lok.A0A, c3170Lok.A0B, c3170Lok.A08, c3170Lok.A09, c3170Lok.A03, function5, function6, Dhh.A0Y(c2451LcI.A02, c3170Lok.A05), num}, -1.0f, false);
            i = i2;
        }
        8er r2 = new 8er(r18, (6CF) null, c5525MrI, lee, (2Cj) null, r0, (2rI) null, (5pK) null, 9Pv.A04(wEv, r7, xte, r22, 2147483646, AbstractC1600L6t.A08(r7.A0E, 1, jA07), z, z2), r27, r1, (9Ua) null, r30, r31, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, function2, (1X4) null, (1X4) null, true, true, true, true, false);
        List list3 = r3.A01;
        Fv4.A1E(r2, r3, (String) null, list3);
        1Rt r12 = 2H1.A09(2QL.A0L(1Rt.A02, 1S9.A06(jA07), 1S9.A06(jA07), 1S9.A06(MW9.A03)), MW9.A04);
        2JR r19 = 2JR.A03;
        Integer num3 = this.$activeDotIndex;
        List list4 = this.$items;
        ArrayList arrayListA0z = 001.A0z();
        if (num3 != null) {
            int iIntValue = num3.intValue();
            int size = list4.size();
            Integer num4 = 0Rv.A0C;
            EnumC4153MDw enumC4153MDw = EnumC4153MDw.A03;
            LH9 lh9 = new LH9("FDSPaginationDots");
            lh9.A01 = size;
            lh9.A00 = iIntValue;
            lh9.A03 = num4;
            lh9.A02 = enumC4153MDw;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(lh9);
        }
        Fv4.A1E(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r19, (5tT) null, (String) null, arrayListA0z, false), r3, (String) null, list3);
        return Unit.INSTANCE;
    }
}
