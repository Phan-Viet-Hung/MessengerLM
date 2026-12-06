package X;

import android.os.Handler;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NLp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6541NLp extends Vuw implements Function0 {
    public final /* synthetic */ Zy3 $currentStory;
    public final /* synthetic */ 2Vu $frameLandedThisAttempt;
    public final /* synthetic */ 2Vu $frameWaitExpired;
    public final /* synthetic */ boolean $hasEnded;
    public final /* synthetic */ 2Vu $isCardVisible;
    public final /* synthetic */ boolean $isFeedVisible;
    public final /* synthetic */ Handler $mainHandler;
    public final /* synthetic */ Function1 $markStorySeen;
    public final /* synthetic */ String $playerKey;
    public final /* synthetic */ long $seenDwellMs;
    public final /* synthetic */ boolean $storyPaused;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6541NLp(Handler handler, 2Vu r3, 2Vu r4, 2Vu r5, Zy3 zy3, String str, Function1 function1, long j, boolean z, boolean z2, boolean z3) {
        super(0);
        this.$currentStory = zy3;
        this.$playerKey = str;
        this.$storyPaused = z;
        this.$isCardVisible = r3;
        this.$isFeedVisible = z2;
        this.$hasEnded = z3;
        this.$frameLandedThisAttempt = r4;
        this.$frameWaitExpired = r5;
        this.$mainHandler = handler;
        this.$seenDwellMs = j;
        this.$markStorySeen = function1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        String str;
        String str2;
        Zy3 zy3 = this.$currentStory;
        if (zy3 == null) {
            return null;
        }
        boolean z2 = (this.$playerKey == null || (((str = zy3.A0C) == null || str.length() == 0) && ((str2 = zy3.A0B) == null || str2.length() == 0))) ? false : true;
        boolean z3 = this.$storyPaused;
        boolean zA1X = 4HX.A1X(this.$isCardVisible);
        boolean z4 = this.$isFeedVisible;
        boolean z5 = this.$hasEnded;
        if (this.$playerKey != null) {
            z = 4HX.A1X(this.$frameLandedThisAttempt);
        }
        boolean zA1X2 = 4HX.A1X(this.$frameWaitExpired);
        if (z3 || !zA1X || !z4 || z5) {
            return null;
        }
        if (z2 && !z && !zA1X2) {
            return null;
        }
        NAA naa = new NAA(zy3, this.$markStorySeen);
        this.$mainHandler.postDelayed(naa, this.$seenDwellMs);
        return Fv3.A0K(new C6569NMr(this.$mainHandler, (Runnable) naa, 93));
    }
}
