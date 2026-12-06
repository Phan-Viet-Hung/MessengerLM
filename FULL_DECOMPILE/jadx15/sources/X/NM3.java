package X;

import android.animation.ValueAnimator;
import android.os.Handler;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NM3 extends Vuw implements Function0 {
    public final /* synthetic */ 2np $animatorRef;
    public final /* synthetic */ Zy3 $currentStory;
    public final /* synthetic */ 2Vu $frameLandedThisAttempt;
    public final /* synthetic */ 2Vu $frameWaitExpired;
    public final /* synthetic */ boolean $hasEnded;
    public final /* synthetic */ 2Vu $isCardVisible;
    public final /* synthetic */ boolean $isFeedVisible;
    public final /* synthetic */ Handler $mainHandler;
    public final /* synthetic */ Function1 $markStorySeen;
    public final /* synthetic */ 2Vu $playCount;
    public final /* synthetic */ UME $playbackAttempt;
    public final /* synthetic */ 2Vu $playedVideoDurationByPlayerKey;
    public final /* synthetic */ String $playerKey;
    public final /* synthetic */ 2Vu $progressController;
    public final /* synthetic */ int $progressStepPosition;
    public final /* synthetic */ 2np $storyFillRef;
    public final /* synthetic */ 2np $storyIdentityRef;
    public final /* synthetic */ boolean $storyPaused;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NM3(Handler handler, 2np r3, 2np r4, 2np r5, 2Vu r6, 2Vu r7, 2Vu r8, 2Vu r9, 2Vu r10, 2Vu r11, Zy3 zy3, UME ume, String str, Function1 function1, int i, boolean z, boolean z2, boolean z3) {
        super(0);
        this.$currentStory = zy3;
        this.$playerKey = str;
        this.$frameLandedThisAttempt = r6;
        this.$playedVideoDurationByPlayerKey = r7;
        this.$storyFillRef = r3;
        this.$storyIdentityRef = r4;
        this.$playbackAttempt = ume;
        this.$hasEnded = z;
        this.$progressController = r8;
        this.$progressStepPosition = i;
        this.$storyPaused = z2;
        this.$isCardVisible = r9;
        this.$isFeedVisible = z3;
        this.$markStorySeen = function1;
        this.$playCount = r10;
        this.$frameWaitExpired = r11;
        this.$mainHandler = handler;
        this.$animatorRef = r5;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:61:0x0128 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        int i;
        C6569NMr c6569NMrA03;
        long j;
        long j2;
        int iIntValue;
        String str;
        String str2;
        Zy3 zy3 = this.$currentStory;
        if (zy3 != null) {
            if (this.$playerKey != null) {
                z = 4HX.A1X(this.$frameLandedThisAttempt);
            }
            String str3 = this.$playerKey;
            Number numberA0m = str3 != null ? 18k.A0m(str3, (java.util.Map) this.$playedVideoDurationByPlayerKey.getValue()) : null;
            float fA06 = AbstractC1602L6v.A06(this.$storyFillRef);
            Object objA0u = Fv3.A0u(this.$storyIdentityRef);
            UME ume = this.$playbackAttempt;
            csz.A0q(ume, 2);
            if (!csz.areEqual(objA0u, ume)) {
                fA06 = 0.0f;
            }
            this.$storyIdentityRef.A03(this.$playbackAttempt);
            this.$storyFillRef.A03(Float.valueOf(fA06));
            boolean z2 = this.$hasEnded;
            C4352MLz c4352MLz = (C4352MLz) this.$progressController.getValue();
            int i2 = this.$progressStepPosition;
            C1684LAa c1684LAa = c4352MLz.A01;
            if (c1684LAa != null && 1Zw.A06(1Zw.A0G(c1684LAa.A04), i2) != c1684LAa.A03) {
                c1684LAa.A03 = i2;
                c1684LAa.invalidateSelf();
            }
            C4352MLz c4352MLz2 = (C4352MLz) this.$progressController.getValue();
            if (z2) {
                c4352MLz2.A00(1.0f);
            } else {
                c4352MLz2.A00(fA06);
                if (!this.$storyPaused && 4HX.A1X(this.$isCardVisible) && this.$isFeedVisible) {
                    if (fA06 >= 1.0f) {
                        this.$markStorySeen.invoke(zy3);
                        C6608NOf.A02(this.$playCount, 71);
                        return null;
                    }
                    if (this.$playerKey == null || (((str = zy3.A0C) == null || str.length() == 0) && ((str2 = zy3.A0B) == null || str2.length() == 0))) {
                        i = 5000;
                        if (z) {
                            Integer num = zy3.A03;
                            i = 5000;
                            if ((numberA0m == null && (iIntValue = numberA0m.intValue()) > 0) || (num != null && (iIntValue = num.intValue()) > 0)) {
                            }
                        }
                        j = i;
                        if (j < 1000) {
                            j = 1000;
                        }
                        j2 = (long) (j * (1.0f - fA06));
                        if (j2 < 100) {
                            j2 = 100;
                        }
                        ValueAnimator valueAnimatorA09 = AbstractC1601L6u.A09(new float[2], fA06, 1.0f, 1);
                        2Vu r6 = this.$progressController;
                        2np r15 = this.$storyFillRef;
                        Function1 function1 = this.$markStorySeen;
                        2Vu r1 = this.$playCount;
                        valueAnimatorA09.setDuration(j2);
                        AbstractC1601L6u.A1C(valueAnimatorA09);
                        valueAnimatorA09.addUpdateListener(new C5352Mmw(r15, r6, 1));
                        valueAnimatorA09.addListener(new Vyb(0, r15, r1, zy3, function1));
                        0Hq.A00(valueAnimatorA09);
                        this.$animatorRef.A03(valueAnimatorA09);
                        c6569NMrA03 = C6569NMr.A03(valueAnimatorA09, this.$animatorRef, 92);
                    } else if (z) {
                        Integer num2 = zy3.A03;
                        i = 5000;
                        i = numberA0m == null ? iIntValue : iIntValue;
                        j = i;
                        if (j < 1000) {
                            j = 1000;
                        }
                        j2 = (long) (j * (1.0f - fA06));
                        if (j2 < 100) {
                            j2 = 100;
                        }
                        ValueAnimator valueAnimatorA010 = AbstractC1601L6u.A09(new float[2], fA06, 1.0f, 1);
                        2Vu r7 = this.$progressController;
                        2np r16 = this.$storyFillRef;
                        Function1 function2 = this.$markStorySeen;
                        2Vu r2 = this.$playCount;
                        valueAnimatorA010.setDuration(j2);
                        AbstractC1601L6u.A1C(valueAnimatorA010);
                        valueAnimatorA010.addUpdateListener(new C5352Mmw(r16, r7, 1));
                        valueAnimatorA010.addListener(new Vyb(0, r16, r2, zy3, function2));
                        0Hq.A00(valueAnimatorA010);
                        this.$animatorRef.A03(valueAnimatorA010);
                        c6569NMrA03 = C6569NMr.A03(valueAnimatorA010, this.$animatorRef, 92);
                    } else if (4HX.A1X(this.$frameWaitExpired)) {
                        i = 5000;
                        if (z) {
                            Integer num3 = zy3.A03;
                            i = 5000;
                            if (numberA0m == null) {
                            }
                        }
                        j = i;
                        if (j < 1000) {
                            j = 1000;
                        }
                        j2 = (long) (j * (1.0f - fA06));
                        if (j2 < 100) {
                            j2 = 100;
                        }
                        ValueAnimator valueAnimatorA011 = AbstractC1601L6u.A09(new float[2], fA06, 1.0f, 1);
                        2Vu r8 = this.$progressController;
                        2np r17 = this.$storyFillRef;
                        Function1 function3 = this.$markStorySeen;
                        2Vu r3 = this.$playCount;
                        valueAnimatorA011.setDuration(j2);
                        AbstractC1601L6u.A1C(valueAnimatorA011);
                        valueAnimatorA011.addUpdateListener(new C5352Mmw(r17, r8, 1));
                        valueAnimatorA011.addListener(new Vyb(0, r17, r3, zy3, function3));
                        0Hq.A00(valueAnimatorA011);
                        this.$animatorRef.A03(valueAnimatorA011);
                        c6569NMrA03 = C6569NMr.A03(valueAnimatorA011, this.$animatorRef, 92);
                    } else {
                        N8S n8s = new N8S(this.$frameWaitExpired);
                        this.$mainHandler.postDelayed(n8s, 3000L);
                        c6569NMrA03 = new C6569NMr(this.$mainHandler, (Runnable) n8s, 91);
                    }
                    return Fv3.A0K(c6569NMrA03);
                }
            }
        }
        return null;
    }
}
