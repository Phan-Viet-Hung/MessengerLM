package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.caa.shared.passkey.PasskeyService;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kf0 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public final Object A0B;
    public final Object A0C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf0(Context context, 0YG r3, FbUserSession fbUserSession, 19I r5, ThreadKey threadKey, List list, 5Bx r8) {
        super(2, r8);
        this.$t = 2;
        this.A0C = fbUserSession;
        this.A05 = threadKey;
        this.A06 = list;
        this.A0B = context;
        this.A03 = r3;
        this.A04 = r5;
    }

    public final 5Bx create(Object obj, 5Bx r17) {
        switch (this.$t) {
            case 0:
                Function0 function0 = (Function0) this.A0B;
                Function0 function1 = (Function0) this.A0C;
                Function0 function2 = (Function0) this.A05;
                Function0 function3 = (Function0) this.A06;
                PasskeyService passkeyService = (PasskeyService) this.A02;
                Function0 function4 = (Function0) this.A04;
                Kf0 kf0 = new Kf0((d3I) this.A09, passkeyService, r17, function0, function1, function2, function3, function4, (Function0) this.A07, (Function0) this.A03, (ecq) this.A08);
                kf0.A0A = obj;
                return kf0;
            case TonePalette.NEUTRAL /* 1 */:
                return new Kf0(this.A02, this.A0B, this.A0C, r17, 1);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new Kf0((Context) this.A0B, (0YG) this.A03, (FbUserSession) this.A0C, (19I) this.A04, (ThreadKey) this.A05, (List) this.A06, r17);
            default:
                Kf0 kf1 = new Kf0(this.A02, this.A0B, this.A0C, r17, 3);
                kf1.A03 = obj;
                return kf1;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:116:0x02cf A[LOOP:1: B:108:0x02b6->B:116:0x02cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:120:0x02db  */
    /* JADX WARN: Code duplicated, block: B:121:0x02de  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:123:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:126:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:128:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:190:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v4, types: [X.IpQ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6, types: [X.IpQ] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:133:0x031f -> B:82:0x0206). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 1336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.Kf0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf0(d3I d3i, PasskeyService passkeyService, 5Bx r4, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, ecq ecqVar) {
        super(2, r4);
        this.$t = 0;
        this.A0B = function0;
        this.A0C = function1;
        this.A05 = function2;
        this.A06 = function3;
        this.A02 = passkeyService;
        this.A04 = function4;
        this.A09 = d3i;
        this.A08 = ecqVar;
        this.A07 = function5;
        this.A03 = function6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf0(Object obj, Object obj2, Object obj3, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A0B = obj2;
        this.A0C = obj3;
        this.A02 = obj;
    }
}
