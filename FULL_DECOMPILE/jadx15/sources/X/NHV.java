package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHV extends Vuz implements fum {
    public final int $t;
    public int A00;
    public int A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHV(C1747LDa c1747LDa, 5Bx r3) {
        super(2, r3);
        this.$t = 2;
        this.A02 = c1747LDa;
    }

    public final 5Bx create(Object obj, 5Bx r6) {
        Object obj2;
        int i;
        int i2;
        switch (this.$t) {
            case 0:
                obj2 = this.A02;
                i = this.A00;
                i2 = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A02;
                i = this.A00;
                i2 = 1;
                break;
            default:
                return new NHV((C1747LDa) this.A02, r6);
        }
        return new NHV(obj2, r6, i, i2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        NHV nhv;
        if (2 - this.$t != 0) {
            nhv = (NHV) 18k.A1C(obj2, obj, this);
        } else {
            nhv = new NHV((C1747LDa) this.A02, (5Bx) obj2);
        }
        return nhv.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f A[Catch: CancellationException -> 0x0337, Exception -> 0x03a6, TRY_ENTER, TryCatch #1 {CancellationException -> 0x0337, blocks: (B:7:0x0011, B:17:0x0051, B:11:0x001f, B:12:0x0021, B:14:0x0043, B:19:0x0055, B:20:0x0057, B:22:0x006c, B:25:0x007e, B:27:0x0084, B:29:0x0088, B:31:0x008c, B:33:0x0092, B:35:0x0098, B:38:0x00a5, B:39:0x00a9, B:41:0x00af, B:43:0x00bd, B:45:0x00c3, B:47:0x00cc, B:49:0x00d4, B:50:0x00d9, B:53:0x00f5, B:55:0x00fb, B:56:0x010a, B:58:0x0110, B:60:0x011e, B:111:0x032d, B:112:0x0336, B:61:0x012d, B:63:0x0139, B:64:0x013c, B:66:0x0156, B:68:0x015e, B:72:0x0189, B:73:0x019a, B:76:0x01be, B:81:0x01c9, B:82:0x01cd, B:84:0x0214, B:86:0x0220, B:102:0x02d0, B:103:0x02d4, B:104:0x02d7, B:105:0x0309, B:90:0x024e, B:92:0x0252, B:94:0x0258, B:96:0x0262, B:99:0x0294, B:100:0x0298, B:101:0x029b, B:106:0x0310, B:107:0x0322, B:108:0x0326, B:110:0x0328, B:69:0x0165, B:71:0x017c, B:37:0x009e), top: B:142:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004e -> B:17:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NHV.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHV(Object obj, 5Bx r3, int i, int i2) {
        super(2, r3);
        this.$t = i2;
        this.A02 = obj;
        this.A00 = i;
    }
}
