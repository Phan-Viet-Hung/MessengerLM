package X;

import android.content.Context;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.navigation.home.drawer.events.handlers.interop.ThirdPartyChatsOptInStateEventHandler;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ket extends Vuz implements fum {
    public final int $t = 0;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public boolean A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ket(Context context, 7HZ r3, K3l k3l, 5Bx r5, boolean z) {
        super(2, r5);
        this.A05 = k3l;
        this.A02 = r3;
        this.A04 = z;
        this.A01 = context;
    }

    public final 5Bx create(Object obj, 5Bx r9) {
        if (this.$t != 0) {
            return new Ket((ThirdPartyChatsOptInStateEventHandler) this.A05, r9);
        }
        K3l k3l = (K3l) this.A05;
        return new Ket((Context) this.A01, (7HZ) this.A02, k3l, r9, this.A04);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Ket ketA1C;
        if (this.$t != 0) {
            ketA1C = new Ket((ThirdPartyChatsOptInStateEventHandler) this.A05, (5Bx) obj2);
        } else {
            ketA1C = 18k.A1C(obj2, obj, this);
        }
        return ketA1C.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    public final Object invokeSuspend(Object obj) {
        boolean zA1V;
        5eF r4;
        1G5 r5;
        Hte hteA00;
        Object objInvoke = obj;
        if (this.$t != 0) {
            1HI r3 = 1HI.A02;
            int i = this.A00;
            if (i == 0) {
                04M.A01(obj);
                1qU r2 = HqD.A0V();
                ThirdPartyChatsOptInStateEventHandler thirdPartyChatsOptInStateEventHandler = (ThirdPartyChatsOptInStateEventHandler) this.A05;
                if (!r2.A02(thirdPartyChatsOptInStateEventHandler.A01)) {
                    ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = (ThirdPartyAppsSettingsRepository) thirdPartyChatsOptInStateEventHandler.A04.getValue();
                    this.A01 = null;
                    this.A00 = 1;
                    objInvoke = 1G9.A00(this, 1EX.A00(), new Fy3(ThirdPartyAppsSettingsRepository.A00(thirdPartyAppsSettingsRepository), (5Bx) null, 55));
                    if (objInvoke == r3) {
                        return r3;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                zA1V = this.A04;
                r5 = (1G5) this.A03;
                r4 = (5eF) this.A02;
                04M.A01(obj);
            } else {
                04M.A01(obj);
            }
            if (!001.A1V(objInvoke)) {
                if (zA1V && csz.areEqual(r4.BRh(), new FolderNameDrawerFolderKey(1CW.A0L))) {
                    ThirdPartyChatsOptInStateEventHandler thirdPartyChatsOptInStateEventHandler2 = (ThirdPartyChatsOptInStateEventHandler) this.A05;
                    hteA00 = JZ1.A00(thirdPartyChatsOptInStateEventHandler2.A00, thirdPartyChatsOptInStateEventHandler2.A01);
                } else if (r5.element != null) {
                    19I.A06(((ThirdPartyChatsOptInStateEventHandler) this.A05).A02).A05(new RunnableC0337Kak(r4, r5));
                }
                return Unit.INSTANCE;
            }
            ThirdPartyChatsOptInStateEventHandler thirdPartyChatsOptInStateEventHandler3 = (ThirdPartyChatsOptInStateEventHandler) this.A05;
            hteA00 = JXy.A00(thirdPartyChatsOptInStateEventHandler3.A00, thirdPartyChatsOptInStateEventHandler3.A01, JEa.A0B, true);
            r5.element = hteA00;
            if (r5.element != null) {
                19I.A06(((ThirdPartyChatsOptInStateEventHandler) this.A05).A02).A05(new RunnableC0337Kak(r4, r5));
            }
            return Unit.INSTANCE;
            zA1V = 001.A1V(objInvoke);
            ThirdPartyChatsOptInStateEventHandler thirdPartyChatsOptInStateEventHandler4 = (ThirdPartyChatsOptInStateEventHandler) this.A05;
            r4 = thirdPartyChatsOptInStateEventHandler4.A03.A00.A0A;
            if (r4 != null) {
                r5 = 7Br.A1D();
                this.A01 = null;
                this.A02 = r4;
                this.A03 = r5;
                this.A04 = zA1V;
                this.A00 = 2;
                objInvoke = ThirdPartyChatsOptInStateEventHandler.A00(thirdPartyChatsOptInStateEventHandler4, this);
                if (objInvoke == r3) {
                    return r3;
                }
                if (!001.A1V(objInvoke)) {
                    ThirdPartyChatsOptInStateEventHandler thirdPartyChatsOptInStateEventHandler5 = (ThirdPartyChatsOptInStateEventHandler) this.A05;
                    hteA00 = JXy.A00(thirdPartyChatsOptInStateEventHandler5.A00, thirdPartyChatsOptInStateEventHandler5.A01, JEa.A0B, true);
                } else {
                    if (zA1V) {
                    }
                    if (r5.element != null) {
                        19I.A06(((ThirdPartyChatsOptInStateEventHandler) this.A05).A02).A05(new RunnableC0337Kak(r4, r5));
                    }
                }
                r5.element = hteA00;
                if (r5.element != null) {
                    19I.A06(((ThirdPartyChatsOptInStateEventHandler) this.A05).A02).A05(new RunnableC0337Kak(r4, r5));
                }
            }
            return Unit.INSTANCE;
        }
        1HI r6 = 1HI.A02;
        int i2 = this.A00;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    04M.A01(obj);
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
            }
            04M.A01(obj);
            Function1 function1 = ((K3l) this.A05).A06;
            this.A00 = 1;
            objInvoke = function1.invoke(this);
            if (objInvoke == r6) {
                return r6;
            }
            ThreadKey threadKey = (ThreadKey) objInvoke;
            if (threadKey == null) {
                return Unit.INSTANCE;
            }
            K3l k3l = (K3l) this.A05;
            ((5ly) 19I.A0F(k3l.A01)).A00 = (7HZ) this.A02;
            if (this.A04 || threadKey.A1T()) {
                3CK r0 = k3l.A07;
                Kf7 kf7 = new Kf7((Context) this.A01, threadKey, k3l, null, 12);
                this.A03 = null;
                this.A00 = 2;
                if (1G9.A00(this, r0, kf7) == r6) {
                    return r6;
                }
            } else {
                ((4vz) 19I.A0F(k3l.A04)).A00(threadKey, 7HF.A1E);
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ket(ThirdPartyChatsOptInStateEventHandler thirdPartyChatsOptInStateEventHandler, 5Bx r3) {
        super(2, r3);
        this.A05 = thirdPartyChatsOptInStateEventHandler;
    }
}
