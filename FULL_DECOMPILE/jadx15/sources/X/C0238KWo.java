package X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.KWo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0238KWo implements 4uu {
    public 19I A00;
    public ThreadKey A01;

    public /* bridge */ /* synthetic */ 1Jx Afw(1Jx r4, 1PS r5, Object obj, Object obj2) {
        62D r2;
        IsO isO = (IsO) obj;
        csz.A0o(r4);
        csz.A0f(isO);
        InterfaceC0688Ko1 interfaceC0688Ko1 = isO.A00;
        if (interfaceC0688Ko1.DTa() != JGK.A19 || !(interfaceC0688Ko1 instanceof KP9)) {
            return r4;
        }
        Ips ips = (Ips) ((KP9) interfaceC0688Ko1).A00().A06(Ips.A01);
        if (ips == null || (r2 = ips.A00) == null) {
            r2 = 62D.A0C;
        }
        return new Ixl(r4, new KMs(r2, this, 0));
    }
}
