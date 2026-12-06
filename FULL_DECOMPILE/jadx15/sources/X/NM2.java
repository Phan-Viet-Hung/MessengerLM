package X;

import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NM2 extends Vuw implements Function0 {
    public final /* synthetic */ String $activeStatusElementId;
    public final /* synthetic */ List $colorList;
    public final /* synthetic */ int $elementCount;
    public final /* synthetic */ List $emojis;
    public final /* synthetic */ boolean $haloShouldBeVisible;
    public final /* synthetic */ 2Vu $isBloomAnimating;
    public final /* synthetic */ boolean $isBloomEnabled;
    public final /* synthetic */ 1PX $newGradientAlpha;
    public final /* synthetic */ 1PX $oldGradientAlpha;
    public final /* synthetic */ 2np $prevActiveStatusElementIdRef;
    public final /* synthetic */ 2np $prevColorsForBloomRef;
    public final /* synthetic */ MKC $prevColorsHolder;
    public final /* synthetic */ 2np $prevElementCountRef;
    public final /* synthetic */ 2np $prevEmojisRef;
    public final /* synthetic */ 2np $prevVisibleRef;
    public final /* synthetic */ List $previousCrossfadeColors;
    public final /* synthetic */ boolean $shouldAnimateColorTransition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NM2(1PX r2, 1PX r3, 2np r4, 2np r5, 2np r6, 2np r7, 2np r8, 2Vu r9, MKC mkc, String str, List list, List list2, List list3, int i, boolean z, boolean z2, boolean z3) {
        super(0);
        this.$isBloomAnimating = r9;
        this.$shouldAnimateColorTransition = z;
        this.$previousCrossfadeColors = list;
        this.$colorList = list2;
        this.$oldGradientAlpha = r2;
        this.$newGradientAlpha = r3;
        this.$prevColorsHolder = mkc;
        this.$prevColorsForBloomRef = r4;
        this.$elementCount = i;
        this.$prevElementCountRef = r5;
        this.$emojis = list3;
        this.$prevEmojisRef = r6;
        this.$activeStatusElementId = str;
        this.$prevActiveStatusElementIdRef = r7;
        this.$prevVisibleRef = r8;
        this.$haloShouldBeVisible = z2;
        this.$isBloomEnabled = z3;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0026  */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        Function0 function0A06;
        if (!4HX.A1X(this.$isBloomAnimating)) {
            2np r3 = this.$prevColorsForBloomRef;
            List list = this.$colorList;
            int i = this.$elementCount;
            z = AbstractC5194MjW.A01(r3, this.$prevElementCountRef, this.$prevEmojisRef, this.$prevActiveStatusElementIdRef, this.$prevVisibleRef, this.$activeStatusElementId, list, this.$emojis, i, this.$haloShouldBeVisible, this.$isBloomEnabled);
        }
        if (z || !this.$shouldAnimateColorTransition || csz.areEqual(this.$previousCrossfadeColors, this.$colorList) || this.$colorList.isEmpty()) {
            Fv4.A1G(this.$oldGradientAlpha, 0.0f);
            Fv4.A1G(this.$newGradientAlpha, 1.0f);
            if (z) {
                MKC mkc = this.$prevColorsHolder;
                List list2 = this.$colorList;
                csz.A0q(list2, 0);
                mkc.A01 = list2;
            }
            function0A06 = L7B.A06(10);
        } else {
            Fv4.A1G(this.$oldGradientAlpha, 1.0f);
            Fv4.A1G(this.$newGradientAlpha, 0.0f);
            HHR hhr = new HHR(new Hnn[]{B3Y.A01(new AccelerateDecelerateInterpolator(), this.$oldGradientAlpha, 0.0f, 300L), B3Y.A01(new AccelerateDecelerateInterpolator(), this.$newGradientAlpha, 1.0f, 300L)});
            hhr.start();
            function0A06 = C6559NMh.A02(hhr, 43);
        }
        return Fv3.A0K(function0A06);
    }
}
