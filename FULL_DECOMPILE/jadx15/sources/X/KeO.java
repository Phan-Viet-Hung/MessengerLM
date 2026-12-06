package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.gadget.graphql.GadgetPetFetchService;
import com.facebook.messaging.msys.thread.gadget.overlay.GadgetPetOverlayViewCreator;
import com.facebook.messaging.photobucket.repository.MomentRepositoryImpl;
import com.facebook.rp.platform.ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeO extends Vuz implements Function1 {
    public final int $t;
    public int A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeO(Object obj, String str, 5Bx r4, int i) {
        super(1, r4);
        this.$t = i;
        this.A02 = str;
        this.A01 = obj;
    }

    public final 5Bx create(5Bx r5) {
        String str;
        Object obj;
        int i;
        Object obj2;
        String str2;
        int i2;
        switch (this.$t) {
            case 0:
                obj2 = this.A01;
                str2 = this.A02;
                i2 = 0;
                return new KeO(obj2, str2, r5, i2);
            case TonePalette.NEUTRAL /* 1 */:
                str = this.A02;
                obj = this.A01;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = this.A02;
                obj = this.A01;
                i = 2;
                break;
            case 3:
                obj2 = this.A01;
                str2 = this.A02;
                i2 = 3;
                return new KeO(obj2, str2, r5, i2);
            case 4:
                obj2 = this.A01;
                str2 = this.A02;
                i2 = 4;
                return new KeO(obj2, str2, r5, i2);
            default:
                obj2 = this.A01;
                str2 = this.A02;
                i2 = 5;
                return new KeO(obj2, str2, r5, i2);
        }
        return new KeO(obj, str, r5, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return create((5Bx) obj).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0024 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        Object objA09;
        Object objA0G;
        Object objA00;
        int i = this.$t;
        1HI r3 = 1HI.A02;
        int i2 = this.A00;
        switch (i) {
            case 0:
                if (i2 == 0) {
                    04M.A01(obj);
                    InterfaceC0769KpK interfaceC0769KpK = (InterfaceC0769KpK) this.A01;
                    String str = this.A02;
                    this.A00 = 1;
                    objA09 = interfaceC0769KpK.AqH(str, this);
                    if (objA09 == r3) {
                        return r3;
                    }
                    return objA09;
                }
                04M.A01(obj);
                return obj;
            case TonePalette.NEUTRAL /* 1 */:
                if (i2 != 0) {
                    objA0G = Dhg.A0d(obj, obj);
                } else {
                    04M.A01(obj);
                    MomentRepositoryImpl momentRepositoryImpl = (MomentRepositoryImpl) ANS.A0j(this.A01);
                    String str2 = this.A02;
                    this.A00 = 1;
                    objA0G = momentRepositoryImpl.A0H(str2, this);
                    if (objA0G == r3) {
                        return r3;
                    }
                }
                return new 04J(objA0G);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (i2 != 0) {
                    objA0G = Dhg.A0d(obj, obj);
                } else {
                    04M.A01(obj);
                    MomentRepositoryImpl momentRepositoryImpl2 = (MomentRepositoryImpl) ANS.A0j(this.A01);
                    String str3 = this.A02;
                    this.A00 = 1;
                    objA0G = momentRepositoryImpl2.A0G(str3, this);
                    if (objA0G == r3) {
                        return r3;
                    }
                }
                return new 04J(objA0G);
            case 3:
                if (i2 == 0) {
                    04M.A01(obj);
                    GadgetPetFetchService gadgetPetFetchServiceA00 = GadgetPetOverlayViewCreator.A00((GadgetPetOverlayViewCreator) this.A01);
                    String str4 = this.A02;
                    this.A00 = 1;
                    objA09 = gadgetPetFetchServiceA00.A09(str4, this);
                    if (objA09 == r3) {
                        return r3;
                    }
                    return objA09;
                }
                04M.A01(obj);
                return obj;
            case 4:
                if (i2 == 0) {
                    04M.A01(obj);
                    4nq r6 = 4nq.A00;
                    Kf1 kf1 = new Kf1(this.A01, this.A02, null, 18);
                    this.A00 = 1;
                    objA00 = 1G9.A00(this, r6, kf1);
                    if (objA00 == r3) {
                        return r3;
                    }
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
            default:
                if (i2 == 0) {
                    04M.A01(obj);
                    SurfaceViewVideoViewController surfaceViewVideoViewController = (SurfaceViewVideoViewController) this.A01;
                    C0575Kks c0575Kks = new C0575Kks(this.A02, surfaceViewVideoViewController, 12);
                    this.A00 = 1;
                    objA00 = SurfaceViewVideoViewController.A03(surfaceViewVideoViewController, this, c0575Kks);
                    if (objA00 == r3) {
                        return r3;
                    }
                } else {
                    04M.A01(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
