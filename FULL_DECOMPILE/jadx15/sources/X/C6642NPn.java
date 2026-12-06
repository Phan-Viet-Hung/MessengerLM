package X;

import kotlin.Unit;

/* JADX INFO: renamed from: X.NPn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6642NPn extends Vuw implements 1X4 {
    public final /* synthetic */ int $color;
    public final /* synthetic */ LAI $drawable;
    public final /* synthetic */ int $freeSlot;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6642NPn(LAI lai, int i, int i2) {
        super(5);
        this.$drawable = lai;
        this.$freeSlot = i;
        this.$color = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        float fA02 = 18k.A02(obj);
        float fA03 = 18k.A02(obj2);
        float fA04 = 18k.A02(obj3);
        float fA05 = 18k.A02(obj4);
        float fA06 = 18k.A02(obj5);
        LAI lai = this.$drawable;
        lai.A00(fA02, fA03, fA04, 0.6f, this.$freeSlot, fA05, this.$color, fA06);
        lai.invalidateSelf();
        return Unit.INSTANCE;
    }
}
