package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Keu extends Vuz implements fum {
    public final int $t = 1;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Keu(Context context, FbUserSession fbUserSession, ThreadKey threadKey, 5Bx r5) {
        super(2, r5);
        this.A07 = context;
        this.A08 = fbUserSession;
        this.A01 = threadKey;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        if (this.$t == 0) {
            return new Keu((Context) this.A07, (FbUserSession) this.A08, (ThreadKey) this.A01, r6);
        }
        Keu keu = new Keu(r6, (Scg) this.A08, (Sen) this.A07);
        keu.A01 = obj;
        return keu;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:25:0x009c A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:14:0x0060, B:15:0x0063, B:17:0x0069, B:18:0x0072, B:19:0x007e, B:21:0x0084, B:23:0x0090, B:24:0x0098, B:28:0x00a7, B:11:0x004a, B:25:0x009c, B:27:0x00a0, B:31:0x00c0, B:33:0x00c4, B:34:0x00cf, B:36:0x00d3, B:38:0x00df, B:39:0x00e2, B:42:0x00e9, B:43:0x00ed, B:10:0x0047), top: B:63:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c0 A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:14:0x0060, B:15:0x0063, B:17:0x0069, B:18:0x0072, B:19:0x007e, B:21:0x0084, B:23:0x0090, B:24:0x0098, B:28:0x00a7, B:11:0x004a, B:25:0x009c, B:27:0x00a0, B:31:0x00c0, B:33:0x00c4, B:34:0x00cf, B:36:0x00d3, B:38:0x00df, B:39:0x00e2, B:42:0x00e9, B:43:0x00ed, B:10:0x0047), top: B:63:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4 A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:14:0x0060, B:15:0x0063, B:17:0x0069, B:18:0x0072, B:19:0x007e, B:21:0x0084, B:23:0x0090, B:24:0x0098, B:28:0x00a7, B:11:0x004a, B:25:0x009c, B:27:0x00a0, B:31:0x00c0, B:33:0x00c4, B:34:0x00cf, B:36:0x00d3, B:38:0x00df, B:39:0x00e2, B:42:0x00e9, B:43:0x00ed, B:10:0x0047), top: B:63:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:14:0x0060, B:15:0x0063, B:17:0x0069, B:18:0x0072, B:19:0x007e, B:21:0x0084, B:23:0x0090, B:24:0x0098, B:28:0x00a7, B:11:0x004a, B:25:0x009c, B:27:0x00a0, B:31:0x00c0, B:33:0x00c4, B:34:0x00cf, B:36:0x00d3, B:38:0x00df, B:39:0x00e2, B:42:0x00e9, B:43:0x00ed, B:10:0x0047), top: B:63:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d3 A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:14:0x0060, B:15:0x0063, B:17:0x0069, B:18:0x0072, B:19:0x007e, B:21:0x0084, B:23:0x0090, B:24:0x0098, B:28:0x00a7, B:11:0x004a, B:25:0x009c, B:27:0x00a0, B:31:0x00c0, B:33:0x00c4, B:34:0x00cf, B:36:0x00d3, B:38:0x00df, B:39:0x00e2, B:42:0x00e9, B:43:0x00ed, B:10:0x0047), top: B:63:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00df A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:14:0x0060, B:15:0x0063, B:17:0x0069, B:18:0x0072, B:19:0x007e, B:21:0x0084, B:23:0x0090, B:24:0x0098, B:28:0x00a7, B:11:0x004a, B:25:0x009c, B:27:0x00a0, B:31:0x00c0, B:33:0x00c4, B:34:0x00cf, B:36:0x00d3, B:38:0x00df, B:39:0x00e2, B:42:0x00e9, B:43:0x00ed, B:10:0x0047), top: B:63:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e9 A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:14:0x0060, B:15:0x0063, B:17:0x0069, B:18:0x0072, B:19:0x007e, B:21:0x0084, B:23:0x0090, B:24:0x0098, B:28:0x00a7, B:11:0x004a, B:25:0x009c, B:27:0x00a0, B:31:0x00c0, B:33:0x00c4, B:34:0x00cf, B:36:0x00d3, B:38:0x00df, B:39:0x00e2, B:42:0x00e9, B:43:0x00ed, B:10:0x0047), top: B:63:0x000f }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x005c -> B:15:0x0063). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.Keu.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Keu(5Bx r2, Scg scg, Sen sen) {
        super(2, r2);
        this.A07 = sen;
        this.A08 = scg;
    }
}
