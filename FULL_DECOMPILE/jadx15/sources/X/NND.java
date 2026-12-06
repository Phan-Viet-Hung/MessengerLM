package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.publicchats.replies.MessageRepliesBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NND extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final String A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NND(String str, String str2, int i, Object obj) {
        super(1);
        this.$t = i;
        this.A02 = str;
        this.A00 = obj;
        this.A01 = str2;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0296  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        C5314MmH c5314MmH;
        Function0 function0;
        switch (this.$t) {
            case 0:
                0dB r3 = (0dB) obj;
                csz.A0p(r3);
                List list = (List) this.A00;
                String str = this.A01;
                String str2 = this.A02;
                double dCurrentTimeMillis = System.currentTimeMillis();
                18m.A1C(list, str, str2);
                r3.A0G("view_data", list);
                C1780LEs c1780LEs = new C1780LEs();
                c1780LEs.A07(7Bq.A00(6), str);
                r3.A0C(c1780LEs, "sponsored_data");
                r3.A0F("log_source", "mm_bloks_crawl");
                r3.A0F("log_source_type", "bloks_extension");
                r3.A0F("rendering_view_source", "messenger");
                r3.A0F("client_device_os", "Android");
                r3.A0E("page_type_code_from_client", 130L);
                r3.A0F("mm_trace_id", str2);
                r3.A00.A7i("client_log_time", Double.valueOf(dCurrentTimeMillis));
                return r3;
            case TonePalette.NEUTRAL /* 1 */:
                String str3 = this.A02;
                C3069Ln7 c3069Ln7 = (C3069Ln7) this.A00;
                if (csz.areEqual(str3, c3069Ln7.A04)) {
                    z = csz.areEqual(this.A01, c3069Ln7.A07);
                }
                return Boolean.valueOf(z);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MQP mqp = (MQP) this.A00;
                String str4 = this.A01;
                String str5 = this.A02;
                C3822LzK c3822LzK = (C3822LzK) mqp;
                csz.A0n(str4);
                csz.A0o(str5);
                c3822LzK.A0B.getValue();
                0K2 r1 = 18l.A0G(c3822LzK.A02).A5Z("messenger_ai_home_topic_click");
                if (r1.isSampled()) {
                    r1.A9w("topic_name", str4);
                    r1.A9w("topic_id", str5);
                    r1.EAs();
                }
                HoA hoA = c3822LzK.A08;
                if (hoA != null) {
                    5KX r4 = c3822LzK.A03;
                    AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c3822LzK.A05;
                    hoA.E8s((gbL) null, aiBotPickerEntryPointResolver != null ? aiBotPickerEntryPointResolver.A01 : null, r4, str5, str4, (String) null);
                }
                return Unit.INSTANCE;
            case 3:
                boolean zA1V = 001.A1V(obj);
                String str6 = BqJ.A00;
                MessageRepliesBottomSheetFragment messageRepliesBottomSheetFragment = (MessageRepliesBottomSheetFragment) this.A00;
                ConcurrentHashMap concurrentHashMap = MessageRepliesBottomSheetFragment.A0O;
                FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) messageRepliesBottomSheetFragment).fbUserSession;
                Long lA1S = Skh.A1S(this.A02);
                String str7 = this.A01;
                csz.A0n(fbUserSession);
                java.util.Map mapA03 = 39C.A03("reply_id", str7);
                try {
                    if (zA1V) {
                        BqJ.A01(fbUserSession, lA1S, mapA03, 409);
                        synchronized (messageRepliesBottomSheetFragment.A0G) {
                            List list2 = messageRepliesBottomSheetFragment.A04;
                            ArrayList arrayListA0z = 001.A0z();
                            for (Object obj2 : list2) {
                                ANS.A1I(((C2489Lcx) obj2).A06, str7, obj2, arrayListA0z);
                            }
                            messageRepliesBottomSheetFragment.A04 = arrayListA0z;
                        }
                        MessageRepliesBottomSheetFragment.A0A(messageRepliesBottomSheetFragment, null);
                    } else {
                        BqJ.A01(fbUserSession, lA1S, mapA03, 410);
                        synchronized (messageRepliesBottomSheetFragment.A0G) {
                            List<C2489Lcx> list3 = messageRepliesBottomSheetFragment.A04;
                            ArrayList arrayListA0T = Dhq.A0T(list3);
                            for (C2489Lcx c2489Lcx : list3) {
                                String str8 = c2489Lcx.A06;
                                if (csz.areEqual(str8, str7)) {
                                    String str9 = c2489Lcx.A04;
                                    String str10 = c2489Lcx.A05;
                                    String str11 = c2489Lcx.A03;
                                    boolean z2 = c2489Lcx.A0C;
                                    String str12 = c2489Lcx.A07;
                                    long j = c2489Lcx.A02;
                                    int i = c2489Lcx.A00;
                                    boolean z3 = c2489Lcx.A0B;
                                    int i2 = c2489Lcx.A01;
                                    List list4 = c2489Lcx.A09;
                                    java.util.Map map = c2489Lcx.A0A;
                                    String str13 = c2489Lcx.A08;
                                    18m.A0r(1, str8, str9, str10);
                                    csz.A0i(str12);
                                    csz.A0q(list4, 10);
                                    csz.A0e(map);
                                    c2489Lcx = new C2489Lcx(str8, str9, str10, str11, str12, str13, list4, map, i, i2, j, z2, z3, false, true);
                                }
                                arrayListA0T.add(c2489Lcx);
                            }
                            messageRepliesBottomSheetFragment.A04 = arrayListA0T;
                        }
                        MessageRepliesBottomSheetFragment.A09(messageRepliesBottomSheetFragment);
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            case 4:
                Function1 function1 = (Function1) obj;
                csz.A0q(function1, 0);
                C4327MKy c4327MKy = ((MYE) this.A00).A01;
                String str14 = this.A01;
                String str15 = this.A02;
                csz.A0q(str14, 0);
                csz.A0o(str15);
                try {
                    J6E j6e = new J6E((4qS) 4HW.A0u(c4327MKy.A01, 1, 164205));
                    long j2 = c4327MKy.A00;
                    5He r0 = ((MailboxFeature) j6e).mMailboxApiHandleMetaProvider.Amp(0);
                    MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(r0);
                    18m.A15(mailboxFutureImpl, r0, new ezc(j6e, mailboxFutureImpl, str14, str15, 0, j2), false);
                    ExecutorService executorService = (ExecutorService) c4327MKy.A02.getValue();
                    C1612L7f c1612L7fA03 = C1612L7f.A03(function1, 17);
                    L7G l7gA03 = L7G.A03(function1, 72);
                    csz.A0o(executorService);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    mailboxFutureImpl.A7Y(new C5799Mvj(l7gA03, atomicBoolean, 1), executorService);
                    mailboxFutureImpl.A9h(new C5799Mvj(c1612L7fA03, atomicBoolean, 2), executorService);
                    break;
                } catch (Exception e) {
                    MSY.A00(e);
                    function1.invoke(MC2.FAILED);
                }
                return Unit.INSTANCE;
            case 5:
                c5314MmH = (C5314MmH) obj;
                csz.A0n(c5314MmH);
                C5314MmH.A00(c5314MmH, this.A01);
                c5314MmH.A02 = this.A02;
                function0 = ((C5108Mh8) this.A00).A01;
                break;
            case 6:
                c5314MmH = (C5314MmH) obj;
                csz.A0n(c5314MmH);
                C5314MmH.A00(c5314MmH, this.A01);
                c5314MmH.A02 = this.A02;
                function0 = ((C5105Mh5) this.A00).A01;
                break;
            case 7:
                c5314MmH = (C5314MmH) obj;
                csz.A0n(c5314MmH);
                C5314MmH.A00(c5314MmH, this.A02);
                c5314MmH.A02 = this.A01;
                function0 = (Function0) this.A00;
                break;
            case 8:
                c5314MmH = (C5314MmH) obj;
                csz.A0n(c5314MmH);
                C5314MmH.A00(c5314MmH, this.A01);
                c5314MmH.A02 = this.A02;
                function0 = ((C5108Mh8) this.A00).A01;
                break;
            default:
                c5314MmH = (C5314MmH) obj;
                csz.A0n(c5314MmH);
                C5314MmH.A00(c5314MmH, this.A02);
                c5314MmH.A02 = this.A01;
                function0 = (Function0) this.A00;
                break;
        }
        c5314MmH.A06 = function0;
        return Unit.INSTANCE;
    }
}
