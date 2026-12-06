package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photobucket.share.ShareMomentViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kf5 extends Vuz implements fum {
    public final int $t = 0;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;
    public final String A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf5(InterfaceC0769KpK interfaceC0769KpK, String str, List list, 5Bx r5, Frn frn) {
        super(2, r5);
        this.A02 = list;
        this.A07 = interfaceC0769KpK;
        this.A08 = str;
        this.A03 = frn;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        switch (this.$t) {
            case 0:
                Kf5 kf5 = new Kf5((InterfaceC0769KpK) this.A07, this.A08, (List) this.A02, r12, (Frn) this.A03);
                kf5.A04 = obj;
                return kf5;
            case TonePalette.NEUTRAL /* 1 */:
                String str = this.A08;
                return new Kf5((ajg) this.A06, (Zxr) this.A07, (ThreadKey) this.A03, str, r12, (Function1) this.A02);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new Kf5((ShareMomentViewModel) this.A06, this.A08, (List) this.A07, r12);
            default:
                return new Kf5((C4856Mcn) this.A07, (LDB) this.A06, this.A08, r12, this.A00);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x043d A[LOOP:9: B:120:0x0435->B:122:0x043d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x047d  */
    /* JADX WARN: Code duplicated, block: B:136:0x049b A[LOOP:11: B:134:0x0495->B:136:0x049b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x04bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:142:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:146:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:149:0x04de  */
    /* JADX WARN: Code duplicated, block: B:152:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:187:0x057a  */
    /* JADX WARN: Code duplicated, block: B:190:0x058f  */
    /* JADX WARN: Code duplicated, block: B:194:0x059a A[Catch: all -> 0x0611, TryCatch #0 {all -> 0x0611, blocks: (B:191:0x0591, B:192:0x0594, B:194:0x059a, B:196:0x05a0, B:198:0x05a6), top: B:235:0x0591 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:213:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:215:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:217:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:219:0x0607  */
    /* JADX WARN: Code duplicated, block: B:221:0x060c  */
    /* JADX WARN: Code duplicated, block: B:263:0x04d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:? A[LOOP:10: B:150:0x04e2->B:264:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:88:0x02d4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x012c -> B:36:0x0132). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x02d2 -> B:90:0x02d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 1588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.Kf5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf5(C4856Mcn c4856Mcn, LDB ldb, String str, 5Bx r5, int i) {
        super(2, r5);
        this.A06 = ldb;
        this.A07 = c4856Mcn;
        this.A08 = str;
        this.A00 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf5(ajg ajgVar, Zxr zxr, ThreadKey threadKey, String str, 5Bx r6, Function1 function1) {
        super(2, r6);
        this.A08 = str;
        this.A07 = zxr;
        this.A02 = function1;
        this.A06 = ajgVar;
        this.A03 = threadKey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kf5(ShareMomentViewModel shareMomentViewModel, String str, List list, 5Bx r5) {
        super(2, r5);
        this.A06 = shareMomentViewModel;
        this.A07 = list;
        this.A08 = str;
    }
}
