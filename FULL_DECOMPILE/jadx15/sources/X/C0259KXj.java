package X;

import com.google.common.base.Function;

/* JADX INFO: renamed from: X.KXj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0259KXj implements Function {
    public static final C0259KXj A00 = new C0259KXj();

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.fYH */
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws fYH {
        InterfaceC1475L1u interfaceC1475L1uBoa;
        InterfaceC1477L1w interfaceC1477L1w = (InterfaceC1477L1w) obj;
        if (interfaceC1477L1w == null || (interfaceC1475L1uBoa = interfaceC1477L1w.AEr().Boa()) == null) {
            throw new fYH(0, "", "No server key response.");
        }
        return interfaceC1475L1uBoa.DM9();
    }
}
