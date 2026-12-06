package X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNI extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNI(Object obj, int i, Object obj2, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.A03 = obj2;
        this.A01 = i;
        this.A02 = obj;
        this.A00 = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        if (this.$t != 0) {
            Nmk nmk = (Nmk) this.A02;
            int iOrdinal = nmk.A01.ordinal();
            if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                InterfaceC6727NSv interfaceC6727NSv = ((C3469LtZ) this.A03).A02;
                int i = this.A00;
                int i2 = this.A01;
                MontageBucketPreview montageBucketPreview = nmk.A02;
                interfaceC6727NSv.ECR((montageBucketPreview == null || (str = montageBucketPreview.A09.id) == null) ? null : 39F.A0A(str), i, i2);
            }
        } else {
            C3469LtZ c3469LtZ = (C3469LtZ) this.A03;
            Function1 function1 = c3469LtZ.A09;
            Boolean boolA0M = 001.A0M();
            function1.invoke(boolA0M);
            Fv3.A1Z(c3469LtZ.A07, this.A01);
            2np r1 = (2np) this.A02;
            if (!Fv7.A1a(r1)) {
                r1.A03(boolA0M);
                c3469LtZ.A02.EEp(this.A00);
            }
        }
        return Unit.INSTANCE;
    }
}
