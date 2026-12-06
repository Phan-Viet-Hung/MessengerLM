package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aiagent.messagingconsent.MobiClawE2EESemanticSearchBackendImpl;
import com.facebook.messaging.aibot.threading.emptythread.EmptyMetaAiThreadProvider;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.rp.platform.ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeL extends Vuz implements Function1 {
    public final int $t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeL(Object obj, 5Bx r3, int i) {
        super(1, r3);
        this.$t = i;
        this.A01 = obj;
    }

    public final 5Bx create(5Bx r4) {
        int i;
        int i2 = this.$t;
        Object obj = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            default:
                i = 5;
                break;
        }
        return new KeL(obj, r4, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        int i2 = this.$t;
        5Bx r4 = (5Bx) obj;
        Object obj2 = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            default:
                i = 5;
                break;
        }
        return new KeL(obj2, r4, i).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0022 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        1HI r6;
        Object objA00;
        switch (this.$t) {
            case 0:
                1HI r7 = 1HI.A02;
                boolean z = false;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    MobiClawE2EESemanticSearchBackendImpl mobiClawE2EESemanticSearchBackendImpl = (MobiClawE2EESemanticSearchBackendImpl) 4HW.A0v(this.A01);
                    if (mobiClawE2EESemanticSearchBackendImpl != null) {
                        this.A00 = 1;
                        obj = mobiClawE2EESemanticSearchBackendImpl.A04(this);
                        if (obj == r7) {
                            return r7;
                        }
                    }
                    return Boolean.valueOf(z);
                }
                04M.A01(obj);
                if (001.A1V(obj)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case TonePalette.NEUTRAL /* 1 */:
                1HI r8 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(obj);
                } else {
                    04M.A01(obj);
                    MailboxFeature mailboxFeature = (MailboxFeature) ANS.A0j(this.A01);
                    5He r3 = mailboxFeature.mMailboxApiHandleMetaProvider.Amp(0);
                    MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r3);
                    18m.A15(mailboxFutureImplA03, r3, new Fvg(mailboxFeature, mailboxFutureImplA03, 62), false);
                    this.A00 = 1;
                    obj = 4lh.A01(mailboxFutureImplA03, this);
                    if (obj == r8) {
                        return r8;
                    }
                }
                return ((MailboxNullable) obj).value;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ThreadKey threadKey = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(obj);
                    return obj;
                }
                04M.A01(obj);
                EmptyMetaAiThreadProvider emptyMetaAiThreadProvider = (EmptyMetaAiThreadProvider) 19I.A0F(((K3l) this.A01).A02);
                this.A00 = 1;
                ThreadKey threadKeyA01 = emptyMetaAiThreadProvider.A01(this);
                return threadKeyA01 == threadKey ? threadKey : threadKeyA01;
            case 3:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                return 4yb.A00(((CRg) this.A01).A01);
            case 4:
                r6 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    4nq r4 = 4nq.A00;
                    Kf6 kf6 = new Kf6(this.A01, null, 64);
                    this.A00 = 1;
                    objA00 = 1G9.A00(this, r4, kf6);
                    if (objA00 == r6) {
                        return r6;
                    }
                }
                return Unit.INSTANCE;
            default:
                r6 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    SurfaceViewVideoViewController surfaceViewVideoViewController = (SurfaceViewVideoViewController) this.A01;
                    HqV hqV = new HqV(surfaceViewVideoViewController, 59);
                    this.A00 = 1;
                    objA00 = SurfaceViewVideoViewController.A03(surfaceViewVideoViewController, this, hqV);
                    if (objA00 == r6) {
                        return r6;
                    }
                }
                return Unit.INSTANCE;
        }
        04M.A01(obj);
        return Unit.INSTANCE;
    }
}
