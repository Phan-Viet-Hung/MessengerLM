package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NCV implements 5Vb, NSD {
    public final /* synthetic */ Function1 A00;

    public NCV(Function1 function1) {
        csz.A0n(function1);
        this.A00 = function1;
    }

    @Override // X.NSD
    public final /* synthetic */ Object EIz(Object obj) {
        return this.A00.invoke(obj);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof NSD) && (obj instanceof 5Vb)) {
            return 5Vb.A00(obj, this.A00);
        }
        return false;
    }

    public final 0V4 getFunctionDelegate() {
        return this.A00;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }
}
