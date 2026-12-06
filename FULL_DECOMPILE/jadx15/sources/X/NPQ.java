package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.meta.hatch.ui.chat.client.HatchChatClient;
import com.meta.hatch.ui.fileviewer.data.HatchFileRepository;
import com.meta.hatch.ui.status.activity.data.ActivityDataSource;
import com.meta.hatch.ui.status.upcoming.data.TasksDataSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPQ extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPQ(2Gk r2, 2Vu r3, XLx xLx, C5116MhG c5116MhG, C4749Mb1 c4749Mb1, MPL mpl, ChoreographerFrameCallbackC5431Mpm choreographerFrameCallbackC5431Mpm, C3639LwL c3639LwL, CharSequence charSequence) {
        super(2);
        this.$t = 3;
        this.A02 = c5116MhG;
        this.A08 = c3639LwL;
        this.A04 = xLx;
        this.A07 = choreographerFrameCallbackC5431Mpm;
        this.A03 = mpl;
        this.A06 = r2;
        this.A01 = charSequence;
        this.A05 = c4749Mb1;
        this.A00 = r3;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x01c3 A[PHI: r14
      0x01c3: PHI (r14v3 X.0TC) = (r14v1 X.0TC), (r14v2 X.0TC), (r14v4 X.0TC) binds: [B:18:0x015b, B:15:0x0102, B:7:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        0TC r14;
        switch (this.$t) {
            case 0:
                r14 = (0T5) obj;
                int iA00 = 001.A00(obj2);
                if (r14.FrG(iA00 & 1, ANS.A1Q(iA00 & 3, 2))) {
                    HatchChatClient hatchChatClient = (HatchChatClient) this.A02;
                    TasksDataSource tasksDataSource = (TasksDataSource) hatchChatClient.A0a.getValue();
                    boolean zA1V = 001.A1V(((Ftq) this.A03).getValue());
                    boolean zAVw = r14.AVw(hatchChatClient);
                    0TC r3 = r14;
                    Object objA0K = 0TC.A0K(r3);
                    if (zAVw || objA0K == 0T4.A00) {
                        objA0K = new Ffa(hatchChatClient, 46);
                        0TC.A0y(r3, objA0K);
                    }
                    Function1 function1 = (Function1) this.A05;
                    Object obj3 = this.A01;
                    Object obj4 = this.A08;
                    Object obj5 = this.A07;
                    Ex5.A03(r14, tasksDataSource, (Function1) objA0K, function1, XYn.A00(r14, new NPD(2, obj4, this.A04, this.A06, this.A00, obj3, hatchChatClient, obj5, function1), 956924230), 24576, zA1V);
                } else {
                    r14.Fug();
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                r14 = (0T5) obj;
                int iA01 = 001.A00(obj2);
                if (r14.FrG(iA01 & 1, Dhj.A1D(iA01))) {
                    HatchChatClient hatchChatClient2 = (HatchChatClient) this.A02;
                    ActivityDataSource activityDataSource = (ActivityDataSource) hatchChatClient2.A0H.getValue();
                    Ftq ftq = (Ftq) this.A03;
                    boolean zA1V2 = 001.A1V(ftq.getValue());
                    Function1 function2 = (Function1) this.A05;
                    FF3 ff3 = (FF3) this.A01;
                    1X3 r12 = (1X3) this.A08;
                    FtZ ftZ = (FtZ) this.A07;
                    EuO.A00(r14, activityDataSource, XYn.A00(r14, new NPQ(ftq, (FFq) this.A00, hatchChatClient2, ff3, (DmF) this.A06, ftZ, function2, (fum) this.A04, r12, 0), 1775089647), 384, zA1V2);
                } else {
                    r14.Fug();
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r14 = (0T5) obj;
                int iA02 = 001.A00(obj2);
                if (r14.FrG(iA02 & 1, Dhj.A1D(iA02))) {
                    HatchChatClient hatchChatClient3 = (HatchChatClient) this.A02;
                    HatchFileRepository hatchFileRepository = (HatchFileRepository) hatchChatClient3.A0S.getValue();
                    Fuk fuk = hatchChatClient3.A0u;
                    boolean zAVw2 = r14.AVw(hatchChatClient3);
                    0TC r4 = r14;
                    Object objA0K2 = 0TC.A0K(r4);
                    if (zAVw2 || objA0K2 == 0T4.A00) {
                        objA0K2 = new DiD(hatchChatClient3, 65);
                        0TC.A0y(r4, objA0K2);
                    }
                    Ftq ftq2 = (Ftq) this.A03;
                    Function1 function3 = (Function1) this.A05;
                    FF3 ff4 = (FF3) this.A01;
                    1X3 r13 = (1X3) this.A08;
                    FtZ ftZ2 = (FtZ) this.A07;
                    Eqz.A00(r14, hatchFileRepository, (fuo) objA0K2, XYn.A00(r14, new NPQ(ftq2, (FFq) this.A00, hatchChatClient3, ff4, (DmF) this.A06, ftZ2, function3, (fum) this.A04, r13, 1), 1741871351), fuk, 3072);
                } else {
                    r14.Fug();
                }
                return Unit.INSTANCE;
            default:
                2Gk r15 = (2Gk) obj;
                long j = ((2Zc) obj2).A00;
                csz.A0q(r15, 0);
                int iA04 = 1Zw.A04(((C5116MhG) this.A02).A00, 0, 2Zc.A01(j));
                MPL mpl = (MPL) this.A03;
                2Gk r16 = (2Gk) this.A06;
                CharSequence charSequence = (CharSequence) this.A01;
                20X r6 = 1Rt.A02;
                long jA06 = Fv5.A06(iA04);
                1Rq r17 = C3639LwL.A06(r16, 2H1.A0E(r6, jA06), mpl, charSequence);
                1Nv r7 = new 1Nv();
                r17.measure(r15.A0D, View.MeasureSpec.makeMeasureSpec(iA04, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0), r7);
                C4749Mb1 c4749Mb1 = (C4749Mb1) this.A05;
                C3639LwL c3639LwL = (C3639LwL) this.A08;
                C3639LwL.A08(r16, r7, (2Vu) this.A00, c4749Mb1, mpl, c3639LwL);
                return C3639LwL.A05(r17, r15, 2H1.A0E(c3639LwL.A01, jA06), 2H1.A0E(r6, jA06), (XLx) this.A04, c3639LwL);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPQ(Ftq ftq, FFq fFq, HatchChatClient hatchChatClient, FF3 ff3, DmF dmF, FtZ ftZ, Function1 function1, fum fumVar, 1X3 r10, int i) {
        super(2);
        this.$t = i;
        this.A02 = hatchChatClient;
        if (i != 0) {
            this.A03 = ftq;
            this.A05 = function1;
        } else {
            this.A05 = function1;
            this.A03 = ftq;
        }
        this.A01 = ff3;
        this.A08 = r10;
        this.A07 = ftZ;
        this.A06 = dmF;
        this.A00 = fFq;
        this.A04 = fumVar;
    }
}
