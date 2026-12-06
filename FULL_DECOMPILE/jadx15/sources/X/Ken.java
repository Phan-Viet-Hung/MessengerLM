package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import com.facebook.messaging.muteng.scheduler.DefaultMutationEngineScheduler;
import com.facebook.xapp.messaging.feature.limitsharing.attestation.linkcall.RestrictedThreadAttestationLinkRetry;
import com.facebook.xapp.messaging.feature.limitsharing.attestation.linkcall.RestrictedThreadAttestationMintObserver;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ken extends Vuz implements fum {
    public final int $t = 0;
    public int A00;
    public long A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ken(FbUserSession fbUserSession, RestrictedThreadAttestationMintObserver restrictedThreadAttestationMintObserver, 5Bx r4, long j) {
        super(2, r4);
        this.A03 = restrictedThreadAttestationMintObserver;
        this.A02 = fbUserSession;
        this.A01 = j;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        if (this.$t == 0) {
            return new Ken((9ef) this.A02, (DefaultMutationEngineScheduler) this.A03, r10);
        }
        return new Ken((FbUserSession) this.A02, (RestrictedThreadAttestationMintObserver) this.A03, r10, this.A01);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0075 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        1HI r2;
        long j;
        Object objA02;
        if (this.$t != 0) {
            r2 = 1HI.A02;
            int i = this.A00;
            if (i != 0) {
                if (i != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            } else {
                04M.A01(obj);
                RestrictedThreadAttestationLinkRetry restrictedThreadAttestationLinkRetry = RestrictedThreadAttestationLinkRetry.A00;
                gZ8 gz8 = gZ8.A05;
                Object obj2 = this.A03;
                Object obj3 = this.A02;
                VbY vbY = new VbY(3, this.A01, obj3, obj2);
                Kf7 kf7 = new Kf7(obj2, (5Bx) null, obj3, 44);
                this.A00 = 1;
                objA02 = restrictedThreadAttestationLinkRetry.A01(gz8, "RestrictedThreadAttestationMintObserver", this, vbY, kf7);
                if (objA02 == r2) {
                    return r2;
                }
            }
        } else {
            r2 = 1HI.A02;
            int i2 = this.A00;
            if (i2 == 0) {
                04M.A01(obj);
                j = 1 << ((9ef) this.A02).A00;
                this.A01 = j;
                this.A00 = 1;
                if (1yl.A01(this, 60000 * j) == r2) {
                    return r2;
                }
            } else if (i2 == 1) {
                j = this.A01;
                04M.A01(obj);
            } else {
                04M.A01(obj);
            }
            DefaultMutationEngineQueue defaultMutationEngineQueue = ((DefaultMutationEngineScheduler) this.A03).A01;
            9ef r0 = (9ef) this.A02;
            this.A01 = j;
            this.A00 = 2;
            objA02 = defaultMutationEngineQueue.A02(r0, this);
            if (objA02 == r2) {
                return r2;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ken(9ef r2, DefaultMutationEngineScheduler defaultMutationEngineScheduler, 5Bx r4) {
        super(2, r4);
        this.A02 = r2;
        this.A03 = defaultMutationEngineScheduler;
    }
}
