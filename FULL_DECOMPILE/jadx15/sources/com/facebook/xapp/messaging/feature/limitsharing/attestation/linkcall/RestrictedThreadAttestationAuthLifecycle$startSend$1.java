package com.facebook.xapp.messaging.feature.limitsharing.attestation.linkcall;

import X.04M;
import X.18k;
import X.1HI;
import X.5Bx;
import X.7Bq;
import X.Hqb;
import X.Kf7;
import X.Vuz;
import X.fum;
import X.gZ8;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.xapp.messaging.feature.limitsharing.attestation.linkcall.RestrictedThreadAttestationAuthLifecycle$startSend$1", f = "RestrictedThreadAttestationAuthLifecycle.kt", l = {254}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class RestrictedThreadAttestationAuthLifecycle$startSend$1 extends Vuz implements fum {
    public final /* synthetic */ int $generation;
    public final /* synthetic */ FbUserSession $session;
    public final /* synthetic */ gZ8 $trigger;
    public int label;
    public final /* synthetic */ RestrictedThreadAttestationAuthLifecycle this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestrictedThreadAttestationAuthLifecycle$startSend$1(FbUserSession fbUserSession, RestrictedThreadAttestationAuthLifecycle restrictedThreadAttestationAuthLifecycle, gZ8 gz8, 5Bx r5, int i) {
        super(2, r5);
        this.$trigger = gz8;
        this.this$0 = restrictedThreadAttestationAuthLifecycle;
        this.$session = fbUserSession;
        this.$generation = i;
    }

    public final 5Bx create(Object obj, 5Bx r8) {
        gZ8 gz8 = this.$trigger;
        return new RestrictedThreadAttestationAuthLifecycle$startSend$1(this.$session, this.this$0, gz8, r8, this.$generation);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        1HI r5 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(obj);
            RestrictedThreadAttestationLinkRetry restrictedThreadAttestationLinkRetry = RestrictedThreadAttestationLinkRetry.A00;
            gZ8 gz8 = this.$trigger;
            RestrictedThreadAttestationAuthLifecycle restrictedThreadAttestationAuthLifecycle = this.this$0;
            FbUserSession fbUserSession = this.$session;
            Hqb hqb = new Hqb(this.$generation, 9, fbUserSession, restrictedThreadAttestationAuthLifecycle);
            Kf7 kf7 = new Kf7(restrictedThreadAttestationAuthLifecycle, (5Bx) null, fbUserSession, 43);
            this.label = 1;
            if (restrictedThreadAttestationLinkRetry.A01(gz8, 7Bq.A00(361), this, hqb, kf7) == r5) {
                return r5;
            }
        } else {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }
}
