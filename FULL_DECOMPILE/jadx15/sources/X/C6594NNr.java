package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6594NNr extends Vuw implements Function1 {
    public final /* synthetic */ boolean $isTabItems;
    public final /* synthetic */ 1kA $logger;
    public final /* synthetic */ 2Vu $reactionAvailable;
    public final /* synthetic */ 9A6 $selectedTabBackground;
    public final /* synthetic */ fum $stateListDrawableFactory;
    public final /* synthetic */ 4MF $themeUtil;
    public final /* synthetic */ 9A6 $unselectedTabBackground;
    public final /* synthetic */ boolean $useStateListDrawable;
    public final /* synthetic */ C3622Lw3 this$0;
    public final /* synthetic */ boolean $isLinkItems = false;
    public final /* synthetic */ 9A6 $linkBackground = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6594NNr(4MF r3, 1kA r4, C3622Lw3 c3622Lw3, 2Vu r6, 9A6 r7, 9A6 r8, fum fumVar, boolean z, boolean z2) {
        super(1);
        this.this$0 = c3622Lw3;
        this.$themeUtil = r3;
        this.$isTabItems = z;
        this.$selectedTabBackground = r7;
        this.$unselectedTabBackground = r8;
        this.$reactionAvailable = r6;
        this.$logger = r4;
        this.$useStateListDrawable = z2;
        this.$stateListDrawableFactory = fumVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        65P r8 = (65P) obj;
        csz.A0q(r8, 0);
        long jA0G = AbstractC1602L6v.A0G(this.$themeUtil, 69D.A0e);
        boolean z = this.$isTabItems;
        9A6 r7 = this.$selectedTabBackground;
        9A6 r6 = this.$unselectedTabBackground;
        C3622Lw3 c3622Lw3 = this.this$0;
        boolean z2 = this.$isLinkItems;
        9A6 r10 = this.$linkBackground;
        2Vu r2 = this.$reactionAvailable;
        4MF r3 = this.$themeUtil;
        1kA r15 = this.$logger;
        boolean z3 = this.$useStateListDrawable;
        fum fumVar = this.$stateListDrawableFactory;
        20X r4 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new 2JV(2H1.A0E(r4, jA0G), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        if (z && r7 != null && r6 != null) {
            LI3 li3 = (LI3) c3622Lw3.A00;
            List list = li3.A01;
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                C2397LbK c2397LbK = (C2397LbK) obj2;
                boolean zA0q = 002.A0q(i, li3.A00);
                9A6 r24 = r6;
                if (zA0q) {
                    r24 = r7;
                }
                1Jx r9 = C3622Lw3.A06(r3, r15, c2397LbK, c3622Lw3, r8, r2, r24, fumVar, i, list.size(), zA0q, z3, 002.A0p(i));
                if (r9 != null) {
                    arrayListA0z.add(r9);
                }
                i = i2;
            }
        } else if (z2 && r10 != null) {
            throw 001.A0U("getLinks");
        }
        arrayListA0z.add(new 2JV(2H1.A0E(r4, jA0G), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        return new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
