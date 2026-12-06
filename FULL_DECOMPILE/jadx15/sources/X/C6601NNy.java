package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6601NNy extends Vuw implements Function1 {
    public final /* synthetic */ boolean $areVideoPlaybackOptimizationsEnabled;
    public final /* synthetic */ 2Vu $focalItemKey;
    public final /* synthetic */ 2Vu $hasScrolled;
    public final /* synthetic */ boolean $isRevealScrollBindingFixEnabled;
    public final /* synthetic */ List $items;
    public final /* synthetic */ 62i $lazyCollectionController;
    public final /* synthetic */ 2np $pendingRevealScrollTarget;
    public final /* synthetic */ 2np $pendingRowAdvanceTarget;
    public final /* synthetic */ 2Vu $playbackItemKey;
    public final /* synthetic */ 2Vu $revealScrollTarget;
    public final /* synthetic */ XfU $scrollPerf;
    public final /* synthetic */ Xzu $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6601NNy(2np r2, 2np r3, 2Vu r4, 2Vu r5, 2Vu r6, 2Vu r7, 62i r8, Xzu xzu, XfU xfU, List list, boolean z, boolean z2) {
        super(1);
        this.$isRevealScrollBindingFixEnabled = z;
        this.$pendingRevealScrollTarget = r2;
        this.$revealScrollTarget = r4;
        this.$items = list;
        this.$state = xzu;
        this.$pendingRowAdvanceTarget = r3;
        this.$scrollPerf = xfU;
        this.$lazyCollectionController = r8;
        this.$focalItemKey = r5;
        this.$areVideoPlaybackOptimizationsEnabled = z2;
        this.$playbackItemKey = r6;
        this.$hasScrolled = r7;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:36:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:22:0x0040->B:37:?, LOOP_END, SYNTHETIC] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        List list;
        Iterator it;
        XfU xfU;
        String str = (String) (this.$isRevealScrollBindingFixEnabled ? Fv3.A0u(this.$pendingRevealScrollTarget) : this.$revealScrollTarget.getValue());
        if (str != null) {
            if (!this.$isRevealScrollBindingFixEnabled) {
                list = this.$items;
                if ((list instanceof Collection) || !list.isEmpty()) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        if (str.equals(((Ulg) it.next()).A0B())) {
                            this.$pendingRevealScrollTarget.A03((Object) null);
                            this.$pendingRowAdvanceTarget.A03((Object) null);
                            xfU = this.$scrollPerf;
                            if (xfU != null) {
                                xfU.A06();
                            }
                            this.$lazyCollectionController.A05(0Rv.A0Y, str, 0);
                            NOJ.A00(this.$focalItemKey, str, 3);
                            if (this.$areVideoPlaybackOptimizationsEnabled) {
                                NOJ.A00(this.$playbackItemKey, str, 4);
                            }
                            C6608NOf.A02(this.$hasScrolled, 54);
                            C6608NOf.A02(this.$revealScrollTarget, 55);
                            break;
                        }
                    }
                }
            } else if (csz.areEqual(obj, this.$items)) {
                List list2 = this.$items;
                WUn wUn = (WUn) this.$state.A0D.getValue();
                if (list2 == (wUn != null ? wUn.A0C : null)) {
                    list = this.$items;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (str.equals(((Ulg) it.next()).A0B())) {
                                this.$pendingRevealScrollTarget.A03((Object) null);
                                this.$pendingRowAdvanceTarget.A03((Object) null);
                                xfU = this.$scrollPerf;
                                if (xfU != null) {
                                    xfU.A06();
                                }
                                this.$lazyCollectionController.A05(0Rv.A0Y, str, 0);
                                NOJ.A00(this.$focalItemKey, str, 3);
                                if (this.$areVideoPlaybackOptimizationsEnabled) {
                                    NOJ.A00(this.$playbackItemKey, str, 4);
                                }
                                C6608NOf.A02(this.$hasScrolled, 54);
                                C6608NOf.A02(this.$revealScrollTarget, 55);
                                break;
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (str.equals(((Ulg) it.next()).A0B())) {
                                this.$pendingRevealScrollTarget.A03((Object) null);
                                this.$pendingRowAdvanceTarget.A03((Object) null);
                                xfU = this.$scrollPerf;
                                if (xfU != null) {
                                    xfU.A06();
                                }
                                this.$lazyCollectionController.A05(0Rv.A0Y, str, 0);
                                NOJ.A00(this.$focalItemKey, str, 3);
                                if (this.$areVideoPlaybackOptimizationsEnabled) {
                                    NOJ.A00(this.$playbackItemKey, str, 4);
                                }
                                C6608NOf.A02(this.$hasScrolled, 54);
                                C6608NOf.A02(this.$revealScrollTarget, 55);
                                break;
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
