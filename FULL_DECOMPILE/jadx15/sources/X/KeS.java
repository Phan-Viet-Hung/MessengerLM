package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.proactivenudging.repository.AiBotProactiveNudgingRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeS extends Vuz implements fum {
    public final int $t;
    public int A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeS(Object obj, 5Bx r3, int i, boolean z) {
        super(2, r3);
        this.$t = i;
        this.A01 = obj;
        this.A02 = z;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        int i;
        int i2 = this.$t;
        Object obj2 = this.A01;
        boolean z = this.A02;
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
            default:
                i = 3;
                break;
        }
        return new KeS(obj2, r6, i, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final Object invokeSuspend(Object obj) throws 0S4 {
        Object value;
        GE0 ge0;
        boolean z;
        Object objA00 = obj;
        switch (this.$t) {
            case 0:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
                Yoq yoq = ((AiBotCreationViewModel) this.A01).A0G;
                boolean z2 = this.A02;
                do {
                    value = yoq.getValue();
                    ge0 = (GE0) value;
                } while (!yoq.AYl(value, ge0 != null ? GE0.A00((GDe) null, (GDu) null, (GDJ) null, ge0, (GDH) null, (GDO) null, (GDO) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -67108865, 1, false, false, false, false, z2, false, false) : null));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r5 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA00);
                } else {
                    04M.A01(objA00);
                    J3o j3o = (J3o) this.A01;
                    AiBotProactiveNudgingRepository aiBotProactiveNudgingRepository = j3o.A02;
                    if (aiBotProactiveNudgingRepository == null) {
                        csz.A0x("repository");
                        throw 0S4.createAndThrow();
                    }
                    boolean z3 = this.A02;
                    String strA0j = 18m.A0j(j3o.A1r());
                    this.A00 = 1;
                    if (aiBotProactiveNudgingRepository.A01(strA0j, this, z3) == r5) {
                        return r5;
                    }
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1HI r6 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA00);
                } else {
                    04M.A01(objA00);
                    this.A00 = 1;
                    if (1yl.A01(this, 10000L) == r6) {
                        return r6;
                    }
                }
                OOS oos = (OOS) this.A01;
                if (18m.A1V(oos.A09, this.A02)) {
                    oos.A09 = null;
                    if (oos.isAdded()) {
                        oos.A1q();
                    }
                }
                break;
            default:
                1HI r7 = 1HI.A02;
                try {
                    if (this.A00 == 0) {
                        04M.A01(objA00);
                        J3f j3f = (J3f) this.A01;
                        19I.A0H(j3f.A09);
                        FbUserSession fbUserSession = j3f.A02;
                        if (fbUserSession == null) {
                            18k.A1I();
                        } else {
                            ThreadKey threadKey = j3f.A04;
                            if (threadKey == null) {
                                HqA.A11();
                            } else {
                                boolean z4 = this.A02;
                                this.A00 = 1;
                                objA00 = 1G9.A00(this, 1EX.A00(), new NI4(threadKey, fbUserSession, null, z4));
                                if (objA00 == r7) {
                                    return r7;
                                }
                            }
                        }
                        throw 0S4.createAndThrow();
                    }
                    04M.A01(objA00);
                    boolean zA1V = 001.A1V(objA00);
                    J3f j3f2 = (J3f) this.A01;
                    if (zA1V) {
                        z = this.A02;
                        j3f2.A07 = z;
                    } else {
                        z = j3f2.A07;
                    }
                    j3f2.A06 = z;
                    j3f2.A1q();
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th) {
                    0sS.A0H("OpaliteFragment", "Opalite toggle failed", th);
                    J3f j3f3 = (J3f) this.A01;
                    j3f3.A06 = j3f3.A07;
                    j3f3.A1q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
