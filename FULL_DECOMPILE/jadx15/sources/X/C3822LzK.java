package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LzK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3822LzK extends MQP {
    public final Context A00;
    public final 0YG A01;
    public final FbUserSession A02;
    public final 5KX A03;
    public final 0MK A04;
    public final AiBotPickerEntryPointResolver A05;
    public final InterfaceC6723NSr A06;
    public final 6iP A07;
    public final HoA A08;
    public final String A09;
    public final 0V3 A0A;
    public final 0V3 A0B;

    public C3822LzK(Context context, 0YG r4, FbUserSession fbUserSession, 5KX r6, AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver, InterfaceC6723NSr interfaceC6723NSr, C5334Mme c5334Mme, String str, String str2) {
        super.A00 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A09 = str2;
        this.A01 = r4;
        this.A03 = r6;
        this.A05 = aiBotPickerEntryPointResolver;
        this.A06 = interfaceC6723NSr;
        this.A04 = 18w.A00(32859);
        Integer num = 0Rv.A0C;
        this.A0B = 0Uz.A00(num, C6569NMr.A03(c5334Mme, this, 34));
        this.A0A = C6557NMf.A01(num, this, 123);
        this.A07 = new 6iP(context, r4, fbUserSession, r6);
        this.A08 = 5Mb.A01(fbUserSession);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3822LzK(Context context, 0YG r12, 7HZ r13, FbUserSession fbUserSession, 5KX r15, InterfaceC6723NSr interfaceC6723NSr, C5334Mme c5334Mme, String str, String str2) {
        this(context, r12, fbUserSession, r15, new AiBotPickerEntryPointResolver(r13, null), interfaceC6723NSr, c5334Mme, str, str2);
        csz.A0o(fbUserSession);
        csz.A0h(r12);
    }
}
