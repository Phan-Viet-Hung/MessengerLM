package com.facebook.quicksilver.toast;

import X.04M;
import X.0sS;
import X.18k;
import X.5Bx;
import X.AbstractC5252Mke;
import X.Vuz;
import X.fum;
import android.app.Activity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.quicksilver.toast.QuicksilverToastUtils$showCustomUpdateSentToast$1", f = "QuicksilverToastUtils.kt", l = {}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class QuicksilverToastUtils$showCustomUpdateSentToast$1 extends Vuz implements fum {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Runnable $ctaAction;
    public final /* synthetic */ String $ctaText;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $gameId;
    public final /* synthetic */ boolean $isE2ee;
    public final /* synthetic */ String $messageText;
    public final /* synthetic */ String $recipientPhotoUri;
    public final /* synthetic */ String $sessionId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuicksilverToastUtils$showCustomUpdateSentToast$1(Activity activity, FbUserSession fbUserSession, Runnable runnable, String str, String str2, String str3, String str4, String str5, 5Bx r10, boolean z) {
        super(2, r10);
        this.$fbUserSession = fbUserSession;
        this.$gameId = str;
        this.$sessionId = str2;
        this.$isE2ee = z;
        this.$activity = activity;
        this.$messageText = str3;
        this.$ctaText = str4;
        this.$ctaAction = runnable;
        this.$recipientPhotoUri = str5;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        FbUserSession fbUserSession = this.$fbUserSession;
        String str = this.$gameId;
        String str2 = this.$sessionId;
        boolean z = this.$isE2ee;
        return new QuicksilverToastUtils$showCustomUpdateSentToast$1(this.$activity, fbUserSession, this.$ctaAction, str, str2, this.$messageText, this.$ctaText, this.$recipientPhotoUri, r13, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw 18k.A0i();
        }
        04M.A01(obj);
        try {
            AbstractC5252Mke.A03(this.$fbUserSession, "custom_update_sent_toast_impression", this.$gameId, this.$sessionId, this.$isE2ee);
            AbstractC5252Mke.A01(this.$activity, this.$ctaAction, this.$messageText, this.$ctaText, this.$recipientPhotoUri);
        } catch (Exception e) {
            0sS.A0H("QuicksilverToastUtils", "Error showing custom update sent toast", e);
        }
        return Unit.INSTANCE;
    }
}
