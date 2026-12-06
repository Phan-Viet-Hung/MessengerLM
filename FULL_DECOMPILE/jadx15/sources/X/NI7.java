package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.meta.hatch.ui.chat.actions.HatchBrowserController;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.shared.quota.impl.BenefitQuotaFetcher;
import com.meta.metaai.shared.quota.impl.BenefitQuotaGate;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NI7 extends Vuz implements fum {
    public final int $t = 3;
    public int A00;
    public int A01;
    public int A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI7(HatchBrowserController hatchBrowserController, 5Bx r3, 4PK r4, int i) {
        super(2, r3);
        this.A07 = hatchBrowserController;
        this.A00 = i;
        this.A06 = r4;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        switch (this.$t) {
            case 0:
                NI7 ni7 = new NI7((HatchBrowserController) this.A07, r13, (4PK) this.A06, this.A00);
                ni7.A03 = obj;
                return ni7;
            case TonePalette.NEUTRAL /* 1 */:
                int i = this.A00;
                MEmuDataRepository mEmuDataRepository = (MEmuDataRepository) this.A07;
                int i2 = this.A01;
                NI7 ni8 = new NI7(mEmuDataRepository, (C5120MhK) this.A03, (List) this.A04, r13, (5Bi) this.A06, i, i2);
                ni8.A05 = obj;
                return ni8;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                NI7 ni9 = new NI7((MEmuDataRepository) this.A07, (C5120MhK) this.A06, (List) this.A03, r13);
                ni9.A04 = obj;
                return ni9;
            default:
                int i3 = this.A00;
                BenefitQuotaGate benefitQuotaGate = (BenefitQuotaGate) this.A07;
                return new NI7((Context) this.A06, (BenefitQuotaFetcher) this.A03, benefitQuotaGate, r13, i3);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030 A[Catch: Exception -> 0x0107, CancellationException -> 0x0110, all -> 0x0112, TryCatch #9 {CancellationException -> 0x0110, Exception -> 0x0107, blocks: (B:13:0x0029, B:14:0x002c, B:16:0x0030, B:18:0x003c, B:19:0x0040, B:22:0x0046, B:26:0x0058, B:29:0x006a, B:31:0x006e, B:34:0x0074, B:36:0x0078, B:46:0x0097, B:48:0x00a3, B:49:0x00a7, B:58:0x00fb, B:57:0x00f0, B:60:0x0100, B:61:0x0105, B:40:0x007f, B:42:0x0085, B:28:0x005c, B:25:0x0055), top: B:182:0x0013, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x039d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0040 A[Catch: Exception -> 0x0107, CancellationException -> 0x0110, all -> 0x0112, TRY_LEAVE, TryCatch #9 {CancellationException -> 0x0110, Exception -> 0x0107, blocks: (B:13:0x0029, B:14:0x002c, B:16:0x0030, B:18:0x003c, B:19:0x0040, B:22:0x0046, B:26:0x0058, B:29:0x006a, B:31:0x006e, B:34:0x0074, B:36:0x0078, B:46:0x0097, B:48:0x00a3, B:49:0x00a7, B:58:0x00fb, B:57:0x00f0, B:60:0x0100, B:61:0x0105, B:40:0x007f, B:42:0x0085, B:28:0x005c, B:25:0x0055), top: B:182:0x0013, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[Catch: Exception -> 0x0107, CancellationException -> 0x0110, all -> 0x0112, TRY_ENTER, TryCatch #9 {CancellationException -> 0x0110, Exception -> 0x0107, blocks: (B:13:0x0029, B:14:0x002c, B:16:0x0030, B:18:0x003c, B:19:0x0040, B:22:0x0046, B:26:0x0058, B:29:0x006a, B:31:0x006e, B:34:0x0074, B:36:0x0078, B:46:0x0097, B:48:0x00a3, B:49:0x00a7, B:58:0x00fb, B:57:0x00f0, B:60:0x0100, B:61:0x0105, B:40:0x007f, B:42:0x0085, B:28:0x005c, B:25:0x0055), top: B:182:0x0013, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c A[Catch: Exception -> 0x0107, CancellationException -> 0x0110, all -> 0x0112, PHI: r9
      0x005c: PHI (r9v11 int) = (r9v16 int), (r9v17 int) binds: [B:27:0x005a, B:21:0x0044] A[DONT_GENERATE, DONT_INLINE], TryCatch #9 {CancellationException -> 0x0110, Exception -> 0x0107, blocks: (B:13:0x0029, B:14:0x002c, B:16:0x0030, B:18:0x003c, B:19:0x0040, B:22:0x0046, B:26:0x0058, B:29:0x006a, B:31:0x006e, B:34:0x0074, B:36:0x0078, B:46:0x0097, B:48:0x00a3, B:49:0x00a7, B:58:0x00fb, B:57:0x00f0, B:60:0x0100, B:61:0x0105, B:40:0x007f, B:42:0x0085, B:28:0x005c, B:25:0x0055), top: B:182:0x0013, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x006e A[Catch: Exception -> 0x0107, CancellationException -> 0x0110, all -> 0x0112, TryCatch #9 {CancellationException -> 0x0110, Exception -> 0x0107, blocks: (B:13:0x0029, B:14:0x002c, B:16:0x0030, B:18:0x003c, B:19:0x0040, B:22:0x0046, B:26:0x0058, B:29:0x006a, B:31:0x006e, B:34:0x0074, B:36:0x0078, B:46:0x0097, B:48:0x00a3, B:49:0x00a7, B:58:0x00fb, B:57:0x00f0, B:60:0x0100, B:61:0x0105, B:40:0x007f, B:42:0x0085, B:28:0x005c, B:25:0x0055), top: B:182:0x0013, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0071  */
    /* JADX WARN: Code duplicated, block: B:34:0x0074 A[Catch: Exception -> 0x0107, CancellationException -> 0x0110, all -> 0x0112, TryCatch #9 {CancellationException -> 0x0110, Exception -> 0x0107, blocks: (B:13:0x0029, B:14:0x002c, B:16:0x0030, B:18:0x003c, B:19:0x0040, B:22:0x0046, B:26:0x0058, B:29:0x006a, B:31:0x006e, B:34:0x0074, B:36:0x0078, B:46:0x0097, B:48:0x00a3, B:49:0x00a7, B:58:0x00fb, B:57:0x00f0, B:60:0x0100, B:61:0x0105, B:40:0x007f, B:42:0x0085, B:28:0x005c, B:25:0x0055), top: B:182:0x0013, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f A[Catch: Exception -> 0x0107, CancellationException -> 0x0110, all -> 0x0112, TryCatch #9 {CancellationException -> 0x0110, Exception -> 0x0107, blocks: (B:13:0x0029, B:14:0x002c, B:16:0x0030, B:18:0x003c, B:19:0x0040, B:22:0x0046, B:26:0x0058, B:29:0x006a, B:31:0x006e, B:34:0x0074, B:36:0x0078, B:46:0x0097, B:48:0x00a3, B:49:0x00a7, B:58:0x00fb, B:57:0x00f0, B:60:0x0100, B:61:0x0105, B:40:0x007f, B:42:0x0085, B:28:0x005c, B:25:0x0055), top: B:182:0x0013, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0085 A[Catch: Exception -> 0x0107, CancellationException -> 0x0110, all -> 0x0112, TryCatch #9 {CancellationException -> 0x0110, Exception -> 0x0107, blocks: (B:13:0x0029, B:14:0x002c, B:16:0x0030, B:18:0x003c, B:19:0x0040, B:22:0x0046, B:26:0x0058, B:29:0x006a, B:31:0x006e, B:34:0x0074, B:36:0x0078, B:46:0x0097, B:48:0x00a3, B:49:0x00a7, B:58:0x00fb, B:57:0x00f0, B:60:0x0100, B:61:0x0105, B:40:0x007f, B:42:0x0085, B:28:0x005c, B:25:0x0055), top: B:182:0x0013, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0095  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0083 -> B:14:0x002c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0093 -> B:14:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NI7.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI7(MEmuDataRepository mEmuDataRepository, C5120MhK c5120MhK, List list, 5Bx r5, 5Bi r6, int i, int i2) {
        super(2, r5);
        this.A00 = i;
        this.A07 = mEmuDataRepository;
        this.A01 = i2;
        this.A04 = list;
        this.A03 = c5120MhK;
        this.A06 = r6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI7(MEmuDataRepository mEmuDataRepository, C5120MhK c5120MhK, List list, 5Bx r5) {
        super(2, r5);
        this.A03 = list;
        this.A07 = mEmuDataRepository;
        this.A06 = c5120MhK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI7(Context context, BenefitQuotaFetcher benefitQuotaFetcher, BenefitQuotaGate benefitQuotaGate, 5Bx r5, int i) {
        super(2, r5);
        this.A00 = i;
        this.A07 = benefitQuotaGate;
        this.A03 = benefitQuotaFetcher;
        this.A06 = context;
    }
}
