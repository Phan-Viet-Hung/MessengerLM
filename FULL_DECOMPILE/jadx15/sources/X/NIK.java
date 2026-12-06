package X;

import android.database.ContentObserver;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.quicksnap.creation.audiencedial.listeditor.ui.MsgrQuicksnapListEditorCandidatePages;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NIK extends Vuz implements Function3 {
    public final int $t;
    public Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIK(int i, 5Bx r3) {
        super(3, r3);
        this.$t = i;
    }

    public static 6Ca A00(Object obj, Object obj2, int i) {
        return new 6Ca(new NIK(obj, null, i), obj2, 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        int i;
        int i2;
        NIK nik;
        5Bx r6 = (5Bx) obj3;
        switch (this.$t) {
            case 0:
                i2 = 0;
                nik = new NIK(i2, r6);
                nik.A00 = obj2;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj4 = this.A00;
                i = 1;
                nik = new NIK(obj4, r6, i);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj4 = this.A00;
                i = 2;
                nik = new NIK(obj4, r6, i);
                break;
            case 3:
                obj4 = this.A00;
                i = 3;
                nik = new NIK(obj4, r6, i);
                break;
            case 4:
                obj4 = this.A00;
                i = 4;
                nik = new NIK(obj4, r6, i);
                break;
            case 5:
                obj4 = this.A00;
                i = 5;
                nik = new NIK(obj4, r6, i);
                break;
            case 6:
                obj4 = this.A00;
                i = 6;
                nik = new NIK(obj4, r6, i);
                break;
            case 7:
                obj4 = this.A00;
                i = 7;
                nik = new NIK(obj4, r6, i);
                break;
            case 8:
                nik = new NIK(8, r6);
                nik.A00 = obj;
                break;
            case 9:
                obj4 = this.A00;
                i = 9;
                nik = new NIK(obj4, r6, i);
                break;
            case 10:
                obj4 = this.A00;
                i = 10;
                nik = new NIK(obj4, r6, i);
                break;
            case 11:
                obj4 = this.A00;
                i = 11;
                nik = new NIK(obj4, r6, i);
                break;
            case 12:
                obj4 = this.A00;
                i = 12;
                nik = new NIK(obj4, r6, i);
                break;
            case 13:
                obj4 = this.A00;
                i = 13;
                nik = new NIK(obj4, r6, i);
                break;
            case 14:
                obj4 = this.A00;
                i = 14;
                nik = new NIK(obj4, r6, i);
                break;
            case 15:
                i2 = 15;
                nik = new NIK(i2, r6);
                nik.A00 = obj2;
                break;
            case 16:
                i2 = 16;
                nik = new NIK(i2, r6);
                nik.A00 = obj2;
                break;
            case 17:
                obj4 = this.A00;
                i = 17;
                nik = new NIK(obj4, r6, i);
                break;
            default:
                obj4 = this.A00;
                i = 18;
                nik = new NIK(obj4, r6, i);
                break;
        }
        return nik.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Throwable th;
        String strA00;
        String str;
        Object value;
        Object value2;
        C2512LdN c2512LdN;
        C5249Mkb c5249MkbA0s;
        C5249Mkb c5249MkbA0s2;
        switch (this.$t) {
            case 0:
                th = (Throwable) this.A00;
                04M.A01(obj);
                strA00 = Fv2.A00(212);
                str = "regenerating collect failed";
                0sS.A0H(strA00, str, th);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                04M.A01(obj);
                C5985Mym.A01((C5985Mym) this.A00).A09(false);
                C5985Mym.A01((C5985Mym) this.A00).A05(false);
                C5985Mym.A01((C5985Mym) this.A00).A04(null);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                04M.A01(obj);
                c5249MkbA0s2 = C5985Mym.A01((C5985Mym) this.A00);
                c5249MkbA0s2.A03(null);
                return Unit.INSTANCE;
            case 3:
                04M.A01(obj);
                c5249MkbA0s = C5985Mym.A01((C5985Mym) this.A00);
                c5249MkbA0s.A02(null);
                return Unit.INSTANCE;
            case 4:
                04M.A01(obj);
                c5249MkbA0s2 = AbstractC1602L6v.A0s(this.A00);
                c5249MkbA0s2.A03(null);
                return Unit.INSTANCE;
            case 5:
                04M.A01(obj);
                c5249MkbA0s = AbstractC1602L6v.A0s(this.A00);
                c5249MkbA0s.A02(null);
                return Unit.INSTANCE;
            case 6:
                04M.A01(obj);
                Dhi.A1G(false, ((T8B) this.A00).A0A);
                return Unit.INSTANCE;
            case 7:
                04M.A01(obj);
                5z9 r0 = ((MsgrQuicksnapListEditorCandidatePages) this.A00).A05;
                Unit unit = Unit.INSTANCE;
                Dhg.A1J(r0, unit);
                return unit;
            case 8:
                Object obj2 = this.A00;
                04M.A01(obj);
                return obj2;
            case 9:
                04M.A01(obj);
                LDP.A00((LDP) this.A00);
                LDP ldp = (LDP) this.A00;
                Yoq yoq = ldp.A0K;
                do {
                    value2 = yoq.getValue();
                    c2512LdN = (C2512LdN) value2;
                } while (!yoq.AYl(value2, new C2512LdN(null, c2512LdN.A02, ldp.A02.getString(2132039648), c2512LdN.A04, c2512LdN.A00, c2512LdN.A05, c2512LdN.A06)));
                return Unit.INSTANCE;
            case 10:
                04M.A01(obj);
                C5235MkF.A00(AbstractC1601L6u.A0k((LDP) this.A00), "suggested_replies_request_end");
                Yoq yoq2 = ((LDP) this.A00).A0K;
                do {
                    value = yoq2.getValue();
                } while (!C2512LdN.A00((C2512LdN) value, value, yoq2, false));
                return Unit.INSTANCE;
            case 11:
                04M.A01(obj);
                C5235MkF.A00(AbstractC1601L6u.A0k((LDP) this.A00), "suggested_replies_error");
                return Unit.INSTANCE;
            case 12:
                04M.A01(obj);
                C5235MkF.A01((C5235MkF) this.A00, 7Bq.A00(1538), "true");
                return Unit.INSTANCE;
            case 13:
                04M.A01(obj);
                C4340MLl c4340MLl = (C4340MLl) this.A00;
                int i = c4340MLl.A00 - 1;
                c4340MLl.A00 = i;
                if (i == 0) {
                    4de.A00.A03("SessionAudioLevelsProvider", "No more collectors. Stopping audio level updates.", (Throwable) null);
                    5Jf r1 = ((C4340MLl) this.A00).A06;
                    if (r1 != null) {
                        r1.AUe((CancellationException) null);
                    }
                    ((C4340MLl) this.A00).A06 = null;
                }
                return Unit.INSTANCE;
            case 14:
                04M.A01(obj);
                if (((C4341MLm) this.A00).A04.decrementAndGet() == 0) {
                    C4341MLm c4341MLm = (C4341MLm) this.A00;
                    ContentObserver contentObserver = c4341MLm.A02;
                    if (contentObserver != null) {
                        c4341MLm.A01.getContentResolver().unregisterContentObserver(contentObserver);
                    }
                    C4341MLm c4341MLm2 = (C4341MLm) this.A00;
                    c4341MLm2.A02 = null;
                    Function0 function0 = c4341MLm2.A06;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    ((C4341MLm) this.A00).A06 = null;
                }
                return Unit.INSTANCE;
            case 15:
                th = (Throwable) this.A00;
                04M.A01(obj);
                strA00 = Fv2.A00(168);
                str = "frozen-ids collect failed";
                0sS.A0H(strA00, str, th);
                return Unit.INSTANCE;
            case 16:
                Throwable th2 = (Throwable) this.A00;
                04M.A01(obj);
                if (th2 != null) {
                    th2.getMessage();
                }
                return Unit.INSTANCE;
            case 17:
                04M.A01(obj);
                C4659MYh c4659MYh = (C4659MYh) this.A00;
                C6231N7j c6231N7j = c4659MYh.A00;
                if (c6231N7j != null) {
                    c4659MYh.A02.FVu(c6231N7j);
                }
                c4659MYh.A00 = null;
                return Unit.INSTANCE;
            default:
                04M.A01(obj);
                C5324MmT c5324MmT = ((WriteSuggestionsRepository) this.A00).A03;
                C5324MmT.A03(c5324MmT, "query_end");
                C5324MmT.A02(c5324MmT, "query_end");
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIK(Object obj, 5Bx r3, int i) {
        super(3, r3);
        this.$t = i;
        this.A00 = obj;
    }
}
