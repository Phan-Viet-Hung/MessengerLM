package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.status.data.model.StatusElementModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOW extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOW(C3141LoH c3141LoH, 2Vu r3, List list, Function1 function1, Function1 function2, int i) {
        super(1);
        this.$t = 0;
        this.A05 = c3141LoH;
        this.A01 = list;
        this.A00 = i;
        this.A04 = function1;
        this.A02 = r3;
        this.A03 = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        StatusElementModel statusElementModel;
        Function1 function1;
        Function1 function2;
        int i;
        fum fumVar;
        C2451LcI c2451LcI;
        Function1 function3;
        int i2;
        switch (this.$t) {
            case 0:
                1Rz r12 = (1Rz) obj;
                csz.A0n(r12);
                C3141LoH c3141LoH = (C3141LoH) this.A05;
                emx emxVar = c3141LoH.A02;
                List list = (List) this.A01;
                int i3 = this.A00;
                Function1 function4 = (Function1) this.A04;
                boolean zA1Z = AbstractC1602L6v.A1Z(this.A02);
                Function1 function5 = (Function1) this.A03;
                Integer num = c3141LoH.A03;
                Function1 function6 = c3141LoH.A09 ? c3141LoH.A07 : null;
                4NT r0 = 4NS.A0N();
                18m.A1B(emxVar, list, function4);
                csz.A0i(function5);
                csz.A0j(num);
                C3098Lna c3098Lna = new C3098Lna();
                c3098Lna.A01 = emxVar;
                c3098Lna.A03 = list;
                c3098Lna.A00 = i3;
                c3098Lna.A07 = function4;
                c3098Lna.A08 = zA1Z;
                c3098Lna.A06 = function5;
                c3098Lna.A02 = num;
                c3098Lna.A04 = r0;
                c3098Lna.A05 = function6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r12.A00(c3098Lna);
                if (eef.A02(c3141LoH.A02)) {
                    AbstractC1602L6v.A1G(c3141LoH.A02, r12, null, 2132017219);
                }
                emx emxVar2 = c3141LoH.A02;
                csz.A0n(emxVar2);
                if (eef.A00(emxVar2) || (!emxVar2.A0H.A06.A07) || (!7Uc.A00(emxVar2.A0F, eGv.A0U, true))) {
                    AbstractC1601L6u.A1O(c3141LoH.A02, r12);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                statusElementModel = (StatusElementModel) obj;
                csz.A0n(statusElementModel);
                function1 = (Function1) this.A05;
                function2 = (Function1) this.A02;
                i = this.A00;
                fumVar = (fum) this.A01;
                c2451LcI = (C2451LcI) this.A03;
                function3 = (Function1) this.A04;
                i2 = 0;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                statusElementModel = (StatusElementModel) obj;
                csz.A0n(statusElementModel);
                function1 = (Function1) this.A05;
                function2 = (Function1) this.A01;
                i = this.A00;
                fumVar = (fum) this.A03;
                c2451LcI = (C2451LcI) this.A02;
                function3 = (Function1) this.A04;
                i2 = 2;
                break;
            default:
                return null;
        }
        function1.invoke(new NMS(statusElementModel, c2451LcI, function2, function3, fumVar, i, i2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOW(C2451LcI c2451LcI, Function1 function1, Function1 function2, Function1 function3, fum fumVar, int i, int i2) {
        super(1);
        this.$t = i2;
        this.A05 = function1;
        if (1 - i2 != 0) {
            this.A01 = function2;
            this.A00 = i;
            this.A03 = fumVar;
            this.A02 = c2451LcI;
        } else {
            this.A02 = function2;
            this.A00 = i;
            this.A01 = fumVar;
            this.A03 = c2451LcI;
        }
        this.A04 = function3;
    }
}
