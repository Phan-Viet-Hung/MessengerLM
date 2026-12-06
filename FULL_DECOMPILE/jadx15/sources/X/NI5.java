package X;

import android.app.Application;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerScheduleMessageSender;
import com.facebook.messaging.quicksnap.consumption.viewer.composer.sender.msys.MsysQuicksnapReplySender;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummarySingletonRepository;
import com.facebook.ui.media.attachments.model.MediaResource;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NI5 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public long A01;
    public Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI5(C5331Mmb c5331Mmb, ScheduleMessageViewModel scheduleMessageViewModel, 5Bx r4, Function0 function0, Function1 function1, long j) {
        super(2, r4);
        this.$t = 4;
        this.A05 = scheduleMessageViewModel;
        this.A02 = c5331Mmb;
        this.A01 = j;
        this.A03 = function0;
        this.A04 = function1;
    }

    public static 6Ca A00(ThreadSummary threadSummary, 0V3 r9, NI5 ni5) {
        C5325MmU c5325MmU = (C5325MmU) r9.getValue();
        String strValueOf = String.valueOf(threadSummary.A1T);
        ThreadKey threadKey = threadSummary.A0e;
        csz.A0a(threadKey);
        List list = (List) ni5.A04;
        double d = ni5.A01;
        csz.A0f(list);
        return C5325MmU.A03(c5325MmU, Double.valueOf(d), strValueOf, C5325MmU.A05(threadKey), list);
    }

    public final 5Bx create(Object obj, 5Bx r18) {
        Object obj2;
        Object obj3;
        Object obj4;
        long j;
        int i;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        int i2;
        switch (this.$t) {
            case 0:
                obj5 = this.A05;
                obj6 = this.A04;
                obj7 = this.A02;
                obj8 = this.A03;
                i2 = 0;
                NI5 ni5 = new NI5(obj5, obj7, obj8, obj6, r18, i2);
                ni5.A01 = 001.A04(obj);
                return ni5;
            case TonePalette.NEUTRAL /* 1 */:
                obj5 = this.A05;
                obj6 = this.A04;
                obj7 = this.A02;
                obj8 = this.A03;
                i2 = 1;
                NI5 ni6 = new NI5(obj5, obj7, obj8, obj6, r18, i2);
                ni6.A01 = 001.A04(obj);
                return ni6;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj2 = this.A05;
                obj3 = this.A03;
                obj4 = this.A04;
                j = this.A01;
                i = 2;
                NI5 ni7 = new NI5(obj2, obj4, obj3, r18, i, j);
                ni7.A02 = obj;
                return ni7;
            case 3:
                obj2 = this.A05;
                obj3 = this.A03;
                obj4 = this.A04;
                j = this.A01;
                i = 3;
                NI5 ni8 = new NI5(obj2, obj4, obj3, r18, i, j);
                ni8.A02 = obj;
                return ni8;
            default:
                ScheduleMessageViewModel scheduleMessageViewModel = (ScheduleMessageViewModel) this.A05;
                return new NI5((C5331Mmb) this.A02, scheduleMessageViewModel, r18, (Function0) this.A03, (Function1) this.A04, this.A01);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        5Bx r1;
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                r1 = create(Long.valueOf(001.A04(obj)), (5Bx) obj2);
                break;
            default:
                r1 = 18k.A1C(obj2, obj, this);
                break;
        }
        return ((NI5) r1).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:34:0x0132 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0133 A[RETURN] */
    public final Object invokeSuspend(Object obj) throws 0Up {
        1HI r2;
        Object objA0A;
        switch (this.$t) {
            case 0:
                long j = this.A01;
                r2 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    MsysQuicksnapReplySender msysQuicksnapReplySender = ((MK9) this.A05).A00;
                    Application applicationA00 = 0ZN.A00();
                    FbUserSession fbUserSession = (InterfaceC6707NSb) this.A04;
                    csz.A0n(fbUserSession);
                    RXB rxb = (RXB) this.A02;
                    MediaResource mediaResource = (MediaResource) this.A03;
                    this.A01 = j;
                    this.A00 = 1;
                    objA0A = msysQuicksnapReplySender.A09(applicationA00, fbUserSession, rxb, mediaResource, this, j);
                    if (objA0A != r2) {
                        return objA0A;
                    }
                    return r2;
                }
                04M.A01(obj);
                return obj;
            case TonePalette.NEUTRAL /* 1 */:
                long j2 = this.A01;
                r2 = 1HI.A02;
                if (this.A00 == 0) {
                    04M.A01(obj);
                    MsysQuicksnapReplySender msysQuicksnapReplySender2 = ((MK9) this.A05).A00;
                    FbUserSession fbUserSession2 = (InterfaceC6707NSb) this.A04;
                    csz.A0n(fbUserSession2);
                    RXB rxb2 = (RXB) this.A02;
                    Onb onb = (Onb) this.A03;
                    this.A01 = j2;
                    this.A00 = 1;
                    objA0A = msysQuicksnapReplySender2.A0A(fbUserSession2, rxb2, onb, this, j2);
                    if (objA0A != r2) {
                        return objA0A;
                    }
                    return r2;
                }
                04M.A01(obj);
                return obj;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ThreadSummary threadSummary = (ThreadSummary) this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository = (MetaAiThreadSummaryRepository) this.A05;
                C5235MkF.A00(metaAiThreadSummaryRepository.A08, "summary_request_start");
                AbstractC1600L6t.A1W(this.A03);
                return A00(threadSummary, metaAiThreadSummaryRepository.A0C, this);
            case 3:
                ThreadSummary threadSummary2 = (ThreadSummary) this.A02;
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository = (MetaAiThreadSummarySingletonRepository) this.A05;
                C5235MkF.A00(metaAiThreadSummarySingletonRepository.A08, "summary_request_start");
                AbstractC1600L6t.A1W(this.A03);
                return A00(threadSummary2, metaAiThreadSummarySingletonRepository.A0C, this);
            default:
                1HI r3 = 1HI.A02;
                try {
                    if (this.A00 != 0) {
                        04M.A01(obj);
                    } else {
                        04M.A01(obj);
                        ScheduleMessageViewModel scheduleMessageViewModel = (ScheduleMessageViewModel) this.A05;
                        MessengerScheduleMessageSender messengerScheduleMessageSender = scheduleMessageViewModel.A03;
                        String str = scheduleMessageViewModel.A05.A00;
                        C5331Mmb c5331Mmb = (C5331Mmb) this.A02;
                        String str2 = c5331Mmb.A06;
                        long j3 = this.A01;
                        String id = c5331Mmb.A09.getID();
                        Integer numA0v = 7Br.A0v(((C5331Mmb) this.A02).A09.getOffset(this.A01) / 1000);
                        this.A00 = 1;
                        obj = messengerScheduleMessageSender.A00(numA0v, str, str2, id, this, j3);
                        if (obj == r3) {
                            return r3;
                        }
                    }
                    afs afsVar = (afs) obj;
                    ScheduleMessageViewModel scheduleMessageViewModel2 = (ScheduleMessageViewModel) this.A05;
                    Function1 function1 = (Function1) this.A04;
                    Function0 function0 = (Function0) this.A03;
                    if (afsVar instanceof 8Jm) {
                        Yoq yoq = scheduleMessageViewModel2.A08;
                        yoq.Fpa(C5331Mmb.A00(null, null, (C5331Mmb) yoq.getValue(), null, null, null, null, null, 0, 0, 0, 524271, false, false, false, false, false, false, false));
                        Yoq yoq2 = scheduleMessageViewModel2.A07;
                        C6163N4r c6163N4r = new C6163N4r();
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Dhg.A1K(yoq2, (Object) null, c6163N4r);
                        function1.invoke((Object) null);
                    } else {
                        if (!(afsVar instanceof M4F)) {
                            throw 18k.A1A();
                        }
                        Yoq yoq3 = scheduleMessageViewModel2.A08;
                        yoq3.Fpa(C5331Mmb.A00(null, null, (C5331Mmb) yoq3.getValue(), null, null, null, null, null, 0, 0, 2132029748, 524239, false, false, false, false, false, false, false));
                        Yoq yoq4 = scheduleMessageViewModel2.A07;
                        C6169N4x c6169N4x = new C6169N4x();
                        c6169N4x.A00 = 2132029748;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Dhh.A1I(yoq4, c6169N4x);
                        function0.invoke();
                    }
                } catch (Exception unused) {
                    ScheduleMessageViewModel scheduleMessageViewModel3 = (ScheduleMessageViewModel) this.A05;
                    Yoq yoq5 = scheduleMessageViewModel3.A08;
                    yoq5.Fpa(C5331Mmb.A00(null, null, (C5331Mmb) yoq5.getValue(), null, null, null, null, null, 0, 0, 2132029748, 524239, false, false, false, false, false, false, false));
                    Yoq yoq6 = scheduleMessageViewModel3.A07;
                    C6169N4x c6169N4x2 = new C6169N4x();
                    c6169N4x2.A00 = 2132029748;
                    AbstractC1602L6v.A1P(yoq6, c6169N4x2);
                    4HW.A1R(this.A03);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI5(Object obj, Object obj2, Object obj3, Object obj4, 5Bx r6, int i) {
        super(2, r6);
        this.$t = i;
        this.A05 = obj;
        this.A04 = obj4;
        this.A02 = obj2;
        this.A03 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI5(Object obj, Object obj2, Object obj3, 5Bx r5, int i, long j) {
        super(2, r5);
        this.$t = i;
        this.A05 = obj;
        this.A03 = obj3;
        this.A04 = obj2;
        this.A01 = j;
    }
}
