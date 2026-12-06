package X;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.schedulemessage.service.MessengerScheduleMessageSender;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8J extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final long A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L8J(FbUserSession fbUserSession, 5Bx r3, long j) {
        super(2, r3);
        this.$t = 1;
        this.A06 = fbUserSession;
        this.A05 = j;
    }

    public final 5Bx create(Object obj, 5Bx r19) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        long j;
        int i;
        switch (this.$t) {
            case 0:
                obj5 = this.A02;
                j = this.A05;
                obj3 = this.A01;
                obj4 = this.A06;
                obj2 = this.A03;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                L8J l8j = new L8J((FbUserSession) this.A06, r19, this.A05);
                l8j.A01 = obj;
                return l8j;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj2 = this.A03;
                obj3 = this.A01;
                obj4 = this.A06;
                obj5 = this.A02;
                j = this.A05;
                i = 2;
                break;
            default:
                ScheduleMessageViewModel scheduleMessageViewModel = (ScheduleMessageViewModel) this.A04;
                C4431MPg c4431MPg = (C4431MPg) this.A06;
                return new L8J((C5331Mmb) this.A03, scheduleMessageViewModel, c4431MPg, r19, (Function0) this.A01, (Function0) this.A02, this.A05);
        }
        return new L8J(obj3, obj2, obj4, obj5, r19, i, j);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x021b: INVOKE (r0 I:java.lang.String) = (r6 I:java.lang.String), (r0 I:java.lang.String) STATIC call: X.0SF.A0b(java.lang.String, java.lang.String):java.lang.String, block:B:81:0x0219 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x022b: INVOKE (r0 I:java.lang.String) = (r6 I:java.lang.String), (r1 I:java.lang.String), (r0 I:java.lang.String), (r2 I:long) STATIC call: X.0SF.A0w(java.lang.String, java.lang.String, java.lang.String, long):java.lang.String, block:B:83:0x0225 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0247: INVOKE (r1 I:java.lang.StringBuilder) = (r6 I:java.lang.String) STATIC call: X.001.A0u(java.lang.String):java.lang.StringBuilder, block:B:87:0x0247 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    public final Object invokeSuspend(Object obj) throws 0Up {
        ?? r6;
        0I6 r0;
        String strA0w;
        String strA0b;
        ArrayList arrayListA0z;
        Number numberA0m;
        Object objA00 = obj;
        switch (this.$t) {
            case 0:
                1HI r8 = 1HI.A02;
                int i = this.A00;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            throw 18k.A0i();
                        }
                        if (!(objA00 instanceof 04K)) {
                            return objA00;
                        }
                        04M.A01(objA00);
                        return objA00;
                    }
                    if (objA00 instanceof 04K) {
                        04M.A01(objA00);
                    }
                    Object obj2 = this.A02;
                    String strA0j = obj2 != null ? 001.A0j("] ", 001.A0t(obj2, "[")) : null;
                    if (strA0j == null) {
                        strA0j = "";
                    }
                    long j = this.A05;
                    L8I l8iA0R = L8I.A0R((4qj) this.A03, null, 0);
                    this.A04 = strA0j;
                    this.A00 = 1;
                    Object objA01 = 7Hy.A01(this, l8iA0R, j);
                    return objA01 == r8 ? r8 : objA01;
                } catch (CancellationException unused) {
                    0sS.A0E("AVATAR_ARTIFACTO", 0SF.A0b(strA0b, "Operation was cancelled"));
                    return this.A06;
                } catch (4Lh unused2) {
                    long j2 = this.A05;
                    0sS.A0E("AVATAR_ARTIFACTO", 0SF.A0w(strA0w, "Operation timed out (", " ms)", j2));
                    r0 = ((0KC) this.A01).AT6("artifacto_timeout", 857487229);
                    if (r0 != null) {
                        r0.ABM("timeout", j2);
                        r0.report();
                    }
                    return this.A06;
                } catch (Throwable th) {
                    0sS.A0H("AVATAR_ARTIFACTO", 002.A0J(th, "An error occurred: ", 001.A0u((String) r6)), th);
                    r0 = ((0KC) this.A01).AT6("artifacto_unknown", 857487229);
                    if (r0 != null) {
                        r0.Ffh(th);
                        r0.report();
                    }
                    return this.A06;
                }
            case TonePalette.NEUTRAL /* 1 */:
                5Bi r9 = (5Bi) this.A01;
                1HI r1 = 1HI.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    04M.A01(objA00);
                    InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A06;
                    5o8 r10 = (5o8) 1DJ.A06(interfaceC6707NSb, 81953);
                    long j3 = this.A05;
                    int iA09 = 18k.A09(18l.A0M(interfaceC6707NSb), 72622373649843450L);
                    B5K b5k = B5K.A0L;
                    this.A01 = r9;
                    this.A02 = null;
                    this.A00 = 1;
                    if (r10.A03(b5k)) {
                        1EF r2 = new 1EF(interfaceC6707NSb, 100383);
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = 3HW.A01;
                        3HW r7 = new 3HW(1Gj.A03(this));
                        ((Gjj) r2.get()).A00(new C5798Mvi(r7, 6), iA09, j3);
                        objA00 = r7.A00();
                    } else {
                        objA00 = null;
                    }
                    if (objA00 == r1) {
                        return r1;
                    }
                } else if (i2 != 1) {
                    04M.A01(objA00);
                } else {
                    04M.A01(objA00);
                }
                List list = (List) objA00;
                if (list != null) {
                    arrayListA0z = 001.A0z();
                    for (Object obj3 : list) {
                        if (obj3 instanceof HashMap) {
                            java.util.Map map = (java.util.Map) obj3;
                            String str = (String) map.get(7Bq.A00(7));
                            if (str != null && (numberA0m = 18k.A0m(18j.A00(222), map)) != null) {
                                long jLongValue = numberA0m.longValue();
                                String strA0h = 001.A0h("sender_name", map);
                                if (strA0h == null) {
                                    strA0h = "";
                                }
                                String strA0h2 = 001.A0h("sender_full_name", map);
                                if (strA0h2 == null) {
                                    strA0h2 = "";
                                }
                                String strA0h3 = 001.A0h("thread_name", map);
                                if (strA0h3 == null) {
                                    strA0h3 = "";
                                }
                                boolean z = !csz.A1A(map.get(7Bq.A00(121)));
                                C4811Mc3 c4811Mc3 = new C4811Mc3();
                                c4811Mc3.A01 = str;
                                c4811Mc3.A03 = strA0h;
                                c4811Mc3.A02 = strA0h2;
                                c4811Mc3.A00 = jLongValue;
                                c4811Mc3.A04 = strA0h3;
                                c4811Mc3.A05 = z;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z.add(c4811Mc3);
                            }
                        }
                    }
                } else {
                    arrayListA0z = QJa.A00;
                }
                C5271Mkx.A00 = 02y.A00(7Br.A0w(this.A05), arrayListA0z);
                r9.G1D(arrayListA0z);
                L75 l75A04 = L75.A04(38);
                this.A01 = null;
                this.A02 = null;
                this.A03 = null;
                this.A04 = null;
                this.A00 = 2;
                if (2D9.A00(this, l75A04, r9) == r1) {
                    return r1;
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Object obj4 = 1HI.A02;
                int i3 = this.A00;
                ?? r3 = 2;
                r3 = 2;
                String strA00 = ANQ.A00(525);
                try {
                    try {
                        try {
                            if (i3 == 0) {
                                04M.A01(objA00);
                                ((MediaMetadataRetriever) this.A03).setDataSource((Context) this.A01, (Uri) this.A06);
                                String strExtractMetadata = ((MediaMetadataRetriever) this.A03).extractMetadata(9);
                                3CK r4 = 1EX.A01();
                                FaS faS = new FaS((Function1) this.A02, strExtractMetadata, (5Bx) null, 1, this.A05);
                                this.A04 = null;
                                this.A00 = 1;
                                Object objA02 = 1G9.A00(this, r4, faS);
                                r3 = objA02;
                                if (objA02 == obj4) {
                                    return obj4;
                                }
                            } else if (i3 != 1) {
                                04M.A01(objA00);
                                obj4 = this.A03;
                                ((MediaMetadataRetriever) obj4).release();
                            } else {
                                04M.A01(objA00);
                            }
                            obj4 = this.A03;
                            ((MediaMetadataRetriever) obj4).release();
                        } catch (Exception e) {
                            0sS.A0N("AiVoiceNoteHelper", e, strA00);
                        }
                    } catch (Exception e2) {
                        0sS.A0N("AiVoiceNoteHelper", e2, "Failed to extract audio duration, using fallback");
                        3CK r5 = 1EX.A01();
                        NHU nhu = new NHU((Function1) this.A02, null, 7, this.A05);
                        this.A04 = null;
                        this.A00 = r3;
                        if (1G9.A00(this, r5, nhu) == obj4) {
                            return obj4;
                        }
                    }
                    break;
                } catch (Throwable th2) {
                    try {
                        ((MediaMetadataRetriever) this.A03).release();
                        throw th2;
                    } catch (Exception e3) {
                        0sS.A0N("AiVoiceNoteHelper", e3, strA00);
                        throw th2;
                    }
                }
                break;
            default:
                1HI r11 = 1HI.A02;
                int i4 = this.A00;
                try {
                    if (i4 == 0) {
                        04M.A01(objA00);
                        MessengerScheduleMessageSender messengerScheduleMessageSender = ((ScheduleMessageViewModel) this.A04).A03;
                        String str2 = ((C4431MPg) this.A06).A03;
                        C5331Mmb c5331Mmb = (C5331Mmb) this.A03;
                        String str3 = c5331Mmb.A06;
                        long j4 = this.A05;
                        String id = c5331Mmb.A09.getID();
                        Integer numA0v = 7Br.A0v(((C5331Mmb) this.A03).A09.getOffset(j4) / 1000);
                        this.A00 = 1;
                        objA00 = messengerScheduleMessageSender.A01(numA0v, str2, str3, id, this, j4);
                        if (objA00 == r11) {
                            return r11;
                        }
                    } else {
                        if (i4 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA00);
                    }
                    afs afsVar = (afs) objA00;
                    ScheduleMessageViewModel scheduleMessageViewModel = (ScheduleMessageViewModel) this.A04;
                    Function0 function0 = (Function0) this.A02;
                    Function0 function1 = (Function0) this.A01;
                    if (!(afsVar instanceof 8Jm)) {
                        if (!(afsVar instanceof M4F)) {
                            throw 18k.A1A();
                        }
                        Yoq yoq = scheduleMessageViewModel.A08;
                        yoq.Fpa(C5331Mmb.A00(null, null, (C5331Mmb) yoq.getValue(), null, null, null, null, null, 0, 0, 2132029748, 524239, false, false, false, false, false, false, false));
                        Dhh.A1I(scheduleMessageViewModel.A07, new C6169N4x());
                        function1.invoke();
                    } else {
                        Yoq yoq2 = scheduleMessageViewModel.A08;
                        yoq2.Fpa(C5331Mmb.A00(null, null, (C5331Mmb) yoq2.getValue(), null, null, null, null, null, 0, 0, 0, 516079, false, false, false, false, false, false, false));
                        scheduleMessageViewModel.A07.Fpa(N4y.A00);
                        function0.invoke();
                    }
                } catch (Exception unused3) {
                    Yoq yoq3 = ((ScheduleMessageViewModel) this.A04).A08;
                    yoq3.Fpa(C5331Mmb.A00(null, null, (C5331Mmb) yoq3.getValue(), null, null, null, null, null, 0, 0, 2132029748, 524239, false, false, false, false, false, false, false));
                    Dhh.A1I(((ScheduleMessageViewModel) this.A04).A07, new C6169N4x());
                    4HW.A1R(this.A01);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L8J(C5331Mmb c5331Mmb, ScheduleMessageViewModel scheduleMessageViewModel, C4431MPg c4431MPg, 5Bx r5, Function0 function0, Function0 function1, long j) {
        super(2, r5);
        this.$t = 3;
        this.A04 = scheduleMessageViewModel;
        this.A06 = c4431MPg;
        this.A03 = c5331Mmb;
        this.A05 = j;
        this.A01 = function0;
        this.A02 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L8J(Object obj, Object obj2, Object obj3, Object obj4, 5Bx r6, int i, long j) {
        super(2, r6);
        this.$t = i;
        this.A03 = obj2;
        this.A01 = obj;
        this.A06 = obj3;
        this.A02 = obj4;
        this.A05 = j;
    }
}
