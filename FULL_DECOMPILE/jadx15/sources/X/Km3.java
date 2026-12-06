package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Km3 extends Vuw implements fum {
    public final int $t;
    public final long A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Km3(Object obj, long j, int i) {
        super(2);
        this.$t = i;
        this.A00 = j;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (this.$t == 0) {
            csz.A0n(obj);
            csz.A0o(obj2);
            9OC.A00.put(Integer.valueOf((int) this.A00), (short) 2);
            ((fum) this.A01).invoke(obj, obj2);
            return Unit.INSTANCE;
        }
        MediaItem mediaItem = (MediaItem) obj2;
        boolean zA1U = 18m.A1U(obj, mediaItem);
        1Rt r11 = 2H1.A0W(1Rt.A02, 1S9.A06(this.A00));
        2JS r16 = 2JS.A04;
        2JR r17 = 2JR.A03;
        Iwq iwq = (Iwq) this.A01;
        ArrayList arrayListA0z = 001.A0z();
        FbUserSession fbUserSession = iwq.A01;
        MigColorScheme migColorScheme = iwq.A04;
        InterfaceC0679Kns interfaceC0679Kns = iwq.A03;
        Integer num = iwq.A05;
        iwq.A07.indexOf(mediaItem);
        boolean zContains = iwq.A07.contains(mediaItem);
        Fv6.A17(zA1U ? 1 : 0, fbUserSession, migColorScheme, interfaceC0679Kns);
        csz.A0h(num);
        IzD izD = new IzD();
        izD.A01 = fbUserSession;
        izD.A04 = migColorScheme;
        izD.A03 = mediaItem;
        izD.A02 = interfaceC0679Kns;
        izD.A05 = num;
        izD.A06 = zContains;
        izD.A00 = 0L;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(izD);
        return new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r16, r17, (5tT) null, (String) null, arrayListA0z, zA1U);
    }
}
