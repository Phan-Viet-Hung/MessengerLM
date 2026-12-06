package X;

import android.content.Context;
import android.os.Handler;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.tab.viewdata.calllogs.api.CallLog;
import com.google.common.util.concurrent.ListenableFuture;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2;
import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2$render$4$invoke$$inlined$CoroutineExceptionHandler$1;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: renamed from: X.NMd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6555NMd extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6555NMd(1PS r3, 4tk r4, 3FJ r5, 5bh r6, Object obj) {
        super(0);
        this.$t = 0;
        this.A02 = r5;
        this.A04 = null;
        this.A05 = r6;
        this.A06 = obj;
        this.A03 = null;
        this.A01 = r3;
        this.A00 = r4;
    }

    public static final void A00(Handler handler, 2Vu r4, Ohm ohm, Object obj, Throwable th, Function0 function0, Function1 function1, 1xf r10) {
        boolean z;
        synchronized (obj) {
            if (r10.element) {
                z = false;
            } else {
                z = true;
                r10.element = true;
            }
        }
        if (z) {
            if (th != null) {
                4df.A07(Nc0.A00(254), th, "Failed to load call history", new Object[0]);
            }
            NBB nbb = new NBB(ohm instanceof ONu ? MBH.SUCCEEDED : MBH.FAILED, function0, function1);
            if (18n.A1L()) {
                nbb.run();
            } else {
                handler.post(nbb);
            }
            r4.A02(ohm);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public /* bridge */ /* synthetic */ Object invoke() {
        List list;
        boolean z;
        Object obj;
        2Vu r3;
        Object value;
        Object obj2;
        switch (this.$t) {
            case 0:
                2aZ.A02((String) null);
                5bh r4 = (5bh) this.A05;
                Object obj3 = this.A06;
                if (!r4.A02((1PS) this.A01, obj3, (Function1) this.A03)) {
                    return null;
                }
                ((4tk) this.A00).A08(obj3, true);
                return null;
            case TonePalette.NEUTRAL /* 1 */:
                CallLog callLog = (CallLog) this.A00;
                if (callLog == null) {
                    return null;
                }
                Object objA0V = 001.A0V();
                1xf r8 = new 1xf();
                2Vu r10 = (2Vu) this.A06;
                r10.A02(ONv.A00);
                4HW.A1R(this.A05);
                Q9M q9m = (Q9M) 190.A03(148659);
                List listSingletonList = callLog.A0A;
                if (listSingletonList.isEmpty()) {
                    listSingletonList = Collections.singletonList(callLog.A07);
                }
                try {
                    ListenableFuture listenableFutureE9m = q9m.E9m((FbUserSession) this.A01, listSingletonList);
                    Object obj4 = this.A02;
                    Object obj5 = this.A03;
                    Object obj6 = this.A04;
                    1JE.A0G(new SCa(2, objA0V, obj5, callLog, r8, obj4, r10, obj6), listenableFutureE9m, NCM.A00);
                    return Fv3.A0K(new C6554NMc(5, listenableFutureE9m, r8, obj6, objA0V, obj5));
                } catch (Exception e) {
                    A00((Handler) this.A02, r10, Qsz.A00, objA0V, e, (Function0) this.A03, (Function1) this.A04, r8);
                    return null;
                }
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new YVk((62i) this.A02, (WFJ) this.A05, (Ygh) this.A00, (WUn) this.A04, (XfU) this.A06, (List) this.A01, (Function1) this.A03);
            case 3:
                2np r5 = (2np) this.A06;
                Dhj.A14(r5);
                r5.A00();
                1PX r1 = (1PX) this.A03;
                Float fA0i = ANR.A0i();
                r1.A00(fA0i);
                ((1PX) this.A04).A00(fA0i);
                1PX r2 = (1PX) this.A02;
                Float fA0d = 7Bs.A0d();
                r2.A00(fA0d);
                ((1PX) this.A05).A00(new AYV(0));
                ((1PX) this.A01).A00(fA0d);
                C6608NOf.A02((2Vu) this.A00, 56);
                return C1629L7w.A00(r5, 38);
            case 4:
                if (3Bf.A00(001.A0M(), 001.A0L(), (Yoq) this.A04)) {
                    C5058MgE c5058MgE = C5058MgE.A00;
                    N65 n65 = (N65) this.A01;
                    csz.A0n(n65);
                    String str = n65.A02;
                    if (str == null || QJX.A19(str) || n65.A00 != 0Rv.A00 || ((list = n65.A04) != null && !list.isEmpty())) {
                        str = null;
                    }
                    if (str == null) {
                        c5058MgE.A00((Context) this.A02, (InterfaceC6707NSb) this.A03, (NT7) this.A05, (C6403NEb) this.A00, n65);
                    } else {
                        AbstractC1601L6u.A1D((Context) this.A02, (InterfaceC6707NSb) this.A03, C5219Mjx.A00, this.A06, str);
                        ((NT7) this.A05).onSuccess(Unit.INSTANCE);
                    }
                }
                break;
            case 5:
                AbstractC5301Mlw.A01((Context) this.A01, (InterfaceC6707NSb) this.A02, (ImagineCanvasParams) this.A00, (NRZ) this.A03, (Function0) this.A04, (Function1) this.A06, (Function1) this.A05);
                break;
            case 6:
                AbstractC5301Mlw.A02((Context) this.A01, (InterfaceC6707NSb) this.A02, (ImagineCanvasParams) this.A00, (NRZ) this.A03, (Function0) this.A04, (Function1) this.A06, (Function1) this.A05);
                break;
            default:
                1G5 r6 = 7Br.A1D();
                MetaAIRichTextComponentV2 metaAIRichTextComponentV2 = (MetaAIRichTextComponentV2) this.A06;
                String str2 = metaAIRichTextComponentV2.A05;
                List list2 = metaAIRichTextComponentV2.A06;
                if (list2 != null) {
                    z = list2.isEmpty();
                }
                csz.A0n(str2);
                boolean zA09 = C5285MlC.A02.A09(str2);
                boolean zA010 = C5285MlC.A00.A09(str2);
                if (!z || zA09 || zA010) {
                    2np r7 = (2np) this.A01;
                    if (csz.areEqual(Fv3.A0u(r7), str2)) {
                        Object objA0k = Fv4.A0k(this.A00);
                        obj = this.A04;
                        if (objA0k != obj) {
                            r7.A03(str2);
                            2np r9 = (2np) this.A00;
                            obj = this.A04;
                            r9.A03(obj);
                            r3 = (2Vu) this.A02;
                            value = r3.getValue();
                            obj2 = this.A03;
                            if (value != obj2) {
                                r3.A02(obj2);
                            }
                        }
                    } else {
                        r7.A03(str2);
                        2np r11 = (2np) this.A00;
                        obj = this.A04;
                        r11.A03(obj);
                        r3 = (2Vu) this.A02;
                        value = r3.getValue();
                        obj2 = this.A03;
                        if (value != obj2) {
                            r3.A02(obj2);
                        }
                    }
                    Integer num = AbstractC5273Mkz.A00;
                    r6.element = 1G9.A04(new MetaAIRichTextComponentV2$render$4$invoke$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NID(this.A02, this.A05, metaAIRichTextComponentV2, obj, this.A03, null, 14), AbstractC1603L6w.A0u());
                } else {
                    2Vu r12 = (2Vu) this.A02;
                    Object value2 = r12.getValue();
                    Object obj7 = this.A03;
                    if (value2 != obj7) {
                        r12.A02(obj7);
                    }
                }
                return Fv3.A0K(C6562NMk.A04(r6, 45));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6555NMd(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        super(0);
        this.$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
        this.A03 = obj4;
        this.A06 = obj6;
        this.A05 = obj7;
        this.A04 = obj5;
    }
}
