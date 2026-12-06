package X;

import android.os.SystemClock;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NM7 extends Vuw implements Function0 {
    public final /* synthetic */ String $activeStatusElementId;
    public final /* synthetic */ List $colorList;
    public final /* synthetic */ 2Vu $displayedColorList;
    public final /* synthetic */ int $elementCount;
    public final /* synthetic */ List $emojis;
    public final /* synthetic */ 1PX $haloAlpha;
    public final /* synthetic */ 1PX $haloScale;
    public final /* synthetic */ boolean $haloShouldBeVisible;
    public final /* synthetic */ 2np $haloViewRef;
    public final /* synthetic */ 2Vu $isBloomAnimating;
    public final /* synthetic */ boolean $isBloomEnabled;
    public final /* synthetic */ 2np $lastBloomStartTimeRef;
    public final /* synthetic */ 1PX $oldLayerAlpha;
    public final /* synthetic */ 2np $pendingDualLayerBloomRef;
    public final /* synthetic */ 2np $prevActiveStatusElementIdRef;
    public final /* synthetic */ 2np $prevColorsForBloomRef;
    public final /* synthetic */ 2np $prevElementCountRef;
    public final /* synthetic */ 2np $prevEmojisRef;
    public final /* synthetic */ 2np $prevVisibleRef;
    public final /* synthetic */ 2np $runningBloomAnimator;
    public final /* synthetic */ 2Vu $transitionOverlayColors;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NM7(1PX r2, 1PX r3, 1PX r4, 2np r5, 2np r6, 2np r7, 2np r8, 2np r9, 2np r10, 2np r11, 2np r12, 2np r13, 2Vu r14, 2Vu r15, 2Vu r16, String str, List list, List list2, int i, boolean z, boolean z2) {
        super(0);
        this.$prevVisibleRef = r5;
        this.$haloShouldBeVisible = z;
        this.$prevColorsForBloomRef = r6;
        this.$colorList = list;
        this.$prevElementCountRef = r7;
        this.$elementCount = i;
        this.$prevEmojisRef = r8;
        this.$emojis = list2;
        this.$prevActiveStatusElementIdRef = r9;
        this.$activeStatusElementId = str;
        this.$isBloomEnabled = z2;
        this.$haloViewRef = r10;
        this.$runningBloomAnimator = r11;
        this.$lastBloomStartTimeRef = r12;
        this.$haloScale = r2;
        this.$haloAlpha = r3;
        this.$oldLayerAlpha = r4;
        this.$pendingDualLayerBloomRef = r13;
        this.$transitionOverlayColors = r14;
        this.$isBloomAnimating = r15;
        this.$displayedColorList = r16;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        2Vu r3;
        cug cueVar;
        int i;
        2np r4;
        boolean zA1a = Fv7.A1a(this.$prevVisibleRef);
        2np r5 = this.$prevColorsForBloomRef;
        List list = this.$colorList;
        int i2 = this.$elementCount;
        2np r6 = this.$prevElementCountRef;
        List list2 = this.$emojis;
        boolean zA01 = AbstractC5194MjW.A01(r5, r6, this.$prevEmojisRef, this.$prevActiveStatusElementIdRef, this.$prevVisibleRef, this.$activeStatusElementId, list, list2, i2, this.$haloShouldBeVisible, this.$isBloomEnabled);
        AbstractC1601L6u.A1Q(this.$prevVisibleRef, this.$haloShouldBeVisible);
        this.$prevColorsForBloomRef.A03(this.$colorList);
        AbstractC1600L6t.A1T(this.$prevElementCountRef, this.$elementCount);
        this.$prevEmojisRef.A03(this.$emojis);
        this.$prevActiveStatusElementIdRef.A03(this.$activeStatusElementId);
        C6559NMh c6559NMhA02 = C6559NMh.A02(this.$haloViewRef, 44);
        if (this.$isBloomEnabled) {
            if (zA01) {
                if (zA1a) {
                    2Vu r8 = this.$transitionOverlayColors;
                    r4 = this.$lastBloomStartTimeRef;
                    2Vu r7 = this.$displayedColorList;
                    2np r12 = this.$runningBloomAnimator;
                    1PX r9 = this.$oldLayerAlpha;
                    1PX r11 = this.$haloScale;
                    1PX r10 = this.$haloAlpha;
                    2np r13 = this.$pendingDualLayerBloomRef;
                    2Vu r14 = this.$isBloomAnimating;
                    List list3 = this.$colorList;
                    boolean zA1T = 001.A1T(r8.getValue());
                    if (SystemClock.uptimeMillis() - 001.A04(Fv3.A0u(r4)) < 600) {
                        r7.A04(new cue(list3, 113));
                    } else {
                        Dhj.A14(r12);
                        r12.A00();
                        if (zA1T) {
                            Fv4.A1G(r11, 0.5813953f);
                            Fv4.A1G(r10, 0.0f);
                        } else {
                            Collection collection = (Collection) r7.getValue();
                            if (collection.isEmpty()) {
                                collection = list3;
                            }
                            Fv4.A1G(r9, 1.0f);
                            r8.A04(new cue(collection, 114));
                        }
                        r7.A04(new cue(list3, 115));
                        r13.A01();
                        if (!4HX.A1X(r14)) {
                            AbstractC1603L6w.A1M(r14, 111);
                        }
                        r4.A03(Long.valueOf(SystemClock.uptimeMillis()));
                    }
                } else {
                    2Vu r15 = this.$displayedColorList;
                    r4 = this.$lastBloomStartTimeRef;
                    2Vu r16 = this.$isBloomAnimating;
                    2np r17 = this.$runningBloomAnimator;
                    1PX r18 = this.$haloScale;
                    1PX r19 = this.$haloAlpha;
                    r15.A04(new cue(this.$colorList, 116));
                    if (SystemClock.uptimeMillis() - 001.A04(Fv3.A0u(r4)) >= 600) {
                        if (!4HX.A1X(r16)) {
                            AbstractC1603L6w.A1M(r16, 112);
                        }
                        Dhj.A14(r17);
                        r17.A03(AbstractC5194MjW.A00(r18, r19, null, c6559NMhA02, new cuO(r16, r17, 121)));
                        r4.A03(Long.valueOf(SystemClock.uptimeMillis()));
                    }
                }
            } else if (this.$haloShouldBeVisible) {
                r3 = this.$displayedColorList;
                List list4 = this.$colorList;
                if (!csz.areEqual(r3.getValue(), list4)) {
                    cueVar = new cue(list4, 117);
                    r3.A04(cueVar);
                }
            } else {
                2np r20 = this.$runningBloomAnimator;
                2np r21 = this.$lastBloomStartTimeRef;
                1PX r22 = this.$haloScale;
                1PX r23 = this.$haloAlpha;
                1PX r24 = this.$oldLayerAlpha;
                2np r25 = this.$pendingDualLayerBloomRef;
                2Vu r2 = this.$isBloomAnimating;
                2Vu r1 = this.$transitionOverlayColors;
                r3 = this.$displayedColorList;
                Dhj.A14(r20);
                r20.A00();
                r21.A03(18m.A0b());
                Fv4.A1G(r22, 0.5813953f);
                Float fA0i = ANR.A0i();
                r23.A00(fA0i);
                r24.A00(fA0i);
                r25.A02();
                if (4HX.A1X(r2)) {
                    AbstractC1603L6w.A1M(r2, 106);
                }
                if (r1.getValue() != null) {
                    AbstractC1603L6w.A1M(r1, 107);
                }
                if (!18k.A1X(r3.getValue())) {
                    cueVar = new cug(108);
                    r3.A04(cueVar);
                }
            }
            i = 41;
        } else {
            2np r26 = this.$runningBloomAnimator;
            2np r27 = this.$lastBloomStartTimeRef;
            1PX r28 = this.$haloScale;
            1PX r29 = this.$haloAlpha;
            1PX r30 = this.$oldLayerAlpha;
            2np r31 = this.$pendingDualLayerBloomRef;
            2Vu r32 = this.$transitionOverlayColors;
            2Vu r33 = this.$isBloomAnimating;
            Dhj.A14(r26);
            r26.A00();
            r27.A03(18m.A0b());
            Float fA0d = 7Bs.A0d();
            r28.A00(fA0d);
            r29.A00(fA0d);
            Fv4.A1G(r30, 0.0f);
            r31.A02();
            if (r32.getValue() != null) {
                AbstractC1603L6w.A1M(r32, 109);
            }
            if (4HX.A1X(r33)) {
                AbstractC1603L6w.A1M(r33, 110);
            }
            i = 40;
        }
        return Fv3.A0K(new ctM(i));
    }
}
