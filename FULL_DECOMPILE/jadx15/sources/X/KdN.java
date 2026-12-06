package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class KdN implements 5Vb, InterfaceC0640KnF {
    public final /* synthetic */ Function0 A00;

    public KdN(Function0 function0) {
        csz.A0n(function0);
        this.A00 = function0;
    }

    @Override // X.InterfaceC0640KnF
    public final /* synthetic */ void ETK() {
        this.A00.invoke();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC0640KnF) && (obj instanceof 5Vb)) {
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
